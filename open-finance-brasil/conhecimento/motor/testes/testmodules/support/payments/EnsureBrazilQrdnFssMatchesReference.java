package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

public class EnsureBrazilQrdnFssMatchesReference extends AbstractValidateQrdnPayloadJws {

	@Override
	protected Environment validateClaims(Environment env, JsonObject claims) {
		String fss = extractFss(claims);
		String reference = env.getString(CaptureBrazilQrdnFss.QRDN_FSS_REFERENCE_ENV_KEY);
		if (reference == null || reference.isEmpty()) {
			throw error("Reference QRDN FSS was not captured before comparison",
				args("envKey", CaptureBrazilQrdnFss.QRDN_FSS_REFERENCE_ENV_KEY));
		}
		if (!reference.equals(fss)) {
			throw error("QRDN payloadJWS prestadorDoServicoDeSaque (FSS) must be identical across both QRDNs",
				args("expected", reference, "actual", fss));
		}
		logSuccess("QRDN FSS (prestadorDoServicoDeSaque) matches the reference captured from the first QRDN",
			args("fss", fss));
		return env;
	}
}
