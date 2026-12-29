package net.openid.conformance.extensions.yacs.pcm;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mongodb.MongoSocketException;
import com.nimbusds.jwt.JWT;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.JWTParser;
import net.openid.conformance.extensions.yacs.EndpointDecorationService;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.PcmExchange;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.SafeJson;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.fields.PaymentFields;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.BaseHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.accounts.GetAccountsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.GetRecurringConsentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.GetRecurringPaymentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.GetRecurringPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.PatchRecurringConsentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.PatchRecurringPaymentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.PostRecurringConsentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.PostRecurringPaymentRetryHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.automaticPayments.PostRecurringPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.bankFixedIncomes.GetBankFixedIncomesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents.DeleteConsentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents.GetConsentsExtensionHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents.GetConsentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents.PostConsentsExtendsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.consents.PostConsentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.creditCardsAccounts.GetCreditCardAccountsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.creditFixedIncomes.GetCreditFixedIncomesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.customers.GetCustomersHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.exchanges.GetExchangesEventsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.exchanges.GetExchangesOperationHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.exchanges.GetExchangesOperationsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.financings.GetFinancingsContractHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.financings.GetFinancingsContractsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.financings.GetFinancingsPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.financings.GetFinancingsScheduledInstallmentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.financings.GetFinancingsWarrantiesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.funds.GetFundsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.invoiceFinancings.GetInvoiceFinancingsContractHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.invoiceFinancings.GetInvoiceFinancingsContractsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.invoiceFinancings.GetInvoiceFinancingsPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.invoiceFinancings.GetInvoiceFinancingsScheduledInstallmentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.invoiceFinancings.GetInvoiceFinancingsWarrantiesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.loans.GetLoansContractHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.loans.GetLoansContractsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.loans.GetLoansPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.loans.GetLoansScheduledInstallmentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.loans.GetLoansWarrantiesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.GetEnrollmentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PatchEnrollmentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostConsentsAuthoriseHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostEnrollmentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostFidoRegistrationHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostRecurringConsentsAuthoriseHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostFidoRegistrationOptionsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostFidoSignOptionsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.nrj.PostRiskSignalsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.paymentConsents.GetPaymentConsentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.paymentConsents.PatchPaymentConsentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.paymentConsents.PostPaymentConsentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments.GetPixPaymentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments.PatchPixPaymentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments.PatchPixPaymentsByConsentHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.pixPayments.PostPixPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.resources.GetResourcesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.security.PostRegisterHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.security.PostTokenHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.security.PutRegisterHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.treasureTitles.GetTreasureTitlesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.unarrangedAccountsOverdraft.GetUnarrangedAccountsOverdraftContractHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.unarrangedAccountsOverdraft.GetUnarrangedAccountsOverdraftContractsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.unarrangedAccountsOverdraft.GetUnarrangedAccountsOverdraftPaymentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.unarrangedAccountsOverdraft.GetUnarrangedAccountsOverdraftScheduledInstallmentsHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.unarrangedAccountsOverdraft.GetUnarrangedAccountsOverdraftWarrantiesHandler;
import net.openid.conformance.extensions.yacs.pcm.additionalInfo.handlers.variableIncomes.GetVariableIncomesHandler;
import net.openid.conformance.fapi1advancedfinal.AbstractFAPI1AdvancedFinalBrazilDCR;
import net.openid.conformance.info.TestInfo;
import net.openid.conformance.info.TestInfoRepository;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.ui.ServerInfoTemplate;
import net.openid.conformance.util.JsonUtils;
import org.apache.hc.client5.http.protocol.HttpClientContext;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpMessage;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.asn1.x500.style.IETFUtils;
import org.bouncycastle.openssl.jcajce.JcaPEMWriter;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.data.mongodb.UncategorizedMongoDbException;

import javax.net.ssl.SSLSession;
import javax.security.auth.x500.X500Principal;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;


public class PcmEventEmitter {

	private static final Logger LOG = LoggerFactory.getLogger(PcmEventEmitter.class);
	private static final String PCM_ROLE = "CLIENT";
	private static final int SAVE_RETRY_MAX_ATTEMPTS = 3;
	private static final long SAVE_RETRY_DELAY_MS = 1000;

	private final TestInfoRepository testInfoRepository;
	private final PcmRepository repository;
	private final Environment env;
	private final String testId;
	private final JsonObject oidcDiscoveryDoc;
	private final String discoveryUrl;
	private final EndpointDecorationService endpointDecorationService;
	private List<TrackedConsent> myConsents;
	private Set<String> urlsToIgnore = new HashSet<>();

	private final List<BaseHandler> handlers;
	private final CreditPortabilityDecorator creditPortabilityDecorator = new CreditPortabilityDecorator();
	private final PcmTestLogger pcmTestLogger;

