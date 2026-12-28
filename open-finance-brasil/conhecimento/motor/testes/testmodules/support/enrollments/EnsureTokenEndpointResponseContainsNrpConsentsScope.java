package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

public class EnsureTokenEndpointResponseContainsNrpConsentsScope extends AbstractEnsureTokenEndpointResponseContainsScope {

	@Override
	protected String getExpectedScope() {
		return "nrp-consents";
	}
}
