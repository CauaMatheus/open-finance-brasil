package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CountAlphanumericCnpjsAtPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureAtLeastOneAlphanumericCnpjFound;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromAuthorisationServerId;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToGetProductsNChannelsApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.VariantConfigurationFields;
import net.openid.conformance.variant.VariantHidesConfigurationFields;
import net.openid.conformance.variant.VariantParameters;

import java.util.List;

@VariantParameters({
	ClientAuthType.class,
})
@VariantConfigurationFields(parameter = ClientAuthType.class, value = "none",
	configurationFields = {
		"server.authorisationServerId"
	})
@VariantHidesConfigurationFields(parameter = ClientAuthType.class, value = "none",
	configurationFields = {
		"resource.resourceUrl",
		"resource.brazilOrganizationId"
	})
public abstract class AbstractNoAuthAlphanumericCnpjTestModule extends AbstractNoAuthFunctionalTestModule {

	protected void callResourceEndpointAndValidateCnpj(
		Class<? extends Condition> urlPrep,
		Class<? extends Condition> responseValidator,
		List<String> cnpjPaths
	) {
		callResourceEndpointAndValidateCnpj(urlPrep, responseValidator, cnpjPaths, List.of());
	}

	// cnpjPaths: every value at the path must be alphanumeric. atLeastOneCnpjPaths: at least one record at the path
	// must be alphanumeric (the response may legitimately contain a mix of CPFs and alphanumeric/legacy CNPJs).
	protected void callResourceEndpointAndValidateCnpj(
		Class<? extends Condition> urlPrep,
		Class<? extends Condition> responseValidator,
		List<String> cnpjPaths,
		List<String> atLeastOneCnpjPaths
	) {
		callAndStopOnFailure(GetAuthServerFromAuthorisationServerId.class);
		env.putBoolean(AbstractGetXFromAuthServer.ENDPOINT_NOT_REGISTERED_ENV_KEY, false);
		callAndStopOnFailure(urlPrep);
		if (Boolean.TRUE.equals(env.getBoolean(AbstractGetXFromAuthServer.ENDPOINT_NOT_REGISTERED_ENV_KEY))) {
			eventLog.log(getName(), "Skipping validation since the endpoint is not registered in the Directory");
			return;
		}
		callAndStopOnFailure(PrepareToGetProductsNChannelsApi.class);
		preCallResource();
		callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(responseValidator, Condition.ConditionResult.FAILURE);
		for (String path : cnpjPaths) {
			env.putString("cnpj_path", path);
			callAndContinueOnFailure(EnsureCnpjIsAlphanumeric.class, Condition.ConditionResult.FAILURE);
		}
		for (String path : atLeastOneCnpjPaths) {
			env.putString("cnpj_path", path);
			callAndStopOnFailure(CountAlphanumericCnpjsAtPath.class);
			callAndContinueOnFailure(EnsureAtLeastOneAlphanumericCnpjFound.class, Condition.ConditionResult.FAILURE);
		}
	}

	@Override
	protected abstract void runTests();
}
