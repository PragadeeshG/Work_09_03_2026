package com.test1;

public class ECMDispositionCertificate {
	private long dispositionCertificateId;
	private long recordBatchId;
	private long retentionPolicyId;
	private long dispositionWorkflowId;
	private String certificateNumber;
	private String certificateIssuedBy;
	private String certificateIssuedDate;
	private String destructionMethod;
	private String destructionVendor;
	private String destructionLocation;
	private long totalRecordsDisposed;
	private long totalStorageFreedMb;
	private String legalHoldVerified;

	public ECMDispositionCertificate() {

	}

	public ECMDispositionCertificate(long dispositionCertificateId, long recordBatchId, long retentionPolicyId,
			long dispositionWorkflowId, String certificateNumber, String certificateIssuedBy,
			String certificateIssuedDate, String destructionMethod, String destructionVendor,
			String destructionLocation, long totalRecordsDisposed, long totalStorageFreedMb, String legalHoldVerified) {
		super();
		this.dispositionCertificateId = dispositionCertificateId;
		this.recordBatchId = recordBatchId;
		this.retentionPolicyId = retentionPolicyId;
		this.dispositionWorkflowId = dispositionWorkflowId;
		this.certificateNumber = certificateNumber;
		this.certificateIssuedBy = certificateIssuedBy;
		this.certificateIssuedDate = certificateIssuedDate;
		this.destructionMethod = destructionMethod;
		this.destructionVendor = destructionVendor;
		this.destructionLocation = destructionLocation;
		this.totalRecordsDisposed = totalRecordsDisposed;
		this.totalStorageFreedMb = totalStorageFreedMb;
		this.legalHoldVerified = legalHoldVerified;
	}

	public long getDispositionCertificateId() {
		return dispositionCertificateId;
	}

	public void setDispositionCertificateId(long dispositionCertificateId) {
		this.dispositionCertificateId = dispositionCertificateId;
	}

	public long getRecordBatchId() {
		return recordBatchId;
	}

	public void setRecordBatchId(long recordBatchId) {
		this.recordBatchId = recordBatchId;
	}

	public long getRetentionPolicyId() {
		return retentionPolicyId;
	}

	public void setRetentionPolicyId(long retentionPolicyId) {
		this.retentionPolicyId = retentionPolicyId;
	}

	public long getDispositionWorkflowId() {
		return dispositionWorkflowId;
	}

	public void setDispositionWorkflowId(long dispositionWorkflowId) {
		this.dispositionWorkflowId = dispositionWorkflowId;
	}

	public String getCertificateNumber() {
		return certificateNumber;
	}

	public void setCertificateNumber(String certificateNumber) {
		this.certificateNumber = certificateNumber;
	}

	public String getCertificateIssuedBy() {
		return certificateIssuedBy;
	}

	public void setCertificateIssuedBy(String certificateIssuedBy) {
		this.certificateIssuedBy = certificateIssuedBy;
	}

	public String getCertificateIssuedDate() {
		return certificateIssuedDate;
	}

	public void setCertificateIssuedDate(String certificateIssuedDate) {
		this.certificateIssuedDate = certificateIssuedDate;
	}

	public String getDestructionMethod() {
		return destructionMethod;
	}

	public void setDestructionMethod(String destructionMethod) {
		this.destructionMethod = destructionMethod;
	}

	public String getDestructionVendor() {
		return destructionVendor;
	}

	public void setDestructionVendor(String destructionVendor) {
		this.destructionVendor = destructionVendor;
	}

	public String getDestructionLocation() {
		return destructionLocation;
	}

	public void setDestructionLocation(String destructionLocation) {
		this.destructionLocation = destructionLocation;
	}

	public long getTotalRecordsDisposed() {
		return totalRecordsDisposed;
	}

	public void setTotalRecordsDisposed(long totalRecordsDisposed) {
		this.totalRecordsDisposed = totalRecordsDisposed;
	}

	public long getTotalStorageFreedMb() {
		return totalStorageFreedMb;
	}

	public void setTotalStorageFreedMb(long totalStorageFreedMb) {
		this.totalStorageFreedMb = totalStorageFreedMb;
	}

	public String getLegalHoldVerified() {
		return legalHoldVerified;
	}

	public void setLegalHoldVerified(String legalHoldVerified) {
		this.legalHoldVerified = legalHoldVerified;
	}

}
