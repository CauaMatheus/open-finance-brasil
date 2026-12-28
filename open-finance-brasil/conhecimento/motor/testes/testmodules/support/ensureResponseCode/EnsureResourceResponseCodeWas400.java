package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("400")
public class EnsureResourceResponseCodeWas400 extends AbstractEnsureResourceResponseCode{

	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.BAD_REQUEST);
	}

}
