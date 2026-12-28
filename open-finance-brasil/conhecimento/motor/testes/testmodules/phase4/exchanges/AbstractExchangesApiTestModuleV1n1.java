package net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges;

import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1.GetExchangesOperationsListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.ExtractOperationID;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractExchangesApiTestModuleV1n1 extends AbstractExchangesApiTestModule {

	@Override
	protected ConditionSequence validateGetOperationsResponse() {
		return sequenceOf(
			condition(EnsureResourceResponseCodeWas200.class),
			condition(GetExchangesOperationsListV1n1OASValidator.class),
			condition(ExtractOperationID.class)
		);
	}
}
