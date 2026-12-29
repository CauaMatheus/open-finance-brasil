package net.openid.conformance.openbanking_brasil.specLoader.consents;

import net.openid.conformance.openbanking_brasil.specLoader.RequestBodyEditor;
import net.openid.conformance.testmodule.Environment;

public class BuildPostConsentsRequestWithIsLinked extends BuildPostConsentsRequest {

	@Override
	protected void customize(Environment env, RequestBodyEditor body) {
		super.customize(env, body);
		body.set("data.isLinked", true);
	}
}
