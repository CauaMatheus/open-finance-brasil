package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

import java.util.List;

public class GetPayrollCreditPortabilityIdentificationOASValidatorV1 extends AbstractPayrollCreditPortabilityOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/portabilities/{portabilityId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	protected void assertData(JsonObject data){
		JsonObject proposedContract = data.getAsJsonObject("proposedContract");

		assertProposedContractConstraints(proposedContract);

		assertField1IsRequiredWhenField2HasValue2(data,
			"statusReason",
			"status",
			List.of("REJECTED", "CANCELLED", "PAYMENT_ISSUE"));

		if(data.has("statusReason")){

			assertStatusReasonConstraints(data.getAsJsonObject("statusReason"));

		}

		assertField1IsRequiredWhenField2HasValue2(data,
			"rejection",
			"status",
			List.of("REJECTED", "CANCELLED"));

		if(data.has("rejection")){
			JsonObject reason = data.getAsJsonObject("rejection").getAsJsonObject("reason");
			assertField1IsRequiredWhenField2HasValue2(reason,
				"typeAdditionalInfo",
				"type",
				"OUTROS");
		}

		assertField1IsRequiredWhenField2HasValue2(data, "loanSettlementInstruction", "status", List.of("PORTABILITY_COMPLETED", "AWAITING_CONTRACT_DISCHARGE"));
	}

	protected void assertProposedContractConstraints(JsonObject proposedContract) {

		assertField1IsRequiredWhenField2HasValue2(proposedContract,
			"amortizationScheduledAdditionalInfo",
			"amortizationScheduled",
			"OUTROS");

		assertInterestRatesConstraints(proposedContract.getAsJsonArray("interestRates"));

		assertContractedFeesConstraints(proposedContract.getAsJsonArray("contractedFees"));

		assertContractedFinanceChargesConstraints(proposedContract.getAsJsonArray("contractedFinanceCharges"));
	}

	protected void assertInterestRatesConstraints(JsonArray interestRates){

		interestRates.forEach(interestRateElement -> {

			JsonObject interestRate = interestRateElement.getAsJsonObject();

			assertField1IsRequiredWhenField2HasValue2(interestRate,
				"referentialRateIndexerAdditionalInfo",
				"referentialRateIndexerType",
				"OUTROS_INDEXADORES"
			);

			if(interestRate.has("referentialRateIndexerSubType")){
				assertField1IsRequiredWhenField2HasValue2(interestRate,
					"referentialRateIndexerAdditionalInfo",
					"referentialRateIndexerSubType",
					List.of("OUTRAS_TAXAS_POS_FIXADAS", "OUTRAS_TAXAS_FLUTUANTES", "OUTROS_INDICES_PRECO", "OUTROS_INDEXADORES"));
			}
		});
	}

	protected void assertContractedFeesConstraints(JsonArray contractedFees) {

		contractedFees.forEach(contractedFeeElement -> {

			JsonObject contractedFee = contractedFeeElement.getAsJsonObject();

			assertField1IsRequiredWhenField2HasNotValue2(contractedFee,
				"feeAmount",
				"feeCharge",
				"PERCENTUAL");

			assertField1IsRequiredWhenField2HasValue2(contractedFee,
				"feeRate",
				"feeCharge",
				"PERCENTUAL");
		});
	}

	protected void assertContractedFinanceChargesConstraints (JsonArray contractedFinanceCharges) {

		contractedFinanceCharges.forEach(contractedFinanceChargeElement -> {

			JsonObject contractedFinanceCharge = contractedFinanceChargeElement.getAsJsonObject();

			assertField1IsRequiredWhenField2HasValue2(contractedFinanceCharge,
				"chargeAdditionalInfo",
				"chargeType",
				"OUTROS");
		});
	}

	protected void assertStatusReasonConstraints(JsonObject statusReason){

		assertField1IsRequiredWhenField2HasValue2(statusReason,
			"reasonTypeAdditionalInfo",
			"reasonType",
			"OUTROS");

		assertField1IsRequiredWhenField2HasValue2(statusReason,
			"digitalSignatureProof",
			"reasonType",
			"RETENCAO_DO_CLIENTE"
		);
	}
}
