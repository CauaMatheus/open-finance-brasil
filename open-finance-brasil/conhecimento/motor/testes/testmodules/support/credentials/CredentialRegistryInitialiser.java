package net.openid.conformance.openbanking_brasil.testmodules.support.credentials;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationPropertiesBinding;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;

import java.util.Map;

import static org.apache.commons.lang3.StringUtils.isBlank;

/**
 * Loads the bound credentials into {@link CredentialRegistry} at startup.
 */
@Configuration
@EnableConfigurationProperties(DcrCredentialsProperties.class)
public class CredentialRegistryInitialiser {

	private static final Logger LOG = LoggerFactory.getLogger(CredentialRegistryInitialiser.class);

	public CredentialRegistryInitialiser(DcrCredentialsProperties properties) {
		Map<String, CredentialEntry> credentials = properties.credentials();
		CredentialRegistry.configure(credentials);
		if (credentials != null && !credentials.isEmpty()) {
			LOG.info("Configured credentials: {}", credentials.keySet());
		}
	}

	@Bean
	@ConfigurationPropertiesBinding
	public static Converter<String, JsonObject> jwksConverter() {
		return CredentialRegistryInitialiser::parseJwks;
	}

	static JsonObject parseJwks(String source) {
		if (isBlank(source)) {
			return null;
		}
		try {
			return JsonParser.parseString(source).getAsJsonObject();
		} catch (RuntimeException e) {
			return new JsonObject();
		}
	}
}
