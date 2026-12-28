package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsurePingCertificateMatchesAuthorisationServerOrganisation extends AbstractCondition {

	public static final String ORGANISATION_ID_CONFIG_PATH = "resource.brazilOrganizationId";

	public static final String MATCHED_ORGANISATION_ENV_KEY = "ciba_ping_certificate_organisation_id";

	static final String CONFIG_LABEL = "Resource server organization id";

	@Override
	@PreEnvironment(required = {"config", ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY})
	@PostEnvironment(strings = MATCHED_ORGANISATION_ENV_KEY)
	public Environment evaluate(Environment env) {
		String presented = Strings.nullToEmpty(env.getString(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY,
			ExtractCibaPingCertificateSubject.ORGANISATION_ID_SUBJECT_KEY));
		String expected = expectedOrganisationId(env);

		if (!expected.equalsIgnoreCase(presented)) {
			throw error("The certificate the holder presented on the ping notification belongs to a different "
					+ "organisation than the authorisation server under test, so the ping was not delivered by "
					+ "the holder this test is certifying.",
				args("expected_organisation_id", expected,
					"presented_organisation_id", presented,
					"subjectdn", env.getString(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY, "subjectdn")));
		}

		env.putString(MATCHED_ORGANISATION_ENV_KEY, expected);

		logSuccess("The certificate the holder presented on the ping notification belongs to the organisation "
				+ "configured for the authorisation server under test",
			args("organisation_id", expected));

		return env;
	}

	private String expectedOrganisationId(Environment env) {
		String organisationId = env.getString("config", ORGANISATION_ID_CONFIG_PATH);

		if (Strings.nullToEmpty(organisationId).isBlank()) {
			throw error("The '" + CONFIG_LABEL + "' field is missing from the test configuration, so there is "
					+ "nothing to check the ping notification certificate against. Set it to the organisation id "
					+ "the Directory records for the authorisation server under test.",
				args("config_field", ORGANISATION_ID_CONFIG_PATH));
		}

		return organisationId;
	}
}
