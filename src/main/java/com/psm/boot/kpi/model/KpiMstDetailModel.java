package com.psm.boot.kpi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class KpiMstDetailModel extends BaseModel {
	// kpi 지표 상세 일련번호
	private String kpiMstDetailId;

	// kpi 지표 일련번호
	private String kpiMstId;

	// 사업장
	private String plantCd;
	private String plantName;

	// 안전보건목표
	private String kpiTypeName;

	// 측정지표
	private String kpi;

	// 산정식
	private String kpiCalculation;

	// kpi 목표
	private String kpiTarget;

	// 주기
	private String cycleCd;
	private String cycleName;

	private String calculateCd;
	private String calculateName;

	private String deptCd;
	private String deptName;

	// 비고
	private String remark;

	// 정렬순서
	private int sortOrder;

	// 사용여부
	private String useFlag;
}
