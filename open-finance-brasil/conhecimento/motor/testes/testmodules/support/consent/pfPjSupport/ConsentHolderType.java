package net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport;

import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.testmodule.Environment;

import java.util.Arrays;
import java.util.Optional;

public enum ConsentHolderType {

	PERSONAL(CibaProductType.PERSONAL, OPFPermissionsEnum.CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ),
	BUSINESS(CibaProductType.BUSINESS, OPFPermissionsEnum.CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ);

	public static final String ENV_KEY = "consent_holder_type";

	public static final String UNDECLARED_ERROR =
		"The module under test did not declare which holder type this consent is for. This is a test suite defect, "
			+ "please contact the certification team.";

	private final CibaProductType productType;
	private final OPFPermissionsEnum identificationPermission;

	ConsentHolderType(CibaProductType productType, OPFPermissionsEnum identificationPermission) {
		this.productType = productType;
		this.identificationPermission = identificationPermission;
	}

	public static Optional<ConsentHolderType> declared(Environment env) {
		String value = env.getString(ENV_KEY);
		return Arrays.stream(values())
			.filter(type -> type.name().equals(value))
			.findFirst();
	}

	public CibaProductType productType() {
		return productType;
	}

	public String directoryFlag() {
		return productType.directoryFlag();
	}

	public String identificationPermission() {
		return identificationPermission.getPermission();
	}

	public String label() {
		return productType.value();
	}
}
