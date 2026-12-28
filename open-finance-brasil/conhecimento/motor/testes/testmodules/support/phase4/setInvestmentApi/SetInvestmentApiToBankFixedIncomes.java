package net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi;

public class SetInvestmentApiToBankFixedIncomes extends AbstractSetInvestmentApi {

    @Override
    protected String investmentApi() {
        return "bank-fixed-incomes";
    }
}
