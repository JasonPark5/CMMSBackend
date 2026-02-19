package com.psm.boot.fol.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.fol.controller.DryerOperationLogCriteria;
import com.psm.boot.fol.controller.DryerOperationLogMobileCriteria;
import com.psm.boot.fol.model.DryerOperationLogDetailModel;
import com.psm.boot.fol.model.DryerOperationLogMobileModel;
import com.psm.boot.fol.model.DryerOperationLogModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.http.ResponseEntity;

import java.util.List;

@DefaultConnMapper
public interface DryerOperationLogMapper {

    void insertDryerOperationLog(DryerOperationLogModel model) throws Exception;
    void insertDryerOperationLogDetail(DryerOperationLogDetailModel model) throws Exception;
    void updateDryerOperationLog(DryerOperationLogModel model) throws Exception;
    void updateDryerOperationLogDetail(DryerOperationLogDetailModel detail) throws Exception;
    void insertDryerOperationLogDetailReserve(DryerOperationLogMobileModel model) throws Exception;

    List<DryerOperationLogModel> getDryerOperationLogs(DryerOperationLogCriteria defaultParam) throws Exception;
    DryerOperationLogModel getDryerOperationLogById(@Param("dryerLogId") String dryerLogId) throws Exception;
    List<DryerOperationLogDetailModel> getDryerOperationLogDetails(@Param("dryerOperationLogId") String dryerOperationLogId) throws Exception;

    void deleteDryerOperationLog(@Param("dryerLogId") String dryerLogId) throws Exception;
    void deleteDryerOperationLogDetail(DryerOperationLogDetailModel model) throws Exception;

    String getDryerLogIdByDate(DryerOperationLogMobileCriteria defaultParam) throws Exception;
    List<DryerOperationLogMobileModel> getDryerOperationLogsMobileById(@Param("dryerLogId") String dryerLogId) throws Exception;
    DryerOperationLogMobileModel getDryerOperationLogDetailMobileById(@Param("dryerLogDtlId") String dryerLogDtlId) throws Exception;
    void insertDryerOperationLogAuto(DryerOperationLogModel model) throws Exception;
    void updateDryerOperationLogMobile(DryerOperationLogModel logModel) throws Exception;
    void updateDryerOperationLogDetailMobile(DryerOperationLogMobileModel model) throws Exception;
}
