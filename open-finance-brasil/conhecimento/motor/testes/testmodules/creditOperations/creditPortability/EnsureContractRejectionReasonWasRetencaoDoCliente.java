package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums.PostCreditPortabilityRejectionReasonEnumV1;

import java.util.Set;

public class EnsureContractRejectionReasonWasRetencaoDoCliente extends AbstractEnsureContractStatusReasonReasonTypeWasX {

	@Override
	protected String getExpectedReasonType() {
		return PostCreditPortabilityRejectionReasonEnumV1.RETENCAO_DO_CLIENTE.toString();
	}

	@Override
	protected Set<String> getReasonTypePossibleValues() {
		return PostCreditPortabilityRejectionReasonEnumV1.toSet();
	}
}
