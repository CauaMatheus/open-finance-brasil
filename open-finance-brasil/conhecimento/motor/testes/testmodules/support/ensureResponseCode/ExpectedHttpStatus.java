package net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Retention(RUNTIME)
@Target(TYPE)
public @interface ExpectedHttpStatus {
	String value();
}
