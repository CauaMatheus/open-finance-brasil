package net.openid.conformance.extensions.yacs.pcm.additionalInfo;

/**
 * Answers "does this additionalInfo field apply to this exchange?" before extraction runs.
 * {@link Result#APPLIES} means extract as usual; {@link Result#SKIP} means the field does not
 * apply and is omitted; {@link Result#UNDECIDABLE} means the evidence could not be read. Only a
 * trusted SKIP suppresses a field — when we can't tell, we try anyway, so a failure surfaces as
 * {@code ""} plus a recorded issue instead of silently vanishing. Preconditions never mutate
 * state; a thrown precondition is treated as UNDECIDABLE.
 */
@FunctionalInterface
public interface Precondition {

	Result evaluate();

	enum Result {
		APPLIES,
		SKIP,
		UNDECIDABLE
	}

	Precondition ALWAYS = () -> Result.APPLIES;

	static Precondition allOf(Precondition... preconditions) {
		return () -> {
			Result combined = Result.APPLIES;
			for (Precondition precondition : preconditions) {
				Result r = precondition.evaluate();
				if (r == Result.SKIP) {
					return Result.SKIP;
				}
				if (r == Result.UNDECIDABLE) {
					combined = Result.UNDECIDABLE;
				}
			}
			return combined;
		};
	}
}
