package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureFidoChallengeIsEqualToPrevious extends AbstractCondition {

    @Override
    @PreEnvironment(strings = {"fido_challenge", "previous_fido_challenge"})
    public Environment evaluate(Environment env) {
        String currentChallenge = env.getString("fido_challenge");
        String previousChallenge = env.getString("previous_fido_challenge");

        if (currentChallenge == null) {
            throw error("Current fido_challenge is null");
        }

        if (previousChallenge == null) {
            throw error("Previous fido_challenge is null");
        }

        if (!currentChallenge.equals(previousChallenge)) {
            throw error("FIDO challenge values are not the same",
                args("current_challenge", currentChallenge, "previous_challenge", previousChallenge));
        }

        logSuccess("FIDO challenge values are the same",
            args("current_challenge", currentChallenge, "previous_challenge", previousChallenge));
        return env;
    }
}
