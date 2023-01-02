package com.psm.boot.sys.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 라벨마스터 테이블
 */
@Data
@EqualsAndHashCode(callSuper=false)
public class LblMstModel extends BaseModel {
	
	// 마스터코드
	private String mstCd;

	// 마스터코드명
	private String mstName;

	// 사용여부
	private String useFlag;

}