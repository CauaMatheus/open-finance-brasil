package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.EnumSet;

public class GetDeclaredProductTypesFromDirectory extends AbstractCondition {

	public static final String FLAGS_KEY = "Flags";

	@Override
	@PreEnvironment(required = "authorisation_server")
	@PostEnvironment(strings = CibaProductType.DIRECTORY_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject flags = readFlags(env);
		EnumSet<CibaProductType> declared = EnumSet.noneOf(CibaProductType.class);

		for (CibaProductType type : CibaProductType.values()) {
			if (flags.has(type.directoryFlag())) {
				declared.add(type);
			}
		}

		env.putString(CibaProductType.DIRECTORY_ENV_KEY, CibaProductType.format(declared));

		logSuccess("Read the product types the Directory declares for this authorisation server",
			args("declared_in_directory", CibaProductType.flags(declared),
				"not_declared_in_directory", CibaProductType.flags(notDeclared(declared)),
				"note", "The Directory has no value that means 'not supported', so an absent flag only "
					+ "tells us the Directory does not declare it."));

		return env;
	}

	private JsonObject readFlags(Environment env) {
		JsonElement flags = env.getObject("authorisation_server").get(FLAGS_KEY);
		return flags != null && flags.isJsonObject() ? flags.getAsJsonObject() : new JsonObject();
	}

	private EnumSet<CibaProductType> notDeclared(EnumSet<CibaProductType> declared) {
		EnumSet<CibaProductType> absent = EnumSet.allOf(CibaProductType.class);
		absent.removeAll(declared);
		return absent;
	}
}
