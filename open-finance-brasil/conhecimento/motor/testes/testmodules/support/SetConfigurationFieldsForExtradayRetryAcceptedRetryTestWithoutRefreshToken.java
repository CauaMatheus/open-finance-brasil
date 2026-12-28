package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setConfigurationFieldsForRetryTestWithoutRefreshToken.setConfigurationFieldsForRetryTest;

import net.openid.conformance.testmodule.Environment;

public class SetConfigurationFieldsForExtradayRetryAcceptedRetryTestWithoutRefreshToken extends AbstractSetConfigurationFieldsForRetryTestWithoutRefreshToken {

	@Override
	protected String getBasePath(Environment env) {
		return "extradayRetryAccepted";
	}
}
