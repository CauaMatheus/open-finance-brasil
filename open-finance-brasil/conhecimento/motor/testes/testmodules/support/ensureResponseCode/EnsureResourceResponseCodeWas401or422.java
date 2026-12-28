package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("401 or 422")
public class EnsureResourceResponseCodeWas401or422 extends AbstractEnsureResourceResponseCode {

	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.UNAUTHORIZED, HttpStatus.UNPROCESSABLE_ENTITY);
	}

}
