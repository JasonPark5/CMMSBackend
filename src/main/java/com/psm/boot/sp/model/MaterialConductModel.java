package com.psm.boot.sp.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class MaterialConductModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 실사 일련번호
	private String conductId;

	// 실사명
	private String conductName;

	// 실사 시작일
	private String conductStartDt;

	// 실사 종료일
	private String conductEndDt;

	private String conductDt;

	// 담당부서
	private String deptCd;
	private String deptName;

	// 비고
	private String remark;
	
	private List<MaterialConductItemModel> conductItem;
	private List<String> conductDts;
}
