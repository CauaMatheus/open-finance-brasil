package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("400 or 422")
public class EnsureResourceResponseCodeWas400or422 extends AbstractEnsureResourceResponseCode {

	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.BAD_REQUEST,HttpStatus.UNPROCESSABLE_ENTITY);
	}
}