	public PcmEventEmitter(
		TestInfoRepository testInfoRepository,
		PcmRepository repository,
		EndpointDecorationService endpointDecorationService,
		ConsentTracker consentTracker,
		Environment env,
		String testId,
		ServerInfoTemplate serverInfoTemplate,
		String pcmTokenIdPepper,
		PcmTestLogger pcmTestLogger
	) {
		this.testInfoRepository = testInfoRepository;
		this.repository = repository;
		this.pcmTestLogger = pcmTestLogger;
		this.env = env;
		this.discoveryUrl = env.getString("config", "server.discoveryUrl");
		urlsToIgnore.add(discoveryUrl);
		oidcDiscoveryDoc = env.getObject("server");
		inferUrlsToIgnore(oidcDiscoveryDoc);
		this.testId = testId;
		myConsents = consentTracker.getConsentsForTest(testId);
		this.endpointDecorationService = endpointDecorationService;

		this.handlers = List.of(
			new GetEnrollmentHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PatchEnrollmentHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostConsentsAuthoriseHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostRecurringConsentsAuthoriseHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostEnrollmentsHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostFidoRegistrationHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostFidoRegistrationOptionsHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostFidoSignOptionsHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostRiskSignalsHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostRecurringConsentsHandler(serverInfoTemplate, env, pcmTokenIdPepper),
			new PostRecurringPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PostRecurringPaymentRetryHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetRecurringConsentHandler(serverInfoTemplate, pcmTokenIdPepper),
			new GetRecurringPaymentHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetRecurringPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PatchRecurringConsentHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PatchRecurringPaymentHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetExchangesOperationsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetExchangesOperationHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetExchangesEventsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetFinancingsContractsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetFinancingsContractHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetFinancingsPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetFinancingsScheduledInstallmentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetFinancingsWarrantiesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetInvoiceFinancingsContractsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetInvoiceFinancingsContractHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetInvoiceFinancingsPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetInvoiceFinancingsScheduledInstallmentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetInvoiceFinancingsWarrantiesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetLoansContractsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetLoansContractHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetLoansPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetLoansScheduledInstallmentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetLoansWarrantiesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetUnarrangedAccountsOverdraftContractsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetUnarrangedAccountsOverdraftContractHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetUnarrangedAccountsOverdraftPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetUnarrangedAccountsOverdraftScheduledInstallmentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetUnarrangedAccountsOverdraftWarrantiesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetConsentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PostConsentsHandler(serverInfoTemplate, myConsents, testId, pcmTokenIdPepper),
			new DeleteConsentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetConsentsExtensionHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostConsentsExtendsHandler(serverInfoTemplate, pcmTokenIdPepper),
			new GetAccountsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetCreditCardAccountsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetCustomersHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetResourcesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetBankFixedIncomesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetCreditFixedIncomesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetVariableIncomesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetTreasureTitlesHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetFundsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PostPixPaymentsHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new GetPixPaymentHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PatchPixPaymentHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PatchPixPaymentsByConsentHandler(serverInfoTemplate, myConsents, pcmTokenIdPepper),
			new PostPaymentConsentsHandler(serverInfoTemplate, pcmTokenIdPepper, env),
			new GetPaymentConsentHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PatchPaymentConsentHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PostTokenHandler(serverInfoTemplate, pcmTokenIdPepper, env),
			new PostRegisterHandler(serverInfoTemplate, pcmTokenIdPepper),
			new PutRegisterHandler(serverInfoTemplate, pcmTokenIdPepper)
		);

	}

	private void inferUrlsToIgnore(JsonObject oidcDiscoveryDoc) {
		if(oidcDiscoveryDoc == null) {
			return;
		}
		String jwksUri = OIDFJSON.getString(oidcDiscoveryDoc.get("jwks_uri"));
		urlsToIgnore.add(jwksUri);
	}

	/** Request may be full URL or path-only; discovery is full URL. Compare by path when URL match fails. */
	private static String pathOf(String urlOrPath) {
		if (urlOrPath == null || urlOrPath.isEmpty()) {
			return urlOrPath;
		}
		if (urlOrPath.startsWith("http://") || urlOrPath.startsWith("https://")) {
			try {
				return URI.create(urlOrPath).getPath();
			} catch (Exception e) {
				return urlOrPath;
			}
		}
		return urlOrPath.startsWith("/") ? urlOrPath : "/" + urlOrPath;
	}

