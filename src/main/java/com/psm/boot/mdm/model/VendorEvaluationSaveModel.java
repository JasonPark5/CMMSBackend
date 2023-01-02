package com.psm.boot.mdm.model;

import java.util.List;

import lombok.Data;

@Data
public class VendorEvaluationSaveModel {
	private VendorEvaluationModel evaluationData;
	private List<VendorEvaluationUserModel> evaluationUsers;
	private List<VendorEvaluationItemResultModel> itemSaveData;
}
