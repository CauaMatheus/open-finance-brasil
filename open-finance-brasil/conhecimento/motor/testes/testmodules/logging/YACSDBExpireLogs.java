package net.openid.conformance.openbanking_brasil.testmodules.logging;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mongodb.BasicDBObject;
import com.mongodb.BasicDBObjectBuilder;
import com.mongodb.DBObject;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.IndexOptions;
import net.openid.conformance.info.DBTestInfoService;
import net.openid.conformance.logging.EventLog;
import net.openid.conformance.logging.GsonArrayToBsonArrayConverter;
import net.openid.conformance.logging.GsonObjectToBsonDocumentConverter;
import net.openid.conformance.logging.JsonObjectSanitiser;
import net.openid.conformance.logging.MapSanitiser;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRedactor;
import org.apache.commons.lang3.RandomStringUtils;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.IndexInfo;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

import static net.openid.conformance.logging.MapCopy.deepCopy;

/**
 * Event log for YACS. With redaction enabled, every entry is stored redacted in {@link #COLLECTION}
 * and un-redacted in {@link #RAW_COLLECTION}, the latter with a shorter retention and visible to
 * administrators only. With redaction disabled, entries are stored un-redacted in
 * {@link #COLLECTION} and retention is capped.
 */
public class YACSDBExpireLogs implements EventLog {
	public static final String COLLECTION = "EVENT_LOG";
	public static final String RAW_COLLECTION = "EVENT_LOG_RAW";
	private static final String TTL_INDEX = "createdOnTtl";
	private static final String REDACTED_TTL_INDEX = "createdOnTtlRedacted";
	// TTL index names of deployments that stored un-redacted entries; finding one means the collection may hold some
	private static final Set<String> UNREDACTED_TTL_INDEXES = Set.of("createdOn_1", "createdOn1h", TTL_INDEX);
	private static final String RAW_TTL_INDEX = "createdOnRaw";
	// un-redacted entries must not be retained for long
	private static final long MAX_UNREDACTED_EXPIRY_MINUTES = 60;
	private static final String REDACTION_FAILED_MESSAGE = "Log entry suppressed: PII redaction failed. The raw entry is available to administrators.";

	private static final Logger log = LoggerFactory.getLogger(YACSDBExpireLogs.class);

	@Autowired
	private MongoTemplate mongoTemplate;

	private final JsonObjectSanitiser jsonObjectSanitiser;
	private final MapSanitiser mapSanitiser;
	private final PiiRedactor piiRedactor;
	private final boolean redactionEnabled;
	private final long expiryMinutes;
	private final long rawExpiryDays;

	public YACSDBExpireLogs(JsonObjectSanitiser jsonObjectSanitiser, MapSanitiser mapSanitiser,
							PiiRedactor piiRedactor, boolean redactionEnabled, long expiryMinutes, long rawExpiryDays) {
		if (!redactionEnabled && expiryMinutes > MAX_UNREDACTED_EXPIRY_MINUTES) {
			throw new IllegalStateException("fintechlabs.yacs.eventlog.expiry-minutes is " + expiryMinutes
				+ " but must not exceed " + MAX_UNREDACTED_EXPIRY_MINUTES
				+ " while fintechlabs.yacs.pii.redaction.enabled is false - unredacted logs cannot be retained that long");
		}
		this.jsonObjectSanitiser = jsonObjectSanitiser;
		this.mapSanitiser = mapSanitiser;
		this.piiRedactor = piiRedactor;
		this.redactionEnabled = redactionEnabled;
		this.expiryMinutes = expiryMinutes;
		this.rawExpiryDays = rawExpiryDays;
	}

	@Override
	public void log(String testId, String source, Map<String, String> owner, String msg) {
		String id = newId(testId);
		store(id, testId, source, owner,
			messageDocument(id, testId, source, owner, msg),
			() -> messageDocument(id, testId, source, owner, piiRedactor.redactMessage(testId, msg)));
	}

	@Override
	public void log(String testId, String source, Map<String, String> owner, JsonObject obj) {
		JsonObject entry = JsonParser.parseString(obj.toString()).getAsJsonObject();
		jsonObjectSanitiser.sanitise(source, entry);

		String id = newId(testId);
		store(id, testId, source, owner,
			jsonDocument(id, testId, source, owner, entry),
			() -> jsonDocument(id, testId, source, owner, redacted(testId, entry)));
	}

	@Override
	public void log(String testId, String source, Map<String, String> owner, Map<String, Object> map) {
		Map<String, Object> entry = deepCopy(map);
		mapSanitiser.sanitise(source, entry);

		String id = newId(testId);
		store(id, testId, source, owner,
			mapDocument(id, testId, source, owner, entry),
			() -> mapDocument(id, testId, source, owner, redacted(testId, entry)));
	}

	private void store(String id, String testId, String source, Map<String, String> owner,
					   Object document, Supplier<Object> redactedDocument) {
		if (!redactionEnabled) {
			mongoTemplate.insert(document, COLLECTION);
			return;
		}

		mongoTemplate.insert(document, RAW_COLLECTION);
		Object redacted;
		try {
			redacted = redactedDocument.get();
		} catch (RuntimeException | Error e) {
			// Error included, since a deeply nested entry can overflow the stack: neither the
			// un-redacted entry nor the exception may leave this method
			log.error("PII redaction failed for log entry {}, entry suppressed", id, e);
			redacted = messageDocument(id, testId, source, owner, REDACTION_FAILED_MESSAGE);
		}
		mongoTemplate.insert(redacted, COLLECTION);
	}

