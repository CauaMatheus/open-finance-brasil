package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("422")
public class EnsureConsentResponseCodeWas422 extends AbstractEnsureConsentResponseCode {

	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.UNPROCESSABLE_ENTITY);
	}
}
