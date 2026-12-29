package net.openid.conformance.extensions.yacs.preregclient;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PreRegisteredClientRepository extends MongoRepository<PreRegisteredClient, String> {

	Optional<PreRegisteredClient> findByAuthorisationServerIdAndCredentialProfile(String authorisationServerId, String credentialProfile);

	long deleteByAuthorisationServerIdAndCredentialProfile(String authorisationServerId, String credentialProfile);

	long deleteByClientId(String clientId);

	long deleteByAuthorisationServerIdAndCredentialProfileAndClientId(String authorisationServerId, String credentialProfile, String clientId);
}
