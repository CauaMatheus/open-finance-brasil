package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.scheduling.TestModuleSchedulingService;
import net.openid.conformance.testmodule.Environment;

public class CancelSchedule extends AbstractCondition {


	@Override
	public final Environment evaluate(Environment env) {
		TestModuleSchedulingService service = getSchedulingService();
		service.cancelSchedule(getTestId());
		return env;
	}


	private TestModuleSchedulingService getSchedulingService() {
		return SpringContext.getBean(TestModuleSchedulingService.class);
	}
}
