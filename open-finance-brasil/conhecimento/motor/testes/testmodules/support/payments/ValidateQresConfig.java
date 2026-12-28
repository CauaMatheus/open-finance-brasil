package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.emv.qrcode.decoder.mpm.DecoderMpm;
import com.emv.qrcode.model.mpm.AdditionalDataField;
import com.emv.qrcode.model.mpm.AdditionalDataFieldTemplate;
import com.emv.qrcode.model.mpm.MerchantAccountInformationReservedAdditional;
import com.emv.qrcode.model.mpm.MerchantAccountInformationTemplate;
import com.emv.qrcode.model.mpm.MerchantPresentedMode;
import com.emv.qrcode.core.model.mpm.TagLengthString;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.math.BigDecimal;
import java.util.Map;
import java.util.regex.Pattern;

public class ValidateQresConfig extends AbstractCondition {

	public static final String QRES_TXID_ENV_KEY = "qresQrCodeTxId";
	private static final String NO_TXID_SENTINEL = "***";
	private static final String PIX_GUI = "br.gov.bcb.pix";
	private static final String PIX_MAI_TAG = "26";
	private static final String FSS_SUBFIELD_ID = "03";
	private static final Pattern TXID_PATTERN = Pattern.compile("[A-Za-z0-9]{1,25}");
	private static final Pattern FSS_PATTERN = Pattern.compile("[0-9]{8}");

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject paymentDetails = (JsonObject) env.getElementFromObject("resource", "brazilQresPaymentConsent.data.payment.details");
		if (paymentDetails == null) {
			throw error("QRES consent config is missing or incomplete");
		}
		JsonElement qrCodeElement = paymentDetails.get("qrCode");
		if (qrCodeElement == null) {
			throw error("QRES consent config does not contain a qr code");
		}

		String qrCode = OIDFJSON.getString(qrCodeElement);
		MerchantPresentedMode mpm;
		try {
			mpm = DecoderMpm.decode(qrCode, MerchantPresentedMode.class);
		} catch (Exception e) {
			throw error("QRES qrCode is not a valid EMV QR code", args("qrCode", qrCode));
		}

		String fss = validateFss(mpm, qrCode);
		BigDecimal value = validateAmount(mpm, qrCode);
		String txId = validateAndExtractTxId(mpm, qrCode);

		if (txId != null) {
			env.putString(QRES_TXID_ENV_KEY, txId);
		}

		logSuccess("QRES qrCode is valid", args("qrCode", qrCode, "FSS", fss, "Value", String.valueOf(value), "txId", txId != null ? txId : "N/A"));
		return env;
	}

	private String validateFss(MerchantPresentedMode mpm, String qrCode) {
		Map<String, MerchantAccountInformationTemplate> mai = mpm.getMerchantAccountInformation();
		MerchantAccountInformationTemplate template = mai == null ? null : mai.get(PIX_MAI_TAG);
		if (template == null
			|| !(template.getValue() instanceof MerchantAccountInformationReservedAdditional pix)
			|| pix.getGloballyUniqueIdentifier() == null
			|| !PIX_GUI.equalsIgnoreCase(pix.getGloballyUniqueIdentifier().getValue())) {
			throw error("QRES qrCode is missing the Pix merchant account information", args("qrCode", qrCode));
		}

		Map<String, TagLengthString> subfields = pix.getPaymentNetworkSpecific();
		if (subfields == null || !subfields.containsKey(FSS_SUBFIELD_ID)) {
			throw error("QRES qrCode is missing the FSS", args("qrCode", qrCode));
		}
		String fss = subfields.get(FSS_SUBFIELD_ID).getValue();
		if (fss == null || fss.isEmpty()) {
			throw error("QRES qrCode FSS has no value", args("qrCode", qrCode));
		}
		if (!FSS_PATTERN.matcher(fss).matches()) {
			throw error("QRES qrCode FSS must be 8 digits", args("qrCode", qrCode, "fss", fss));
		}
		return fss;
	}

	private BigDecimal validateAmount(MerchantPresentedMode mpm, String qrCode) {
		TagLengthString transactionAmount = mpm.getTransactionAmount();
		String amount = transactionAmount == null ? null : transactionAmount.getValue();
		if (amount == null || amount.isEmpty()) {
			throw error("QRES qrCode is missing the payment amount", args("qrCode", qrCode));
		}
		BigDecimal value;
		try {
			value = new BigDecimal(amount);
		} catch (NumberFormatException e) {
			throw error("QRES qrCode payment amount is not a valid number", args("qrCode", qrCode, "amount", amount));
		}
		if (value.signum() <= 0) {
			throw error("QRES qrCode payment amount must be greater than zero", args("qrCode", qrCode, "amount", amount));
		}
		return value;
	}

	private String validateAndExtractTxId(MerchantPresentedMode mpm, String qrCode) {
		AdditionalDataFieldTemplate adft = mpm.getAdditionalDataField();
		AdditionalDataField adf = adft == null ? null : adft.getValue();
		String referenceLabel = adf == null || adf.getReferenceLabel() == null
			? null
			: adf.getReferenceLabel().getValue();

		if (referenceLabel == null || referenceLabel.isEmpty() || NO_TXID_SENTINEL.equals(referenceLabel)) {
			return null;
		}
		if (!TXID_PATTERN.matcher(referenceLabel).matches()) {
			throw error("QRES qrCode TXID must be up to 25 alphanumeric characters or '***'", args("qrCode", qrCode, "txId", referenceLabel));
		}
		return referenceLabel;
	}
}
