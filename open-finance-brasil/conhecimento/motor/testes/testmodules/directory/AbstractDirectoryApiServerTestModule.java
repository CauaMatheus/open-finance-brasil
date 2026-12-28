package net.openid.conformance.openbanking_brasil.testmodules.directory;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.GetDynamicServerConfiguration;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractBlockLoggingTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;

public abstract class AbstractDirectoryApiServerTestModule extends AbstractBlockLoggingTestModule {

	@Override
	public void configure(JsonObject config, String baseUrl, String externalUrlOverride, String baseMtlsUrl) {
		env.putObject("config", config);
		callAndStopOnFailure(GetDynamicServerConfiguration.class);
		setStatus(Status.CONFIGURED);
	}

	@Override
	public void start() {
		setStatus(Status.RUNNING);
		runSetup();
		runInBlock(validationBlockTitle(), () ->
			callAndContinueOnFailure(validationCondition(), Condition.ConditionResult.FAILURE));
		fireTestFinished();
	}

	protected void runSetup() {
		runInBlock("Extracted Authorisation Server", () ->
			callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class));
	}

	protected abstract String validationBlockTitle();

	protected abstract Class<? extends Condition> validationCondition();

	@Override
	protected void logFinalEnv() {
		// nothing to add
	}
}