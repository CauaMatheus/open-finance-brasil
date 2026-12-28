package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("201 or 422")
public class EnsureResourceResponseCodeWas201Or422 extends AbstractEnsureResourceResponseCode {
	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.CREATED,HttpStatus.UNPROCESSABLE_ENTITY);
	}
}
