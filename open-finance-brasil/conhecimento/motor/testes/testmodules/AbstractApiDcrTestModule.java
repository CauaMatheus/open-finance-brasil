package net.openid.conformance.openbanking_brasil.testmodules;

import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.fapi1advancedfinal.AbstractFAPI1AdvancedFinalBrazilDCR;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantConfigurationFields;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.function.Supplier;

// hide various config values from superclasses we never need in functional as we're always using sandbox directory etc
// There's no "this test module doesn't need a configuration value from the parent class, so we use the existing
// VariantHidesConfigurationFields.
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"directory.keystore"
})
@VariantConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilOrganizationId"
})
public abstract class AbstractApiDcrTestModule extends AbstractFAPI1AdvancedFinalBrazilDCR {

	protected ConditionSequenceRepeater repeatSequence(Supplier<ConditionSequence> conditionSequenceSupplier) {
		return new ConditionSequenceRepeater(env, getId(), conditionSequenceSupplier, repeaterExecutionContext());
	}

	protected ConditionSequenceRepeater.ExecutionContext repeaterExecutionContext() {
		return new ConditionSequenceRepeater.ExecutionContext() {
			@Override
			public void call(ConditionSequence sequence) {
				AbstractApiDcrTestModule.this.call(sequence);
			}

			@Override
			public void callAndStopOnFailure(Class<? extends Condition> conditionClass) {
				AbstractApiDcrTestModule.this.callAndStopOnFailure(conditionClass);
			}

			@Override
			public void startBlock(String name) {
				eventLog.startBlock(name);
			}
		};
	}
}
