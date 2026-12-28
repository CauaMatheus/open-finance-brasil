package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ExtractSoftwareOriginUriFromDirectorySSASteps;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.net.MalformedURLException;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.Optional;

/**
 * Generates FIDO client data with a mocked challenge instead of requiring fido_challenge from the environment.
 * The challenge is generated as a random 16-byte value (per FIDO2 spec minimum) encoded in Base64URL format.
 */
public class GenerateFidoClientDataWithMockedChallenge extends AbstractCondition {

	private static final int CHALLENGE_BYTES_LENGTH = 16;

	/**
	 * {@link ExtractSoftwareOriginUriFromDirectorySSASteps} condition sequence adds software_origin_uri to the env
	 **/
	@Override
	@PreEnvironment(required = {"config"})
	@PostEnvironment(required = "client_data")
	public Environment evaluate(Environment env) {

		try {
			String softwareOriginUrl = env.getString("software_origin_uri");

			String enrollmentUrl = OIDFJSON.getString(
				Optional.ofNullable(
					env.getElementFromObject("config", "resource.enrollmentsUrl")
				).orElseThrow(() -> error("enrollments url missing from configuration"))
			);
			String enrollmentsUrlHost = new URL(enrollmentUrl).getHost();

			String origin = Strings.isNullOrEmpty(softwareOriginUrl) ? String.format("https://%s", enrollmentsUrlHost) : softwareOriginUrl;

			Boolean isClientDataRegistration = Optional.ofNullable(env.getBoolean("is_client_data_registration"))
				.orElse(true);

			String type = Boolean.TRUE.equals(isClientDataRegistration) ? "webauthn.create" : "webauthn.get";

			String challenge = generateMockedChallenge();

			JsonObject clientData = new JsonObject();
			clientData.addProperty("type", type);
			clientData.addProperty("challenge", challenge);
			clientData.addProperty("origin", origin);
			clientData.addProperty("crossOrigin", false);

			env.putObject("client_data", clientData);

			logSuccess("client data with mocked challenge was added to the environment", Map.of("client_data", clientData));
			return env;
		} catch (MalformedURLException e) {
			throw error("Could not parse the enrollment URL");
		}
	}

	/**
	 * Generates a random challenge with at least 16 bytes as per FIDO2 specification.
	 * The challenge is encoded in Base64URL format without padding.
	 *
	 * @return Base64URL encoded random challenge
	 */
	protected String generateMockedChallenge() {
		SecureRandom secureRandom = new SecureRandom();
		byte[] challengeBytes = new byte[CHALLENGE_BYTES_LENGTH];
		secureRandom.nextBytes(challengeBytes);
		return Base64.getUrlEncoder().withoutPadding().encodeToString(challengeBytes);
	}
}

