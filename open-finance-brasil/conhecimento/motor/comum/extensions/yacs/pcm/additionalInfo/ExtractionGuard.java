package net.openid.conformance.extensions.yacs.pcm.additionalInfo;

import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Decides what happens to a PCM additionalInfo field when its value cannot be extracted.
 * Every field in a report ends one of three ways: a real value, {@code ""} (we tried and
 * failed, recorded as an issue), or absent (the field does not apply to this flow). The
 * method a handler calls picks which failures map to which ending. Nothing here ever throws,
 * so one unreadable field never aborts the whole report.
 */
public final class ExtractionGuard {

	private static final Logger LOG = LoggerFactory.getLogger(ExtractionGuard.class);

	private final String ownerLabel;
	private final List<String> issues = new ArrayList<>();

	public ExtractionGuard(String ownerLabel) {
		this.ownerLabel = ownerLabel;
	}

	/** As {@link #putOrEmpty(JsonObject, String, Precondition, Supplier)} for a field that always applies. */
	public void putOrEmpty(JsonObject info, String field, Supplier<Optional<String>> extraction) {
		putOrEmpty(info, field, Precondition.ALWAYS, extraction);
	}

	/**
	 * Writes the field when extraction succeeds. If the precondition says the field does not
	 * apply, it is omitted. If extraction fails or finds nothing, the field is written as
	 * {@code ""} and an issue is recorded.
	 */
	public void putOrEmpty(JsonObject info, String field, Precondition precondition, Supplier<Optional<String>> extraction) {
		if (evaluatePrecondition(precondition, field) == Precondition.Result.SKIP) {
			return;
		}
		try {
			Optional<String> value = extraction.get();
			if (value.isPresent()) {
				info.addProperty(field, value.get());
			} else {
				fillEmpty(info, field, "value not found in request/response");
			}
		} catch (Exception e) {
			fillEmpty(info, field, e.getClass().getSimpleName() + ": " + e.getMessage());
		}
	}

	/**
	 * Writes the field with the extracted value, falling back to the default. Finding nothing is
	 * expected and silent; if extraction throws, the default is still written but an issue is recorded.
	 */
	public void putOrDefault(JsonObject info, String field, String defaultValue, Supplier<Optional<String>> extraction) {
		try {
			info.addProperty(field, extraction.get().orElse(defaultValue));
		} catch (Exception e) {
			recordIssue("additionalInfo." + field, "extraction failed, using default '" + defaultValue + "': "
				+ e.getClass().getSimpleName() + ": " + e.getMessage());
			info.addProperty(field, defaultValue);
		}
	}

	/**
	 * Runs a body that writes several related fields itself. If the precondition says they do not
	 * apply, all are omitted. Any declared field the body leaves unset, because it threw or found
	 * nothing, is written as {@code ""} with an issue recorded.
	 */
	public void putAllOrEmpty(JsonObject info, Precondition precondition, Runnable body, String... fields) {
		if (evaluatePrecondition(precondition, String.join("/", fields)) == Precondition.Result.SKIP) {
			return;
		}
		String failure = null;
		try {
			body.run();
		} catch (Exception e) {
			failure = e.getClass().getSimpleName() + ": " + e.getMessage();
		}
		for (String field : fields) {
			if (!info.has(field)) {
				fillEmpty(info, field, failure != null ? failure : "value not found in request/response");
			}
		}
	}

	/** As {@link #putOrOmit(JsonObject, String, Precondition, Supplier)} for a field that always applies. */
	public void putOrOmit(JsonObject info, String field, Supplier<Optional<String>> extraction) {
		putOrOmit(info, field, Precondition.ALWAYS, extraction);
	}

	/**
	 * Writes the field only when extraction finds a value: the field is genuinely optional, so
	 * finding nothing (or a precondition SKIP) omits it silently. If extraction throws, the field
	 * is still omitted but an issue is recorded.
	 */
	public void putOrOmit(JsonObject info, String field, Precondition precondition, Supplier<Optional<String>> extraction) {
		if (evaluatePrecondition(precondition, field) == Precondition.Result.SKIP) {
			return;
		}
		try {
			extraction.get().ifPresent(value -> info.addProperty(field, value));
		} catch (Exception e) {
			recordIssue("additionalInfo." + field, "omitted — extraction failed ("
				+ e.getClass().getSimpleName() + ": " + e.getMessage() + ")");
			LOG.warn("Handler {}: additionalInfo.{} omitted after extraction failure", ownerLabel, field, e);
		}
	}

	/**
	 * Runs a builder for a nested object or array, containing its failure: if it throws, whatever
	 * it would have written is omitted and an issue is recorded.
	 */
	public void isolate(String description, Runnable body) {
		try {
			body.run();
		} catch (Exception e) {
			recordIssue(description, "extraction failed, field(s) omitted: "
				+ e.getClass().getSimpleName() + ": " + e.getMessage());
			LOG.warn("Handler {}: extraction failed for {}", ownerLabel, description, e);
		}
	}

	public void recordIssue(String subject, String detail) {
		issues.add(subject + ": " + detail);
	}

	public List<String> issues() {
		return List.copyOf(issues);
	}

	private Precondition.Result evaluatePrecondition(Precondition precondition, String field) {
		try {
			return precondition.evaluate();
		} catch (Exception e) {
			LOG.warn("Handler {}: precondition evaluation failed for {}, treating as undecidable", ownerLabel, field, e);
			return Precondition.Result.UNDECIDABLE;
		}
	}

	private void fillEmpty(JsonObject info, String field, String reason) {
		if (info.has(field)) {
			return;
		}
		info.addProperty(field, "");
		recordIssue("additionalInfo." + field, "set to \"\" — could not be extracted (" + reason + ")");
		LOG.warn("Handler {}: additionalInfo.{} set to \"\": {}", ownerLabel, field, reason);
	}
}
