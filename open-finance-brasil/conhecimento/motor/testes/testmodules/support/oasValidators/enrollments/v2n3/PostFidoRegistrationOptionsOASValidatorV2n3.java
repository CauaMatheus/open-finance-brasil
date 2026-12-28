package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.http.HttpMethod;

import static java.lang.Byte.toUnsignedInt;
import static java.util.Base64.getUrlDecoder;

public class PostFidoRegistrationOptionsOASValidatorV2n3 extends AbstractEnrollmentsOASValidatorV2n3 {

	@Override
	protected String getEndpointPathSuffix() {
		return "/{enrollmentId}/fido-registration-options";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.POST;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		JsonObject data = body.getAsJsonObject("data");
		assertTimeoutPresentOr30000(data);
		assertUserIdIsBase64UrlEncodedUuid(data);
	}

	private void assertTimeoutPresentOr30000(JsonObject data) {
		assertFieldHasValueWhenPresent(data, "timeout", 300000);
	}

	private void assertUserIdIsBase64UrlEncodedUuid(JsonObject data) {
		String userId = OIDFJSON.getString(data.getAsJsonObject("user").get("id"));

		byte[] decoded;
		try {
			decoded = getUrlDecoder().decode(userId);
		} catch (IllegalArgumentException e) {
			throw error("data.user.id is not valid base64url", args("userId", userId));
		}

		if (decoded.length != 16) {
			throw error("data.user.id must decode to a 16-byte RFC4122 UUID",
				args("userId", userId, "decodedByteLength", decoded.length));
		}

		int version = (toUnsignedInt(decoded[6]) >> 4) & 0x0F;
		if (version < 1 || version > 5) {
			throw error("data.user.id does not decode to an RFC4122 UUID - unrecognized version",
				args("userId", userId, "version", version));
		}

		int variantBits = toUnsignedInt(decoded[8]) & 0xC0;
		if (variantBits != 0x80) {
			throw error("data.user.id does not decode to an RFC4122 UUID - unrecognized variant",
				args("userId", userId));
		}
	}
}
