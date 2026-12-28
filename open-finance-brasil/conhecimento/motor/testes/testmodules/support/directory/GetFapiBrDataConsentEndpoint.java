package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.testmodule.Environment;

public class GetFapiBrDataConsentEndpoint extends GetConsentV3Endpoint {

	@Override
	protected void performUrlNotFoundAction(Environment env) {
		log("The data consents family is not registered for this authorisation server; the payment consents " +
			"family will be tried instead");
	}
}
