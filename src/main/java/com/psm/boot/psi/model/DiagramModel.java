package com.psm.boot.psi.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class DiagramModel extends BaseModel {
	// 도면분류 코드
	private String diagramClassCd;
	// 도면분류명
	private String diagramKindName;

	// 도면 일련번호
	private String psiDiagramId;

	// 도면 그룹번호
	private String diagramGroupNo;

	// 도면번호
	private String diagramNo;

	// 사업장코드
	private String plantCd;
	private String plantName;

	// 관리부서
	private String deptCd;
	private String deptName;

	// 공정코드
	private String processCd;
	private String processName;

	// 도면명
	private String diagramTitle;

	// 도면내용
	private String diagramContents;

	// 사용여부
	private String useFlag;

	// 삭제여부
	private String deleteFlag;
	
	private String groupId;

	// 시스템 리비전번호
	private int sysRevision = 1;

	// 리비전번호
	private String revisionNum;

	// 개정 변경내용
	private String revisionContent;

	// 관련MOC일련번호
	private String sopMocId;

	private String equipmentCd;
	private String equipmentName;
}
