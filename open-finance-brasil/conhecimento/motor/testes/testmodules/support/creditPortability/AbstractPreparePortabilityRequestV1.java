package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

// credit-portability 1.0.0-rc.1 requires these double-l field names; 1.1.0 fixed
// the typo. Delete this class (and repoint its subclasses at AbstractPreparePortabilityRequest)
// once the credit-portability v1 test modules are removed.
public abstract class AbstractPreparePortabilityRequestV1 extends AbstractPreparePortabilityRequest {

	@Override
	protected String getTotalNumberOfInstallmentsTypo() {
		return "totalNumberOfInstallments";
	}

	@Override
	protected String getInstallmentAmountTypo() {
		return "installmentAmount";
	}

}