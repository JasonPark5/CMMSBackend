package com.psm.boot.sys.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class BatchLogCriteria extends ParamModel {

	private String batchHisId;

	private String startYmd;
	private String endYmd;
}