package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class ImprovementRateModel extends BaseModel {
	// 사업장 코드
	private String plantCd;
	
	// 개선분류코드
	private String ibmClassCd;

	// 업무분류코드
	private String ibmTaskTypeCd;
	
	// 업무분류명
	private String ibmTaskTypeName;

	// 개선요청부서
	private String improveRequestDeptCd;
	
	// 개선요청부서명
	private String improveRequestDeptName;
	
	// 요청중 갯수
	private int requesting;
	
	// 조치부서 접수중 갯수
	private int receipting;
	
	// 조치부서 조치중 갯수
	private int actioning;
	
	// 요청부서 검토중 갯수
	private int confirming;
	
	// 보완 갯수
	private int supple;
	
	// 적합
	private int fit;
	
	// 미처리
	private int noAction;
	
	// 주시중
	private int notYet;
	
	// 개선완료 갯수
	private int complete;
	
	// 개선요청 총 갯수
	private int requestTotal;
	
	// 지연 건 수
	private int overAction;
	
	// 즉시처리건 갯수
	private int immTotal;

}
