package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import org.springframework.http.HttpStatus;

import java.util.List;

@ExpectedHttpStatus("200 or 406")
public class EnsureResourceResponseCodeWas200or406 extends AbstractEnsureResourceResponseCode {

	@Override
	protected List<HttpStatus> getExpectedStatus() {
		return List.of(HttpStatus.OK,HttpStatus.NOT_ACCEPTABLE);
	}

}
