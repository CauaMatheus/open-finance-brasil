package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;

import java.math.BigDecimal;

public abstract class AbstractValidateAmountCondition extends AbstractCondition {

	protected BigDecimal parseAmount(String value, String label) {
		try {
			return new BigDecimal(value);
		} catch (NumberFormatException e) {
			throw error(label + " is not a valid decimal number", args(label, value));
		}
	}
}