	/** Erases the raw entries of those tests that no longer exist, so they go only with a test the caller could delete. */
	public void deleteRawLogs(List<String> testIds) {
		List<String> remaining = mongoTemplate.findDistinct(
			new Query(Criteria.where("_id").in(testIds)), "_id", DBTestInfoService.COLLECTION, String.class);
		List<String> deleted = testIds.stream().filter(id -> !remaining.contains(id)).toList();
		if (!deleted.isEmpty()) {
			mongoTemplate.remove(new Query(Criteria.where("testId").in(deleted)), RAW_COLLECTION);
		}
	}

	private JsonObject redacted(String testId, JsonObject entry) {
		piiRedactor.redact(testId, entry);
		return entry;
	}

	private Map<String, Object> redacted(String testId, Map<String, Object> entry) {
		piiRedactor.redact(testId, entry);
		return entry;
	}

	@Override
	public void createIndexes(){
		MongoCollection<Document> eventLogCollection = mongoTemplate.getCollection(COLLECTION);

		String targetIndex = redactionEnabled ? REDACTED_TTL_INDEX : TTL_INDEX;
		boolean heldUnredactedEntries = false;
		List<String> staleTtlIndexes = new ArrayList<>();
		for (IndexInfo index: mongoTemplate.indexOps(COLLECTION).getIndexInfo()) {
			String name = index.getName();
			if (!UNREDACTED_TTL_INDEXES.contains(name) && !REDACTED_TTL_INDEX.equals(name)) {
				continue;
			}
			heldUnredactedEntries |= UNREDACTED_TTL_INDEXES.contains(name);
			if (!name.equals(targetIndex) || !hasExpiry(index, expiryMinutes)) {
				staleTtlIndexes.add(name);
			}
		}

		// entries written before redaction must not live out the longer redacted retention; delete
		// before dropping the index that marks them, so an interrupted upgrade repeats on the next boot
		if (redactionEnabled && heldUnredactedEntries) {
			log.info("Upgrading from pre-redaction deployment: deleting unredacted EVENT_LOG entries");
			eventLogCollection.deleteMany(new Document());
		}
		staleTtlIndexes.forEach(name -> mongoTemplate.indexOps(COLLECTION).dropIndex(name));

		// mismatched TTL indexes were dropped above; recreating an identical index is a no-op
		eventLogCollection.createIndex(new BasicDBObject("createdOn", 1),
			new IndexOptions().expireAfter(expiryMinutes, TimeUnit.MINUTES).name(targetIndex));

		eventLogCollection.createIndex(new Document("testId", 1));
		eventLogCollection.createIndex(new Document("testOwner", 1));

		if (redactionEnabled) {
			createRawIndexes();
		}
	}

	private void createRawIndexes() {
		MongoCollection<Document> rawCollection = mongoTemplate.getCollection(RAW_COLLECTION);

		for (IndexInfo index : mongoTemplate.indexOps(RAW_COLLECTION).getIndexInfo()) {
			if (index.getName().equals(RAW_TTL_INDEX) && !hasExpiry(index, TimeUnit.DAYS.toMinutes(rawExpiryDays))) {
				mongoTemplate.indexOps(RAW_COLLECTION).dropIndex(index.getName());
				break;
			}
		}

		rawCollection.createIndex(new BasicDBObject("createdOn", 1),
			new IndexOptions().expireAfter(rawExpiryDays, TimeUnit.DAYS).name(RAW_TTL_INDEX));
		rawCollection.createIndex(new Document("testId", 1));
		rawCollection.createIndex(new Document("testOwner", 1));
	}

	private static boolean hasExpiry(IndexInfo index, long minutes) {
		return index.getExpireAfter().map(Duration.ofMinutes(minutes)::equals).orElse(false);
	}

	private String newId(String testId) {
		return testId + "-" + RandomStringUtils.randomAlphanumeric(32);
	}

	private Document messageDocument(String id, String testId, String source, Map<String, String> owner, String msg) {
		return metadata(new Document(), id, testId, source, owner).append("msg", msg);
	}

	private Document jsonDocument(String id, String testId, String source, Map<String, String> owner, JsonObject entry) {
		Document document = Document.parse(GsonObjectToBsonDocumentConverter.convertFieldsToStructure(entry).toString());
		return metadata(document, id, testId, source, owner);
	}

	private DBObject mapDocument(String id, String testId, String source, Map<String, String> owner, Map<String, Object> entry) {
		return BasicDBObjectBuilder
			.start(GsonArrayToBsonArrayConverter.convertUnloggableValuesInMap(entry))
			.add("_id", id)
			.add("testId", testId)
			.add("src", source)
			.add("testOwner", owner)
			.add("time", new Date().getTime())
			.add("createdOn", new Date())
			.get();
	}

	private Document metadata(Document document, String id, String testId, String source, Map<String, String> owner) {
		return document
			.append("_id", id)
			.append("testId", testId)
			.append("src", source)
			.append("testOwner", owner)
			.append("time", new Date().getTime())
			.append("createdOn", new Date());
	}
}
