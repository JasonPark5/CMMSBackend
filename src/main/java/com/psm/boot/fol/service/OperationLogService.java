package com.psm.boot.fol.service;

import com.psm.boot.fol.controller.DryerOperationLogMobileCriteria;
import com.psm.boot.fol.controller.OilManagementLogCriteria;
import com.psm.boot.fol.mapper.DryerOperationLogMapper;
import com.psm.boot.fol.controller.DryerOperationLogCriteria;
import com.psm.boot.fol.mapper.OilManagementLogMapper;
import com.psm.boot.fol.model.DryerOperationLogDetailModel;
import com.psm.boot.fol.model.DryerOperationLogMobileModel;
import com.psm.boot.fol.model.DryerOperationLogModel;
import com.psm.boot.fol.model.OilManagementLogModel;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OperationLogService {
    @Autowired
    private DryerOperationLogMapper dryerOperationLogMapper;

    @Autowired
    private OilManagementLogMapper oilManagementLogMapper;

    public List<DryerOperationLogModel> getDryerOperationLogs(DryerOperationLogCriteria defaultParam) throws Exception{
        if (!"".equals(defaultParam.getEquipmentCds())) {
            defaultParam.setEquipmentCdList(
                    defaultParam.getEquipmentCds() == null ? Collections.emptyList()
                            : Arrays.stream(defaultParam.getEquipmentCds().split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .distinct()
                            .collect(Collectors.toList())
            );
        }
        return dryerOperationLogMapper.getDryerOperationLogs(defaultParam);
    }

    public DryerOperationLogModel getDryerOperationLogDetails(String dryerLogId) throws Exception {
        DryerOperationLogModel model = dryerOperationLogMapper.getDryerOperationLogById(dryerLogId);
        model.setDetailList(dryerOperationLogMapper.getDryerOperationLogDetails(dryerLogId));
        return model;
    }

    // 운영일지 전체 저장
    @Transactional
    public void insertDryerOperationLog(DryerOperationLogModel model) throws Exception {
        dryerOperationLogMapper.insertDryerOperationLog(model);
        this.insertDryerOperationLogDetails(model);
    }

    // 상세 일지 저장
    @Transactional
    public void insertDryerOperationLogDetails(DryerOperationLogModel model) throws Exception {
        if (CollectionUtils.isNotEmpty(model.getDetailList())) {
            for (DryerOperationLogDetailModel detail : model.getDetailList()) {
                dryerOperationLogMapper.insertDryerOperationLogDetail(detail);
            }
        }
    }

    // 운영일지 전체 업데이트
    @Transactional
    public void updateDryerOperationLog(DryerOperationLogModel model) throws Exception {
        dryerOperationLogMapper.updateDryerOperationLog(model);
        if (CollectionUtils.isNotEmpty(model.getDetailList())) {
            for (DryerOperationLogDetailModel detail : model.getDetailList()) {
                if ("C".equals(detail.getEditFlag())) {
                    dryerOperationLogMapper.insertDryerOperationLogDetail(detail);
                } else if ("U".equals(detail.getEditFlag())) {
                    dryerOperationLogMapper.updateDryerOperationLogDetail(detail);
                }
            }
        }
        if (CollectionUtils.isNotEmpty(model.getDetailDeleteList())) {
            for (DryerOperationLogDetailModel detail : model.getDetailDeleteList()) {
                dryerOperationLogMapper.deleteDryerOperationLogDetail(detail);
            }
        }
    }

    @Transactional
    public int deleteDryerOperationLogDetails(DryerOperationLogModel model) throws Exception {
        int result = 0;
        if (CollectionUtils.isNotEmpty(model.getDetailDeleteList())) {
            for (DryerOperationLogDetailModel detail : model.getDetailDeleteList()) {
                dryerOperationLogMapper.deleteDryerOperationLogDetail(detail);
            }
        }
        return result;
    }

    @Transactional
    public int deleteDryerOperationLog(String dryerLogId) throws Exception {
        int result = 0;
        dryerOperationLogMapper.deleteDryerOperationLog(dryerLogId);
        return result;
    }

    // 운영일지 상세, 시간/구분만 저장
    @Transactional
    public void insertDryerOperationLogDetailReserve(DryerOperationLogMobileModel model) throws Exception {
        if (model.getDryerLogId() == null || model.getDryerLogId().isEmpty()) {
            DryerOperationLogMobileCriteria defaultParam = new DryerOperationLogMobileCriteria();
            defaultParam.setDate(model.getLogDt());
            defaultParam.setEquipmentCd(model.getEquipmentCd());
            String dryerLogId = dryerOperationLogMapper.getDryerLogIdByDate(defaultParam);

            if (dryerLogId == null) {
                DryerOperationLogModel mst = new DryerOperationLogModel();
                mst.setLogDt(model.getLogDt());
                mst.setEquipmentCd(model.getEquipmentCd());
                mst.setWriteUserId(model.getRegUserId());
                mst.setRegUserId(model.getRegUserId());
                dryerOperationLogMapper.insertDryerOperationLogAuto(mst);
                dryerLogId = mst.getDryerLogId();
            }
            model.setDryerLogId(dryerLogId);
        }

        dryerOperationLogMapper.insertDryerOperationLogDetailReserve(model);
    }

    // 운영일지 상세 모두 저장
    @Transactional
    public void insertDryerOperationLogDetail(DryerOperationLogDetailModel model) throws Exception {
        dryerOperationLogMapper.insertDryerOperationLogDetail(model);
    }

    // 모바일 일별 상세 운영일지 조회
    public List<DryerOperationLogMobileModel> getDryerOperationLogsMobile(
            DryerOperationLogMobileCriteria defaultParam) throws Exception {
        if (!"".equals(defaultParam.getEquipmentCds())) {
            defaultParam.setEquipmentCdList(
                    defaultParam.getEquipmentCds() == null ? Collections.emptyList()
                            : Arrays.stream(defaultParam.getEquipmentCds().split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .distinct()
                            .collect(Collectors.toList())
            );
        }
        String dryerLogId = dryerOperationLogMapper.getDryerLogIdByDate(defaultParam);
        return dryerOperationLogMapper.getDryerOperationLogsMobileById(dryerLogId);
    }

    // 모바일 개별 상세 운영일지 조회
    public DryerOperationLogMobileModel getDryerOperationLogDetailMobileById(String dryerLogDtlId) throws Exception {
        return dryerOperationLogMapper.getDryerOperationLogDetailMobileById(dryerLogDtlId);
    }


    // 모바일 개별 상세 운영일지 삭제
    @Transactional
    public int deleteDryerOperationLogMobile(DryerOperationLogDetailModel model) throws Exception {
        int result = 0;
        dryerOperationLogMapper.deleteDryerOperationLogDetail(model);
        return result;
    }

    // 모바일 개별 상세 운영일지 업데이트
    @Transactional
    public void updateDryerOperationLogMobile(DryerOperationLogMobileModel model) throws Exception {
        DryerOperationLogModel logModel = new DryerOperationLogModel();
        logModel.setDryerLogId(model.getDryerLogId());
        logModel.setEquipmentCd(model.getEquipmentCd());
        logModel.setChgUserId(model.getChgUserId());
        logModel.setChgDt(model.getChgDt());
        dryerOperationLogMapper.updateDryerOperationLogMobile(logModel);
        dryerOperationLogMapper.updateDryerOperationLogDetailMobile(model);
    }

    // 유분관리일지
    public List<OilManagementLogModel> getOilManagementLogs(OilManagementLogCriteria defaultParam) throws Exception {
        return oilManagementLogMapper.getOilManagementLogs(defaultParam);
    }
}
