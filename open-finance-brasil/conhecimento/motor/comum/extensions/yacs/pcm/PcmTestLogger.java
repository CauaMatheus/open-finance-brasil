package net.openid.conformance.extensions.yacs.pcm;

import net.openid.conformance.logging.EventLog;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PcmTestLogger {

	private static final Logger LOG = LoggerFactory.getLogger(PcmTestLogger.class);

	private final EventLog eventLog;

	public PcmTestLogger(EventLog eventLog) {
		this.eventLog = eventLog;
	}

	public void logReportConstructed(String testId, Map<String, String> testOwner, PcmEvent event, List<String> issues) {
		try {
			String payload = PcmClient.serializeForPcm(event, PcmClient.resolveEndpointTypeByEvent(event));

			String msg = "PCM report constructed for " + event.getHttpMethod() + " " + event.getEndpoint()
				+ " (" + event.getStatusCode() + ")";
			if (!issues.isEmpty()) {
				msg += " - " + issues.size() + " issue(s) encountered while building the report, see pcmIssues below";
			}

			Map<String, Object> entry = new HashMap<>();
			entry.put("msg", msg);
			entry.put("result", "INFO");
			entry.put("pcmReport", Document.parse(payload));
			if (!issues.isEmpty()) {
				entry.put("pcmIssues", List.copyOf(issues));
			}

			eventLog.log(testId, "PcmEventEmitter", testOwner, entry);
		} catch (RuntimeException e) {
			// Covers serialization failures too (serializeForPcm wraps JsonProcessingException in RuntimeException); the event itself was already persisted.
			LOG.warn("Failed to append PCM report entry to test log: testId={} fapiInteractionId={}",
				testId, event.getFapiInteractionId(), e);
		}
	}

}
