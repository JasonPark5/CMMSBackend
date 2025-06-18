package com.psm.boot.wod.controller;

import java.util.List;

import com.psm.boot.wod.model.*;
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
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.wod.service.WorkOrderResultService;

@RestController
@RequestMapping("/api/wod/workorder")
public class WorkOrderResultController {
	@Autowired
	private WorkOrderResultService workOrderService;
    
    /**
     * 작업결과 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/result")
    public ResponseEntity<WorkOrderResultModel> getWorkOrderResult(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workOrderService.getWorkOrderResult(defaultParam));
    }
	
	/**
	 * 작업결과 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/result")
	public ResponseEntity<WorkOrderResultModel> insertWorkOrderResult(@RequestBody WorkOrderResultModel model) throws Exception {
    	workOrderService.insertWorkOrderResult(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 작업결과 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/result")
	public ResponseEntity<WorkOrderResultModel> updateWorkOrderResult(@RequestBody WorkOrderResultModel model) throws Exception {
    	workOrderService.updateWorkOrderResult(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 작업결과별 대상설비
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/result/equips")
	public ResponseEntity<List<WorkOrderResultEquipModel>> getWorkOrderResultEquips(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultEquips(defaultParam));
	}
	/**
	 * 작업결과별 대상설비 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/result/equip")
	public ResponseEntity<Integer> insertWorkOrderResultEquip(@RequestBody List<WorkOrderResultEquipModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderResultEquip(model));
	}
	/**
	 * 작업결과별 대상설비 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/equip")
	public ResponseEntity<Integer> deleteWorkOrderResultEquip(@RequestBody List<WorkOrderResultEquipModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultEquip(model));
	}
	/**
	 * 작업결과별 작업계획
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
	 * 작업결과별 작업계획 저장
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
	 * 작업계획 서비스
	 * @param
	 * @return
	 */
    @GetMapping(value = "/result/allsubs")
	public ResponseEntity<WorkOrderResultWorkSubModel> getWorkOrderResultAllSubs(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultAllSubs(defaultParam));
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
	 * 작업결과 작업자재
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/result/materials")
	public ResponseEntity<List<WorkOrderResultMaterialModel>> getWorkOrderResultMaterials(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultMaterials(defaultParam));
	}
	/**
	 * 작업결과 작업자재 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/result/material")
	public ResponseEntity<Integer> saveWorkOrderResultMaterial(@RequestBody List<WorkOrderResultMaterialModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderResultMaterial(model));
	}
	/**
	 * 작업결과 작업자재 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/material")
	public ResponseEntity<Integer> deleteWorkOrderResultMaterial(@RequestBody List<WorkOrderResultMaterialModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultMaterial(model));
	}

	/**
	 * 작업결과 서비스
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/result/services")
	public ResponseEntity<List<WorkOrderResultServiceModel>> getWorkOrderResultServices(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderResultServices(defaultParam));
	}
	/**
	 * 작업결과 서비스 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/result/service")
	public ResponseEntity<Integer> saveWorkOrderResultService(@RequestBody List<WorkOrderResultServiceModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderResultService(model));
	}
	/**
	 * 작업결과 서비스 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/service")
	public ResponseEntity<Integer> deleteWorkOrderResultService(@RequestBody List<WorkOrderResultServiceModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultService(model));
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
	 * 정산규칙 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/cost")
	public ResponseEntity<Integer> deleteWorkOrderResultCost(@RequestBody List<WorkOrderResultCostModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultCost(model));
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

}
