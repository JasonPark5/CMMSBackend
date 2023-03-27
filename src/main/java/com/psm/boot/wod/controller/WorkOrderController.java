package com.psm.boot.wod.controller;

import java.util.List;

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

import com.psm.boot.wod.model.WorkOrderPlanAllModel;
import com.psm.boot.wod.model.WorkOrderPlanCalendarModel;
import com.psm.boot.wod.model.WorkOrderPlanCopyModel;
import com.psm.boot.wod.model.WorkOrderPlanMaterialModel;
import com.psm.boot.wod.model.WorkOrderPlanModel;
import com.psm.boot.wod.model.WorkOrderPlanServiceModel;
import com.psm.boot.wod.model.WorkOrderPlanStepModel;
import com.psm.boot.wod.model.WorkOrderPlanSwpModel;
import com.psm.boot.wod.model.WorkOrderPlanToolModel;
import com.psm.boot.wod.model.WorkOrderPlanWorkerModel;
import com.psm.boot.wod.model.WorkOrderResultMaterialModel;
import com.psm.boot.wod.model.WorkOrderResultModel;
import com.psm.boot.wod.model.WorkOrderResultServiceModel;
import com.psm.boot.wod.model.WorkOrderResultToolModel;
import com.psm.boot.wod.model.WorkOrderResultWorkerModel;
import com.psm.boot.wod.service.WorkOrderService;

@RestController
@RequestMapping("/api/wod/workorder")
public class WorkOrderController {
	@Autowired
	private WorkOrderService workOrderService;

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
	 * 작업계획 작성 시작 (작업요청서 있는 경우)
	 * @param 
	 * @return
	 */
    @PutMapping(value="/plan/start")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlanStart(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlanStart(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 작업취소
	 * @param 
	 * @return
	 */
    @PutMapping(value="/plan/cancel")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlanCancel(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlanCancel(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 작업계획 목록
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
     * 작업계획 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/plan")
    public ResponseEntity<WorkOrderPlanModel> getWorkOrderPlan(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workOrderService.getWorkOrderPlan(defaultParam));
    }
	
	/**
	 * 작업계획 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/plan")
	public ResponseEntity<WorkOrderPlanModel> insertWorkOrderPlan(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.insertWorkOrderPlan(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 작업계획 복사
	 * @param 
	 * @return
	 */
    @PostMapping(value="/plan/copy")
	public ResponseEntity<WorkOrderPlanCopyModel> saveWorkOrderPlanCopy(@RequestBody WorkOrderPlanCopyModel model) throws Exception {
    	workOrderService.saveWorkOrderPlanCopy(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 작업계획 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/plan")
	public ResponseEntity<WorkOrderPlanModel> updateWorkOrderPlan(@RequestBody WorkOrderPlanModel model) throws Exception {
    	workOrderService.updateWorkOrderPlan(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 작업계획 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/plan/{workPlanId}")
	public ResponseEntity<Integer> deleteWorkOrderPlan(@PathVariable String workPlanId) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlan(workPlanId));
	}
    
	/**
	 * 작업계획 그외정보 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plan/all")
	public ResponseEntity<WorkOrderPlanAllModel> getWorkOrderPlanAlls(@ModelAttribute WorkOrderCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workOrderService.getWorkOrderPlanAlls(defaultParam));
	}
	/**
	 * 작업계획 그외정보 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/all")
	public ResponseEntity<Integer> saveWorkOrderPlanAll(@RequestBody WorkOrderPlanAllModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderPlanAll(model));
	}
	/**
	 * 작업계획 안전작업표준에서 가져오기
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/all/standard")
	public ResponseEntity<Integer> saveWorkOrderPlanAllStandard(@RequestBody WorkOrderPlanModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderPlanAllStandard(model));
	}
	/**
	 * 작업계획 작업단계 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/step/del")
	public ResponseEntity<Integer> deleteWorkOrderPlanStep(@RequestBody List<WorkOrderPlanStepModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanStep(model));
	}
	/**
	 * 작업계획 작업자재 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/material/del")
	public ResponseEntity<Integer> deleteWorkOrderPlanMaterial(@RequestBody List<WorkOrderPlanMaterialModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanMaterial(model));
	}
	/**
	 * 작업계획 서비스 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/service/del")
	public ResponseEntity<Integer> deleteWorkOrderPlanService(@RequestBody List<WorkOrderPlanServiceModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanService(model));
	}
	/**
	 * 작업계획 작업자 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/worker/del")
	public ResponseEntity<Integer> deleteWorkOrderPlanWorker(@RequestBody List<WorkOrderPlanWorkerModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanWorker(model));
	}
	/**
	 * 작업계획 공구 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/plan/tool/del")
	public ResponseEntity<Integer> deleteWorkOrderPlanTool(@RequestBody List<WorkOrderPlanToolModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanTool(model));
	}
    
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
	 * 작업결과 작업자재 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/material/del")
	public ResponseEntity<Integer> deleteWorkOrderResultMaterial(@RequestBody List<WorkOrderResultMaterialModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultMaterial(model));
	}
	/**
	 * 작업결과 서비스 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/service/del")
	public ResponseEntity<Integer> deleteWorkOrderResultService(@RequestBody List<WorkOrderResultServiceModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultService(model));
	}
	/**
	 * 작업결과 작업자 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/worker/del")
	public ResponseEntity<Integer> deleteWorkOrderResultWorker(@RequestBody List<WorkOrderResultWorkerModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultWorker(model));
	}
	/**
	 * 작업결과 공구 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/tool/del")
	public ResponseEntity<Integer> deleteWorkOrderResultTool(@RequestBody List<WorkOrderResultToolModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderResultTool(model));
	}
	

	/**
	 * 작업결과연결작업허가서 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/result/swp")
	public ResponseEntity<Integer> insertWorkOrderPlanSwp(@RequestBody List<WorkOrderPlanSwpModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.insertWorkOrderPlanSwp(model));
	}
	/**
	 * 작업결과연결작업허가서 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/result/swp")
	public ResponseEntity<Integer> deleteWorkOrderPlanSwp(@RequestBody List<WorkOrderPlanSwpModel> model) throws Exception {
		return ResponseEntity.ok(workOrderService.deleteWorkOrderPlanSwp(model));
	}
	/**
	 * 기존 작업계획 가져오기
	 * @param 
	 * @return
	 */
	@PostMapping(value="/plan/all/othercopy")
	public ResponseEntity<Integer> saveWorkOrderPlanAllOther(@RequestBody WorkOrderPlanModel model) throws Exception {
		return ResponseEntity.ok(workOrderService.saveWorkOrderPlanAllOther(model));
	}
}
