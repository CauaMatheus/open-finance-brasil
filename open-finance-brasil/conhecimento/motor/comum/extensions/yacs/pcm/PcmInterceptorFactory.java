package net.openid.conformance.extensions.yacs.pcm;

import net.openid.conformance.testmodule.Environment;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;

public class PcmInterceptorFactory {

	private static final PcmStrategy NO_OP_STRATEGY = (env, testId) -> null;

	private static PcmInterceptorFactory INSTANCE = new PcmInterceptorFactory();
	private PcmStrategy strategy = NO_OP_STRATEGY;

	public static PcmInterceptorFactory getInstance() {
		return INSTANCE;
	}

	public void registerInterceptors(HttpClientBuilder builder, Environment env, String testId) {
		PcmEventEmitter emitter = strategy.interceptorFor(env, testId);
		if (emitter != null) {
			builder.addExecInterceptorFirst("pcm-timeout-event", new PcmRequestExecInterceptor(emitter));
		}
	}

	public void setStrategy(PcmStrategy strategy) {
		this.strategy = strategy;
	}

	public void reset() {
		this.strategy = NO_OP_STRATEGY;
	}

	@FunctionalInterface
	public interface PcmStrategy {

		PcmEventEmitter interceptorFor(Environment env, String testId);

	}

}
