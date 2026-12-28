package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.webhook.v1n3;

import net.openid.conformance.logging.ApiName;

@ApiName("Webhook 1.3.0")
public class PostWebhookEnrollmentsOASValidatorV1n3 extends AbstractPostWebhookOASValidatorV1n3{

	@Override
	protected String getEndpointPath() {
		return "/enrollments/{versionApi}/enrollments/{enrollmentId}";
	}
}
