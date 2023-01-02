package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class ProcessDeptModel extends BaseModel {
	// 공정코드
	private String processCd;

	// 부서코드
	private String processDeptCd;

	// 부서명
	private String processDeptName;

}
