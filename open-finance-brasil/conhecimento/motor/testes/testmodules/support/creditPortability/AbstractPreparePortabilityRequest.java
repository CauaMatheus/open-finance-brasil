package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public abstract class AbstractPreparePortabilityRequest extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {"contractId", "dueInstalments", "companyCnpj", "contract_outstanding_balance"})
	@PostEnvironment(required = "resource_request")
	public Environment evaluate(Environment env) {

		String contractId = env.getString("contractId");
		String contractNumber = env.getString("contractNumber");
		String ipocCode = env.getString("ipocCode");
		String dueInstalmentsStr = env.getString("dueInstalments");

		int originalValue;
		try {
			originalValue = Integer.parseInt(dueInstalmentsStr);
		} catch (NumberFormatException e) {
			throw error("dueInstalments is not a valid integer", args("dueInstalments", dueInstalmentsStr));
		}

		Integer proposedInstalments = setProposedTotalNumberOfInstalments(originalValue);

		JsonObject data = new JsonObject();

		// customerContact
		JsonArray customerContact = new JsonArray();
		JsonObject contactPhone = new JsonObject();
		contactPhone.addProperty("type", "TELEFONE");
		contactPhone.addProperty("value", "11999999999");
		customerContact.add(contactPhone);
		data.add("customerContact", customerContact);

		// institution
		JsonObject institution = new JsonObject();
		JsonObject creditor = new JsonObject();
		creditor.addProperty("companyName", getCreditorCompanyName(env));
		creditor.addProperty("companyCnpj", getCompanyCnpj(env));

		JsonObject proposing = new JsonObject();
		proposing.addProperty("companyName", getProposingCompanyName(env));
		proposing.addProperty("companyCnpj", getProposingCompanyCnpj(env));
		JsonArray proposingContact = new JsonArray();
		JsonObject email = new JsonObject();
		email.addProperty("type", "EMAIL");
		email.addProperty("value", "contato@instituicaoproponente.com.br");
		proposingContact.add(email);
		proposing.add("contact", proposingContact);

		institution.add("creditor", creditor);
		institution.add("proposing", proposing);
		data.add("institution", institution);

		// contractIdentification
		JsonObject identification = new JsonObject();
		identification.addProperty("contractId", contractId);
		identification.addProperty("contractNumber", contractNumber);
		identification.addProperty("ipocCode", ipocCode);
		data.add("contractIdentification", identification);

		// proposedContract
		JsonObject proposedContract = new JsonObject();

		proposedContract.addProperty("CET", "0.290000");
		proposedContract.addProperty("amortizationScheduled", "SAC");
		proposedContract.addProperty("amortizationScheduledAdditionalInfo", "Informações complementares relativa à amortização do tipo `OUTROS`");

		JsonArray interestRates = new JsonArray();
		JsonObject interest = new JsonObject();
		interest.addProperty("taxType", "EFETIVA");
		interest.addProperty("interestRateType", "SIMPLES");
		interest.addProperty("taxPeriodicity", "AA");
		interest.addProperty("calculation", "21/252");
		interest.addProperty("referentialRateIndexerType", "PRE_FIXADO");
		interest.addProperty("referentialRateIndexerSubType", "SEM_SUB_TIPO_INDEXADOR");
		interest.addProperty("referentialRateIndexerAdditionalInfo", "Informações adicionais");
		interest.addProperty("preFixedRate", "0.600000");
		interest.addProperty("postFixedRate", "0.550000");
		interest.addProperty("additionalInfo", "Informações adicionais");
		interestRates.add(interest);
		proposedContract.add("interestRates", interestRates);

		JsonArray fees = new JsonArray();
		JsonObject fee = new JsonObject();
		fee.addProperty("feeName", "Renovação de cadastro");
		fee.addProperty("feeCode", "CADASTRO");
		fee.addProperty("feeChargeType", "UNICA");
		fee.addProperty("feeCharge", "MINIMO");

		JsonObject feeAmount = new JsonObject();
		feeAmount.addProperty("amount", "1000.0400");
		feeAmount.addProperty("currency", "BRL");
		fee.add("feeAmount", feeAmount);
		fee.addProperty("feeRate", "0.062000");
		fees.add(fee);
		proposedContract.add("contractedFees", fees);

		JsonArray charges = new JsonArray();
		JsonObject charge = new JsonObject();
		charge.addProperty("chargeType", "JUROS_REMUNERATORIOS_POR_ATRASO");
		charge.addProperty("chargeAdditionalInfo", "Informações adicionais sobre encargos.");
		charge.addProperty("chargeRate", "0.070000");
		charges.add(charge);
		proposedContract.add("contractedFinanceCharges", charges);

		ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
		String formattedTimeStamp = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"));

		JsonObject signature = new JsonObject();
		signature.addProperty("documentId", "54d5348c-1a3f-4ff4-a8a8-d0724fb806c6");
		signature.addProperty("signatureDateTime", formattedTimeStamp);
		proposedContract.add("digitalSignatureProof", signature);

		proposedContract.addProperty(getTotalNumberOfInstallmentsTypo(), proposedInstalments);
		proposedContract.addProperty("instalmentPeriodicity", getInstalmentPeriodicity(env));

		JsonObject installmentAmount = new JsonObject();
		installmentAmount.addProperty("amount", getInstallmentAmount(env));
		installmentAmount.addProperty("currency", "BRL");
		proposedContract.add(getInstallmentAmountTypo(), installmentAmount);
		proposedContract.addProperty("dueDate", now.plusYears(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'")));

		JsonObject contractAmount = new JsonObject();
		contractAmount.addProperty("amount", getContractOutstandingBalance(env));
		contractAmount.addProperty("currency", "BRL");
		proposedContract.add("contractAmount", contractAmount);

		data.add("proposedContract", proposedContract);

		String creationDateTime = ZonedDateTime.now(ZoneOffset.UTC)
			.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'"));
		data.addProperty("creationDateTime", creationDateTime);

		JsonObject request = new JsonObject();
		request.add("data", data);

		env.putObject("resource_request", request);

		logSuccess("Prepared full portability request", args(
			"request", request
		));
		return env;
	}

	protected String getTotalNumberOfInstallmentsTypo() {
		return "totalNumberOfInstalments";
	}

	protected String getInstallmentAmountTypo() {
		return "instalmentAmount";
	}

	protected Integer setProposedTotalNumberOfInstalments(Integer originalValue) {
		return originalValue;
	}

	protected String getInstalmentPeriodicity(Environment env) {
		return env.getString("instalment_periodicity");
	}

	protected String getInstallmentAmount(Environment env) {
		return "50.00";
	}

	protected String getCompanyCnpj(Environment env) {
		return env.getString("companyCnpj");
	}

	protected String getProposingCompanyCnpj(Environment env) {
		String proposingCnpj = env.getString("proposingCompanyCnpj");
		if (proposingCnpj != null && !proposingCnpj.isEmpty()) {
			return proposingCnpj;
		}
		return getCompanyCnpj(env);
	}

	protected String getProposingCompanyName(Environment env) {
		String proposingName = env.getString("proposingCompanyName");
		if (proposingName != null && !proposingName.isEmpty()) {
			return proposingName;
		}
		return "Instituição Proponente";
	}

	protected String getCreditorCompanyName(Environment env) {
		String creditorName = env.getString("creditorCompanyName");
		if (creditorName != null && !creditorName.isEmpty()) {
			return creditorName;
		}
		return "Instituição Credora";
	}

	protected String getContractOutstandingBalance(Environment env) {
		return env.getString("contract_outstanding_balance");
	}

	protected boolean isPayrollCreditPortability() {
		return false;
	}
}
