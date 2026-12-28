package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ExtractSoftwareOriginUriFromDirectorySSASteps;
import net.openid.conformance.testmodule.Environment;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import static com.google.common.base.Strings.isNullOrEmpty;
import static java.util.Optional.ofNullable;
import static net.openid.conformance.testmodule.OIDFJSON.getString;

public class GenerateFidoClientData extends AbstractCondition {
	/**
	 * {@link ExtractEnrollmentIdFromEnrollmentsEndpointResponse} condition adds fido_challenge string to the env
	 * {@link ExtractSoftwareOriginUriFromDirectorySSASteps} condition sequence adds software_origin_uri to the env
	 **/
	@Override
	@PreEnvironment(required = {"config"}, strings = "fido_challenge")
	@PostEnvironment(required = "client_data")
	public Environment evaluate(Environment env) {

		try {

			boolean crossOrigin =
				Boolean.TRUE.equals(env.getBoolean("cross_origin"));

			JsonObject clientData = new JsonObject();
			clientData.addProperty("type",
				isClientDataRegistration(env) ? "webauthn.create" : "webauthn.get");
			clientData.addProperty("challenge", env.getString("fido_challenge"));
			clientData.addProperty("origin", getOrigin(env));
			clientData.addProperty("crossOrigin", crossOrigin);

			if (crossOrigin && !isNullOrEmpty(env.getString("top_origin"))) {
				clientData.addProperty("topOrigin", env.getString("top_origin"));
			}

			env.putObject("client_data", clientData);

			logSuccess("client data was added to the environment", Map.of("client_data", clientData));
			return env;
		} catch (MalformedURLException e) {
			throw error("Could not parse the enrollment URL");
		}
	}

	private String getOrigin(
		Environment env) throws MalformedURLException {

		String softwareOriginUrl = env.getString("software_origin_uri");
		JsonElement enrollmentsUrl = env.getElementFromObject("config", "resource.enrollmentsUrl");

		String originUrl = getString(ofNullable(enrollmentsUrl)
			.orElseThrow(() -> error("enrollments url missing from configuration")));

		return isNullOrEmpty(softwareOriginUrl) ?
			String.format("https://%s", new URL(originUrl).getHost()) : softwareOriginUrl;
	}

	private boolean isClientDataRegistration(Environment env) {
		return ofNullable(env.getBoolean("is_client_data_registration"))
			.orElse(true);
	}
}
