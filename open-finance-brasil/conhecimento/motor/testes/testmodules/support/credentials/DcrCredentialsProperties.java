package net.openid.conformance.openbanking_brasil.testmodules.support.credentials;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

/**
 * Binds the flat {@code dcr.credentials.<name>.*} map.
 */
@ConfigurationProperties(prefix = "dcr")
public record DcrCredentialsProperties(Map<String, CredentialEntry> credentials) {
}
