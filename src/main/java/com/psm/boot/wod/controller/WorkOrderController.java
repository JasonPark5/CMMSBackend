package com.psm.boot.wod.controller;

import java.io.*;
import java.util.List;

import com.psm.boot.base.utils.Methods;
import com.psm.boot.mdm.model.SwsModel;
import com.psm.boot.sop.controller.WorkPermitCriteria;
import com.psm.boot.wod.model.*;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.psm.boot.wod.service.WorkOrderService;

@RestController
@RequestMapping("/api/wod/workorder")
public class WorkOrderController {
	@Autowired
	private WorkOrderService workOrderService;

	/**
	 * 일일작업계획 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/dailyplans")
	public ResponseEntity<List<WorkOrderDailyPlanModel>> getWorkOrderDailyPlans(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderDailyPlans(defaultParam));
	}
	/**
	 * 작업상태변경
	 * @param 
	 * @return
	 */
    @PutMapping(value="/result/step")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlanByStep(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlanByStep(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 정비오더 작성 시작 (작업요청서 있는 경우)
	 * @param 
	 * @return
	 */
    @PutMapping(value="/plan/start")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlanStart(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlanStart(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 작업요청반려
	 * @param 
	 * @return
	 */
    @PutMapping(value="/plan/cancel")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlanCancel(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlanCancel(model);
		return ResponseEntity.ok(model);
	}
	/**
	  * 작업지시 정보
	  * @param
	  * @return
	  */
	 @GetMapping(value = "/plan/instruct")
	 public ResponseEntity<WorkOrderPlanModel> getWorkOrderPlanInstruct(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanInstruct(defaultParam));
	 }
	/**
	 * 작업지시 저장
	 * @param
	 * @return
	 */
    @PutMapping(value="/plan/instruct")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlanInstruct(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlanInstruct(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 정비오더 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plans")
	public ResponseEntity<List<WorkOrderPlanModel>> getWorkOrderPlans(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlans(defaultParam));
	}
    @GetMapping(value = "/plans/calendar")
	public ResponseEntity<List<WorkOrderPlanCalendarModel>> getWorkOrderPlansCalendar(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlansCalendar(defaultParam));
	}
    
    /**
     * 정비오더 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/plan")
    public ResponseEntity<WorkOrderPlanModel> getWorkOrderPlan(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workOrderService.getWorkOrderPlan(defaultParam));
    }

    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/result")
    public ResponseEntity<WorkOrderPlanModel> getWorkResultPlan(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workOrderService.getWorkResultPlan(defaultParam));
    }

    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/plan/copy")
    public ResponseEntity<WorkOrderPlanModel> getWorkOrderCopyPlan(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workOrderService.getWorkOrderCopyPlan(defaultParam));
    }
    /**
     * 정비오더 정보
     * @param
     * @return
     */
    @GetMapping(value = "/plan/find")
    public ResponseEntity<WorkOrderPlanModel> getWorkOrderFindPlan(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workOrderService.getWorkOrderFindPlan(defaultParam));
    }
	/**
	 * 정비오더 불러오기 저장
	 * @param
	 * @return
	 */
    @PostMapping(value="/plan/copy")
	public ResponseEntity<WorkOrderPlanModel> copyWorkOrder(@RequestBody WorkOrderPlanModel model) throws Exception {
		workOrderService.copyWorkOrder(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 정비오더 불러오기 저장 (정비요청 있는 경우)
	 * @param
	 * @return
	 */
	@PutMapping(value="/plan/copy")
	public ResponseEntity<WorkOrderPlanModel> copyWorkOrderExistsRequest(@RequestBody WorkOrderPlanModel model) throws Exception {
		workOrderService.copyWorkOrderExistsRequest(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 정비오더 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/plan")
	public ResponseEntity<WorkOrderPlanModel> insertWorkOrderPlan(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.insertWorkOrderPlan(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 정비오더 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/plan")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlan(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlan(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 정비오더 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/plan/{workPlanId}")
	public ResponseEntity<Integer> deleteWorkOrderPlan(@PathVariable String workPlanId) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlan(workPlanId));
	}

	/**
	 * 정비오더별 대상설비
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plan/equips")
	public ResponseEntity<List<WorkOrderPlanEquipModel>> getWorkOrderPlanEquips(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanEquips(defaultParam));
	}
	/**
	 * 정비오더별 대상설비 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/equip")
	public ResponseEntity<Integer> insertWorkOrderPlanEquip(@RequestBody List<WorkOrderPlanEquipModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderPlanEquip(model));
	}
	/**
	 * 정비오더별 접수여부
	 * @param
	 * @return
	 */
	@PutMapping(value="/plan/recipt")
	public ResponseEntity<Integer> updateWorkOrderPlanReciptFlag(@RequestBody WorkOrderPlanModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.updateWorkOrderPlanReciptFlag(model));
	}
	/**
	 * 정비오더별 대상설비 삭제(복수)
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/equip")
	public ResponseEntity<Integer> deleteWorkOrderPlanEquips(@RequestBody List<WorkOrderPlanEquipModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanEquips(model));
	}
	/**
	 * 정비오더별 대상설비 삭제
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/plan/equip/{equipmentCd}/{workPlanId}")
	public ResponseEntity<Integer> deleteWorkOrderPlanEquip(@PathVariable("equipmentCd") String equipmentCd, @PathVariable("workPlanId") String workPlanId) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanEquip(equipmentCd, workPlanId));
	}
	/**
	 * 정비오더별 작업계획
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plan/works")
	public ResponseEntity<List<WorkOrderPlanWorkModel>> getWorkOrderPlanWorks(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanWorks(defaultParam));
	}
    @GetMapping(value = "/plan/work")
	public ResponseEntity<WorkOrderPlanWorkModel> getWorkOrderPlanWork(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanWork(defaultParam));
	}

	/**
	 * 작업지시서 출력
	 * @param WorkOrderCriteria
	 * @return
	 */
	@GetMapping(value="/plan/work/print")
	public @ResponseBody
	byte[] printWorkOrderWork(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return Methods.getFileToBytes(workOrderService.printWorkOrderWork(defaultParam));
	}

	/**
	 * 정비오더별 작업계획 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/work")
	public ResponseEntity<String> insertWorkOrderPlanWork(@RequestBody WorkOrderPlanWorkModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderPlanWork(model));
	}
	@PutMapping(value="/plan/work")
	public ResponseEntity<String> updateWorkOrderPlanWork(@RequestBody WorkOrderPlanWorkModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.updateWorkOrderPlanWork(model));
	}
	@DeleteMapping(value="/plan/work/{workPlanWorkId}")
	public ResponseEntity<Integer> deleteWorkOrderPlanWork(@PathVariable String workPlanWorkId) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanWork(workPlanWorkId));
	}

	/**
	 * 작업계획 작업자재
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plan/materials")
	public ResponseEntity<List<WorkOrderPlanMaterialModel>> getWorkOrderPlanMaterials(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanMaterials(defaultParam));
	}
	/**
	 * 작업계획 작업자재 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/material")
	public ResponseEntity<Integer> saveWorkOrderPlanMaterial(@RequestBody List<WorkOrderPlanMaterialModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderPlanMaterial(model));
	}
	/**
	 * 작업계획 작업자재 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/material")
	public ResponseEntity<Integer> deleteWorkOrderPlanMaterial(@RequestBody List<WorkOrderPlanMaterialModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanMaterial(model));
	}

	/**
	 * 작업계획 서비스
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plan/services")
	public ResponseEntity<List<WorkOrderPlanServiceModel>> getWorkOrderPlanServices(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanServices(defaultParam));
	}
	/**
	 * 작업계획 서비스 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/service")
	public ResponseEntity<Integer> saveWorkOrderPlanService(@RequestBody List<WorkOrderPlanServiceModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderPlanService(model));
	}
	/**
	 * 작업계획 서비스 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/service")
	public ResponseEntity<Integer> deleteWorkOrderPlanService(@RequestBody List<WorkOrderPlanServiceModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanService(model));
	}
	/**
	 * 정산규칙 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/cost")
	public ResponseEntity<Integer> deleteWorkOrderPlanCost(@RequestBody List<WorkOrderPlanCostModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanCost(model));
	}

	/**
	 * 작업계획 서비스
	 * @param
	 * @return
	 */
    @GetMapping(value = "/plan/allsubs")
	public ResponseEntity<WorkOrderPlanWorkSubModel> getWorkOrderPlanAllSubs(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanAllSubs(defaultParam));
	}
	/**
	 * 작업계획 인력 가용성
	 * @param
	 * @return
	 */
    @GetMapping(value = "/plan/workers")
	public ResponseEntity<List<WorkOrderPlanWorkerModel>> getWorkOrderPlanAllWorkers(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanAllWorkers(defaultParam));
	}

	/**
	 * 작업계획서 출력
	 * @param sopWorkPermitId
	 * @return
	 */
	@GetMapping(value="/plan/{workPlanId}")
	public @ResponseBody
	byte[] printWorkOrder(@ModelAttribute WorkOrderCriteria defaultParam
			, @PathVariable("workPlanId") String workPlanId) throws Exception {
		return Methods.getFileToBytes(workOrderService.printWorkOrder(defaultParam, workPlanId));
	}
	/**
	 * 작업지시서 출력
	 * @param sopWorkPermitId
	 * @return
	 */
	@GetMapping(value="/plan/instruct/print/{workPlanId}")
	public @ResponseBody
	byte[] printWorkOrderInstruct(@ModelAttribute WorkOrderCriteria defaultParam, @PathVariable("workPlanId") String workPlanId) throws Exception {
		return Methods.getFileToBytes(workOrderService.printWorkOrderInstruct(defaultParam, workPlanId));
	}



	/**
	 * 정비오더별 작업결과
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/works")
	public ResponseEntity<List<WorkOrderResultWorkModel>> getWorkOrderResultWorks(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultWorks(defaultParam));
	}
	@GetMapping(value = "/result/work")
	public ResponseEntity<WorkOrderResultWorkModel> getWorkOrderResultWork(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultWork(defaultParam));
	}

	/**
	 * 정비오더별 작업결과 저장
	 * @param
	 * @return
	 */
	@PostMapping(value="/result/work")
	public ResponseEntity<String> insertWorkOrderResultWork(@RequestBody WorkOrderResultWorkModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderResultWork(model));
	}
	@PutMapping(value="/result/work")
	public ResponseEntity<String> updateWorkOrderResultWork(@RequestBody WorkOrderResultWorkModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.updateWorkOrderResultWork(model));
	}