	private String normalizeSecurityEndpoint(String url, String originalEndpoint) {
		if (oidcDiscoveryDoc != null) {
			JsonObject mtls = (oidcDiscoveryDoc.has("mtls_endpoint_aliases") && oidcDiscoveryDoc.get("mtls_endpoint_aliases").isJsonObject())
				? oidcDiscoveryDoc.getAsJsonObject("mtls_endpoint_aliases") : null;

			String reqPath = pathOf(url);

			for (JsonObject doc : new JsonObject[] { oidcDiscoveryDoc, mtls }) {
				if (doc == null || !doc.has("token_endpoint")) {
					continue;
				}
				String tokenUrl = OIDFJSON.getString(doc.get("token_endpoint"));
				if (url.equals(tokenUrl) || reqPath.equals(pathOf(tokenUrl))) {
					return "/token";
				}
			}

			for (JsonObject doc : new JsonObject[] { oidcDiscoveryDoc, mtls }) {
				if (doc == null || !doc.has("pushed_authorization_request_endpoint")) {
					continue;
				}
				String parUrl = OIDFJSON.getString(doc.get("pushed_authorization_request_endpoint"));
				if (url.equals(parUrl) || reqPath.equals(pathOf(parUrl))) {
					return "/pushed-authorization-request";
				}
			}

			for (JsonObject doc : new JsonObject[] { oidcDiscoveryDoc, mtls }) {
				if (doc == null || !doc.has("registration_endpoint")) {
					continue;
				}
				String r = OIDFJSON.getString(doc.get("registration_endpoint"));
				String base = r != null && r.endsWith("/") ? r.substring(0, r.length() - 1) : r;
				if (base == null) {
					continue;
				}
				if (url.equals(base) || url.equals(base + "/")) {
					return "/register";
				}
				if (url.startsWith(base + "/") && url.indexOf('/', base.length() + 1) < 0) {
					return "/register/{clientId}";
				}
				String basePath = pathOf(base);
				if (basePath != null && (reqPath.equals(basePath) || reqPath.equals(basePath + "/"))) {
					return "/register";
				}
				if (basePath != null && reqPath.startsWith(basePath + "/") && reqPath.indexOf('/', basePath.length() + 1) < 0) {
					return "/register/{clientId}";
				}
			}
		}

		// Path fallback when discovery absent or no match (e.g. path-only request, different host)
		String p = pathOf(url);
		if (p != null) {
			if (p.endsWith("/token") || p.endsWith("/ext/token") || p.contains("token.oauth2")) {
				return "/token";
			}
			if (p.contains("par/request") || p.contains("par.oauth2") || p.contains("pushed-authorization")) {
				return "/pushed-authorization-request";
			}
			int dcr = p.indexOf("clients-registrations/openid-connect");
			if (dcr >= 0) {
				String after = p.substring(dcr + "clients-registrations/openid-connect".length()).replaceFirst("^/", "");
				if (after.isEmpty()) {
					return "/register";
				}
				if (!after.contains("/")) {
					return "/register/{clientId}";
				}
			}
		}
		return originalEndpoint;
	}

	public boolean isIgnorable(ClassicHttpRequest request, ClassicHttpResponse response) throws URISyntaxException {
		URI uri = request.getUri();
		return isIgnorable(uri, uri.toString(), resolveFapiInteractionId(request, response));
	}

	public void processExchange(ClassicHttpRequest request, ClassicHttpResponse response, String responseBody,
			HttpClientContext clientContext, Instant requestStart, Instant responseReceived) {
		try {
			intProcess(request, response, responseBody, clientContext, requestStart, responseReceived);
		} catch (Exception e) {
			String fapiId = null;
			String testModuleName = null;
			try {
				fapiId = resolveFapiInteractionId(request, response);
				testModuleName = testInfoRepository.findById(testId).map(TestInfo::getTestName).orElse(null);
			} catch (Exception ignored) { }
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, testModuleName, null, null, fapiId,
				"event not created: " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
		}
	}

	private String resolveFapiInteractionId(ClassicHttpRequest request, ClassicHttpResponse response) {
		return FapiInteractionIds.of(request, response).resolved();
	}

	private record FapiInteractionIds(String sent, String received) {

		static FapiInteractionIds of(ClassicHttpRequest request, ClassicHttpResponse response) {
			return new FapiInteractionIds(headerValue(request), headerValue(response));
		}

		private static String headerValue(HttpMessage message) {
			return Optional.ofNullable(message.getFirstHeader("x-fapi-interaction-id"))
				.map(Header::getValue)
				.orElse(null);
		}

		String resolved() {
			return PcmClient.isValidFapiInteractionId(sent) ? sent : received;
		}

		Optional<String> mismatchedReceived() {
			return Optional.ofNullable(received)
				.filter(value -> PcmClient.isValidFapiInteractionId(sent) && PcmClient.isValidFapiInteractionId(value))
				.filter(value -> !value.equalsIgnoreCase(sent));
		}
	}

