package com.psm.boot.min.controller;

import java.util.List;

import com.psm.boot.min.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.base.utils.Methods;
import com.psm.boot.min.service.EquipmentPlanService;

@RestController
@RequestMapping("/api/sop/min/equipment")
public class EquipmentPlanController {
    @Autowired
    private EquipmentPlanService equipmentPlanService;

    /**
     * 위험설비 중요도 및 점검주기 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/checkcycle")
    public ResponseEntity<List<EquipmentImportantCycleModel>> getCheckCycles(@ModelAttribute EquipmentInspectionCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getCheckCycles(defaultParam));
    }


    /**
     *  위험설비 중요도 및 점검주기 출력
     * @param
     * @return
     */
    @GetMapping(value = "/checkcycle/print")
    public @ResponseBody byte[] getCheckCyclePrint(@ModelAttribute EquipmentInspectionCriteria defaultParam) throws Exception {
        return Methods.getFileToBytes(equipmentPlanService.getCheckCyclePrint(defaultParam));
    }

    /**
     * 연간전검계획 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/annual")
    public ResponseEntity<List<AnnualInspectionModel>> getAnnauls(@ModelAttribute EquipmentInspectionCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getAnnauls(defaultParam));
    }

    /**
     * 연간전검계획 상세 조회
     * @param equipmentCd
     * @param checkDate
     * @return
     */
    @GetMapping(value="/annual/{equipmentCd}/{checkDate}")
    public ResponseEntity<List<EquipmentPlanModel>> getAnnaul(@ModelAttribute EquipmentInspectionCriteria defaultParam, @PathVariable("equipmentCd") String equipmentCd, @PathVariable("checkDate") String checkDate) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getAnnaul(defaultParam, equipmentCd, checkDate));
    }

    // 설비점검 계획

    /**
     * 설비점검계획 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/plans")
    public ResponseEntity<List<EquipmentPlanModel>> getPlans(@ModelAttribute EquipmentInspectionCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getPlans(defaultParam));
    }

    /**
     * 설비점검계획 상세
     * @param minEquipmentCheckId
     * @return
     */
    @GetMapping(value="/plan/{minEquipmentCheckId}")
    public ResponseEntity<EquipmentPlanModel> getPlan(@ModelAttribute EquipmentInspectionCriteria defaultParam, @PathVariable("minEquipmentCheckId") String minEquipmentCheckId) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getPlan(defaultParam, minEquipmentCheckId));
    }


    /**
     * 설비점검계획 qr스캔 -> 금일 기준 key 찾기
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/plan/find")
    public ResponseEntity<EquipmentPlanModel> getFindPlan(@ModelAttribute EquipmentInspectionCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getFindPlan(defaultParam));
    }

    /**
     * 설비점검계획 등록
     * @param equipmentPlans
     * @return
     */
    @PostMapping(value="/plan")
    public ResponseEntity<Integer> insertPlan(@RequestBody List<EquipmentPlanModel> equipmentPlans) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.insertPlan(equipmentPlans));
    }

    /**
     * 설비점검계획 수정
     * @param equipmentPlans
     * @return
     */
    @PutMapping(value="/plan")
    public ResponseEntity<Integer> updatePlan(@RequestBody List<EquipmentPlanModel> equipmentPlans) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.updatePlan(equipmentPlans));
    }

    /**
     * 설비점검계획 계획완료 (진행상태 수정)
     * @param equipmentPlans
     * @return
     */
    @PutMapping(value="/plan/complete")
    public ResponseEntity<Integer> completePlan(@RequestBody List<EquipmentPlanModel> equipmentPlans) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.completePlan(equipmentPlans));
    }

    /**
     * 설비점검계획 삭제
     * @param equipmentPlans
     * @return
     */
    @DeleteMapping(value="/plan")
    public ResponseEntity<Integer> deletePlan(@RequestBody List<EquipmentPlanModel> equipmentPlans) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.deletePlan(equipmentPlans));
    }


    // 설비점검 결과

    /**
     * 설비점검결과 항목 조회
     * @param EquipmentResultItemCriteria
     * @return
     */
    @GetMapping(value="/results")
    public ResponseEntity<List<EquipmentResultModel>> getResults(@ModelAttribute EquipmentResultItemCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getResults(defaultParam));
    }

    /**
     * 설비점검결과 항목 조회
     * @param equipmentTypeCd
     * @return
     */
    @GetMapping(value="/result/items/{equipmentTypeCd}/{equipmentCheckKindCd}")
    public ResponseEntity<List<EquipmentResultModel>> getResultItems(@ModelAttribute EquipmentResultItemCriteria defaultParam, @PathVariable("equipmentTypeCd") String equipmentTypeCd, @PathVariable("equipmentCheckKindCd") String equipmentCheckKindCd) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getResultItems(defaultParam, equipmentTypeCd, equipmentCheckKindCd));
    }

    /**
     * 설비점검계획 등록
     * @param defaultParam
     * @return
     */
    @PostMapping(value="/result")
    public ResponseEntity<String> insertResult(@RequestBody EquipmentPlanModel defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.insertResult(defaultParam));
    }

    /**
     * 설비점검결과 다수 수정
     * @param defaultParam
     * @return
     */
    @PutMapping(value="/results")
    public ResponseEntity<Integer> updateResults(@RequestBody List<EquipmentPlanModel> defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.updateResults(defaultParam));
    }

    /**
     * 설비점검계획 수정
     * @param defaultParam
     * @return
     */
    @PutMapping(value="/result")
    public ResponseEntity<String> updateResult(@RequestBody EquipmentPlanModel defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.updateResult(defaultParam));
    }

    /**
     * 설비점검결과 점검항목 저장
     * @param defaultParam
     * @return
     */
    @PutMapping(value="/result/items")
    public ResponseEntity<Integer> saveResultItem(@RequestBody List<EquipmentResultModel> defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.saveResultItem(defaultParam));
    }

    /**
     * 다수 설비점검계획 점검완료 (진행상태 수정)
     * @param defaultParam
     * @return
     */
    @PutMapping(value="/result/completes")
    public ResponseEntity<Integer> completeResults(@RequestBody List<EquipmentPlanModel> defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.completeResults(defaultParam));
    }

    /**
     * 설비점검계획 점검완료 (진행상태 수정)
     * @param equipmentPlan
     * @return
     */
    @PutMapping(value="/result/complete")
    public ResponseEntity<Integer> completeResult(@RequestBody EquipmentPlanModel equipmentPlan) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.completeResult(equipmentPlan));
    }

    /**
     * 설비점검계획 삭제
     * @param equipmentPlans
     * @return
     */
    @DeleteMapping(value="/result")
    public ResponseEntity<Integer> deleteResult(@RequestBody List<EquipmentPlanModel> equipmentPlans) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.deleteResult(equipmentPlans));
    }

    /**
     *  개선 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/improve")
    public ResponseEntity<List<EquipmentImproveModel>> getEquipmentCheckImproves(@ModelAttribute EquipmentCausePreventionCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getEquipmentCheckImproves(defaultParam));
    }

    /**
     *  개선  저장 (insert, update)
     * @param defaultParam
     * @return
     */
    @PostMapping(value="/improve")
    public ResponseEntity<Integer> saveEquipmentCheckImprove(@RequestBody List<EquipmentImproveModel> defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.saveEquipmentCheckImprove(defaultParam));
    }

    /**
     *  개선 삭제
     * @param defaultParam
     * @return
     */
    @DeleteMapping(value="/improve")
    public ResponseEntity<Integer> deleteEquipmentCheckImprove(@RequestBody List<EquipmentImproveModel> defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.deleteEquipmentCheckImprove(defaultParam));
    }

    /**
     * 일상점검 계획 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/daily/plans")
    public ResponseEntity<List<DailyModel>> getDailyPlans(@ModelAttribute DailyCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getDailyPlans(defaultParam));
    }

    /**
     * 일상점검 계획 상세
     * @param dailyCheckId
     * @return
     */
    @GetMapping(value="/daily/plan/{dailyCheckId}")
    public ResponseEntity<DailyModel> getDailyPlan(@ModelAttribute DailyCriteria defaultParam, @PathVariable("dailyCheckId") String dailyCheckId) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getDailyPlan(defaultParam, dailyCheckId));
    }



    /**
     * 일상점검 계획별 설비 조회(모바일용)
     * @return
     */
    @GetMapping(value="/daily/plan/equipment/{dailyCheckId}")
    public ResponseEntity<DailyModel> getMobileDailyPlanEquipments(@ModelAttribute DailyCriteria defaultParam, @PathVariable("dailyCheckId") String dailyCheckId) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getMobileDailyPlanEquipments(defaultParam, dailyCheckId));
    }

    /**
     * 일상점검 계획 상세(모바일용)
     * @return
     */
    @GetMapping(value="/daily/plan/mobile")
    public ResponseEntity<DailyModel> getMobileDailyPlan(@ModelAttribute DailyCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getMobileDailyPlan(defaultParam));
    }

    /**
     * 설비코드 > 현재 날짜 기준 최근점검 가져오기
     * @return
     */
    @GetMapping(value="/daily/result/find")
    public ResponseEntity<DailyModel> getFindDailyPlan(@ModelAttribute DailyCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getFindDailyPlan(defaultParam));
    }

    /**
     * 일상점검 계획 등록
     * @param dailyModel
     * @return
     */
    @PostMapping(value="/daily/plan")
    public ResponseEntity<String> insertDailyPlan(@RequestBody DailyModel dailyModel) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.insertDailyPlan(dailyModel));
    }

    /**
     * 일상점검 계획 수정
     * @param dailyModel
     * @return
     */
    @PutMapping(value="/daily/plan")
    public ResponseEntity<String> updateDailyPlan(@RequestBody DailyModel dailyModel) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.updateDailyPlan(dailyModel));
    }

    /**
     * 일상점검 계획 계획완료 (진행상태 수정)
     * @param dailyModel
     * @return
     */
    @PutMapping(value="/daily/plan/complete")
    public ResponseEntity<String> completeDailyPlan(@RequestBody DailyModel dailyModel) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.completeDailyPlan(dailyModel));
    }

    /**
     * 일상점검 계획 삭제
     * @param dailyCheckId
     * @return
     */
    @DeleteMapping(value="/daily/plan/{dailyCheckId}")
    public ResponseEntity<Integer> deleteDailyPlan(@PathVariable("dailyCheckId") String dailyCheckId) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.deleteDailyPlan(dailyCheckId));
    }


    /**
     * 일상점검 결과 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/daily/new/result")
    public ResponseEntity<List<DailyResultModel>> getDailyNewResult(@ModelAttribute DailyCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.getDailyNewResult(defaultParam));
    }

    /**
     * 일상점검 결과 selectdata save
     * @param dailyResultModelList
     * @return
     */
    @PostMapping(value="/daily/new/result")
    public ResponseEntity<String> saveDailyNewResult(@RequestBody List<DailyResultModel> dailyResultModelList) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.saveDailyNewResult(dailyResultModelList));
    }

    /**
     * 음력 공휴일 > 양력으로 계산
     * @param year
     * @return
     */
    @GetMapping(value="/lunar/{year}")
    public ResponseEntity<String[]> LunarArray(@PathVariable("year") String year) throws Exception {
        return ResponseEntity.ok(equipmentPlanService.LunarArray(year));
    }

}
