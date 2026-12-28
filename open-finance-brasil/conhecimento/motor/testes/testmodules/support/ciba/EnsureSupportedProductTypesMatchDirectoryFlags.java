package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;

public class EnsureSupportedProductTypesMatchDirectoryFlags extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {CibaProductType.SUPPORTED_ENV_KEY, CibaProductType.DIRECTORY_ENV_KEY})
	public Environment evaluate(Environment env) {
		EnumSet<CibaProductType> selected = CibaProductType.parseSet(env.getString(CibaProductType.SUPPORTED_ENV_KEY));
		EnumSet<CibaProductType> declared = CibaProductType.parseSet(env.getString(CibaProductType.DIRECTORY_ENV_KEY));

		if (selected.equals(declared)) {
			logSuccess("The product types selected in the test configuration match the product types the "
					+ "Directory declares for this authorisation server",
				args("supported_product_types", CibaProductType.label(selected),
					"declared_in_directory", CibaProductType.flags(declared)));
			return env;
		}

		throw error(message(selected, declared),
			args("supported_product_types", CibaProductType.label(selected),
				"declared_in_directory", CibaProductType.flags(declared),
				"selected_but_not_declared", CibaProductType.flags(missing(selected, declared)),
				"declared_but_not_selected", CibaProductType.flags(missing(declared, selected))));
	}

	private String message(EnumSet<CibaProductType> selected, EnumSet<CibaProductType> declared) {
		List<String> parts = new ArrayList<>();

		parts.add("'" + CibaProductType.CONFIG_LABEL + "' is set to '" + CibaProductType.label(selected)
			+ "' in the test configuration, but the Directory " + (declared.isEmpty()
			? "declares no product-type flags for this authorisation server."
			: "declares " + CibaProductType.flags(declared) + " for this authorisation server."));

		for (CibaProductType type : missing(selected, declared)) {
			parts.add(type.label() + " is selected, but the Directory does not declare the '"
				+ type.directoryFlag() + "' flag for this authorisation server. The Directory has no value "
				+ "that means 'not supported', so an absent flag only tells us the Directory does not declare it.");
		}

		for (CibaProductType type : missing(declared, selected)) {
			parts.add("The Directory declares the '" + type.directoryFlag() + "' flag for this authorisation "
				+ "server, but " + type.label() + " is not selected, so this run would leave the "
				+ type.label().toLowerCase(Locale.ROOT) + " modules out.");
		}

		parts.add("Select in '" + CibaProductType.CONFIG_LABEL + "' exactly the product types the Directory "
			+ "declares, or update this authorisation server's flags in the Directory and retry - the suite "
			+ "caches the Directory participants list for up to 10 minutes.");

		return String.join(" ", parts);
	}

	private EnumSet<CibaProductType> missing(EnumSet<CibaProductType> from, EnumSet<CibaProductType> other) {
		EnumSet<CibaProductType> difference = EnumSet.noneOf(CibaProductType.class);
		difference.addAll(from);
		difference.removeAll(other);
		return difference;
	}
}
