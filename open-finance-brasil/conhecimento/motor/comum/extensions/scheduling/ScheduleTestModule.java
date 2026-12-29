package net.openid.conformance.extensions.scheduling;

import net.openid.conformance.testmodule.AbstractTestModule;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface ScheduleTestModule {

	int WAIT_VALUE_NOT_SET = -1;

	Class<? extends AbstractTestModule> targetTestModule();

	EnumScheduleGroup scheduleGroup() default EnumScheduleGroup.NO_GROUP;

	int maxSelfSchedules() default 0;

	String selfScheduleDescription() default "";

	int waitTimeMs() default WAIT_VALUE_NOT_SET;

	int maxAttempts() default WAIT_VALUE_NOT_SET;
}
