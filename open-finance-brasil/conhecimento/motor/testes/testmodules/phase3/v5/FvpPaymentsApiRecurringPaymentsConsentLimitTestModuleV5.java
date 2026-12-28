package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractFvpPaymentsApiRecurringPaymentsConsentLimitTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-payments_api_recurring-payments-consent-limit_test-module_v5",
	displayName = "fvp-payments_api_recurring-payments-consent-limit_test-module_v5",
	summary = """
		Ensure that consent for recurring payments cannot be created if it exceeds the consent limit rules

		- Create a client by performing a DCR against the provided server - Expect Success
		- Calculate the maximum allowed payment date as D + 2 calendar years
		- Call the POST Consents endpoints with schedule.daily.quantity set as 5 and schedule.daily.startDate calculated so that the last scheduled payment occurs after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with schedule.weekly.dayOfWeek set as SEGUNDA_FEIRA, schedule.weekly.quantity set as 5 and schedule.weekly.startDate calculated so that the last scheduled payment occurs after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with schedule.monthly.dayOfMonth set as 01, schedule.monthly.quantity set as 3 and schedule.monthly.startDate calculated so that the last scheduled payment occurs after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with schedule.custom.dates containing one valid date and another date after D + 2 years
		- Expects 422 - DATA_PAGAMENTO_INVALIDA
		- Call the POST Consents endpoints with 2 identical items at schedule.custom.dates field, set as D+1 and D+1
		- Expects 422 - PARAMETRO_INVALIDO
		- Call the POST Consents endpoints with the schedule.daily.startDate field set as D+10 and schedule.daily.quantity as 61
		- Expects 422 - PARAMETRO_INVALIDO
		- Call the POST Consents endpoints with the schedule.weekly.dayOfWeek field set as SEGUNDA_FEIRA, schedule.weekly.startDate field set as D+10 and schedule.weekly.quantity as 61
		- Expects 422 - PARAMETRO_INVALIDO
		- Delete the created client
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca"
	}
)
public class FvpPaymentsApiRecurringPaymentsConsentLimitTestModuleV5 extends AbstractFvpPaymentsApiRecurringPaymentsConsentLimitTestModule {

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetPaymentConsentsV5Endpoint.class;
	}
}
