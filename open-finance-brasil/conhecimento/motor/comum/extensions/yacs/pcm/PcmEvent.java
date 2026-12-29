package net.openid.conformance.extensions.yacs.pcm;

import com.fasterxml.jackson.annotation.JsonFilter;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.openid.conformance.logging.GsonObjectToBsonDocumentConverter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.Objects;

@Document(collection = PcmIntegration.COLLECTION)
@JsonFilter("pcmEventFilter")
public class PcmEvent {


	@Id
	private String _id;

	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
	private Date timestamp = new Date();
	private int statusCode;
	private String httpMethod;
	private String endpointUriPrefix;
	private String fapiInteractionId;
	private String endpoint;
	private String clientSSId;
	private String clientOrgId;
	private String serverOrgId;
	private long processTimespan;
	private String role;
	private org.bson.Document additionalInfo;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String creationDateTime;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String portabilityId;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String creditPortabilityStatus;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String statusUpdateDateTime;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String rejectedBy;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String rejectionReason;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String consentId;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String errorCode;

	private String prevStatus = "INITIATED";
	private String status;
	private String reportId;
	private String pairedReportId;
	private Date createdAt;
	private Date updatedAt;

	private String testModuleName;

	private String pcmEndpoint;
	private String pcmHttpMethod;
	private String reportingOrgId;
	private String reportingSoftwareStatementId;
	private String reportingCertId;
	private String pcmResponseRaw;



	public PcmEvent(int statusCode, String httpMethod, String endpointUriPrefix,
					String fapiInteractionId, String endpoint, String clientSSId,
					String clientOrgId, String serverOrgId, long processTimespan, String role,
					JsonObject additionalInfo) {
		this(statusCode, httpMethod, endpointUriPrefix,
			fapiInteractionId, endpoint, clientSSId,
			clientOrgId, serverOrgId, processTimespan, role,
			additionalInfo, null);
	}

	public PcmEvent(int statusCode, String httpMethod, String endpointUriPrefix,
					String fapiInteractionId, String endpoint, String clientSSId,
					String clientOrgId, String serverOrgId, long processTimespan, String role,
					JsonObject additionalInfo, String testModuleName) {
		this.timestamp = new Date();
		this.statusCode = statusCode;
		this.httpMethod = httpMethod;
		this.endpointUriPrefix = endpointUriPrefix;
		this.fapiInteractionId = fapiInteractionId == null ? "" : fapiInteractionId;
		this.endpoint = endpoint;
		this.clientSSId = clientSSId;
		this.clientOrgId = clientOrgId;
		this.serverOrgId = serverOrgId;
		this.processTimespan = processTimespan;
		this.role = role;
		this.additionalInfo = org.bson.Document.parse(
			new GsonBuilder().serializeNulls().create().toJson(
				GsonObjectToBsonDocumentConverter.convertFieldsToStructure(
					Objects.requireNonNullElseGet(additionalInfo, JsonObject::new))));
		this.creationDateTime = null;
		this.portabilityId = null;
		this.creditPortabilityStatus = null;
		this.statusUpdateDateTime = null;
		this.rejectedBy = null;
		this.rejectionReason = null;
		this.consentId = null;
		this.errorCode = null;
		this.testModuleName = testModuleName;
	}

	public PcmEvent() {
	}


	String getId() {
		return _id;
	}

