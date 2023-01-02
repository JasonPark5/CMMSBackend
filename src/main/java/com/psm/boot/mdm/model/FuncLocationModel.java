package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class FuncLocationModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 기능위치 코드
	private String funcLocationCd;

	// 기능위치 명
	private String funcLocationName;

	// 상위 기능위치 코드
	private String upFuncLocationCd;
	private String upFuncLocationName;

	// 기능위치레벨
	private int locationLvl;

	// 사용여부
	private String useFlag;

	// 순번
	private int sortOrder;
}
