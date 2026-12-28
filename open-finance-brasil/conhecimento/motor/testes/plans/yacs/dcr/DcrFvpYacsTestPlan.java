package net.openid.conformance.openbanking_brasil.plans.yacs.dcr;

import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRBadMTLSNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRClientDeletionNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRHappyFlowVariant2NoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRHappyFlowVariantNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRInvalidJwksByValueNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRInvalidJwksUriNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRInvalidRedirectUriNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRInvalidRegistrationAccessTokenNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRInvalidSoftwareStatementSignatureNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRNoMTLSNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRNoRedirectUriNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRNoSoftwareStatementNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRTLSClientAuthNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRUpdateClientConfigBadJwksUriNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRUpdateClientConfigInvalidJwksByValueNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRUpdateClientConfigInvalidRedirectUriNoAuthFlow;
import net.openid.conformance.fapi1advancedfinal.dcr_no_authorization_flow.FAPI1AdvancedFinalBrazilDCRUpdateClientConfigNoAuthFlow;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.openbanking_brasil.testmodules.DCRMultipleClientTest;
import net.openid.conformance.openbanking_brasil.testmodules.DcrNoSubjectTypeTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.DcrSandboxCredentialsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.open.v1n1.FvpCreditPortabilityApiInvalidTokenTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.dcr.DcrFvpBrcacAeSupportCertisignTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.dcr.DcrFvpBrcacAeSupportSerproTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.dcr.DcrFvpBrcacAeSupportSolutiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.ApiResourceCertificationStatusTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerFamilyCompletenessTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerFamilyScopeCoverageTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerFunctionalCertificationUriTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerMandatoryScopesTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerPfPjFlagsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerPresentationMetadataTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerScopeFamilyCoverageTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerScopeRoleTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.directory.DirectoryApiServerSecurityCertificationTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.FvpEnrollmentsApiInvalidParametersTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.FvpOptimisedJourneyApiInvalidPermissionsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.FvpAutomaticPaymentsApiAutomaticPixInvalidCreditorOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.FvpAutomaticPaymentsApiAutomaticPixInvalidParametersOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.FvpAutomaticPaymentsApiAutomaticPixNegativeConsentOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.FvpAutomaticPaymentsApiNegativeConsentsOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.FvpAutomaticPaymentsApiRejectedConsentOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.FvpAutomaticPaymentsApiSweepingAccountsInvalidCreditorOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsApiConsentPurposeValidationUnhappyPathTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsApiPixSchedulingDatesUnhappyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsApiRecurringPaymentsConsentLimitTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsApiRecurringPaymentsWrongCustomQuantityTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsConsentsApiEnforceDICTTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsConsentsApiEnforceMANUTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsConsentsApiEnforceQRESTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsConsentsApiForceCheckBadSignatureTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsConsentsApiNegativeTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.FvpPaymentsConsentsJsonAcceptHeaderJwtReturnedTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsBadLoggerUserTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n.FvpConsentApiBadConsentsTestModuleV3n;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n.FvpConsentApiExtensionInvalidStatusTestModuleV3n;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n.FvpConsentApiNegativeTestsV3n;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n.FvpConsentsApiPermissionGroupsTestModuleV3n;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n.FvpConsentsApiPfPjSupportTestModuleV3n;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.PaymentsConsentsServerTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.v2.yacs.FVPDCRConsentsBadLoggedUserV3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantSelection;

import java.util.List;

