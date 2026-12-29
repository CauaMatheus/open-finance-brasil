package net.openid.conformance.extensions;

import software.amazon.awssdk.services.kms.KmsClient;
import software.amazon.awssdk.services.kms.model.DecryptRequest;
import software.amazon.awssdk.services.kms.model.DecryptResponse;
import software.amazon.awssdk.services.kms.model.EncryptRequest;
import software.amazon.awssdk.services.kms.model.EncryptResponse;
import software.amazon.awssdk.services.kms.model.GetPublicKeyRequest;
import software.amazon.awssdk.services.kms.model.GetPublicKeyResponse;

public interface KmsOperations {



	EncryptResponse encrypt(KmsClient kmsClient, EncryptRequest encryptRequest);

	DecryptResponse decrypt(KmsClient kmsClient, DecryptRequest decryptRequest);

	GetPublicKeyResponse getPublicKey(KmsClient kmsClient, GetPublicKeyRequest getPublicKeyRequest);
}