	private void intProcess(ClassicHttpRequest originalRequest, ClassicHttpResponse originalResponse, String responseBody,
			HttpClientContext clientContext, Instant processStart, Instant responseReceived) throws URISyntaxException {

		URI uri = originalRequest.getUri();
		String url = uri.toString();
		String httpMethod = originalRequest.getMethod();
		FapiInteractionIds fapiInteractionIds = FapiInteractionIds.of(originalRequest, originalResponse);
		String fapiInteractionId = fapiInteractionIds.resolved();

		LOG.info("PCM processing response: fapiInteractionId={} method={} uri={}", fapiInteractionId, httpMethod, url);
		if (isIgnorable(uri, url, fapiInteractionId)) {
			return;
		}

		// saving testModuleName for debugging purposes -- not sent on actual report
		Optional<TestInfo> testInfo = findTestInfo(httpMethod, fapiInteractionId);
		String testModuleName = testInfo.map(TestInfo::getTestName).orElse(null);

		long duration = responseReceived.toEpochMilli() - processStart.toEpochMilli();

		ParticipantIdentifiers clientIdentifiers = new ParticipantIdentifiers();
		List<String> buildIssues = new ArrayList<>();

		String endpointUriPrefix = uri.getScheme() + "://" + uri.getHost();
		String endpoint = endpointDecorationService.decorateEndpoint(uri.getPath());
		endpoint = normalizeSecurityEndpoint(url, endpoint);

		LOG.info("PCM: extracting identifiers; fapiInteractionId={} endpoint={} prefix={}", fapiInteractionId, endpoint, endpointUriPrefix);

		String identifierDegradation = extractClientIdentifiers(clientContext, clientIdentifiers);
		if (identifierDegradation != null) {
			LOG.warn(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, testModuleName, endpoint, httpMethod, fapiInteractionId,
				"client identifiers degraded (event still created): " + identifierDegradation
					+ "; falling back to the configured mTLS certificate"));
			if (clientIdentifiers.getOrganizationId() == null && clientIdentifiers.getSoftwareStatementId() == null) {
				buildIssues.add("The client certificate could not be read for this call, so clientOrgId and clientSSId may be missing from the PCM report");
			}
		}

		int statusCode = originalResponse.getCode();

		String clientSSId = clientIdentifiers.getSoftwareStatementId();
		String clientOrgId = clientIdentifiers.getOrganizationId();
		String serverOrgId = getServerOrgId();

