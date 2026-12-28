package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import org.springframework.data.util.Pair;
import org.springframework.http.HttpMethod;

import java.util.ArrayList;
import java.util.List;

public class ValidateCaChainReturnedPhase2Phase3 extends AbstractValidateCaChainReturned{
	@Override
	protected List<Pair<HttpMethod, String>> getEndpointRegexes() {
		List<Pair<HttpMethod, String>> endpointRegexes = new ArrayList<>();
		endpointRegexes.add(Pair.of(HttpMethod.POST, "^(https:\\/\\/)(.*?)(\\/open-banking\\/consents\\/v\\d+\\/consents)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/credit-cards-accounts\\/v\\d+\\/accounts)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/loans\\/v\\d+\\/contracts)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/credit-cards-accounts\\/v\\d+\\/accounts)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/customers\\/v\\d+\\/personal\\/identifications)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/financings\\/v\\d+\\/contracts)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/invoice-financings\\/v\\d+\\/contracts)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/resources\\/v\\d+\\/resources)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/unarranged-accounts-overdraft\\/v\\d+\\/contracts)$"));
		endpointRegexes.add(Pair.of(HttpMethod.POST, "^(https:\\/\\/)(.*?)(\\/open-banking\\/payments\\/v\\d+\\/consents)$"));
		endpointRegexes.add(Pair.of(HttpMethod.POST, "^(https:\\/\\/)(.*?)(\\/open-banking\\/payments\\/v\\d+\\/pix\\/payments)$"));
		endpointRegexes.add(Pair.of(HttpMethod.GET, "^(https:\\/\\/)(.*?)(\\/open-banking\\/customers\\/v\\d+\\/business\\/identifications)$"));
		return endpointRegexes;
	}

	@Override
	protected String getVersionRegex() {
		return "^([0-9].[0-9].[0-9])$";
	}
}
