package net.openid.conformance.openbanking_brasil.specLoader.negative;

import java.io.Serial;

public class NegativeProviderException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 1L;

	public NegativeProviderException(String message) {
		super(message);
	}

	public NegativeProviderException(String message, Throwable cause) {
		super(message, cause);
	}
}
