package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import net.openid.conformance.testmodule.Environment;

import java.util.EnumMap;

// Holds the SemanticValueProvider for each SemanticType. defaults() yields the standard OBB set;
// a builder may register a replacement or disable a type via its configureSemantics hook.
public final class SemanticValueRegistry {

	// When env.<this> is "true", the whole semantic-default pass is skipped.
	public static final String ENV_DISABLE_ALL_KEY = "semantic_defaults_disabled";

	private final EnumMap<SemanticType, SemanticValueProvider> providers = new EnumMap<>(SemanticType.class);

	public static SemanticValueRegistry defaults() {
		SemanticValueRegistry r = new SemanticValueRegistry();
		r.register(new CpfValueProvider());
		r.register(new CnpjValueProvider());
		r.register(new CpfCnpjValueProvider());
		r.register(new IspbValueProvider());
		r.register(new IbgeTownCodeValueProvider());
		r.register(new CurrencyValueProvider());
		r.register(new AmountValueProvider());
		return r;
	}

	public void register(SemanticValueProvider provider) {
		providers.put(provider.type(), provider);
	}

	public void disable(SemanticType type) {
		providers.remove(type);
	}

	public SemanticValueProvider get(SemanticType type) {
		return providers.get(type);
	}

	public boolean isGloballyDisabled(Environment env) {
		return env != null && "true".equalsIgnoreCase(env.getString(ENV_DISABLE_ALL_KEY));
	}
}
