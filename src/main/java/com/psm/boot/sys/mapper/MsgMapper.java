package com.psm.boot.sys.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.MsgCriteria;
import com.psm.boot.sys.model.MsgDtlModel;
import com.psm.boot.sys.model.MsgMstModel;

import java.util.LinkedHashMap;
import java.util.List;

@DefaultConnMapper
public interface MsgMapper {
	List<MsgMstModel> selectMsgMstList(MsgCriteria defaultParam) throws Exception;
	MsgMstModel selectMsgMst(MsgCriteria defaultParam) throws Exception;
	int insertMsgMst(MsgMstModel msgmst) throws Exception;
	int updateMsgMst(MsgMstModel msgmst) throws Exception;
	int deleteMsgMst(MsgMstModel msgmst) throws Exception;

	List<MsgDtlModel> selectMsgDtlList(MsgCriteria defaultParam) throws Exception;
	MsgDtlModel selectMsgDtl(MsgCriteria defaultParam) throws Exception;
	int insertMsgDtl(MsgDtlModel msgdtl) throws Exception;
	int updateMsgDtl(MsgDtlModel msgdtl) throws Exception;
	int deleteMsgDtl(MsgCriteria msgdtl) throws Exception;
	
	List<LinkedHashMap<String, Object>> selectMsgDtlDownloads(MsgCriteria defaultParam) throws Exception;
}