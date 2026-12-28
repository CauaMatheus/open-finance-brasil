package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("401 or 403")
public class EnsureConsentResponseCodeWas401Or403 extends AbstractEnsureConsentResponseCode {

	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.UNAUTHORIZED, HttpStatus.FORBIDDEN);
	}

}
