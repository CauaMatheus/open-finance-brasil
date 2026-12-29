package net.openid.conformance.pqc.hpke;

/** An HPKE EncapError, DecapError, OpenError or invalid input, draft-ietf-hpke-hpke-06 Section 8.2. */
public class HpkeException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public HpkeException(String message) {
		super(message);
	}

	public HpkeException(String message, Throwable cause) {
		super(message, cause);
	}
}
