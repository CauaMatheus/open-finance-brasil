package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.EnumSet;
import java.util.Locale;

public class CheckSupportedProductTypes extends AbstractCondition {

	private static final String PERSONAL_AND_BUSINESS = "personal and business";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(strings = CibaProductType.SUPPORTED_ENV_KEY)
	public Environment evaluate(Environment env) {
		String configured = env.getString("config", CibaProductType.CONFIG_KEY);
		EnumSet<CibaProductType> selected = parse(configured);

		if (selected.isEmpty()) {
			throw error("The '" + CibaProductType.CONFIG_LABEL + "' field is required in the test configuration "
					+ "and must be set to Personal, Business, or Personal and Business.",
				args("configured_value", Strings.nullToEmpty(configured)));
		}

		env.putString(CibaProductType.SUPPORTED_ENV_KEY, CibaProductType.format(selected));

		logSuccess("'" + CibaProductType.CONFIG_LABEL + "' read from the test configuration",
			args("supported_product_types", CibaProductType.label(selected)));

		return env;
	}

	private EnumSet<CibaProductType> parse(String configured) {
		if (Strings.isNullOrEmpty(configured)) {
			return EnumSet.noneOf(CibaProductType.class);
		}

		String normalised = configured.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");

		if (PERSONAL_AND_BUSINESS.equals(normalised)) {
			return EnumSet.allOf(CibaProductType.class);
		}
		if (CibaProductType.PERSONAL.value().equals(normalised)) {
			return EnumSet.of(CibaProductType.PERSONAL);
		}
		if (CibaProductType.BUSINESS.value().equals(normalised)) {
			return EnumSet.of(CibaProductType.BUSINESS);
		}
		return EnumSet.noneOf(CibaProductType.class);
	}
}
