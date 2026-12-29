package net.openid.conformance.extensions.scheduling;

public enum EnumScheduleGroup {

    NO_GROUP("no-group"),
	AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_V2("automatic-payments_api_automatic-pix-scheduling-v2"),
    AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_RETRY_V2("automatic-payments_api_automatic-pix-scheduling-retry-v2"),
	AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_SUCCESSFUL_RETRY_V2("automatic-payments_api_automatic-pix-scheduling-successful-retry-v2"),
    AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING("automatic-payments_api_automatic-pix-scheduling"),
    AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_RETRY("automatic-payments_api_automatic-pix-scheduling-retry"),
    AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_SUCCESSFUL_RETRY("automatic-payments_api_automatic-pix-scheduling-successful-retry"),
	PAYMENTS_API_SCHEDULED_PIX_VERIFICATION("payments_api_scheduled-pix-verification"),
	CREDIT_PORTABILITY_API_ACCEPTED_SETTLEMENT("credit-portability_api_accepted_settlement"),
	CREDIT_PORTABILITY_WITH_WARRANTY_API_ACCEPTED_SETTLEMENT("credit-portability-with_warranty_api_accepted_settlement"),
	ENROLLMENTS_API_PAYMENTS_SCHEDULED_PIX_VERIFICATION("enrollments_api_payments_scheduled-pix-verification"),
	ENROLLMENTS_API_AUTOMATIC_PIX_SCHEDULING("enrollments_api_automatic-pix-scheduling"),
	ENROLLMENTS_API_AUTOMATIC_PIX_LIMITS_AFTER_EDITION("enrollments_api_automatic-pix-limits-after-edition");

    private final String value;

    EnumScheduleGroup(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
