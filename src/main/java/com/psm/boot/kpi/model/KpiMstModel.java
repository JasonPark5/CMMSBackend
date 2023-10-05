package com.psm.boot.kpi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class KpiMstModel extends BaseModel {
	// KPI 마스터 일련번호
	private String kpiMstId;

	// 사업장
	private String plantCd;

	// 구분
	private String kpiTypeName;

	// 사용여부
	private String useFlag;

	// 항목
	private List<KpiMstDetailModel> items;

}
