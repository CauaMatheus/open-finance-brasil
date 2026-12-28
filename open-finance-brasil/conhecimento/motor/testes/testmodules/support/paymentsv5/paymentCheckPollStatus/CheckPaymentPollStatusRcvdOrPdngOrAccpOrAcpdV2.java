package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.paymentCheckPollStatus;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AbstractCheckPaymentPollStatus;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.enums.PaymentStatusEnumV2;

import java.util.List;

public class CheckPaymentPollStatusRcvdOrPdngOrAccpOrAcpdV2 extends AbstractCheckPaymentPollStatus {

	@Override
	protected List<String> getExpectedStatuses() {
		return List.of(
			PaymentStatusEnumV2.RCVD.toString(),
			PaymentStatusEnumV2.PDNG.toString(),
			PaymentStatusEnumV2.ACCP.toString(),
			PaymentStatusEnumV2.ACPD.toString()
		);
	}
}