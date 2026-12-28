package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

/**
 * A ping is judged when it arrives, because that verdict decides the HTTP response the holder receives. This
 * carries the verdict recorded on the notification back into the main flow.
 */
public class EnsurePingNotificationWasAccepted extends AbstractCondition {

	public static final String ACCEPTED_KEY = "ping_accepted";
	public static final String REJECTION_STATUS_KEY = "rejection_status";
	public static final String REJECTION_REASON_KEY = "rejection_reason";

	@Override
	@PreEnvironment(required = "notification_callback")
	public Environment evaluate(Environment env) {
		Boolean accepted = env.getBoolean("notification_callback", ACCEPTED_KEY);

		if (!Boolean.TRUE.equals(accepted)) {
			throw error("The ping notification was rejected when it was received. The checks that rejected it are "
					+ "logged from the time it arrived.",
				args("responded", env.getInteger("notification_callback", REJECTION_STATUS_KEY),
					"reason", env.getString("notification_callback", REJECTION_REASON_KEY),
					"time_received", env.getString("notification_callback", "time_received")));
		}

		logSuccess("The ping notification was accepted when it was received");

		return env;
	}
}
