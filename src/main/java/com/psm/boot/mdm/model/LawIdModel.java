package com.psm.boot.mdm.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class LawIdModel extends BaseModel {
	// 법령ID
	private String lawId;
	private String lawName;
	
	// 담당자 목록
	private List<LawManagerModel> users;
}
