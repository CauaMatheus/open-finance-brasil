package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.nimbusds.jose.util.X509CertUtils;
import net.openid.conformance.condition.AbstractCondition;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

abstract class AbstractPingCertificateCondition extends AbstractCondition {

	private static final Pattern PEM_CERTIFICATE =
		Pattern.compile("-----BEGIN CERTIFICATE-----(.*?)-----END CERTIFICATE-----", Pattern.DOTALL);

	protected List<X509Certificate> presentedCertificates(String header) {
		List<String> encoded = new ArrayList<>();
		Matcher matcher = PEM_CERTIFICATE.matcher(header);
		while (matcher.find()) {
			encoded.add(matcher.group(1));
		}
		if (encoded.isEmpty()) {
			encoded.add(header);
		}

		List<X509Certificate> certificates = new ArrayList<>();
		for (String certificate : encoded) {
			certificates.add(parse(certificate));
		}
		return certificates;
	}

	private X509Certificate parse(String encoded) {
		byte[] der;
		try {
			der = Base64.getDecoder().decode(encoded.replaceAll("\\s", ""));
		} catch (IllegalArgumentException e) {
			throw error("The certificate the holder presented on the ping notification is not valid base64, so "
				+ "it could not be read.", e, args("certificate", encoded));
		}

		X509Certificate certificate = X509CertUtils.parse(der);
		if (certificate == null) {
			throw error("The certificate the holder presented on the ping notification is not a valid X.509 "
				+ "certificate, so it could not be read.", args("certificate", encoded));
		}
		return certificate;
	}
}
