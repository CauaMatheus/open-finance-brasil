package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;
import java.util.Random;

public abstract class AbstractInsertRandomAmountIntoPaymentsAndPaymentsConsentsResources extends AbstractCondition {
	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		Random random = new Random();
		int amountFractionalPart = random.ints(0, 99)
			.findFirst().orElseThrow(() -> error("Could not generate random fractional part"));

		String baseAmount = getBaseAmount(env);
		String amount = String.format("%s.%02d", baseAmount, amountFractionalPart);
		env.putString("resource", "brazilPaymentConsent.data.payment.amount", amount);

		JsonObject resource = env.getObject("resource");
		JsonElement paymentRequest = Optional.ofNullable(resource.getAsJsonObject("brazilPixPayment").get("data"))
			.orElseThrow(() -> error ("Could not find data inside brazilPixPayment"));

		if (paymentRequest.isJsonArray()) {
			JsonArray payments = paymentRequest.getAsJsonArray();
			for (int i = 0; i < payments.size(); i++) {

				JsonObject payment = payments.get(i).getAsJsonObject();
				payment.getAsJsonObject("payment").addProperty("amount", amount);

			}

		} else {

			env.putString("resource", "brazilPixPayment.data.payment.amount", amount);

		}

		logSuccess("Inserted random amount into the payments and payments consents resources", args("amount", amount));
		return env;
	}

	/**
	 * Returns the base amount (without cents) to be used in the payment.
	 * Subclasses should override this to provide a specific base amount.
	 *
	 * @param env the environment, can be used to read configuration values
	 * @return the base amount as a string (e.g., "1333" or "100")
	 */
	protected abstract String getBaseAmount(Environment env);
}

