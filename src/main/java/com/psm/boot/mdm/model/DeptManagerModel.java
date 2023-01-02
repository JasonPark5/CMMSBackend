package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class DeptManagerModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 부서코드
	private String deptCd;
	private String deptName;

	// 반
	private String deptBan;

	// 조
	private String deptJo;

	// 관리감독자 아이디
	private String userId;
	private String userName;

	// 직책코드 공통코드이용
	private String jobCd;
	private String jobName;

	// 직위코드 공통코드이용
	private String spotCd;
	private String spotName;
}
