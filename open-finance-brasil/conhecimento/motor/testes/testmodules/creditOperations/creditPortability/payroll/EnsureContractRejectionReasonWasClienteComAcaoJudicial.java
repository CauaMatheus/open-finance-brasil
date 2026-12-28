package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.AbstractEnsureContractStatusReasonReasonTypeWasX;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.enums.PostPayrollCreditPortabilityRejectionReasonEnumV1;

import java.util.Set;

public class EnsureContractRejectionReasonWasClienteComAcaoJudicial extends AbstractEnsureContractStatusReasonReasonTypeWasX {

	@Override
	protected String getExpectedReasonType() {
		return PostPayrollCreditPortabilityRejectionReasonEnumV1.CLIENTE_COM_ACAO_JUDICIAL.toString();
	}

	@Override
	protected Set<String> getReasonTypePossibleValues() {
		return PostPayrollCreditPortabilityRejectionReasonEnumV1.toSet();
	}
}
