package com.psm.boot.test.controller;

import com.psm.boot.base.utils.Methods;
import com.psm.boot.test.model.*;
import com.psm.boot.test.service.WorkOrderTestService;
import com.psm.boot.wod.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test/wod/workorder")
public class WorkOrderTestController {
    @Autowired
    private WorkOrderTestService workOrderTestService;

    /**
     * 정비오더 목록
     * @param
     * @return
     */
    @GetMapping(value = "/plans")
    public ResponseEntity<List<WorkOrderPlanListTestModel>> getWorkOrderPlans(
            @ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlans(defaultParam));
    }

    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/plan")
    public ResponseEntity<WorkOrderPlanDetailTestModel> getWorkOrderPlan(
            @ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlan(defaultParam));
    }

    /**
     * 정비오더 시작 (정비요청 포함)
     * @param
     * @return
     */
    @PutMapping(value="/plan/start")
    public ResponseEntity<WorkOrderPlanDetailTestModel> updateWorkOrderPlanStart(
            @RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.updateWorkOrderPlanStart(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 작업요청 반려
     * @param
     * @return
     */
    @PutMapping(value = "/plan/cancel")
    public ResponseEntity<WorkOrderPlanDetailTestModel> updateWorkOrderPlanCancel
    (@RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.updateWorkOrderPlanCancel(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 정비오더 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/plan/{workPlanId}")
    public ResponseEntity<Integer> deleteWorkOrderPlan(@PathVariable String workPlanId) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlan(workPlanId));
    }

    /**
     * 정비오더 수정
     * @param
     * @return
     */
    @PutMapping(value="/plan")
    public ResponseEntity<WorkOrderPlanDetailTestModel> updateWorkOrderPlan(
            @RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.updateWorkOrderPlan(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 정비오더별 대상설비
     * @param
     * @return
     */
    @GetMapping(value = "/plan/equips")
    public ResponseEntity<List<WorkOrderPlanEquipTestModel>> getWorkOrderPlanEquips(
            @ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanEquips(defaultParam));
    }

    /**
     * 정비오더별 대상설비 삭제(복수)
     * @param
     * @return
     */
    @DeleteMapping(value="/plan/equip")
    public ResponseEntity<Integer> deleteWorkOrderPlanEquips(@RequestBody List<WorkOrderPlanEquipTestModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlanEquips(model));
    }

    /**
     * 정산규칙 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/plan/cost")
    public ResponseEntity<Integer> deleteWorkOrderPlanCost(@RequestBody List<WorkOrderPlanCostTestModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlanCost(model));
    }

    /**
     * 작업계획서 출력
     * @param workPlanId
     * @return
     */
    @GetMapping(value = "/plan/{workPlanId}")
    public @ResponseBody byte[] printWorkOrder(@ModelAttribute WorkOrderTestCriteria defaultParam
                , @PathVariable("workPlanId") String workPlanId) throws Exception {
        return Methods.getFileToBytes(workOrderTestService.printWorkOrder(defaultParam, workPlanId));
    }

    /**
     * 정비오더별 작업계획
     * @param
     * @return
     */
    @GetMapping(value = "/plan/works")
    public ResponseEntity<List<WorkOrderPlanWorkTestModel>> getWorkOrderPlanWorks(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanWorks(defaultParam));
    }
    @GetMapping(value = "/plan/work")
    public ResponseEntity<WorkOrderPlanWorkTestModel> getWorkOrderPlanWork(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanWork(defaultParam));
    }

    /**
     * 일일작업계획 목록
     * @param
     * @return
     */
    @GetMapping(value = "/dailyplans")
    public ResponseEntity<List<WorkOrderDailyPlanModel>> getWorkOrderDailyPlans(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderDailyPlans(defaultParam));
    }
    /**
     * 작업상태변경
     * @param
     * @return
     */
    @PutMapping(value="/result/step")
    public ResponseEntity<WorkOrderPlanDetailTestModel> updateWorkOrderPlanByStep(@RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.updateWorkOrderPlanByStep(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 작업지시 정보
     * @param
     * @return
     */
    @GetMapping(value = "/plan/instruct")
    public ResponseEntity<WorkOrderPlanDetailTestModel> getWorkOrderPlanInstruct(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanInstruct(defaultParam));
    }
    /**
     * 작업지시 저장
     * @param
     * @return
     */
    @PutMapping(value="/plan/instruct")
    public ResponseEntity<WorkOrderPlanDetailTestModel> updateWorkOrderPlanInstruct(@RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.updateWorkOrderPlanInstruct(model);
        return ResponseEntity.ok(model);
    }

    @GetMapping(value = "/plans/calendar")
    public ResponseEntity<List<WorkOrderPlanCalendarModel>> getWorkOrderPlansCalendar(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlansCalendar(defaultParam));
    }

    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/result")
    public ResponseEntity<WorkOrderPlanDetailTestModel> getWorkResultPlan(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkResultPlan(defaultParam));
    }

    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/plan/copy")
    public ResponseEntity<WorkOrderPlanDetailTestModel> getWorkOrderCopyPlan(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderCopyPlan(defaultParam));
    }
    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/plan/find")
    public ResponseEntity<WorkOrderPlanDetailTestModel> getWorkOrderFindPlan(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderFindPlan(defaultParam));
    }
    /**
     * 정비오더 불러오기 저장
     * @param
     * @return
     */
    @PostMapping(value="/plan/copy")
    public ResponseEntity<WorkOrderPlanDetailTestModel> copyWorkOrder(@RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.copyWorkOrder(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 정비오더 저장
     * @param
     * @return
     */
    @PostMapping(value="/plan")
    public ResponseEntity<WorkOrderPlanDetailTestModel> insertWorkOrderPlan(@RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        workOrderTestService.insertWorkOrderPlan(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 정비오더별 대상설비 저장
     * @param
     * @return
     */
    @PostMapping(value="/plan/equip")
    public ResponseEntity<Integer> insertWorkOrderPlanEquip(@RequestBody List<WorkOrderPlanEquipTestModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.insertWorkOrderPlanEquip(model));
    }
    /**
     * 정비오더별 접수여부
     * @param
     * @return
     */
    @PutMapping(value="/plan/recipt")
    public ResponseEntity<Integer> updateWorkOrderPlanReciptFlag(@RequestBody WorkOrderPlanDetailTestModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.updateWorkOrderPlanReciptFlag(model));
    }

    /**
     * 정비오더별 대상설비 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/plan/equip/{equipmentCd}/{workPlanId}")
    public ResponseEntity<Integer> deleteWorkOrderPlanEquip(@PathVariable("equipmentCd") String equipmentCd, @PathVariable("workPlanId") String workPlanId) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlanEquip(equipmentCd, workPlanId));
    }

    /**
     * 작업지시서 출력
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/plan/work/print")
    public @ResponseBody
    byte[] printWorkOrderWork(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return Methods.getFileToBytes(workOrderTestService.printWorkOrderWork(defaultParam));
    }

    /**
     * 정비오더별 작업계획 저장
     * @param
     * @return
     */
    @PostMapping(value="/plan/work")
    public ResponseEntity<String> insertWorkOrderPlanWork(@RequestBody WorkOrderPlanWorkTestModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.insertWorkOrderPlanWork(model));
    }
    @PutMapping(value="/plan/work")
    public ResponseEntity<String> updateWorkOrderPlanWork(@RequestBody WorkOrderPlanWorkTestModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.updateWorkOrderPlanWork(model));
    }
    @DeleteMapping(value="/plan/work/{workPlanWorkId}")
    public ResponseEntity<Integer> deleteWorkOrderPlanWork(@PathVariable String workPlanWorkId) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlanWork(workPlanWorkId));
    }

    /**
     * 작업계획 작업자재
     * @param
     * @return
     */
    @GetMapping(value = "/plan/materials")
    public ResponseEntity<List<WorkOrderPlanMaterialModel>> getWorkOrderPlanMaterials(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanMaterials(defaultParam));
    }
    /**
     * 작업계획 작업자재 저장
     * @param
     * @return
     */
    @PostMapping(value="/plan/material")
    public ResponseEntity<Integer> saveWorkOrderPlanMaterial(@RequestBody List<WorkOrderPlanMaterialModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.saveWorkOrderPlanMaterial(model));
    }
    /**
     * 작업계획 작업자재 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/plan/material")
    public ResponseEntity<Integer> deleteWorkOrderPlanMaterial(@RequestBody List<WorkOrderPlanMaterialModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlanMaterial(model));
    }

    /**
     * 작업계획 서비스
     * @param
     * @return
     */
    @GetMapping(value = "/plan/services")
    public ResponseEntity<List<WorkOrderPlanServiceModel>> getWorkOrderPlanServices(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanServices(defaultParam));
    }
    /**
     * 작업계획 서비스 저장
     * @param
     * @return
     */
    @PostMapping(value="/plan/service")
    public ResponseEntity<Integer> saveWorkOrderPlanService(@RequestBody List<WorkOrderPlanServiceModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.saveWorkOrderPlanService(model));
    }
    /**
     * 작업계획 서비스 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/plan/service")
    public ResponseEntity<Integer> deleteWorkOrderPlanService(@RequestBody List<WorkOrderPlanServiceModel> model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderPlanService(model));
    }

    /**
     * 작업계획 서비스
     * @param
     * @return
     */
    @GetMapping(value = "/plan/allsubs")
    public ResponseEntity<WorkOrderPlanWorkSubModel> getWorkOrderPlanAllSubs(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanAllSubs(defaultParam));
    }
    /**
     * 작업계획 인력 가용성
     * @param
     * @return
     */
    @GetMapping(value = "/plan/workers")
    public ResponseEntity<List<WorkOrderPlanWorkerModel>> getWorkOrderPlanAllWorkers(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderPlanAllWorkers(defaultParam));
    }

    /**
     * 작업지시서 출력
     * @param workPlanId
     * @return
     */
    @GetMapping(value="/plan/instruct/print/{workPlanId}")
    public @ResponseBody
    byte[] printWorkOrderInstruct(@ModelAttribute WorkOrderTestCriteria defaultParam, @PathVariable("workPlanId") String workPlanId) throws Exception {
        return Methods.getFileToBytes(workOrderTestService.printWorkOrderInstruct(defaultParam, workPlanId));
    }



    /**
     * 정비오더별 작업결과
     * @param
     * @return
     */
    @GetMapping(value = "/result/works")
    public ResponseEntity<List<WorkOrderResultWorkModel>> getWorkOrderResultWorks(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultWorks(defaultParam));
    }
    @GetMapping(value = "/result/work")
    public ResponseEntity<WorkOrderResultWorkModel> getWorkOrderResultWork(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultWork(defaultParam));
    }

    /**
     * 정비오더별 작업결과 저장
     * @param
     * @return
     */
    @PostMapping(value="/result/work")
    public ResponseEntity<String> insertWorkOrderResultWork(@RequestBody WorkOrderResultWorkModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.insertWorkOrderResultWork(model));
    }
    @PutMapping(value="/result/work")
    public ResponseEntity<String> updateWorkOrderResultWork(@RequestBody WorkOrderResultWorkModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.updateWorkOrderResultWork(model));
    }

    @DeleteMapping(value="/result/work/{workPlanWorkId}")
    public ResponseEntity<Integer> deleteWorkOrderResultWork(@PathVariable String workPlanWorkId) throws Exception {
        return ResponseEntity.ok(workOrderTestService.deleteWorkOrderResultWork(workPlanWorkId));
    }
    /**
     * 일일작업계획
     * @param
     * @return
     */
    @GetMapping(value = "/result/work/daily")
    public ResponseEntity<WorkOrderResultWorkDailyModel> getWorkOrderResultWorkDaily(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultWorkDaily(defaultParam));
    }
    @PostMapping(value="/result/work/daily")
    public ResponseEntity<WorkOrderResultWorkDailyModel> insertWorkOrderResultWorkDaily(@RequestBody WorkOrderResultWorkDailyModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.insertWorkOrderResultWorkDaily(model));
    }
    @PutMapping(value="/result/work/daily")
    public ResponseEntity<WorkOrderResultWorkDailyModel> updateWorkOrderResultWorkDaily(@RequestBody WorkOrderResultWorkDailyModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.updateWorkOrderResultWorkDaily(model));
    }

    /**
     * 작업결과 설비별 고장정보
     * @param
     * @return
     */
    @GetMapping(value = "/result/breakdown")
    public ResponseEntity<WorkOrderResultBreakdownTestModel> getWorkOrderResultBreakdown(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultBreakdown(defaultParam));
    }
    @GetMapping(value = "/result/breakdown/prev")
    public ResponseEntity<WorkOrderResultBreakdownTestModel> getPrevBreakdownDate(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getPrevBreakdownDate(defaultParam));
    }
    /**
     * 작업결과 설비별 고장정보 저장
     * @param
     * @return
     */
    @PostMapping(value="/result/breakdown")
    public ResponseEntity<Integer> insertWorkOrderResultBreakdown(@RequestBody WorkOrderResultBreakdownTestModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.insertWorkOrderResultBreakdown(model));
    }
    /**
     * 작업결과 설비별 고장정보 수정
     * @param
     * @return
     */
    @PutMapping(value="/result/breakdown")
    public ResponseEntity<Integer> updateWorkOrderResultBreakdown(@RequestBody WorkOrderResultBreakdownTestModel model) throws Exception {
        return ResponseEntity.ok(workOrderTestService.updateWorkOrderResultBreakdown(model));
    }
    /**
     * 작업계획 인력 가용성
     * @param
     * @return
     */
    @GetMapping(value = "/result/workers")
    public ResponseEntity<List<WorkOrderResultWorkerModel>> getWorkOrderResultAllWorkers(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultAllWorkers(defaultParam));
    }

    /**
     * 작업계획 인력 가용성
     * @param
     * @return
     */
    @GetMapping(value = "/result/workers2")
    public ResponseEntity<List<WorkOrderResultWorkerModel>> getWorkOrderResultAllWorkers2(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultAllWorkers2(defaultParam));
    }

    /**
     * 수선비 목록
     * @param
     * @return
     */
    @GetMapping(value = "/result/cost/list")
    public ResponseEntity<List<WorkOrderResultMaintanenceCostModel>> getWorkOrderResultMaintanenceCosts(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultMaintanenceCosts(defaultParam));
    }


    /**
     * 작업계획 서비스
     * @param
     * @return
     */
    @GetMapping(value = "/result/allsubs")
    public ResponseEntity<WorkOrderResultWorkSubModel> getWorkOrderResultAllSubs(@ModelAttribute WorkOrderTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workOrderTestService.getWorkOrderResultAllSubs(defaultParam));
    }
}
