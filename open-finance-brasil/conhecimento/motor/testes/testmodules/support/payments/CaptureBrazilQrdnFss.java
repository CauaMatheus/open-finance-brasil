package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

public class CaptureBrazilQrdnFss extends AbstractValidateQrdnPayloadJws {

	public static final String QRDN_FSS_REFERENCE_ENV_KEY = "qrdnFssReference";

	@Override
	protected Environment validateClaims(Environment env, JsonObject claims) {
		String fss = extractFss(claims);
		env.putString(QRDN_FSS_REFERENCE_ENV_KEY, fss);
		logSuccess("Captured QRDN FSS (prestadorDoServicoDeSaque) as reference for cross-payload comparison",
			args("fss", fss));
		return env;
	}
}
