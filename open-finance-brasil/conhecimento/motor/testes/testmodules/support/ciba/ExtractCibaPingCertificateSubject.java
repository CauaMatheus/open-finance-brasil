package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.AbstractFAPIBrazilExtractCertificateSubject;
import net.openid.conformance.testmodule.Environment;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.asn1.x500.style.IETFUtils;

import java.security.cert.X509Certificate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractCibaPingCertificateSubject extends AbstractFAPIBrazilExtractCertificateSubject {

	public static final String SUBJECT_ENV_KEY = "client_certificate_subject";

	public static final String SERIAL_NUMBER_SUBJECT_KEY = "serial_number";

	static final String ORGANISATION_ID_SUBJECT_KEY = "ou";

	static final String SOFTWARE_ID_SUBJECT_KEY = "brazil_software_id";

	private static final Pattern FIRST_CERTIFICATE =
		Pattern.compile("-----BEGIN CERTIFICATE-----(.*?)-----END CERTIFICATE-----", Pattern.DOTALL);

	@Override
	@PreEnvironment(strings = EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY)
	@PostEnvironment(required = SUBJECT_ENV_KEY)
	public Environment evaluate(Environment env) {
		String certificate = leafCertificate(env.getString(EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY));

		JsonObject subject = extractSubject(certificate,
			"The certificate the holder presented on the ping notification must be a BRCAC profile certificate "
				+ "whose subject distinguished name contains a UID");

		subject.addProperty(SERIAL_NUMBER_SUBJECT_KEY, serialNumber(certificate, subject));

		env.putObject(SUBJECT_ENV_KEY, subject);

		logSuccess("Extracted the subject of the certificate the holder presented on the ping notification",
			subject);

		return env;
	}

	private String leafCertificate(String certificate) {
		Matcher matcher = FIRST_CERTIFICATE.matcher(certificate);
		String leaf = matcher.find() ? matcher.group(1) : certificate;

		return leaf.replaceAll("\\s", "");
	}

	private String serialNumber(String certificate, JsonObject subject) {
		X509Certificate parsed = generateCertificateFromMTLSCert(certificate);
		RDN[] serialNumbers = X500Name.getInstance(parsed.getSubjectX500Principal().getEncoded())
			.getRDNs(BCStyle.SERIALNUMBER);

		String serialNumber = serialNumbers.length == 0
			? ""
			: IETFUtils.valueToString(serialNumbers[0].getFirst().getValue()).trim();

		if (serialNumber.isEmpty()) {
			throw error("The certificate the holder presented on the ping notification must be a BRCAC profile "
					+ "certificate whose subject distinguished name contains a serialNumber carrying the CNPJ of "
					+ "the organisation.",
				args("subjectdn", subject.get("subjectdn")));
		}

		return serialNumber;
	}
}
