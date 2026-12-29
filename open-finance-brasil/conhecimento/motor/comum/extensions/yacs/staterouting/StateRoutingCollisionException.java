package net.openid.conformance.extensions.yacs.staterouting;

import java.io.Serial;

public class StateRoutingCollisionException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 1L;

	public StateRoutingCollisionException(String message) {
		super(message);
	}
}
