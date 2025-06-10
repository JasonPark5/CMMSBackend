package com.psm.boot.sys.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.CodeCriteria;
import com.psm.boot.sys.model.CodeDomainModel;
import com.psm.boot.sys.model.CodeGrpModel;
import com.psm.boot.sys.model.CodeMstModel;

import java.util.List;

@DefaultConnMapper
public interface CodeMapper {
	List<CodeDomainModel> selectCodeDomainList(CodeCriteria defaultParam) throws Exception;
	CodeDomainModel selectCodeDomain(CodeCriteria defaultParam) throws Exception;
	int insertCodeDomain(CodeDomainModel codemst) throws Exception;
	int updateCodeDomain(CodeDomainModel codemst) throws Exception;
	int deleteCodeDomain(CodeDomainModel codemst) throws Exception;

	List<CodeGrpModel> selectCodeGrpList(CodeCriteria defaultParam) throws Exception;
	CodeGrpModel selectCodeGrp(CodeCriteria defaultParam) throws Exception;
	int insertCodeGrp(CodeGrpModel codedtl) throws Exception;
	int updateCodeGrp(CodeGrpModel codedtl) throws Exception;
	int deleteCodeGrp(CodeGrpModel codedtl) throws Exception;

	List<CodeMstModel> selectCodeMstList(CodeCriteria defaultParam) throws Exception;
	List<CodeMstModel> selectCodeMstLangList(CodeCriteria defaultParam) throws Exception;
	CodeMstModel selectCodeMst(CodeCriteria defaultParam) throws Exception;
	int validCodeMst(CodeCriteria defaultParam) throws Exception;
	int insertCodeMst(CodeMstModel codedtl) throws Exception;
	int updateCodeMst(CodeMstModel codedtl) throws Exception;
	int updateCodeMstByKr(CodeMstModel codedtl) throws Exception;
	int updateCodeMstLanguage(CodeMstModel codedtl) throws Exception;
	int deleteCodeMst(CodeMstModel codedtl) throws Exception;
}