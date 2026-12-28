package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Validates that the user-provided QRDN qrCode (an EMV-MPM / Pix BR Code) encodes a
 * CobV (Cobrança com Vencimento):
 *   1. The Pix Payload URL must live in TLV field 26.25 (Merchant Account Info with
 *      sub-tag 26.00 == "br.gov.bcb.pix").
 *   2. That URL must parse as a URL and its path must contain "/cobv/".
 */
public class EnsureQrdnQrCodeRepresentsCobv extends AbstractCondition {

	private static final String PIX_GUI = "br.gov.bcb.pix";
	private static final String SUBTAG_GUI = "00";
	private static final String SUBTAG_PAYLOAD_URL = "25";
	private static final int MERCHANT_ACCOUNT_INFO_FIRST_TAG = 26;
	private static final int MERCHANT_ACCOUNT_INFO_LAST_TAG = 51;

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {

		String qrCode = OIDFJSON.getString(
			Optional.ofNullable(env.getElementFromObject("config", "resource.brazilQrdnPaymentConsent.data.payment.details.qrCode"))
				.orElseThrow(() -> error("Config does not contain resource.brazilQrdnPaymentConsent.data.payment.details.qrCode"))
		);

		String normalized = qrCode.replaceAll("[\\r\\n]+", "");

		Map<String, String> rootTlv = parseTlv(normalized, "qrCode");

		String pixTag = null;
		Map<String, String> pixSubTlv = null;
		for (int t = MERCHANT_ACCOUNT_INFO_FIRST_TAG; t <= MERCHANT_ACCOUNT_INFO_LAST_TAG; t++) {
			String tag = String.format("%02d", t);
			String template = rootTlv.get(tag);
			if (template == null) {
				continue;
			}
			Map<String, String> subTlv = parseTlv(template, "qrCode field " + tag);
			if (PIX_GUI.equalsIgnoreCase(subTlv.get(SUBTAG_GUI))) {
				pixTag = tag;
				pixSubTlv = subTlv;
				break;
			}
		}

		if (pixSubTlv == null) {
			throw error("Could not locate the Pix Merchant Account Info template (tags 26-51, GUI br.gov.bcb.pix)",
				args("qrCode", qrCode));
		}

		String payloadUrl = pixSubTlv.get(SUBTAG_PAYLOAD_URL);
		if (payloadUrl == null || payloadUrl.isEmpty()) {
			throw error("Field " + pixTag + " does not contain sub-tag 25 (Payload URL)");
		}

		String uriCandidate = payloadUrl.contains("://") ? payloadUrl : "https://" + payloadUrl;
		URI uri;
		try {
			uri = new URI(uriCandidate);
		} catch (URISyntaxException e) {
			throw error("Field " + pixTag + ".25 is not a valid URL", args("value", payloadUrl));
		}
		if (uri.getHost() == null || uri.getPath() == null || uri.getPath().isEmpty()) {
			throw error("Field " + pixTag + ".25 is not a usable URL (missing host or path)",
				args("value", payloadUrl));
		}

		String path = uri.getPath();
		if (!path.toLowerCase().contains("/cobv/")) {
			throw error("Field " + pixTag + ".25 does not represent a CobV (path must contain '/cobv/')",
				args("payloadUrl", payloadUrl, "path", path));
		}

		logSuccess("QRDN qrCode represents a CobV", args("field", pixTag + ".25", "payloadUrl", payloadUrl));

		return env;
	}

	/**
	 * Parses an EMV-MPM TLV string into a tag → value map. Each entry is laid out as
	 * two-digit tag, two-digit decimal length, then exactly that many characters of value.
	 */
	private Map<String, String> parseTlv(String input, String contextLabel) {
		Map<String, String> map = new LinkedHashMap<>();
		int i = 0;
		while (i < input.length()) {
			if (i + 4 > input.length()) {
				throw error("Truncated TLV header in " + contextLabel + " at position " + i);
			}
			String tag = input.substring(i, i + 2);
			String lenStr = input.substring(i + 2, i + 4);
			int len;
			try {
				len = Integer.parseInt(lenStr);
			} catch (NumberFormatException e) {
				throw error("Invalid TLV length in " + contextLabel + " at position " + (i + 2),
					args("tag", tag, "length", lenStr));
			}
			int valueEnd = i + 4 + len;
			if (valueEnd > input.length()) {
				throw error("TLV length exceeds remaining input in " + contextLabel,
					args("tag", tag, "declaredLength", len));
			}
			map.put(tag, input.substring(i + 4, valueEnd));
			i = valueEnd;
		}
		return map;
	}
}
