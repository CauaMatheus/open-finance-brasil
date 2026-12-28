package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("403")
public class EnsureConsentResponseCodeWas403 extends AbstractEnsureConsentResponseCode
{
	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.FORBIDDEN);
	}
}
