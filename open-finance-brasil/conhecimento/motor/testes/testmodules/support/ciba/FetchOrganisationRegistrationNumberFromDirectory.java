package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.ParticipantsService;
import net.openid.conformance.testmodule.Environment;

import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class FetchOrganisationRegistrationNumberFromDirectory extends AbstractCondition {

	public static final String REGISTRATION_NUMBER_ENV_KEY = "ciba_ping_organisation_registration_number";

	static final String REGISTRATION_NUMBER_KEY = "RegistrationNumber";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(strings = REGISTRATION_NUMBER_ENV_KEY)
	public Environment evaluate(Environment env) {
		String organisationId = getStringFromEnvironment(env, "config",
			EnsurePingCertificateMatchesAuthorisationServerOrganisation.ORGANISATION_ID_CONFIG_PATH,
			"'" + EnsurePingCertificateMatchesAuthorisationServerOrganisation.CONFIG_LABEL + "' field in the test configuration")
			.toLowerCase(Locale.ROOT)
			.replace('-', '_');

		Set<Map> organisations;
		try {
			organisations = getParticipantsService().orgsFor(Set.of(organisationId));
		} catch (RuntimeException e) {
			throw error("The Directory participants list could not be obtained while setting up the test, so the "
					+ "CNPJ in the certificate the holder presents on its ping notifications cannot be validated. "
					+ "This is a fault on the Conformance Suite's side, not a finding against the holder.", e,
				args("organisation_id", organisationId));
		}

		Object registrationNumber = organisations.stream()
			.map(organisation -> organisation.get(REGISTRATION_NUMBER_KEY))
			.filter(value -> value != null && !String.valueOf(value).isBlank())
			.findFirst()
			.orElseThrow(() -> error("The Directory participants list has no registration number for the "
					+ "organisation of the authorisation server under test, so the CNPJ in the certificate the "
					+ "holder presents on its ping notifications cannot be validated. This is a fault on the "
					+ "Conformance Suite's side found while setting up the test, not a finding against the holder.",
				args("organisation_id", organisationId, "organisations_found", organisations.size())));

		env.putString(REGISTRATION_NUMBER_ENV_KEY, String.valueOf(registrationNumber).trim());

		logSuccess("Obtained the registration number the Directory records for the organisation of the "
				+ "authorisation server under test",
			args("organisation_id", organisationId, "registration_number", registrationNumber));

		return env;
	}

	protected ParticipantsService getParticipantsService() {
		return SpringContext.getBean(ParticipantsService.class);
	}
}
