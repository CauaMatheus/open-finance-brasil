package net.openid.conformance.openbanking_brasil.testmodules.support.ensureNumberOfTotalRecords;

public class EnsureNumberOfTotalRecordsIs0FromMeta extends AbstractEnsureNumberOfTotalRecordsFromMeta {

	@Override
	protected  TotalRecordsComparisonOperator getComparisonMethod(){
		return TotalRecordsComparisonOperator.EQUAL;
	}

	@Override
	protected int getTotalRecordsComparisonAmount(){
		return 0;
	}

}
