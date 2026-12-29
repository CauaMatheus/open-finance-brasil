package net.openid.conformance.extensions.yacs.pcm;

import com.mongodb.BasicDBObject;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.IndexOptions;
import jakarta.annotation.PostConstruct;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.index.IndexInfo;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.annotation.ScheduledAnnotationBeanPostProcessor;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class PcmIntegration {

	private static final Logger LOG = LoggerFactory.getLogger(PcmIntegration.class);

	public static final String COLLECTION = "pcmevents";

	@Autowired
	private MongoTemplate mongoTemplate;

	@Autowired
	private ScheduledAnnotationBeanPostProcessor scheduledTaskPostProcessor;

	private final PcmRepository repository;
	private final PcmClient client;
	private int failedCommsThreshold = 25;

	public PcmIntegration(PcmRepository repository, PcmClient client) {
		this.repository = repository;
		this.client = client;
	}

	@Scheduled(cron = "#{@environment.getProperty('pcm.cron', '0 0 * * * *')}", zone="America/Sao_Paulo")
	public void purge() {
		LOG.info("Forwarding pcm events");

		Query query = new Query(new Criteria().andOperator(
			Criteria.where("prevStatus").is("INITIATED"),
			Criteria.where("status").is(null))
		);

		List<PcmEvent> pcmEvents = mongoTemplate.find(query, PcmEvent.class);
		for(PcmEvent event: pcmEvents) {
			try {
				PcmClient.EndpointType type = PcmClient.resolveEndpointTypeByEvent(event);
				String prevRaw = event.getPcmResponseRaw();
				if(client.sendEvent(event, type)) {
					repository.save(event);
					LOG.info("PCM event response received: ReportId - {}, Status - {}",event.getReportId(), event.getStatus());
				} else if (!Objects.equals(prevRaw, event.getPcmResponseRaw())) {
					// malformed ack: persist it for debugging; status stays null so the event is retried
					repository.save(event);
				}
			} catch (PcmClient.PcmCommsFailedException e) {
				switch(failedCommsThreshold) {
					case 0:
						LOG.error("PCM comms failed too many times - disabling scheduled task");
						scheduledTaskPostProcessor.postProcessBeforeDestruction(this, "pcmIntegration");
						break;
					case 1:
						LOG.error("PCM comms failed - will try once more");
						failedCommsThreshold--;
						break;
					default:
						LOG.error("PCM comms failed - will try {} more times", failedCommsThreshold);
						failedCommsThreshold--;
						break;
				}
				break;
			} catch (RuntimeException e) {
				// A single malformed/unexpected response (e.g. unparseable JSON) must not abort the
				// whole batch, otherwise the offending event blocks every event behind it forever.
				LOG.error(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, event,
					"forwarding failed: " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			}
		}
	}

	@Scheduled(cron = "#{@environment.getProperty('pcm.report.cron', '0 0 0 * * *')}", zone = "America/Sao_Paulo")
	public void getPcmReport() {
		String zone = "America/Sao_Paulo";
		String now = java.time.ZonedDateTime.now(java.time.ZoneId.of(zone)).toString();
		LOG.info("PCM Report updates cronjob started. [zone: '{}', time: '{}']", zone, now);

		Query query = new Query(new Criteria().andOperator(
			Criteria.where("fapiInteractionId").ne(null),
			Criteria.where("fapiInteractionId").ne(""),
			Criteria.where("status").is("ACCEPTED"))
		);

		List<PcmEvent> pcmEvents = mongoTemplate.find(query, PcmEvent.class);

		for (PcmEvent event : pcmEvents) {
			// isolate each event: a single bad response must not abort the whole poll
			try {
				String prevStatus = event.getPrevStatus();
				String prevPairedReportId = event.getPairedReportId();
				String prevRaw = event.getPcmResponseRaw();
				PcmClient.EndpointType type = PcmClient.resolveEndpointTypeByEvent(event);
				boolean success = client.getPcmUpdatedReport(event, type);
				// pairing often arrives without a status change, so save on either transition
				boolean changed = !prevStatus.equals(event.getStatus())
					|| !Objects.equals(prevPairedReportId, event.getPairedReportId());
				if (success && changed) {
					LOG.info("Updated Event: {}, reportId - {}, pairedReportId - {}, createdAt - {}, updatedAt - {}, status - {}",
						event, event.getReportId(), event.getPairedReportId(), event.getCreatedAt(), event.getUpdatedAt(), event.getStatus());
					repository.save(event);
				} else if (!success && !Objects.equals(prevRaw, event.getPcmResponseRaw())) {
					// persist a newly received bad response for debugging without disturbing retry state
					repository.save(event);
				}
			} catch (PcmClient.PcmCommsFailedException | RuntimeException e) {
				// A single malformed/unexpected response (e.g. unparseable JSON or an unparseable
				// date) must not abort the whole batch; log and move on to the next event.
				LOG.error(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, event,
					"report update failed: " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			}
		}
	}

	@PostConstruct
	public void initIndexes() {
		createIndexes();
	}

	public void createIndexes() {
		MongoCollection<Document> pcmEventCollection = mongoTemplate.getCollection(COLLECTION);

		for (IndexInfo index: mongoTemplate.indexOps(COLLECTION).getIndexInfo()) {
			if (index.getName().equals("timestamp_7d")) {
				mongoTemplate.indexOps(COLLECTION).dropIndex(index.getName());
				break;
			}
		}

		pcmEventCollection.createIndex(new BasicDBObject("timestamp", 1), new IndexOptions().expireAfter(30L, TimeUnit.DAYS).name("timestamp_30d"));

		mongoTemplate.indexOps(COLLECTION)
			.ensureIndex(new Index()
				.on("status", Sort.Direction.ASC)
				.on("fapiInteractionId", Sort.Direction.ASC)
				.named("status_fapiInteractionId_idx"));

		mongoTemplate.indexOps(COLLECTION)
			.ensureIndex(new Index()
				.on("prevStatus", Sort.Direction.ASC)
				.on("status", Sort.Direction.ASC)
				.named("prevStatus_status_idx"));
	}

}
