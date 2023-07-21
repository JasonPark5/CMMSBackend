package com.psm.boot.main.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class MainMobileModel extends BaseModel {
	private String workPermitCnt;// 작업허가 건수
	private List<MainMobileNoticeModel> noticeList; // 공지사항
}
