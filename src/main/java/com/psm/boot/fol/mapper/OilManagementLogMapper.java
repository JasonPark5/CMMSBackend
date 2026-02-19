package com.psm.boot.fol.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.fol.controller.DryerOperationLogCriteria;
import com.psm.boot.fol.controller.DryerOperationLogMobileCriteria;
import com.psm.boot.fol.controller.OilManagementLogCriteria;
import com.psm.boot.fol.model.DryerOperationLogDetailModel;
import com.psm.boot.fol.model.DryerOperationLogMobileModel;
import com.psm.boot.fol.model.DryerOperationLogModel;
import com.psm.boot.fol.model.OilManagementLogModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface OilManagementLogMapper {

    List<OilManagementLogModel> getOilManagementLogs(OilManagementLogCriteria defaultParam) throws Exception;
}
