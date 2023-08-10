package com.psm.boot.main.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class MainWoPmModel extends BaseModel {
	private String allCnt;// 전체 건수
	private String completeCnt;// 완료 건수
	private String noCompleteCnt;// 미완료 건수
	private String fullFillPercent;// 미완료 건수
}
