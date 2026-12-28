package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Locale;

public class EnsurePingCertificateCnpjMatchesOrganisationRegistrationNumber extends AbstractCondition {

	public static final String MATCHED_CNPJ_ENV_KEY = "ciba_ping_certificate_cnpj";

	@Override
	@PreEnvironment(required = ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY,
		strings = FetchOrganisationRegistrationNumberFromDirectory.REGISTRATION_NUMBER_ENV_KEY)
	@PostEnvironment(strings = MATCHED_CNPJ_ENV_KEY)
	public Environment evaluate(Environment env) {
		String presented = Strings.nullToEmpty(env.getString(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY,
			ExtractCibaPingCertificateSubject.SERIAL_NUMBER_SUBJECT_KEY));
		String registrationNumber = env.getString(FetchOrganisationRegistrationNumberFromDirectory.REGISTRATION_NUMBER_ENV_KEY);

		String presentedCnpj = normalised(presented);
		if (presentedCnpj.isEmpty() || !presentedCnpj.equals(normalised(registrationNumber))) {
			throw error("The CNPJ in the serialNumber of the certificate the holder presented on the ping "
					+ "notification does not match the registration number the Directory records for the "
					+ "organisation of the authorisation server under test.",
				args("certificate_serial_number", presented,
					"directory_registration_number", registrationNumber,
					"subjectdn", env.getString(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY, "subjectdn")));
		}

		env.putString(MATCHED_CNPJ_ENV_KEY, presentedCnpj);

		logSuccess("The CNPJ in the certificate the holder presented on the ping notification matches the "
				+ "registration number the Directory records for the organisation of the authorisation server "
				+ "under test",
			args("cnpj", presentedCnpj,
				"certificate_serial_number", presented,
				"directory_registration_number", registrationNumber));

		return env;
	}

	private static String normalised(String value) {
		return Strings.nullToEmpty(value).replaceAll("[^A-Za-z0-9]", "").toUpperCase(Locale.ROOT);
	}
}
