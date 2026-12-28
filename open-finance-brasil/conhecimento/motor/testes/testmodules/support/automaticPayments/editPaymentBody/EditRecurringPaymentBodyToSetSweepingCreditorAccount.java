package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody;

import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

/**
 * Sweeping variant of {@link EditRecurringPaymentBodyToSetUserDefinedCreditorAccount}: sets the recurring payment's
 * creditorAccount from the sweeping-dedicated configuration fields ({@code resource.creditorAccountSweeping*}) instead
 * of the generic {@code resource.creditorAccount*}. The sweeping plan needs its own creditor account (the participant's
 * own me-to-me account) while sharing the rest of the automatic-payments configuration with the other modules.
 */
public class EditRecurringPaymentBodyToSetSweepingCreditorAccount extends EditRecurringPaymentBodyToSetUserDefinedCreditorAccount {

	@Override
	protected String extractCreditorAccountFieldFromEnvOrFail(Environment env, String field) {
		return Optional.ofNullable(env.getElementFromObject("resource", "creditorAccountSweeping" + field))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error(String.format("Unable to find creditorAccountSweeping%s in the resource", field)));
	}
}
