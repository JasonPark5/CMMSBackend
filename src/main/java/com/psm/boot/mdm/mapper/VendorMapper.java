package com.psm.boot.mdm.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.VendorCriteria;
import com.psm.boot.mdm.model.VendorEvaluationItemModel;
import com.psm.boot.mdm.model.VendorEvaluationItemResultModel;
import com.psm.boot.mdm.model.VendorEvaluationModel;
import com.psm.boot.mdm.model.VendorEvaluationUserModel;
import com.psm.boot.mdm.model.VendorModel;
import com.psm.boot.mdm.model.VendorUserModel;

@DefaultConnMapper
public interface VendorMapper {
	List<VendorModel> getVendors(VendorCriteria defaultParam) throws Exception;
	VendorModel getVendor(VendorCriteria defaultParam) throws Exception;
	int checkVendor(VendorCriteria defaultParam) throws Exception;
	int insertVendor(VendorModel model) throws Exception;
	int updateVendor(VendorModel model) throws Exception;
	int deleteVendor(VendorModel model) throws Exception;

	int updateVendorPwdReset(VendorModel model) throws Exception;

	List<VendorUserModel> getVendorUsers(VendorCriteria defaultParam) throws Exception;
	int insertVendorUser(VendorUserModel model) throws Exception;
	int updateVendorUser(VendorUserModel model) throws Exception;
	int deleteVendorUser(VendorUserModel model) throws Exception;

	List<VendorEvaluationItemModel> getVendorEvaluationItems(VendorCriteria defaultParam) throws Exception;
	int insertVendorEvaluationItem(VendorEvaluationItemModel model) throws Exception;
	int updateVendorEvaluationItem(VendorEvaluationItemModel model) throws Exception;
	int deleteVendorEvaluationItem(VendorEvaluationItemModel model) throws Exception;
	
	// 평가
	List<VendorEvaluationModel> getVendorEvaluations(VendorCriteria defaultParam) throws Exception;
	VendorEvaluationModel getVendorEvaluation(VendorCriteria defaultParam) throws Exception;
	List<VendorEvaluationItemResultModel> getVendorEvaluationItemResults(VendorCriteria defaultParam) throws Exception;
	List<VendorEvaluationModel> getVendorEvaluationHistorys(VendorCriteria defaultParam) throws Exception;
	List<VendorEvaluationUserModel> getVendorEvaluationUsers(VendorCriteria defaultParam) throws Exception;
	int insertVendorEvaluation(VendorEvaluationModel model) throws Exception;
	int updateVendorEvaluation(VendorEvaluationModel model) throws Exception;
	int updateVendorEvaluationScore(VendorEvaluationModel model) throws Exception;
	int deleteVendorEvaluation(@Param("mdmVendorEvaluationId") String mdmVendorEvaluationId) throws Exception;
	int insertVendorEvaluationUser(VendorEvaluationUserModel model) throws Exception;
	int deleteVendorEvaluationUser(@Param("mdmVendorEvaluationId") String mdmVendorEvaluationId) throws Exception;
	int insertVendorEvaluationItemResult(VendorEvaluationItemResultModel model) throws Exception;
	int updateVendorEvaluationItemResult(VendorEvaluationItemResultModel model) throws Exception;
	int deleteVendorEvaluationItemResult(VendorEvaluationItemResultModel model) throws Exception;
	int deleteVendorEvaluationItemResultAll(@Param("mdmVendorEvaluationId") String mdmVendorEvaluationId) throws Exception;
	int updateVendorEvaluationComplete(@Param("mdmVendorEvaluationId") String mdmVendorEvaluationId) throws Exception;
	
	// 파트너 사이트용
	VendorModel getVendorInfo(VendorCriteria defaultParam) throws Exception;
}
