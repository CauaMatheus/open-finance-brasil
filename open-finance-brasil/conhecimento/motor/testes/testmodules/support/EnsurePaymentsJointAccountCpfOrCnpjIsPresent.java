package net.openid.conformance.openbanking_brasil.testmodules.support;

public class EnsurePaymentsJointAccountCpfOrCnpjIsPresent extends AbstractEnsureJointAccountCpfOrCnpjIsPresent {

	@Override
	protected boolean shouldWriteToBrazilQrdnPaymentConsent() {
		return true;
	}
}
