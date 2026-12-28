package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class ScopeToApiFamilyTypeMap {

	public static final List<String> SCOPES_WITHOUT_API_FAMILY_TYPES = List.of("openid");

	public static final List<String> MANDATORY_SCOPES = List.of(
		"invoice-financings",
		"financings",
		"loans",
		"unarranged-accounts-overdraft",
		"bank-fixed-incomes",
		"credit-fixed-incomes",
		"variable-incomes",
		"treasure-titles",
		"funds",
		"exchanges"
	);

	private static final Map<String, FamilyTypeRule> SCOPE_TO_FAMILY_TYPE = buildScopeToFamilyTypeMap();

	private ScopeToApiFamilyTypeMap() {
	}

	public static Map<String, FamilyTypeRule> getScopeToFamilyTypeMap() {
		return SCOPE_TO_FAMILY_TYPE;
	}

	public static FamilyTypeRule ruleForScope(String scope) {
		return SCOPE_TO_FAMILY_TYPE.get(scope);
	}

	public static String getScopeForFamilyType(String familyType) {
		for (Map.Entry<String, FamilyTypeRule> entry : SCOPE_TO_FAMILY_TYPE.entrySet()) {
			if (entry.getValue().contains(familyType)) {
				return entry.getKey();
			}
		}
		return null;
	}

	private static Map<String, FamilyTypeRule> buildScopeToFamilyTypeMap() {
		Map<String, FamilyTypeRule> scopeToFamilyTypeMap = new LinkedHashMap<>();

		scopeToFamilyTypeMap.put("consents", new FamilyTypeRule("consents"));
		scopeToFamilyTypeMap.put("resources", new FamilyTypeRule("resources"));

		scopeToFamilyTypeMap.put("customers", new FamilyTypeRule()
			.add(List.of("customers-personal"))
			.add(List.of("customers-business")));

		scopeToFamilyTypeMap.put("credit-cards-accounts", new FamilyTypeRule("credit-cards-accounts"));
		scopeToFamilyTypeMap.put("accounts", new FamilyTypeRule("accounts"));
		scopeToFamilyTypeMap.put("loans", new FamilyTypeRule("loans"));
		scopeToFamilyTypeMap.put("financings", new FamilyTypeRule("financings"));
		scopeToFamilyTypeMap.put("unarranged-accounts-overdraft", new FamilyTypeRule("unarranged-accounts-overdraft"));
		scopeToFamilyTypeMap.put("invoice-financings", new FamilyTypeRule("invoice-financings"));
		scopeToFamilyTypeMap.put("credit-portability", new FamilyTypeRule("credit-portability"));

		scopeToFamilyTypeMap.put("payments", new FamilyTypeRule(List.of(
			"payments-consents",
			"payments-pix"
		)));

		scopeToFamilyTypeMap.put("recurring-payments", new FamilyTypeRule()
			.add(List.of("payments-recurring-consents-automatic", "payments-pix-recurring-payments-automatic"))
			.add(List.of("payments-recurring-consents", "payments-pix-recurring-payments")));

		scopeToFamilyTypeMap.put("nrp-consents", new FamilyTypeRule("enrollments"));

		scopeToFamilyTypeMap.put("exchanges", new FamilyTypeRule("exchanges"));

		scopeToFamilyTypeMap.put("bank-fixed-incomes", new FamilyTypeRule("bank-fixed-incomes"));
		scopeToFamilyTypeMap.put("credit-fixed-incomes", new FamilyTypeRule("credit-fixed-incomes"));
		scopeToFamilyTypeMap.put("variable-incomes", new FamilyTypeRule("variable-incomes"));
		scopeToFamilyTypeMap.put("treasure-titles", new FamilyTypeRule("treasure-titles"));
		scopeToFamilyTypeMap.put("funds", new FamilyTypeRule("funds"));

		return scopeToFamilyTypeMap;
	}

	/**
	 * The FamilyTypeRule class represents a set of rules for determining whether family types returned from the server are complete.
	 * Each rule has the following structure -
	 * Outer list represents non-mutually-exclusive "OR" conditions and inner list represents "AND" conditions.
	 */
	public static class FamilyTypeRule {

		private final List<List<String>> familyTypeRules;

		public FamilyTypeRule() {
			this.familyTypeRules = new ArrayList<>();
		}

		public FamilyTypeRule(List<String> familyTypeRules) {
			this.familyTypeRules = new ArrayList<>(List.of(familyTypeRules));
		}

		public FamilyTypeRule(String familyType) {
			this.familyTypeRules = new ArrayList<>(List.of(List.of(familyType)));
		}

		public boolean contains(String familyType) {
			return this.familyTypeRules.stream()
				.anyMatch(types -> types.contains(familyType));
		}

		public FamilyTypeRule add(List<String> familyTypes) {
			this.familyTypeRules.add(familyTypes);
			return this;
		}

		@Override
		public String toString() {
			return this.familyTypeRules.stream()
				.map(rules -> rules.stream().collect(Collectors.joining(", ", "[", "]")))
				.collect(Collectors.joining(" OR "));
		}

		public List<String> validate(List<String> familyTypesFromServer) {
			List<String> missingExpectedFamilyTypes = new ArrayList<>();
			boolean partialMatch = false;

			for (List<String> rules : familyTypeRules) {
				if (familyTypesFromServer.stream().anyMatch(rules::contains)) {
					List<String> collect = rules.stream()
						.filter(familyType -> !familyTypesFromServer.contains(familyType))
						.toList();

					missingExpectedFamilyTypes.addAll(collect);
					partialMatch = true;
				}
			}

			if (!partialMatch) {
				missingExpectedFamilyTypes.add(toString());
			}

			return missingExpectedFamilyTypes;
		}
	}
}
