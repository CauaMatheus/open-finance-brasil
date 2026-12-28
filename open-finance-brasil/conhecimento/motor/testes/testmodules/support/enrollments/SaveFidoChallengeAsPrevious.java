package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SaveFidoChallengeAsPrevious extends AbstractCondition {

    @Override
    @PreEnvironment(strings = "fido_challenge")
    @PostEnvironment(strings = "previous_fido_challenge")
    public Environment evaluate(Environment env) {
        String currentChallenge = env.getString("fido_challenge");

        env.putString("previous_fido_challenge", currentChallenge);

        logSuccess("Saved current FIDO challenge as previous challenge",
            args("previous_fido_challenge", currentChallenge));
        return env;
    }
}
