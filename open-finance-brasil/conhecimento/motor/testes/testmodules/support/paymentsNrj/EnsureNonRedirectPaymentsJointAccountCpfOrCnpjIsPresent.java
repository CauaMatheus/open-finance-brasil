package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsNrj;

import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractEnsureJointAccountCpfOrCnpjIsPresent;

public class EnsureNonRedirectPaymentsJointAccountCpfOrCnpjIsPresent extends AbstractEnsureJointAccountCpfOrCnpjIsPresent {

	@Override
	protected boolean shouldUpdateResourceIdentifications() {
		return true;
	}
}
