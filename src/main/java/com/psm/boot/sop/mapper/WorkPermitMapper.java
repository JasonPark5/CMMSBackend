package com.psm.boot.sop.mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sop.controller.WorkPermitCriteria;
import com.psm.boot.sop.model.GasCheckModel;
import com.psm.boot.sop.model.GasCheckPrintModel;
import com.psm.boot.sop.model.GasCheckValueModel;
import com.psm.boot.sop.model.GasPrintModel;
import com.psm.boot.sop.model.SupplementWorkModel;
import com.psm.boot.sop.model.SupplementWorkPrintModel;
import com.psm.boot.sop.model.WorkCheckResultModel;
import com.psm.boot.sop.model.WorkCheckResultPrintModel;
import com.psm.boot.sop.model.WorkMapResultModel;
import com.psm.boot.sop.model.WorkMapResultTypeModel;
import com.psm.boot.sop.model.WorkOverResultModel;
import com.psm.boot.sop.model.WorkPermitModel;
import com.psm.boot.sop.model.WorkPermitPrintModel;
import com.psm.boot.sop.model.WorkPermitStateModel;
import com.psm.boot.sop.model.WorkPermitWorkerModel;
import com.psm.boot.sop.model.WorkProtectiveGearModel;
import com.psm.boot.sop.model.WorkSopAssessmentModel;

@DefaultConnMapper
public interface WorkPermitMapper {
	// 작업허가서
	List<WorkPermitModel> getWorkPermits(WorkPermitCriteria defaultParam) throws Exception;
	WorkPermitModel getWorkPermit(WorkPermitCriteria defaultParam) throws Exception;
	WorkPermitModel getWorkPermitRecent(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkPermit(WorkPermitModel WorkPermitModel) throws Exception;
	int updateWorkPermit(WorkPermitModel WorkPermitModel) throws Exception;
	int updateWorkPermitApproval(WorkPermitModel WorkPermitModel) throws Exception;
	int updateWorkPermitStatus(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	int deleteWorkPermit(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 보충작업
	List<SupplementWorkModel> getSupWorks(WorkPermitCriteria defaultParam) throws Exception;

	int insertSupWork(SupplementWorkModel supWork) throws Exception;
	int updateSupWork(SupplementWorkModel supWork) throws Exception;
	int deleteSupWork(@Param("sopWorkPermitId") String sopWorkPermitId, @Param("supplementWorkTypeCd") String supplementWorkTypeCd) throws Exception;
	int deleteSupWorkAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 안전조치 결과
	List<WorkCheckResultModel> getWorkCheckResults(WorkPermitCriteria defaultParam) throws Exception;
	List<WorkCheckResultModel> getWorkCheckResultRecents(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkCheckResult(WorkCheckResultModel checkResult) throws Exception;
	int updateWorkCheckResult(WorkCheckResultModel checkResult) throws Exception;
	int deleteWorkCheckResultAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	int deleteWorkCheckResult(@Param("sopWorkPermitId") String sopWorkPermitId, @Param("sopCheckItemId") String sopCheckItemId) throws Exception;
	// 가스 측정
	List<Map<String, Object>> getGasChecks(WorkPermitCriteria defaultParam) throws Exception;
	List<Map<String, Object>> getGasCheckRecents(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkGasCheck(GasCheckModel gasCheckModel) throws Exception;
	int updateWorkGasCheck(GasCheckModel gasCheckModel) throws Exception;
	int deleteWorkGasCheck(@Param("sopGasCheckId") String sopGasCheckId) throws Exception;
	int deleteWorkGasCheckAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 가스 측정치
	int insertWorkGasCheckValue(GasCheckValueModel gasCheckValueModel) throws Exception;
	int updateWorkGasCheckValue(GasCheckValueModel gasCheckValueModel) throws Exception;
	int deleteWorkGasCheckValue(@Param("sopGasCheckId") String sopGasCheckId
			,@Param("sopGasId") String sopGasId) throws Exception;
	int deleteWorkGasCheckValueAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 작업위치
	List<WorkMapResultModel> getWorkMapResults(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkWorkMapResult(WorkMapResultModel workMapResult) throws Exception;
	int updateWorkWorkMapResult(WorkMapResultModel workMapResult) throws Exception;
	int deleteWorkWorkMapResult(@Param("sopMapResultId") String sopMapResultId) throws Exception;
	int deleteWorkWorkMapResultAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 작업위치별 허가서, 보충작업
	List<WorkMapResultTypeModel> getWorkMapResultTypes(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkWorkMapResultType(WorkMapResultTypeModel workMapResult) throws Exception;
	int deleteWorkWorkMapResultTypeAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 작업자
	List<WorkPermitWorkerModel> getWorkPermitWorkers(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkPermitWorker(WorkPermitWorkerModel workPermitWorker) throws Exception;
	int updateWorkPermitWorker(WorkPermitWorkerModel workPermitWorker) throws Exception;
	int deleteWorkPermitWorker(@Param("sopWorkPermitId") String sopWorkPermitId, @Param("sopWorkerId") String sopWorkerId) throws Exception;
	int deleteWorkPermitWorkerAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 작업위험성평가
	List<WorkSopAssessmentModel> getWorkSopAssessments(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkSopAssessment(WorkSopAssessmentModel workSopAssessment) throws Exception;
	int updateWorkSopAssessment(WorkSopAssessmentModel workSopAssessment) throws Exception;
	int deleteWorkSopAssessment(@Param("sopWorkSopAssessmentId") String sopWorkSopAssessmentId) throws Exception;
	int deleteWorkSopAssessmentAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 연장
	List<WorkOverResultModel> getWorkOverResults(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkOverResult(WorkOverResultModel workOverResult) throws Exception;
	int updateWorkOverResult(WorkOverResultModel workOverResult) throws Exception;
	int deleteWorkOverResult(@Param("sopOverResultId") String sopOverResultId) throws Exception;
	int deleteWorkOverResultAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	// 보호구
	List<WorkProtectiveGearModel> getWorkProtectiveGears(WorkPermitCriteria defaultParam) throws Exception;
	List<WorkProtectiveGearModel> getWorkProtectiveGearRecents(WorkPermitCriteria defaultParam) throws Exception;
	int insertWorkProtectiveGear(WorkProtectiveGearModel workProtectiveGear) throws Exception;
	int deleteWorkProtectiveGearAll(@Param("sopWorkPermitId") String sopWorkPermitId) throws Exception;
	/* 출력물 관련 */
	WorkPermitPrintModel getWorkPermitPrint(WorkPermitCriteria defaultParam) throws Exception;
	HashMap<String, String> getSupplementTypePrint(WorkPermitCriteria defaultParam) throws Exception;
	SupplementWorkPrintModel getSupWorkPrint(WorkPermitCriteria defaultParam) throws Exception;
	List<WorkCheckResultPrintModel> getWorkCheckResultPrints(WorkPermitCriteria defaultParam) throws Exception;
	List<GasCheckPrintModel> getGasCheckPrints(WorkPermitCriteria defaultParam) throws Exception;
	List<GasPrintModel> getGasPrints(WorkPermitCriteria defaultParam) throws Exception;
	// 통계
	List<WorkPermitStateModel> getWorkPermitState(WorkPermitCriteria defaultParam) throws Exception;
}
