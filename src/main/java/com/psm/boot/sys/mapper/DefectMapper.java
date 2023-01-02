package com.psm.boot.sys.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.DefectCriteria;
import com.psm.boot.sys.model.DefectModel;

@DefaultConnMapper
public interface DefectMapper {
	List<DefectModel> getDefects(DefectCriteria defaultParam) throws Exception;
	DefectModel getDefect(DefectCriteria defaultParam) throws Exception;
	int insertDefect(DefectModel attachsetting) throws Exception;
	int updateDefect(DefectModel attachsetting) throws Exception;
	int deleteDefect(@Param("sysDefectId") String sysDefectId) throws Exception;
}