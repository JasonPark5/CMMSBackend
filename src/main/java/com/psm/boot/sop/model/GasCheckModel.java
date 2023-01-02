package com.psm.boot.sop.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class GasCheckModel extends BaseModel {
	// 가스농도측정번호
	private String sopGasCheckId;

	// 작업허가서 일련번호
	private String sopWorkPermitId;

	// 보충작업구분
	private String supplementWorkTypeCd;

	// 점검시간
	private String checkTime;

	// 점검기기명
	private String gasCheckMachine;

	// 점검자
	private String gasCheckUserId;

	// 확인자(입회자)
	private String gasConfirmUserId;
	
	// 가스별 측정치
	private List<GasCheckValueModel> gasValues;
}