	void setId(String id) {
		this._id = id;
	}
	public Date getTimestamp() {
		return timestamp;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public String getHttpMethod() {
		return httpMethod;
	}

	public String getEndpointUriPrefix() {
		return endpointUriPrefix;
	}

	public String getFapiInteractionId() {
		return fapiInteractionId;
	}

	public String getEndpoint() {
		return endpoint;
	}

	public String getClientSSId() {
		return clientSSId;
	}

	public String getClientOrgId() {
		return clientOrgId;
	}

	public long getProcessTimespan() {
		return processTimespan;
	}

	public String getServerOrgId() {
		return serverOrgId;
	}

	public String getRole() {
		return role;
	}

	public org.bson.Document getAdditionalInfo() {
		return additionalInfo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getReportId() {
		return reportId;
	}

	public void setReportId(String reportId) {
		this.reportId = reportId;
	}


	public String getPairedReportId() {
		return pairedReportId;
	}

	public void setPairedReportId(String pairedReportId) {
		this.pairedReportId = pairedReportId;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getPrevStatus() {
		return prevStatus;
	}

	public void setPrevStatus(String prevStatus) {
		this.prevStatus = prevStatus;
	}

	public String getCreationDateTime() {
		return creationDateTime;
	}

	public void setCreationDateTime(String creationDateTime) {
		this.creationDateTime = creationDateTime;
	}

	public String getPortabilityId() {
		return portabilityId;
	}

	public void setPortabilityId(String portabilityId) {
		this.portabilityId = portabilityId;
	}

	public String getCreditPortabilityStatus() {
		return creditPortabilityStatus;
	}

	public void setCreditPortabilityStatus(String creditPortabilityStatus) {
		this.creditPortabilityStatus = creditPortabilityStatus;
	}

	public String getStatusUpdateDateTime() {
		return statusUpdateDateTime;
	}

	public void setStatusUpdateDateTime(String statusUpdateDateTime) {
		this.statusUpdateDateTime = statusUpdateDateTime;
	}

	public String getRejectedBy() {
		return rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

	public String getConsentId() {
		return consentId;
	}

	public void setConsentId(String consentId) {
		this.consentId = consentId;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getTestModuleName() {
		return testModuleName;
	}

	public String getPcmEndpoint() {
		return pcmEndpoint;
	}

	public void setPcmEndpoint(String pcmEndpoint) {
		this.pcmEndpoint = pcmEndpoint;
	}

	public String getPcmHttpMethod() {
		return pcmHttpMethod;
	}

	public void setPcmHttpMethod(String pcmHttpMethod) {
		this.pcmHttpMethod = pcmHttpMethod;
	}

	public String getReportingOrgId() {
		return reportingOrgId;
	}

	public void setReportingOrgId(String reportingOrgId) {
		this.reportingOrgId = reportingOrgId;
	}

	public String getReportingSoftwareStatementId() {
		return reportingSoftwareStatementId;
	}

	public void setReportingSoftwareStatementId(String reportingSoftwareStatementId) {
		this.reportingSoftwareStatementId = reportingSoftwareStatementId;
	}

	public String getReportingCertId() {
		return reportingCertId;
	}

	public void setReportingCertId(String reportingCertId) {
		this.reportingCertId = reportingCertId;
	}

	public String getPcmResponseRaw() {
		return pcmResponseRaw;
	}

	public void setPcmResponseRaw(String pcmResponseRaw) {
		this.pcmResponseRaw = pcmResponseRaw;
	}

	@Override
	public String toString() {
		return "PcmEvent{" +
			"_id='" + _id + '\'' +
			", timestamp=" + timestamp +
			", statusCode=" + statusCode +
			", httpMethod='" + httpMethod + '\'' +
			", endpointUriPrefix='" + endpointUriPrefix + '\'' +
			", fapiInteractionId='" + fapiInteractionId + '\'' +
			", endpoint='" + endpoint + '\'' +
			", clientSSId='" + clientSSId + '\'' +
			", clientOrgId='" + clientOrgId + '\'' +
			", serverOrgId='" + serverOrgId + '\'' +
			", processTimespan=" + processTimespan +
			", role='" + role + '\'' +
			(creationDateTime != null ? ", creationDateTime='" + creationDateTime + '\'' : "") +
			(portabilityId != null ? ", portabilityId='" + portabilityId + '\'' : "") +
			(creditPortabilityStatus != null ? ", creditPortabilityStatus='" + creditPortabilityStatus + '\'' : "") +
			(statusUpdateDateTime != null ? ", statusUpdateDateTime='" + statusUpdateDateTime + '\'' : "") +
			(rejectedBy != null ? ", rejectedBy='" + rejectedBy + '\'' : "") +
			(rejectionReason != null ? ", rejectionReason='" + rejectionReason + '\'' : "") +
			(consentId != null ? ", consentId='" + consentId + '\'' : "") +
			(errorCode != null ? ", errorCode=" + errorCode : "") +
			(pcmEndpoint != null ? ", pcmEndpoint='" + pcmEndpoint + '\'' : "") +
			(pcmHttpMethod != null ? ", pcmHttpMethod='" + pcmHttpMethod + '\'' : "") +
			(reportingOrgId != null ? ", reportingOrgId='" + reportingOrgId + '\'' : "") +
			(reportingSoftwareStatementId != null ? ", reportingSoftwareStatementId='" + reportingSoftwareStatementId + '\'' : "") +
			(reportingCertId != null ? ", reportingCertId='" + reportingCertId + '\'' : "") +
			", additionalInfo=" + additionalInfo +
			'}';
	}
}
