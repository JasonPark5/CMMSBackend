package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentLicenseModel extends BaseModel {
	private String limLicenseId;
	private String licenseNo;
	private String relatedLawsCd;
	private String relatedLawsName;
	private String limLicenseKindId;
	private String limLicenseKindName;
	private String licenseStartDate;
	private String licenseEndDate;
}
