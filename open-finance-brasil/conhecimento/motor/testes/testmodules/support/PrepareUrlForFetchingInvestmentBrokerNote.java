package net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.testmodule.Environment;

public class PrepareUrlForFetchingInvestmentBrokerNote extends ResourceBuilder {

    @Override
    @PreEnvironment(strings = {"investment-api", "brokerNoteId"})
    public Environment evaluate(Environment env) {
        String api = env.getString("investment-api");
        String brokerNoteId = env.getString("brokerNoteId");

        setApi(api);
        setEndpoint("/broker-notes/" + brokerNoteId);

        return super.evaluate(env);
    }
}