@PublishTestPlan(
	testPlanName = "dcr-fvp-yacs_test-plan",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_DCR_TEST_PLAN,
	summary = "Functional DCR Test without browser interaction - FVP",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class DcrFvpYacsTestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {

		return List.of(
			new ModuleListEntry(
				List.of(
					FAPI1AdvancedFinalBrazilDCRHappyFlowVariantNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRHappyFlowVariant2NoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRClientDeletionNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRInvalidRegistrationAccessTokenNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRInvalidSoftwareStatementSignatureNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRNoSoftwareStatementNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRNoMTLSNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRBadMTLSNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRUpdateClientConfigNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRUpdateClientConfigBadJwksUriNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRUpdateClientConfigInvalidJwksByValueNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRUpdateClientConfigInvalidRedirectUriNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRNoRedirectUriNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRInvalidRedirectUriNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRInvalidJwksUriNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRInvalidJwksByValueNoAuthFlow.class,
					FAPI1AdvancedFinalBrazilDCRTLSClientAuthNoAuthFlow.class,
					DcrSandboxCredentialsTestModule.class,
					DcrNoSubjectTypeTestModule.class,
					DCRMultipleClientTest.class,
					DcrFvpBrcacAeSupportCertisignTestModule.class,
					DcrFvpBrcacAeSupportSerproTestModule.class,
					DcrFvpBrcacAeSupportSolutiTestModule.class,
					PaymentsConsentsServerTestModule.class,
					DirectoryApiServerSecurityCertificationTestModule.class,
					DirectoryApiServerFunctionalCertificationUriTestModule.class,
					DirectoryApiServerFamilyCompletenessTestModule.class,
					DirectoryApiServerScopeFamilyCoverageTestModule.class,
					DirectoryApiServerFamilyScopeCoverageTestModule.class,
					DirectoryApiServerMandatoryScopesTestModule.class,
					DirectoryApiServerScopeRoleTestModule.class,
					DirectoryApiServerPresentationMetadataTestModule.class,
					DirectoryApiServerPfPjFlagsTestModule.class,
					ApiResourceCertificationStatusTestModule.class,
					PaymentsConsentsBadLoggerUserTestModuleV5.class,
					FVPDCRConsentsBadLoggedUserV3.class,
					FvpPaymentsApiPixSchedulingDatesUnhappyTestModuleV5.class,
					FvpPaymentsApiRecurringPaymentsConsentLimitTestModuleV5.class,
					FvpPaymentsApiRecurringPaymentsWrongCustomQuantityTestModuleV5.class,
					FvpPaymentsConsentsApiEnforceDICTTestModuleV5.class,
					FvpPaymentsConsentsApiEnforceMANUTestModuleV5.class,
					FvpPaymentsConsentsApiEnforceQRESTestModuleV5.class,
					FvpPaymentsConsentsApiForceCheckBadSignatureTestModuleV5.class,
					FvpPaymentsConsentsApiNegativeTestModuleV5.class,
					FvpPaymentsConsentsJsonAcceptHeaderJwtReturnedTestModuleV5.class,
					FvpPaymentsApiConsentPurposeValidationUnhappyPathTestModuleV5.class,
					FvpConsentApiExtensionInvalidStatusTestModuleV3n.class,
					FvpConsentApiNegativeTestsV3n.class,
					FvpConsentApiBadConsentsTestModuleV3n.class,
					FvpConsentsApiPermissionGroupsTestModuleV3n.class,
					FvpConsentsApiPfPjSupportTestModuleV3n.class,
					FvpEnrollmentsApiInvalidParametersTestModuleV2n3.class,
					FvpAutomaticPaymentsApiAutomaticPixInvalidCreditorOpenTestModuleV2n2.class,
					FvpAutomaticPaymentsApiAutomaticPixInvalidParametersOpenTestModuleV2n2.class,
					FvpAutomaticPaymentsApiAutomaticPixNegativeConsentOpenTestModuleV2n2.class,
					FvpAutomaticPaymentsApiNegativeConsentsOpenTestModuleV2n2.class,
					FvpAutomaticPaymentsApiRejectedConsentOpenTestModuleV2n2.class,
					FvpAutomaticPaymentsApiSweepingAccountsInvalidCreditorOpenTestModuleV2n2.class,
					FvpCreditPortabilityApiInvalidTokenTestModuleV1n1.class,
					FvpOptimisedJourneyApiInvalidPermissionsTestModuleV1.class
					),
				List.of(
					new Variant(FAPI1FinalOPProfile.class, "openbanking_brazil"),
					new Variant(FAPIResponseMode.class, FAPIResponseMode.PLAIN_RESPONSE.toString()),
					new Variant(ClientAuthType.class, ClientAuthType.PRIVATE_KEY_JWT.toString()),
					new Variant(FAPIAuthRequestMethod.class, FAPIAuthRequestMethod.PUSHED.toString())
				)
			)
		);

	}
	@Override
	public List<String> certificationProfileName(VariantSelection variant) {
		return List.of("BR-OB Adv. OP DCR");
	}
}
