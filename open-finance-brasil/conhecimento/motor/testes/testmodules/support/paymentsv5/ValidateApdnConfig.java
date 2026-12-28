package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.emv.qrcode.decoder.mpm.DecoderMpm;
import com.emv.qrcode.model.mpm.MerchantPresentedMode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Map;

public class ValidateApdnConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonElement paymentDetailsElement = env.getElementFromObject("resource", "brazilApdnPaymentConsent.data.payment.details");
		if(paymentDetailsElement == null) {
			throw error("APDN consent config is missing or incomplete");
		}
		JsonObject paymentDetails = paymentDetailsElement.getAsJsonObject();

		JsonElement qrCodeElement = paymentDetails.get("qrCode");
		if(qrCodeElement == null) {
			throw error("APDN consent config does not contain a qr code");
		}

		JsonElement brazilApdnCnpj = env.getElementFromObject("resource", "brazilApdnCnpj");
		if(brazilApdnCnpj == null) {
			throw error("APDN consent config does not contain an initiators CNPJ");
		}

		String qrCode = OIDFJSON.getString(qrCodeElement);
		try {
			DecoderMpm.decode(qrCode, MerchantPresentedMode.class);
		} catch (Exception e) {
			throw error("APDN consent config QR code is not an EMV QR code", Map.of("qrCode", qrCode, "exception", e.getMessage()));
		}

		logSuccess("APDN consent config QR code is a valid EMV QR code", Map.of("qrCode", qrCode));

		return env;
	}
}
