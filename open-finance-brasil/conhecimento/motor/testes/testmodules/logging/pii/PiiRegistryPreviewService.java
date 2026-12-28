package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Op;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Operation;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryEntry.Type;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryReport.AffectedApi;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryReport.FormField;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryReport.Matcher;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Draft;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Submission;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Validates a draft without applying it and reports what one of its operations would change: the
 * census and form fields whose redaction flips, and in which direction. Validation errors are
 * returned, not thrown. Nothing is parsed here; the census is the registry's.
 */
public class PiiRegistryPreviewService {

	public record Preview(long version, List<String> errors, Impact impact) {
	}

	/** {@code direction} is redacts, exposes or none. {@code deepChange} is masks or unmasks when the deep flag changes, otherwise null. */
	public record Impact(String path, String newPath, String op, String type, String direction,
						 List<AffectedApi> affected, List<FormField> formFields, String deepChange) {
	}

	private record Diff(String direction, String deepChange, Predicate<String> affects) {
	}

	private final PiiRegistry registry;
	private final PiiRegistryWriteService writeService;

	public PiiRegistryPreviewService(PiiRegistry registry, PiiRegistryWriteService writeService) {
		this.registry = registry;
		this.writeService = writeService;
	}

	public Preview preview(List<Submission> operations, String focus) {
		Draft draft = writeService.validateDraft(operations);
		return new Preview(draft.version(), draft.errors(), impact(draft, focus));
	}

	private Impact impact(Draft draft, String focus) {
		// an operation that failed shape validation is not in the draft
		return draft.operations().stream()
			.filter(candidate -> candidate.path().equals(focus)).findFirst()
			.map(op -> impact(op, draft)).orElse(null);
	}

	private Impact impact(Operation op, Draft draft) {
		Matcher tentative = new Matcher(PiiSnapshot.of(draft.version() + 1, draft.tentative().values()));
		Diff diff = diff(op, draft, tentative);
		return new Impact(op.path(), op.newPath(), op.op().json(), op.type().json(), diff.direction(),
			PiiRegistryReport.affectedApis(registry.getCensus(), diff.affects()),
			PiiRegistryReport.catalogFields(diff.affects()), diff.deepChange());
	}

	/**
	 * The fields whose redaction the focused operation changes, given the rest of the batch. A rule
	 * operation is compared with the current state. An operation that changes the whitelist (adding,
	 * removing or moving an exemption, or converting between exemption and rule) is compared with
	 * the batch applied without it, because the rule it carves from may be part of the same batch.
	 */
	private static Diff diff(Operation op, Draft draft, Matcher tentative) {
		String focus = op.path();
		boolean whitelist = op.type() == Type.WHITELIST;
		boolean crossing = op.op() == Op.EDIT && (op.was().type() == Type.WHITELIST) != whitelist;
		// a case-only move broadens both ways and changes no coverage
		boolean broadening = op.newPath() != null && PiiRegistryWriteService.broadens(focus, op.newPath());
		boolean narrowing = op.newPath() != null && PiiRegistryWriteService.broadens(op.newPath(), focus);
		boolean moving = broadening != narrowing;
		if ((whitelist && op.op() != Op.EDIT) || crossing || (whitelist && moving)) {
			// paths are unique within a batch
			List<Operation> others = draft.operations().stream()
				.filter(other -> !other.path().equals(focus)).toList();
			Matcher baseline = new Matcher(PiiSnapshot.of(draft.version(),
				PiiRegistryWriteService.tentativeState(draft.existing(), others).values()));
			// an exemption appearing or widening exposes; one disappearing or narrowing redacts
			boolean exposes;
			if (crossing) {
				exposes = whitelist;
			} else if (moving) {
				exposes = broadening;
			} else {
				exposes = op.op() != Op.REMOVE;
			}
			return exposes
				? new Diff("exposes", null, field -> baseline.rulePath(field) != null
					&& tentative.rulePath(field) == null)
				: new Diff("redacts", null, field -> baseline.rulePath(field) == null
					&& tentative.rulePath(field) != null);
		}
		Matcher current = new Matcher(PiiSnapshot.of(draft.version(), draft.existing().values()));
		boolean flip = op.was() != null && op.was().deep() != op.deep();
		String deepChange = null;
		if (flip) {
			deepChange = op.deep() ? "masks" : "unmasks";
		}
		String match = Optional.ofNullable(op.newPath()).orElse(focus);
		if (op.op() == Op.EDIT && !moving) {
			// same side of the boundary: coverage is unchanged; a deep flip shows the fields whose values it masks/unmasks
			return new Diff("none", deepChange, field -> flip && match.equals(tentative.rulePath(field)));
		}
		return op.op() == Op.ADD || broadening
			? new Diff("redacts", deepChange, field -> current.rulePath(field) == null
				&& match.equals(tentative.rulePath(field)))
			: new Diff("exposes", deepChange, field -> focus.equals(current.rulePath(field))
				&& tentative.rulePath(field) == null);
	}
}