	@DeleteMapping(value="/result/work/{workPlanWorkId}")
	public ResponseEntity<Integer> deleteWorkOrderResultWork(@PathVariable String workPlanWorkId) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultWork(workPlanWorkId));
	}
	/**
	 * 일일작업계획
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/work/daily")
	public ResponseEntity<WorkOrderResultWorkDailyModel> getWorkOrderResultWorkDaily(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultWorkDaily(defaultParam));
	}
	@PostMapping(value="/result/work/daily")
	public ResponseEntity<WorkOrderResultWorkDailyModel> insertWorkOrderResultWorkDaily(@RequestBody WorkOrderResultWorkDailyModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderResultWorkDaily(model));
	}
	@PutMapping(value="/result/work/daily")
	public ResponseEntity<WorkOrderResultWorkDailyModel> updateWorkOrderResultWorkDaily(@RequestBody WorkOrderResultWorkDailyModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.updateWorkOrderResultWorkDaily(model));
	}

	/**
	 * 작업결과 설비별 고장정보
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/breakdown")
	public ResponseEntity<WorkOrderResultBreakdownModel> getWorkOrderResultBreakdown(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultBreakdown(defaultParam));
	}
	@GetMapping(value = "/result/breakdown/prev")
	public ResponseEntity<WorkOrderResultBreakdownModel> getPrevBreakdownDate(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getPrevBreakdownDate(defaultParam));
	}
	/**
	 * 작업결과 설비별 고장정보 저장
	 * @param
	 * @return
	 */
	@PostMapping(value="/result/breakdown")
	public ResponseEntity<Integer> insertWorkOrderResultBreakdown(@RequestBody WorkOrderResultBreakdownModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderResultBreakdown(model));
	}
	/**
	 * 작업결과 설비별 고장정보 수정
	 * @param
	 * @return
	 */
	@PutMapping(value="/result/breakdown")
	public ResponseEntity<Integer> updateWorkOrderResultBreakdown(@RequestBody WorkOrderResultBreakdownModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.updateWorkOrderResultBreakdown(model));
	}
	/**
	 * 작업계획 인력 가용성
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/workers")
	public ResponseEntity<List<WorkOrderResultWorkerModel>> getWorkOrderResultAllWorkers(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultAllWorkers(defaultParam));
	}

	/**
	 * 작업계획 인력 가용성
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/workers2")
	public ResponseEntity<List<WorkOrderResultWorkerModel>> getWorkOrderResultAllWorkers2(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultAllWorkers2(defaultParam));
	}

	/**
	 * 수선비 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/cost/list")
	public ResponseEntity<List<WorkOrderResultMaintanenceCostModel>> getWorkOrderResultMaintanenceCosts(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultMaintanenceCosts(defaultParam));
	}


	/**
	 * 작업계획 서비스
	 * @param
	 * @return
	 */
	@GetMapping(value = "/result/allsubs")
	public ResponseEntity<WorkOrderResultWorkSubModel> getWorkOrderResultAllSubs(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultAllSubs(defaultParam));
	}

}
