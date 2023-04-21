package com.psm.boot.sop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sop.controller.ImprovementCriteria;
import com.psm.boot.sop.model.ImprovementActionUserModel;
import com.psm.boot.sop.model.ImprovementModel;
import com.psm.boot.sop.model.ImprovementOtherModel;
import com.psm.boot.sop.model.ImprovementRateModel;

@DefaultConnMapper
public interface ImprovementMapper {
	// 개선
	List<ImprovementModel> getImprovements(ImprovementCriteria defaultParam) throws Exception;
	List<ImprovementModel> getSuppleImprovements(ImprovementCriteria defaultParam) throws Exception;
	ImprovementModel getImprovement(ImprovementCriteria defaultParam) throws Exception;
	int insertImprovement(ImprovementModel model) throws Exception;
	int updateImprovement(ImprovementModel model) throws Exception;
	int deleteImprovement(@Param("ibmTaskTypeCd") String ibmTaskTypeCd, @Param("relationTableKey") String relationTableKey) throws Exception;
	int deleteImprovementByKey(@Param("sopImprovementId") String sopImprovementId) throws Exception;
	// 조치자
	List<ImprovementActionUserModel> getImprovementActionUsers(ImprovementCriteria defaultParam) throws Exception;
	int insertImprovementActionUser(ImprovementActionUserModel model) throws Exception;
	int deleteImprovementActionUser(@Param("sopImprovementId") String sopImprovementId) throws Exception;
	int deleteImprovementActionUserTableKey(@Param("ibmTaskTypeCd") String ibmTaskTypeCd, @Param("relationTableKey") String relationTableKey) throws Exception;
	// 집계
	List<ImprovementRateModel> getImprovementTaskStatus(ImprovementCriteria defaultParam) throws Exception;
	List<ImprovementRateModel> getImprovementRequestDeptStatus(ImprovementCriteria defaultParam) throws Exception;
	List<ImprovementModel> getImprovementStatus(ImprovementCriteria defaultParam) throws Exception;
	
	// 업무별 항목외 개선
	List<ImprovementOtherModel> getOtherImprovements(@Param("ibmTaskTypeCd") String ibmTaskTypeCd, @Param("relationTableKey") String relationTableKey) throws Exception;
}
