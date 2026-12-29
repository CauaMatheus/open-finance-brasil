package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractBuildRequest;

// Recognises and instantiates negative providers from a {"$negative": "<id>", ...params} override
// sentinel at request-build time.
public final class NegativeProviderRegistry {

	private NegativeProviderRegistry() {}

	// True when the raw override value is a $negative provider sentinel.
	public static boolean isNegativeSentinel(JsonElement raw) {
		if (raw == null || !raw.isJsonObject()) {
			return false;
		}
		JsonElement id = raw.getAsJsonObject().get(AbstractBuildRequest.OVERRIDE_NEGATIVE_KEY);
		return id != null && id.isJsonPrimitive();
	}

	public static NegativeValueProvider from(JsonObject sentinel) {
		JsonElement idEl = sentinel.get(AbstractBuildRequest.OVERRIDE_NEGATIVE_KEY);
		String id = NegativeSchemas.stringValue(idEl);
		if (id == null) {
			throw new NegativeProviderException("$negative provider id is missing or not a string: " + idEl);
		}
		switch (id) {
			case "outOfEnum":
				return new OutOfEnumProvider();
			case "invalidCurrency":
				return InvalidCurrencyProvider.from(sentinel);
			case "dateOutOfWindow":
				return DateOutOfWindowProvider.from(sentinel);
			case "outOfRangeAmount":
				return OutOfRangeAmountProvider.from(sentinel);
			case "patternViolation":
				return new PatternViolationProvider();
			case "lengthViolation":
				return LengthViolationProvider.from(sentinel);
			case "wrongType":
				return WrongTypeProvider.from(sentinel);
			case "missingRequired":
				return MissingRequiredProvider.from(sentinel);
			default:
				throw new NegativeProviderException("unknown $negative provider id: " + id);
		}
	}
}
