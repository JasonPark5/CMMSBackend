package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import com.psm.boot.wod.model.WorkOrderPlanCostModel;
import com.psm.boot.wod.model.WorkOrderPlanEquipModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkModel;
import lombok.Data;

import java.util.List;

@Data
public class SwsModel extends BaseModel {
	// 안전작업 표준 일련번호
	private String mdmSwsId;

	// 사업장코드
	private String plantCd;
	private String plantName;

	// 안전작업 표준 관리번호
	private String swsNo;

	// 안전작업표준 명
	private String swsName;

	// 작업중요도
	private String workImportantCd;
	private String workImportantName;

	// 정비작업팀
	private String workDepts;

	// 정비오더 발행부서
	private String workDeptCd;

	// 작업 유형코드
	private String woWorkTypeCd;

	// 대상 설비
	private String equipmentCd;

	// 기능위치
	private String funcLocationCd;

	// 작업요청 세부사항
	private String remark;

	// 안전작업허가서 발행필요 여부
	private String swpFlag;

	// 사용여부
	private String useFlag;

	// 일련번호 키
	private String groupId;

	// 시스템 리비전번호
	private int sysRevision = 1;

	// 리비전번호
	private String revisionNum;

	// 개정 변경내용
	private String revisionContent;

	private String revisionFlag;

	private String termTm;
	private String purpose;


	private List<SwsEquipmentModel> equipList;

	private List<SwsCostModel> costList;

	private List<SwsWorkModel> workList;

}
