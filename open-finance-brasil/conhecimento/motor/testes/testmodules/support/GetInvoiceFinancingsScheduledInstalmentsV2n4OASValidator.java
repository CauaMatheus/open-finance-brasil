package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n4;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.AbstractGetInvoiceFinancingsScheduledInstalmentsOASValidator;


public class GetInvoiceFinancingsScheduledInstalmentsV2n4OASValidator extends AbstractGetInvoiceFinancingsScheduledInstalmentsOASValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/invoiceFinancings/invoice-financings-2.4.0.yml";
	}

}
