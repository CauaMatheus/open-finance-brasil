package net.openid.conformance.openbanking_brasil;

public interface OBBProfile {

	String OBB_PROFILE = "Open Finance Brasil Functional Tests";

	String OBB_PROFIlE_PHASE2 = "Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 1";
	String OBB_PROFIlE_PHASE2_VERSION2 = "Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 2";
	String OBB_PROFIlE_PHASE2_VERSION3 = "Open Finance Brasil Functional Tests for Phase 2 - Customer Data - API Version 3";

	String OBB_PROFIlE_PHASE3 = "Open Finance Brasil Functional Tests for Phase 3 - Payment Initiation";

	String OBB_PROFIlE_PHASE4B = "Open Finance Brasil Functional Tests for Phase 4b - Customer Data";

	String OBB_PROFILE_ALPHANUMERIC_CNPJ = "Open Finance Brasil Functional Tests - Alphanumeric CNPJ";

	String OBB_PROFILE_DCR = "Open Finance Brasil Functional DCR Tests";
	String OBB_PROFIlE_PHASE1_AND_PHASE4 = "Open Finance Brasil Functional Tests for Phase 1 and Phase 4a - Open Data";

	String OBB_PROFILE_PROD_FVP = "Open Finance Brasil Functional Production Tests - FVP";

	String OPIN_PROFILE_PROD_FVP = "Open Insurance Brasil Functional Production Tests - FVP";

	String OPIN_PROFILE_HOMOL_FVP = "Open Insurance Brasil Homologation Production Tests - FVP";

	String OBB_PROFILE_PROD_DEV_FVP = "Open Finance Brasil Functional Production Tests - FVP (DEV)";
	String OBB_PROFILE_PROD_RESTRICTED_FVP = "Open Finance Brasil Functional Production Tests - FVP (Restricted Test Plans)";

	String OBB_PROFILE_OPEN_INSURANCE_PHASE1 = "Open Insurance Brasil Functional Tests for Phase 1 - Open Data";
	String OBB_PROFILE_OPEN_INSURANCE_PHASE2 = "Open Insurance Brasil Functional Tests for Phase 2 - Customer Data";
	String OBB_PROFILE_OPEN_INSURANCE_PHASE3 = "Open Insurance Brasil Functional Tests for Phase 3 - Services";

	String OBB_PROFILE_OPIN_DCR = "Open Insurance Brasil Functional DCR Tests";
	String OBB_PROFIlE_CREDIT_PORTABILITY = "Open Finance Brasil Functional Tests for Credit Portability API - Version 1";

	String OBB_PROFILE_OPTIMISED_JOURNEY = "Open Finance Brasil Functional Tests for Optimised Journey - Version 1";

	String OBB_PROFILE_FAPI_BR_V2_2_1 = "Open Finance Brasil Functional FAPI-BR Tests - v2.2.1";

	/** test plans using this profile will only be visible on dev.conformance, and not on web.conformance */
	String DEV_ONLY = "Development only functional tests";

}
