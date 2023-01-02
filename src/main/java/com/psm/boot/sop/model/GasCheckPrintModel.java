package com.psm.boot.sop.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class GasCheckPrintModel extends BaseModel {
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
	private String gasCheckUserName;

	// 확인자(입회자)
	private String gasConfirmUserName;

	// 가스농도측정값
	private String seq0;
	private String seq1;
	private String seq2;
	private String seq3;
	private String seq4;
	private String seq5;
	private String seq6;

}
