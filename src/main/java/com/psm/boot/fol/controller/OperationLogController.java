package com.psm.boot.fol.controller;

import com.psm.boot.fol.model.DryerOperationLogDetailModel;
import com.psm.boot.fol.model.DryerOperationLogMobileModel;
import com.psm.boot.fol.model.DryerOperationLogModel;
import com.psm.boot.fol.model.OilManagementLogModel;
import com.psm.boot.fol.service.OperationLogService;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fol/operationlog")
public class OperationLogController {
    @Autowired
    private OperationLogService operationLogService;

    /**
     * 건조기 운영일지 목록 조회
     * @param
     * @return
     */
    @GetMapping(value="/dryers")
    public ResponseEntity<List<DryerOperationLogModel>> getDryerOperationLogs(
            @ModelAttribute DryerOperationLogCriteria defaultParam) throws Exception{
        return ResponseEntity.ok().body(operationLogService.getDryerOperationLogs(defaultParam));
    }

    /**
     * 건조기 운영일지 상세 조회
     * @param
     * @return
     */
    @GetMapping(value = "/dryer")
    public ResponseEntity<DryerOperationLogModel> getDryerOperationLogDetails(
            String dryerLogId) throws Exception {
        return ResponseEntity.ok().body(operationLogService.getDryerOperationLogDetails(dryerLogId));
    }

    /**
     * 건조기 운영일지 일괄저장
     * @param
     * @return
     */
    @PostMapping(value="/dryer/daily")
    public ResponseEntity<DryerOperationLogModel> insertDryerOperationLog(
            @RequestBody DryerOperationLogModel model) throws Exception {
        operationLogService.insertDryerOperationLog(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 건조기 운영일지 수정
     * @param
     * @return
     */
    @PutMapping(value="/dryer/daily")
    public ResponseEntity<DryerOperationLogModel> updateDryerOperationLog(
            @RequestBody DryerOperationLogModel model) throws Exception {
        operationLogService.updateDryerOperationLog(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 건조기 운영일지 상세 저장
     * @param
     * @return
     */
    @PostMapping(value="/dryer")
    public ResponseEntity<DryerOperationLogDetailModel> insertDryerOperationLogDetail(
            @RequestBody DryerOperationLogDetailModel model) throws Exception {
        operationLogService.insertDryerOperationLogDetail(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 건조기 운영일지 상세 업데이트
     * @param
     * @return
     */
    @PutMapping(value="/dryer")
    public ResponseEntity<DryerOperationLogModel> updateDryerOperationLogDetails(
            @RequestBody DryerOperationLogModel model) throws Exception {
        operationLogService.updateDryerOperationLog(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 건조기 운영일지 상세 항목 시간, 구분 저장
     * @param
     * @return
     */
    @PostMapping(value="/dryer/reserve")
    public ResponseEntity<DryerOperationLogMobileModel> insertDryerOperationLogDetailReserve(
            @RequestBody DryerOperationLogMobileModel model) throws Exception {
        operationLogService.insertDryerOperationLogDetailReserve(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 건조기 운영일지 상세 항목 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/dryer")
    public ResponseEntity<Integer> deleteDryerOperationLogDetails(
            @RequestBody DryerOperationLogModel model) throws Exception {
        return ResponseEntity.ok(operationLogService.deleteDryerOperationLogDetails(model));
    }

    /**
     * 건조기 운영일지 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/dryer/daily/{dryerLogId}")
    public ResponseEntity<Integer> deleteDryerOperationLog(
            @PathVariable String dryerLogId) throws Exception {
        return ResponseEntity.ok(operationLogService.deleteDryerOperationLog(dryerLogId));
    }

    /**
     * 건조기 운영일지 일별 상세일지 목록 조회
     * @param
     * @return
     */
    @GetMapping(value="/mobile/dryers")
    public ResponseEntity<List<DryerOperationLogMobileModel>> getDryerOperationLogsMobile(
            @ModelAttribute DryerOperationLogMobileCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(operationLogService.getDryerOperationLogsMobile(defaultParam));
    }

    /**
     * 건조기 운영일지 일별 상세일지 개별 조회
     * @param
     * @return
     */
    @GetMapping(value="/mobile/dryer")
    public ResponseEntity<DryerOperationLogMobileModel> getDryerOperationLogDetailMobileById(
            @RequestParam String dryerLogDtlId) throws Exception {
        return ResponseEntity.ok().body(operationLogService.getDryerOperationLogDetailMobileById(dryerLogDtlId));
    }

    /**
     * 건조기 운영일지 일별 상세일지 개별 삭제 (모바일)
     * @param
     * @return
     */
    @DeleteMapping(value="/mobile/dryer")
    public ResponseEntity<Integer> deleteDryerOperationLogDetailMobile(
            @RequestBody DryerOperationLogDetailModel model) throws Exception{
        return ResponseEntity.ok(operationLogService.deleteDryerOperationLogMobile(model));
    }

    /**
     * 건조기 운영일지 일별 상세일지 개별 수정 (모바일)
     * @param
     * @return
     */
    @PutMapping(value="/mobile/dryer")
    public ResponseEntity<DryerOperationLogMobileModel> updateDryerOperationLogDetailMobile(
            @RequestBody DryerOperationLogMobileModel model) throws Exception {
        operationLogService.updateDryerOperationLogMobile(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 유분관리일지 목록 조회
     * @param
     * @return
     */
    @GetMapping(value="/oils")
    public ResponseEntity<List<OilManagementLogModel>> getOilManagementLogs(
            @ModelAttribute OilManagementLogCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(operationLogService.getOilManagementLogs(defaultParam));
    }
}
