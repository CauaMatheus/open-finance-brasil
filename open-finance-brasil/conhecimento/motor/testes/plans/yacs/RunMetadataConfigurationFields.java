package net.openid.conformance.openbanking_brasil.plans.yacs;

/**
 * Configuration field keys for the operator-entered run metadata (execution type, cycle and service
 * desk ticket) shown on manual FVP test plans. These are appended, together with the brand,
 * authorisation server id and segment, to the structured run description written on each manual run.
 *
 * <p>Declared as compile-time constants so they can be referenced from {@code @PublishTestPlan}
 * {@code configurationFields} arrays without repeating the literal strings.
 */
public final class RunMetadataConfigurationFields {

	private RunMetadataConfigurationFields() {
	}

	public static final String TYPE = "runMetadata.type";
	public static final String CYCLE = "runMetadata.cycle";
	public static final String SD_TICKET = "runMetadata.sdTicket";
}
