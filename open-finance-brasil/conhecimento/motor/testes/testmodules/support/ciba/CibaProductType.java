package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.testmodule.Environment;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

public enum CibaProductType {

	PERSONAL("personal", "Personal", "Suporta Contas PF"),
	BUSINESS("business", "Business", "Suporta Contas PJ");

	public static final String ENV_KEY = "ciba_product_type";
	public static final String SUPPORTED_ENV_KEY = "ciba_supported_product_types";
	public static final String DIRECTORY_ENV_KEY = "ciba_directory_product_types";

	public static final String CONFIG_KEY = "consent.supportedProductTypes";
	public static final String CONFIG_LABEL = "Supported Product Types";

	public static final String LOG_KEY = "productType";

	public static final String UNDECLARED_ERROR =
		"The module under test did not declare which product type it exercises. This is a test suite defect, "
			+ "please contact the certification team.";

	private final String value;
	private final String label;
	private final String directoryFlag;

	CibaProductType(String value, String label, String directoryFlag) {
		this.value = value;
		this.label = label;
		this.directoryFlag = directoryFlag;
	}

	public String value() {
		return value;
	}

	public String label() {
		return label;
	}

	public String directoryFlag() {
		return directoryFlag;
	}

	public static Optional<CibaProductType> declared(Environment env) {
		String value = env.getString(ENV_KEY);
		return Arrays.stream(values())
			.filter(type -> type.value.equals(value))
			.findFirst();
	}

	public static EnumSet<CibaProductType> parseSet(String canonical) {
		EnumSet<CibaProductType> types = EnumSet.noneOf(CibaProductType.class);
		if (Strings.isNullOrEmpty(canonical)) {
			return types;
		}
		for (String token : canonical.trim().toLowerCase(Locale.ROOT).split("\\s+")) {
			Arrays.stream(values())
				.filter(type -> type.value.equals(token))
				.findFirst()
				.ifPresent(types::add);
		}
		return types;
	}

	public static String format(EnumSet<CibaProductType> types) {
		return types.stream().map(CibaProductType::value).collect(Collectors.joining(" "));
	}

	public static String label(EnumSet<CibaProductType> types) {
		if (types.isEmpty()) {
			return "none";
		}
		return types.stream().map(CibaProductType::label).collect(Collectors.joining(" and "));
	}

	public static String flags(EnumSet<CibaProductType> types) {
		if (types.isEmpty()) {
			return "none";
		}
		return types.stream().map(type -> "'" + type.directoryFlag() + "'").collect(Collectors.joining(" and "));
	}
}
