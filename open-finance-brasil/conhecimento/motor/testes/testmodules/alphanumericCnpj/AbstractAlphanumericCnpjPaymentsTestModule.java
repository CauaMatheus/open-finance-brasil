package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractOBBrasilPaymentFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetCreditorCnpjToAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourcePaymentAmountToOneReal;

public abstract class AbstractAlphanumericCnpjPaymentsTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(SetCreditorCnpjToAlphanumeric.class);
		callAndStopOnFailure(fixedPaymentAmountCondition());
	}

	protected Class<? extends Condition> fixedPaymentAmountCondition() {
		return SetResourcePaymentAmountToOneReal.class;
	}

	// Side effect: sets cnpj_path in env before returning the condition class.
	// Must be called as a direct argument to call/callAndContinueOnFailure, not stored and invoked later.
	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}
