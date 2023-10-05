package com.psm.boot.pm.mapper;

import java.util.List;

import com.psm.boot.pm.model.PmMstWorkModel;
import com.psm.boot.pm.model.PmRecommCheckModel;
import com.psm.boot.pm.model.PmRecommDailyModel;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.model.PmMstModel;

@DefaultConnMapper
public interface PmMstMapper {
	
	List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception;
	List<PmMstModel> getPmMstsCalendar(PmMstCriteria defaultParam) throws Exception;
	List<PmMstModel> getPmWorkOrderCalendar(PmMstCriteria defaultParam) throws Exception;
	PmMstModel getPmMst(PmMstCriteria defaultParam) throws Exception;
	int insertPmMst(PmMstModel model) throws Exception;
	int updatePmMst(PmMstModel model) throws Exception;
	int deletePmMst(@Param("pmMstId") String pmMstId) throws Exception;

	List<PmMstWorkModel> getPmWorks(PmMstCriteria defaultParam) throws Exception;
	int insertPmWork(PmMstWorkModel model) throws Exception;
	int updatePmWork(PmMstWorkModel model) throws Exception;
	int deletePmWork(@Param("pmMstWorkId") String pmMstWorkId) throws Exception;

	List<PmRecommCheckModel> recommPmCheck(PmMstCriteria defaultParam) throws Exception;
	List<PmRecommDailyModel> recommPmDaily(PmMstCriteria defaultParam) throws Exception;

//	List<PmMstWorkModel> getPmActivities(PmMstCriteria defaultParam) throws Exception;
//	int insertPmActivity(PmMstWorkModel model) throws Exception;
//	int updatePmActivity(PmMstWorkModel model) throws Exception;
//	int deletePmActivity(@Param("pmMstActivityId") String pmMstActivityId) throws Exception;
}
