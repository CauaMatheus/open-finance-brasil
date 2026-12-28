package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.PrepareUrlForFetchingCreditOperationsContract;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.PrepareUrlForFetchingCreditOperationsContractPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCreditPortabilityCpfIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;

public abstract class AbstractLoansApiCreditPortabilityTest extends AbstractLoansApiTest {

	@Override
	protected void configureClient() {
		env.putBoolean("continue_test", true);
		callAndContinueOnFailure(EnsureCreditPortabilityCpfIsPresent.class, Condition.ConditionResult.WARNING);
		if (!env.getBoolean("continue_test")) {
			fireTestSkipped("Test skipped since no 'Logged user CPF - Credit Portability Test' was informed.");
		}
		super.configureClient();
	}

	@Override
	protected void validateResponse() {
		callAndContinueOnFailure(apiResourceContractListResponseValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);

		assertContractData();

		callAndStopOnFailure(PrepareUrlForFetchingCreditOperationsContract.class);
		preCallProtectedResource("Api Contract Response");
		callAndContinueOnFailure(apiResourceContractResponseValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);

		assertContractIdentificationData();

		callAndStopOnFailure(PrepareUrlForFetchingCreditOperationsContractPayments.class);
		preCallProtectedResource("Api Contract Payments Response");
		callAndContinueOnFailure(apiResourceContractPaymentsResponseValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
	}

	protected abstract void assertContractData();

	protected void assertContractIdentificationData() {
	}

}
