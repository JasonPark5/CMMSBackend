package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.LblCriteria;
import com.psm.boot.sys.model.LblDtlModel;
import com.psm.boot.sys.model.LblMstModel;

@DefaultConnMapper
public interface LblMapper {
	List<LblMstModel> selectLblMstList(LblCriteria defaultParam) throws Exception;
	LblMstModel selectLblMst(LblCriteria defaultParam) throws Exception;
	int insertLblMst(LblMstModel lblmst) throws Exception;
	int updateLblMst(LblMstModel lblmst) throws Exception;
	int deleteLblMst(LblMstModel lblmst) throws Exception;

	List<LblDtlModel> selectLblDtlList(LblCriteria defaultParam) throws Exception;
	LblDtlModel selectLblDtl(LblCriteria defaultParam) throws Exception;
	int insertLblDtl(LblDtlModel lbldtl) throws Exception;
	int updateLblDtl(LblDtlModel lbldtl) throws Exception;
	int deleteLblDtl(LblCriteria defaultParam) throws Exception;
}