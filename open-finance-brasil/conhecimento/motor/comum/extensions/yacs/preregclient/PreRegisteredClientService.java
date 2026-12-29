package net.openid.conformance.extensions.yacs.preregclient;

import com.mongodb.client.model.IndexOptions;
import jakarta.annotation.PostConstruct;
import net.openid.conformance.extensions.yacs.YACSEncryptAndDecryptOperations;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.List;
import java.util.Optional;

public class PreRegisteredClientService {

	public static final String COLLECTION = "PRE_REGISTERED_CLIENTS";
	private static final String UNIQUE_INDEX_NAME = "uk_authorisationServerId_credentialProfile";

	private static final Logger logger = LoggerFactory.getLogger(PreRegisteredClientService.class);

	private final PreRegisteredClientRepository repository;
	private final YACSEncryptAndDecryptOperations yacsEncryptAndDecryptOperations;
	private final MongoTemplate mongoTemplate;

	public PreRegisteredClientService(PreRegisteredClientRepository repository,
									  YACSEncryptAndDecryptOperations yacsEncryptAndDecryptOperations,
									  MongoTemplate mongoTemplate) {
		this.repository = repository;
		this.yacsEncryptAndDecryptOperations = yacsEncryptAndDecryptOperations;
		this.mongoTemplate = mongoTemplate;
	}

	@PostConstruct
	void ensureUniqueIndex() {
		mongoTemplate.getCollection(COLLECTION).createIndex(
			new Document("authorisationServerId", 1).append("credentialProfile", 1),
			new IndexOptions().unique(true).name(UNIQUE_INDEX_NAME));
		logger.info("Ensured unique index {} on {} (authorisationServerId, credentialProfile)", UNIQUE_INDEX_NAME, COLLECTION);
	}

	public Optional<PreRegisteredClient> findByAuthorisationServerIdAndCredProf(String authorisationServerId, String credProf) {
		return repository.findByAuthorisationServerIdAndCredentialProfile(authorisationServerId, credProf);
	}

	public long deleteByAuthorisationServerIdAndCredProf(String authorisationServerId, String credProf) {
		return repository.deleteByAuthorisationServerIdAndCredentialProfile(authorisationServerId, credProf);
	}

	public long deleteByAuthorisationServerIdAndCredProfAndClientId(String authorisationServerId, String credProf, String clientId) {
		return repository.deleteByAuthorisationServerIdAndCredentialProfileAndClientId(authorisationServerId, credProf, clientId);
	}

	public long deleteByClientId(String clientId) {
		return repository.deleteByClientId(clientId);
	}

	public String decryptRegistrationAccessToken(String encryptedToken) {
		return yacsEncryptAndDecryptOperations.decryptStringWithAesKey(encryptedToken);
	}

	public PreRegisteredClient saveClient(String clientId, String authorisationServerId, String registrationAccessToken, String registrationClientUri, String credProf, List<String> redirectUris) {
		String encryptedToken = yacsEncryptAndDecryptOperations.encryptStringWithAesKey(registrationAccessToken);
		PreRegisteredClient client = new PreRegisteredClient(clientId, authorisationServerId, encryptedToken, registrationClientUri, credProf);
		client.setRedirectUris(redirectUris);
		return repository.save(client);
	}

	public boolean replaceClient(String authorisationServerId, String credProf, String replacedClientId, String clientId,
								 String registrationAccessToken, String registrationClientUri, List<String> redirectUris) {
		Query query = Query.query(Criteria.where("authorisationServerId").is(authorisationServerId)
			.and("credentialProfile").is(credProf)
			.and("clientId").is(replacedClientId));
		Update update = new Update()
			.set("clientId", clientId)
			.set("registrationAccessToken", yacsEncryptAndDecryptOperations.encryptStringWithAesKey(registrationAccessToken))
			.set("registrationClientUri", registrationClientUri)
			.set("redirectUris", redirectUris);
		return mongoTemplate.updateFirst(query, update, PreRegisteredClient.class).getMatchedCount() > 0;
	}

	public PreRegisteredClient updateRedirectUris(PreRegisteredClient client, List<String> redirectUris, String registrationAccessToken) {
		client.setRedirectUris(redirectUris);
		client.setRegistrationAccessToken(yacsEncryptAndDecryptOperations.encryptStringWithAesKey(registrationAccessToken));
		return repository.save(client);
	}
}