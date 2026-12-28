package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiCoreEnrollmentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;

public abstract class AbstractAlphanumericCnpjCoreEnrollmentTestModule extends AbstractEnrollmentsApiCoreEnrollmentTestModule {

	// Side effect: sets cnpj_path in env before returning the condition class.
	// Must be called as a direct argument to call/callAndContinueOnFailure, not stored and invoked later.
	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}