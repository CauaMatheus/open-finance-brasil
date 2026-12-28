package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jayway.jsonpath.JsonPath;
import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


@ApiName("Get Electronic Channels V2")
public class GetChannelsElectronicChannelsOASValidatorV2n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/opendata/swagger-channels-2.1.0.yaml";
	}

	@Override
	protected String getEndpointPath() {
		return "/electronic-channels";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		JsonArray dataArray = JsonPath.read(body, "$.data[*].identification");
		for(JsonElement dataElement : dataArray) {
			assertDataAdditionalConstraints(dataElement.getAsJsonObject());
		}
	}

	protected void assertDataAdditionalConstraints(JsonObject data) {
		this.assertField1IsRequiredWhenField2HasValue2(
			data,
			"additionalInfo",
			"type",
			"OUTROS"
		);
	}

}
