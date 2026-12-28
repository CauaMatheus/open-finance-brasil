package net.openid.conformance.openbanking_brasil.testmodules.manualClientDeletion;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.manualClientDeletion.DeleteClientFromDatabase;
import net.openid.conformance.condition.client.ExtractMTLSCertificatesFromConfiguration;
import net.openid.conformance.openbanking_brasil.testmodules.support.manualClientDeletion.LookupPreRegisteredClientInDatabase;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.AbstractTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;

@PublishTestModule(
	testName = "manual_client_deletion_credit-portability_test-module_v1",
	displayName = "Manual Client Deletion - Credit Portability - V1",
	summary = """
		Deletes the pre-registered credit portability client for a given authorisation server.

		- Looks up the client in the database by authorisationServerId and credential profile (cp-pre-reg-client)
		- Calls Client Management endpoint using DELETE method
		- If the DCM deletion returns an error, the test throws a Warning but proceeds
		- Deletes the client from the database
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"resource.brazilCpf",
		"server.authorisationServerId"
	}
)
public class ManualClientDeletionCreditPortabilityTestModuleV1 extends AbstractTestModule {

	private static final String CREDENTIAL_PROFILE = "cp-pre-reg-client";

	@Override
	public void configure(JsonObject config, String baseUrl, String externalUrlOverride, String baseMtlsUrl) {
		env.putObject("config", config);
		env.putString("base_url", baseUrl);
		env.putString("base_mtls_url", baseMtlsUrl);

		callAndStopOnFailure(ExtractMTLSCertificatesFromConfiguration.class);

		JsonObject deletionParams = new JsonObject();
		deletionParams.addProperty("credential_profile", CREDENTIAL_PROFILE);
		env.putObject("deletion_params", deletionParams);

		setStatus(Status.CONFIGURED);
	}

	@Override
	public void start() {
		setStatus(Status.RUNNING);

		String clientId = null;
		boolean asDeletionSuccess = false;
		boolean dbDeletionSuccess = false;

		eventLog.startBlock("Look up client in database");
		callAndContinueOnFailure(LookupPreRegisteredClientInDatabase.class, Condition.ConditionResult.WARNING);
		eventLog.endBlock();

		if (env.containsObject("client")) {
			clientId = env.getString("client", "client_id");
		}

		if (clientId != null) {
			eventLog.startBlock("Delete client from authorization server");
			try {
				call(condition(UnregisterDynamicallyRegisteredClient.class)
					.onFail(Condition.ConditionResult.WARNING));
				asDeletionSuccess = true;
			} catch (TestFailureException e) {
				eventLog.log(getName(), args(
					"msg", "Failed to delete client from authorization server. Proceeding with database cleanup.",
					"result", Condition.ConditionResult.WARNING));
			}
			eventLog.endBlock();

			eventLog.startBlock("Delete client from database");
			try {
				call(condition(DeleteClientFromDatabase.class)
					.onFail(Condition.ConditionResult.FAILURE));
				dbDeletionSuccess = true;
			} catch (TestFailureException e) {
				eventLog.log(getName(), args(
					"msg", "Failed to delete client from database",
					"result", Condition.ConditionResult.WARNING));
			}
			eventLog.endBlock();
		}

		eventLog.startBlock("Deletion summary");
		if (clientId == null) {
			eventLog.log(getName(), args(
				"msg", "No client found for the given authorisationServerId and credential profile (" + CREDENTIAL_PROFILE + ")",
				"result", Condition.ConditionResult.WARNING));
		} else {
			eventLog.log(getName(), args(
				"msg", "Deletion results for client_id: " + clientId,
				"authorisation_server_id", env.getString("config", "server.authorisationServerId"),
				"Deleted from Authorisation Server", asDeletionSuccess ? "SUCCESS" : "FAIL",
				"Deleted from database", dbDeletionSuccess ? "SUCCESS" : "FAIL",
				"result", dbDeletionSuccess ? Condition.ConditionResult.INFO : Condition.ConditionResult.WARNING));
		}
		eventLog.endBlock();

		fireTestFinished();
	}

	@Override
	protected void logFinalEnv() {
	}
}