		JsonObject additionalInfo = new JsonObject();
		try {
			// additionalInfo is passed in so fields built before an unexpected failure survive
			generateAdditionalInfo(additionalInfo, buildIssues, endpoint, httpMethod, responseBody, statusCode, originalRequest, fapiInteractionId, testModuleName);
		} catch (Exception e) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, testModuleName, endpoint, httpMethod, fapiInteractionId,
				"additional info generation failed (event still created): " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			buildIssues.add("The response could not be fully processed, so some PCM report fields may be missing or incomplete");
		}

		Optional<String> mismatchedReceived = fapiInteractionIds.mismatchedReceived();
		if (mismatchedReceived.isPresent()) {
			LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_UNEXPECTED_FORMAT, testModuleName, endpoint, httpMethod, fapiInteractionId,
				"response x-fapi-interaction-id " + mismatchedReceived.get() + " does not match the request x-fapi-interaction-id; the report uses the request value"));
			buildIssues.add("Response x-fapi-interaction-id (" + mismatchedReceived.get()
				+ ") does not match the request x-fapi-interaction-id (" + fapiInteractionId
				+ "); the PCM report uses the request value");
		}

		PcmEvent pcmEvent = new PcmEvent(statusCode, httpMethod, endpointUriPrefix, fapiInteractionId,
			endpoint, clientSSId, clientOrgId, serverOrgId, duration, PCM_ROLE, additionalInfo, testModuleName);

		if (creditPortabilityDecorator.supports(endpoint)) {
			try {
				creditPortabilityDecorator.decorate(pcmEvent, endpoint, httpMethod, url, statusCode, responseBody, env);
			} catch (Exception e) {
				LOG.error(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, testModuleName, endpoint, httpMethod, fapiInteractionId,
					"credit portability decoration failed (event still created): " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
				buildIssues.add("Credit portability details could not be extracted from the response, so some PCM report fields may be missing");
			}
		}

		PcmEvent savedPcmEvent;
		try {
			savedPcmEvent = saveWithRetry(pcmEvent, "save PCM event fapiInteractionId=" + fapiInteractionId);
		} catch (Exception e) {
			LOG.error(PcmLog.format(PcmLog.Reason.FVP_SAVE_FAILURE, testModuleName, endpoint, httpMethod, fapiInteractionId,
				"PCM event created but failed to save: " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			return;
		}
		LOG.info("PCM Event saved to the repository: fapiInteractionId={} reportId={} event={}",

			savedPcmEvent.getFapiInteractionId(), savedPcmEvent.getReportId(), savedPcmEvent);

		logReportConstructed(testInfo, savedPcmEvent, buildIssues);
	}

	private Optional<TestInfo> findTestInfo(String httpMethod, String fapiInteractionId) {
		try {
			return withRetry("find test info fapiInteractionId=" + fapiInteractionId,
				() -> testInfoRepository.findById(testId));
		} catch (Exception e) {
			LOG.warn(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, null, null, httpMethod, fapiInteractionId,
				"test info lookup failed (event still created): " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
			return Optional.empty();
		}
	}

	private void logReportConstructed(Optional<TestInfo> testInfo, PcmEvent savedPcmEvent, List<String> buildIssues) {
		Map<String, String> testOwner = testInfo.map(TestInfo::getOwner).orElse(Map.of());
		withRetry("append PCM report to the test log fapiInteractionId=" + savedPcmEvent.getFapiInteractionId(), () -> {
			pcmTestLogger.logReportConstructed(testId, testOwner, savedPcmEvent, buildIssues);
			return null;
		});
	}

	private PcmEvent saveWithRetry(PcmEvent pcmEvent, String description) {
		if (pcmEvent.getId() == null) {
			pcmEvent.setId(new ObjectId().toHexString());
		}
		return withRetry(description, () -> repository.save(pcmEvent));
	}

	private <T> T withRetry(String description, Supplier<T> action) {
		boolean interrupted = Thread.interrupted();
		try {
			RuntimeException lastException = null;
			for (int attempt = 1; attempt <= SAVE_RETRY_MAX_ATTEMPTS; attempt++) {
				try {
					return action.get();
				} catch (RuntimeException e) {
					if (!isRetryableStoreFailure(e)) {
						throw e;
					}
					if (Thread.interrupted()) {
						interrupted = true;
					}
					lastException = e;
					LOG.warn("Attempt {}/{} failed for {}: {}", attempt, SAVE_RETRY_MAX_ATTEMPTS, description, e.getMessage());
					if (attempt < SAVE_RETRY_MAX_ATTEMPTS) {
						try {
							Thread.sleep(SAVE_RETRY_DELAY_MS);
						} catch (InterruptedException ie) {
							interrupted = true;
						}
					}
				}
			}
			throw lastException;
		} finally {
			if (interrupted) {
				Thread.currentThread().interrupt();
			}
		}
	}

	private static boolean isRetryableStoreFailure(RuntimeException e) {
		return e instanceof TransientDataAccessException
			|| e instanceof UncategorizedMongoDbException
			|| (e instanceof DataAccessResourceFailureException && e.getCause() instanceof MongoSocketException);
	}

	private String extractClientIdentifiers(HttpClientContext clientContext, ParticipantIdentifiers clientIdentifiers) {
		SSLSession sslSession = clientContext.getSSLSession();
		String degradation = null;
		if (sslSession == null) {
			degradation = "no TLS session on the client context";
		} else if (!sslSession.isValid()) {
			degradation = "TLS session already invalidated";
		}

		Certificate[] localCertificates = sslSession != null ? sslSession.getLocalCertificates() : null;
		if (localCertificates != null && localCertificates.length > 0) {
			extractIdentifiers((X509Certificate) localCertificates[0], clientIdentifiers);
			return null;
		}

		extractIdentifiersFromConfiguredClientCertificate(clientIdentifiers);
		return degradation != null ? degradation : "TLS session carried no client certificate";
	}

	private boolean isIgnorable(URI uri, String url, String fapiInteractionId) {
		if (urlsToIgnore.contains(url)) {
			LOG.debug("Skipping PCM event - URL is in ignore list: fapiInteractionId={} url={}", fapiInteractionId, url);
			return true;
		}
		if (uri.getHost() != null && uri.getHost().contains("directory")) {
			LOG.debug("Skipping PCM event - directory host: fapiInteractionId={} host={}", fapiInteractionId, uri.getHost());
			return true;
		}
		return false;
	}

	public boolean expectsTlsRejection() {
		return Boolean.TRUE.equals(env.getBoolean(AbstractFAPI1AdvancedFinalBrazilDCR.TLS_REJECTION_EXPECTED));
	}

	public void emitTimeoutEvent(ClassicHttpRequest request, HttpClientContext context, Instant requestStart) {
		try {
			URI uri = request.getUri();
			String url = uri.toString();
			String fapiInteractionId = Optional.ofNullable(request.getFirstHeader("x-fapi-interaction-id"))
				.map(Header::getValue)
				.orElse(null);

			if (isIgnorable(uri, url, fapiInteractionId)) {
				return;
			}

			ParticipantIdentifiers clientIdentifiers = new ParticipantIdentifiers();
			extractClientIdentifiers(context, clientIdentifiers);

			String endpointUriPrefix = uri.getScheme() + "://" + uri.getHost();
			String endpoint = normalizeSecurityEndpoint(url, endpointDecorationService.decorateEndpoint(uri.getPath()));
			long duration = Instant.now().toEpochMilli() - requestStart.toEpochMilli();
			Optional<TestInfo> testInfo = findTestInfo(request.getMethod(), fapiInteractionId);
			String testModuleName = testInfo.map(TestInfo::getTestName).orElse(null);

			List<String> buildIssues = new ArrayList<>();
			JsonObject additionalInfo = new JsonObject();
			try {
				generateAdditionalInfo(additionalInfo, buildIssues, endpoint, request.getMethod(), "", 408, request, fapiInteractionId, testModuleName);
			} catch (Exception e) {
				LOG.error(PcmLog.format(PcmLog.Reason.FVP_INTERNAL_ERROR, testModuleName, endpoint, request.getMethod(), fapiInteractionId,
					"additional info generation failed for timeout event (event still created): " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
				buildIssues.add("The timed-out request could not be fully processed, so some PCM report fields may be missing or incomplete");
			}

			PcmEvent pcmEvent = new PcmEvent(408, request.getMethod(), endpointUriPrefix, fapiInteractionId,
				endpoint, clientIdentifiers.getSoftwareStatementId(), clientIdentifiers.getOrganizationId(),
				getServerOrgId(), duration, PCM_ROLE, additionalInfo, testModuleName);

			PcmEvent savedPcmEvent;
			try {
				savedPcmEvent = saveWithRetry(pcmEvent, "save PCM timeout event fapiInteractionId=" + fapiInteractionId);
			} catch (Exception e) {
				LOG.error(PcmLog.format(PcmLog.Reason.FVP_SAVE_FAILURE, testModuleName, endpoint, request.getMethod(), fapiInteractionId,
					"PCM timeout event created but failed to save: " + e.getClass().getSimpleName() + ": " + e.getMessage()), e);
				return;
			}
			LOG.info("PCM timeout event saved to the repository: fapiInteractionId={} reportId={} event={}",
				savedPcmEvent.getFapiInteractionId(), savedPcmEvent.getReportId(), savedPcmEvent);

			logReportConstructed(testInfo, savedPcmEvent, buildIssues);
		} catch (Exception e) {
			LOG.error("PCM: not creating timeout event due to error; message={}; cause={}; type={}",
				e.getMessage(), e.getCause(), e.getClass().getSimpleName(), e);
		}
	}

	private void extractIdentifiersFromConfiguredClientCertificate(ParticipantIdentifiers clientIdentifiers) {
		try {
			String clientCertBase64 = env.getString("mutual_tls_authentication", "cert");
			if (clientCertBase64 == null) {
				return;
			}
			byte[] certBytes = Base64.getDecoder().decode(clientCertBase64);
			CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
			X509Certificate certificate = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(certBytes));
			extractIdentifiers(certificate, clientIdentifiers);
		} catch (Exception e) {
			LOG.error("PCM: unable to derive client identifiers from configured mTLS certificate; message={}", e.getMessage(), e);
		}
	}

	private String getServerOrgId() {
		return Optional.ofNullable(env.getElementFromObject("config", "resource.brazilOrganizationId"))
			.map(OIDFJSON::getString)
			.orElse(null);
	}

	private void generateAdditionalInfo(JsonObject additionalInfo, List<String> buildIssues, String decoratedEndpoint, String method, String response, int statusCode, ClassicHttpRequest request, String fapiInteractionId, String testModuleName) throws Exception {
		LOG.info("Starting additional info generation: fapiInteractionId={} endpoint={} method={} statusCode={}", fapiInteractionId, decoratedEndpoint, method, statusCode);

		Optional<BaseHandler> handler = findMatchingHandler(method, decoratedEndpoint);

		handler.ifPresentOrElse(
			h -> {
				LOG.info("Matching handler found: fapiInteractionId={} handler={}", fapiInteractionId, h.getClass().getSimpleName());
				PcmExchange exchange = new PcmExchange(statusCode, response, request, h.getClass().getSimpleName());
				try {
					h.handle(additionalInfo, exchange);
					LOG.info("Additional info after handler: fapiInteractionId={} handler={} info={}", fapiInteractionId, h.getClass().getSimpleName(), additionalInfo);
				} finally {
					// collect issues even if handle() threw, so per-field explanations reach the test log in the failure case
					List<String> extractionIssues = exchange.issues();
					if (!extractionIssues.isEmpty()) {
						buildIssues.addAll(extractionIssues);
						LOG.warn(PcmLog.format(PcmLog.Reason.PARTICIPANT_MISSING_FIELD, testModuleName, decoratedEndpoint, method, fapiInteractionId,
							"report sent best-effort: " + String.join("; ", extractionIssues)));
					}
				}
			},
			() -> LOG.info("No matching handler was found: fapiInteractionId={} method={} endpoint={}", fapiInteractionId, method, decoratedEndpoint)
		);

		// Enrichment from stored consent/token/auth state must never discard the additionalInfo the
		// handler already built: a failure here should not blank an otherwise valid event.
		try {
			findConsent();
			findToken();
			findAuthRequest();
		} catch (Exception e) {
			LOG.error("PCM: error enriching additionalInfo from consent/token/auth state (event still created); fapiInteractionId={}; message={}", fapiInteractionId, e.getMessage(), e);
		}

		LOG.info("Additional info generated: fapiInteractionId={} testModule={} info={}", fapiInteractionId, testModuleName, additionalInfo);
	}

	private Optional<BaseHandler> findMatchingHandler(String httpMethod, String decoratedEndpoint) {
		return handlers.stream()
			.filter(h -> h.getDecoratedEndpoints().contains(decoratedEndpoint))
			.filter(h -> h.getMethod().toString().equals(httpMethod))
			.findFirst();
	}


	private void findConsent() throws ParseException {
		JsonObject consentEndpointResponseFull = env.getObject("consent_endpoint_response_full");
		if(consentEndpointResponseFull == null) {
			return;
		}

		JsonElement consentBody = consentEndpointResponseFull.get("body");
		if (consentBody == null || consentBody.isJsonNull()) {
			LOG.info("Consent endpoint response body is null or empty, skipping consent processing");
			return;
		}

		String consentResponse = OIDFJSON.getString(consentEndpointResponseFull.get("body"));
		if(consentResponse == null) {
			LOG.info("Consent endpoint response body is null, skipping consent processing");
			return;
		}
		JsonElement statusCodeElement = consentEndpointResponseFull.get("status");
		if(statusCodeElement == null) {
			LOG.info("Consent endpoint response does not contain status code, skipping consent processing");
			return;
		}
		int statusCode = OIDFJSON.getInt(statusCodeElement);
		if(statusCode != 200 & statusCode != 201) {
			LOG.info("Consent endpoint response status code is not 200 or 201, skipping consent processing. Status code: {}", statusCode);
			return;
		}
		String protectedResourceUrl = env.getString("protected_resource_url");
		if(BodyExtractor.isJwt(consentResponse)) {
			LOG.info("Processing consent response as JWT");
			processJwt(consentResponse, protectedResourceUrl);
		} else {
			LOG.info("Processing consent response as JSON");
			processJson(consentResponse, protectedResourceUrl);
		}

	}

	private void processJson(String consentResponse, String protectedResourceUrl) {

		JsonObject consentResponseObject = JsonParser.parseString(consentResponse).getAsJsonObject();
		JsonElement data = consentResponseObject.get("data");
		String consentId;
		JsonObject dataObject = null;
		if(data == null) {
			LOG.info("Consent response does not contain 'data' field, trying to extract consentId from protected resource URL");
			if(protectedResourceUrl == null) {
				return;
			}
			consentId = extractLastUrlSegment(protectedResourceUrl);
		} else {
			if (data.isJsonArray()) {
				LOG.info("Consent response 'data' field is an array, cannot extract consentId");
				return;
			}
			dataObject = data.getAsJsonObject();
			JsonElement consentIdElement = dataObject.get("consentId");
			if(consentIdElement == null) {
				consentIdElement = dataObject.get("recurringConsentId");
			}
			if(consentIdElement == null) {
				consentIdElement = dataObject.get("enrollmentId");
			}
			if(consentIdElement == null) {
				LOG.info("Consent response 'data' field does not contain 'consentId', 'recurringConsentId' or 'enrollmentId'");
				return;
			}
			consentId = OIDFJSON.getString(consentIdElement);
		}

		Optional<TrackedConsent> maybeConsent = myConsents.stream().filter(c -> c.getConsentId().equals(consentId)).findFirst();
		if(maybeConsent.isPresent()) {
			LOG.info("Consent with ID {} already exists, skipping", consentId);
			return;
		}
		String paymentType = PaymentFields.paymentTypeFromConsentData(SafeJson.of(dataObject)).orElse("");
		TrackedConsent consent = new TrackedConsent(testId);
		consent.setConsentId(consentId);
		consent.setPaymentType(paymentType);
		LOG.info("Adding consent with ID {} and payment type {}", consentId, paymentType);
		myConsents.add(consent);
	}

	private void processJwt(String consentResponse, String protectedResourceUrl) {
		try {
			JWT jwt = JWTParser.parse(consentResponse);
			JWTClaimsSet jwtClaimsSet = jwt.getJWTClaimsSet();
			Map<String, Object> data;
			String consentId;
			String paymentType = "";
			if(!jwtClaimsSet.getClaims().containsKey("data")) {
				// Get consentId from protected resource URL if 4xx or 5xx is returned, and we can't get the consentId from the response body
				LOG.info("Consent response does not contain 'data' claim, trying to extract consentId from protected resource URL");
				if(protectedResourceUrl == null) {
					return;
				}
				consentId = extractLastUrlSegment(protectedResourceUrl);
			} else if (!(jwtClaimsSet.getClaim("data") instanceof Map)) {
				// A non-object "data" claim (e.g. the cancel-by-consent response, whose data is an
				// array of cancelled payments) has no single consent to track. Skip it: calling
				// getJSONObjectClaim on a non-object claim throws ParseException, which would abort
				// additionalInfo generation for this and every following event (empty envelope).
				LOG.info("Consent response 'data' claim is not a JSON object; skipping consent extraction");
				return;
			} else {
				// Get consentId from data
				data = jwtClaimsSet.getJSONObjectClaim("data");
				Optional<Object> consentIdOptional = Optional.ofNullable(data.get("consentId"))
					.or(() -> Optional.ofNullable(data.get("recurringConsentId")))
					.or(() -> Optional.ofNullable(data.get("enrollmentId")));
				consentId = String.valueOf(consentIdOptional.orElse(null));
				paymentType = PaymentFields.paymentTypeFromConsentData(SafeJson.of(JsonUtils.createBigDecimalAwareGson().toJsonTree(data))).orElse("");
				LOG.info("Extracted consentId {} and payment type {}", consentId, paymentType);
			}
			Optional<TrackedConsent> maybeConsent = myConsents.stream().filter(c -> c.getConsentId().equals(consentId)).findFirst();
			if(maybeConsent.isPresent()) {
				LOG.info("Consent with ID {} already exists, skipping", consentId);
				return;
			}
			TrackedConsent consent = new TrackedConsent(testId);
			consent.setConsentId(consentId);
			consent.setPaymentType(paymentType);
			LOG.info("Adding consent with ID {} and payment type {}", consentId, paymentType);
			myConsents.add(consent);
		} catch (ParseException e) {
			throw new RuntimeException(e);
		}
	}

	public static String extractLastUrlSegment(String url) {
		String[] segments = url.split("/");
		return segments[segments.length - 1];
	}

	private void findToken() {
		String token = env.getString("token_endpoint_response", "access_token");
		String authCode = env.getString("token_endpoint_request_form_parameters", "code");
		if(authCode != null) {
			myConsents.stream()
				.filter(c -> authCode.equals(c.getAuthCode()))
				.findFirst()
				.ifPresent(c -> c.setAccessToken(token));
		}
	}

	private void findAuthRequest() {
		String authCode = env.getString("authorization_endpoint_response", "code");
		String scopes = env.getString("authorization_endpoint_request", "scope");
		if(authCode == null) {
			return;
		}
		myConsents.stream()
			.filter(c -> scopes.contains(c.getConsentId()))
			.findFirst()
			.ifPresent(c -> c.setAuthCode(authCode));
	}

	private static String getBase64PemString(X509Certificate certificate) throws IOException {
		StringWriter stringWriter = new StringWriter();
		try (JcaPEMWriter pemWriter = new JcaPEMWriter(stringWriter)) {
			pemWriter.writeObject(certificate);
		}
		return Base64.getEncoder().encodeToString(stringWriter.toString().getBytes());
	}

	public static void extractIdentifiers(X509Certificate certificate, ParticipantIdentifiers participantIdentifiers) {

		X500Principal x500Principal = certificate.getSubjectX500Principal();

		X500Name x500name = X500Name.getInstance(x500Principal.getEncoded());

		LOG.info("Extracting identifiers from certificate DN - {}", x500name.toString());

		try {
			String pemString = getBase64PemString(certificate);
			LOG.info("Base 64 PEM - {}", pemString);
		} catch (IOException ignored) {

		}

		RDN[] ouArray = x500name.getRDNs(BCStyle.OU);
		String ouAsString;
		JsonObject o = new JsonObject();
		if(ouArray.length == 0) {
			RDN[] oiArray = x500name.getRDNs(BCStyle.ORGANIZATION_IDENTIFIER);
			if(oiArray.length == 0) {
				LOG.info("No OU or OI found in certificate DN - {}", x500name.toString());
				return;
			}
			String oi = IETFUtils.valueToString(oiArray[0].getFirst().getValue());
			String[] split = oi.split("-", 2);
			if(split.length != 2) {
				return;
			}
			o.addProperty("org_type", split[0]);
			participantIdentifiers.setOrganizationId(split[1]);
		} else {
			RDN ou = ouArray[0];
			ouAsString = IETFUtils.valueToString(ou.getFirst().getValue());
			participantIdentifiers.setOrganizationId(ouAsString);
		}
		RDN[] uid = x500name.getRDNs(BCStyle.UID);
		String softwareId;
		if(uid.length == 0) {
			return;
		} else {
			softwareId = IETFUtils.valueToString(uid[0].getFirst().getValue());
		}

		participantIdentifiers.setSoftwareStatementId(softwareId);
		LOG.info("Extracted identifiers - {}", participantIdentifiers);
	}

}
