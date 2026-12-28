package net.openid.conformance.openbanking_brasil.testmodules.support;


import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;

public class AddTransactionIdentification extends AbstractPaymentTransactionIdentificationCondition {

	@Override
	protected String getTransactionIdentification() {
		return DictHomologKeys.PROXY_TRANSACTION_IDENTIFICATION;
	}

}
