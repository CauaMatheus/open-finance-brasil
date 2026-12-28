package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.util.field.ExtraField;
import org.springframework.http.HttpMethod;

public class GetAccountsReservedBalancesOASValidatorV2n5n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/accounts/swagger-accounts-2.5.1.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/accounts/{accountId}/reserved-balances";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected ExtraField getExtraField() {
		return new ExtraField.Builder()
			.setPattern("^([A-Z]{4})(-)(.*)$")
			.build();
	}
}