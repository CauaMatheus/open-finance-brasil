package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.ParticipantsService;
import net.openid.conformance.testmodule.Environment;

import java.util.Map;

public class GetAuthServerFromAuthorisationServerId extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		ParticipantsService participantsService = getParticipantsService();
		String authorisationServerId = getStringFromEnvironment(env, "config", "server.authorisationServerId", "Config authorisationServerId Field");
		Map<String, Object> authServer = participantsService.authorisationServerForId(authorisationServerId)
			.orElseThrow(() -> error("Could not find Authorisation Server with provided Authorisation Server ID in the Directory Participants List",
				args("AuthorisationServerId", authorisationServerId)));
		ObjectMapper mapper = new ObjectMapper();
		String json;
		try {
			json = mapper.writeValueAsString(authServer);
		} catch (JsonProcessingException e) {
			throw error("Could not parse Authorisation Server JSON", e, args("authServer", authServer));
		}
		JsonObject authServerObject = (JsonObject) JsonParser.parseString(json);
		env.putObject("authorisation_server", authServerObject);
		logSuccess("Found auth server from authorisation server ID");
		return env;
	}

	private ParticipantsService getParticipantsService() {
		return SpringContext.getBean(ParticipantsService.class);
	}

}