package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.AbstractEnsureContractStatusReasonReasonTypeWasX;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.enums.PostPayrollCreditPortabilityRejectionReasonEnumV1;

import java.util.Set;

public class EnsureContractRejectionReasonWasSaldoDevedorAtualizadoSubstancialmenteDivergente extends AbstractEnsureContractStatusReasonReasonTypeWasX {

	@Override
	protected String getExpectedReasonType() {
		return PostPayrollCreditPortabilityRejectionReasonEnumV1.SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE.toString();
	}

	@Override
	protected Set<String> getReasonTypePossibleValues() {
		return PostPayrollCreditPortabilityRejectionReasonEnumV1.toSet();
	}
}
