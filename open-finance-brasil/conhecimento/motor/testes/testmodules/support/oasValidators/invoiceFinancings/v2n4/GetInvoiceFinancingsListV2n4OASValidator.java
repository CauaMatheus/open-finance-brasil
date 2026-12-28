package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n4;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


public class GetInvoiceFinancingsListV2n4OASValidator extends OpenApiValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/invoiceFinancings/invoice-financings-2.4.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/contracts";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}


}
