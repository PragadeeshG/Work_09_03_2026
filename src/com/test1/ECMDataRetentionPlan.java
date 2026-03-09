package com.test1;

public class ECMDataRetentionPlan {
	private long retentionPlanId;
	private String planName;
	private String businessUnit;
	private String recordCategory;
	private String regulatoryAuthority;
	private String regulationReference;
	private long retentionPeriodYears;
	private long archiveAfterYears;
	private long purgeAfterYears;
	private String legalHoldApplicable;
	private long reviewCycleMonths;
	private String planOwner;
	private String effectiveFromDate;
	private String effectiveToDate;

	public ECMDataRetentionPlan() {

	}

	public ECMDataRetentionPlan(long retentionPlanId, String planName, String businessUnit, String recordCategory,
			String regulatoryAuthority, String regulationReference, long retentionPeriodYears, long archiveAfterYears,
			long purgeAfterYears, String legalHoldApplicable, long reviewCycleMonths, String planOwner,
			String effectiveFromDate, String effectiveToDate) {
		super();
		this.retentionPlanId = retentionPlanId;
		this.planName = planName;
		this.businessUnit = businessUnit;
		this.recordCategory = recordCategory;
		this.regulatoryAuthority = regulatoryAuthority;
		this.regulationReference = regulationReference;
		this.retentionPeriodYears = retentionPeriodYears;
		this.archiveAfterYears = archiveAfterYears;
		this.purgeAfterYears = purgeAfterYears;
		this.legalHoldApplicable = legalHoldApplicable;
		this.reviewCycleMonths = reviewCycleMonths;
		this.planOwner = planOwner;
		this.effectiveFromDate = effectiveFromDate;
		this.effectiveToDate = effectiveToDate;
	}

	public long getRetentionPlanId() {
		return retentionPlanId;
	}

	public void setRetentionPlanId(long retentionPlanId) {
		this.retentionPlanId = retentionPlanId;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getRecordCategory() {
		return recordCategory;
	}

	public void setRecordCategory(String recordCategory) {
		this.recordCategory = recordCategory;
	}

	public String getRegulatoryAuthority() {
		return regulatoryAuthority;
	}

	public void setRegulatoryAuthority(String regulatoryAuthority) {
		this.regulatoryAuthority = regulatoryAuthority;
	}

	public String getRegulationReference() {
		return regulationReference;
	}

	public void setRegulationReference(String regulationReference) {
		this.regulationReference = regulationReference;
	}

	public long getRetentionPeriodYears() {
		return retentionPeriodYears;
	}

	public void setRetentionPeriodYears(long retentionPeriodYears) {
		this.retentionPeriodYears = retentionPeriodYears;
	}

	public long getArchiveAfterYears() {
		return archiveAfterYears;
	}

	public void setArchiveAfterYears(long archiveAfterYears) {
		this.archiveAfterYears = archiveAfterYears;
	}

	public long getPurgeAfterYears() {
		return purgeAfterYears;
	}

	public void setPurgeAfterYears(long purgeAfterYears) {
		this.purgeAfterYears = purgeAfterYears;
	}

	public String getLegalHoldApplicable() {
		return legalHoldApplicable;
	}

	public void setLegalHoldApplicable(String legalHoldApplicable) {
		this.legalHoldApplicable = legalHoldApplicable;
	}

	public long getReviewCycleMonths() {
		return reviewCycleMonths;
	}

	public void setReviewCycleMonths(long reviewCycleMonths) {
		this.reviewCycleMonths = reviewCycleMonths;
	}

	public String getPlanOwner() {
		return planOwner;
	}

	public void setPlanOwner(String planOwner) {
		this.planOwner = planOwner;
	}

	public String getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(String effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
	}

	public String getEffectiveToDate() {
		return effectiveToDate;
	}

	public void setEffectiveToDate(String effectiveToDate) {
		this.effectiveToDate = effectiveToDate;
	}

}
