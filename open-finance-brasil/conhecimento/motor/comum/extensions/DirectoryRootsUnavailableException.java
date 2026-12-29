package net.openid.conformance.extensions;

import java.io.Serial;

public class DirectoryRootsUnavailableException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 1L;

	public DirectoryRootsUnavailableException(String message) {
		super(message);
	}

	public DirectoryRootsUnavailableException(String message, Throwable cause) {
		super(message, cause);
	}
}
