package com.psm.boot.sop.controller;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.base.utils.Methods;
import com.psm.boot.sop.model.ImprovementModel;
import com.psm.boot.sop.model.ImprovementOtherModel;
import com.psm.boot.sop.model.ImprovementRateModel;
import com.psm.boot.sop.service.ImprovementService;

@RestController
@RequestMapping("/api/sop/ibm")
public class ImprovementController {
	@Autowired
	private ImprovementService improvementService;
	
	/**
	 * 개선 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/improvements")
	public ResponseEntity<List<ImprovementModel>> getImprovements(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(improvementService.getImprovements(defaultParam));
	}
	
	/**
	 * 개선 적합/보완 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/supple/improvements")
	public ResponseEntity<List<ImprovementModel>> getSuppleImprovements(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(improvementService.getSuppleImprovements(defaultParam));
	}
	
	/**
	 * 개선 정보
	 * @param sopImprovementId
	 * @return
	 */
    @GetMapping(value="/improvement/{sopImprovementId}")
	public ResponseEntity<ImprovementModel> getImprovement(@ModelAttribute ImprovementCriteria defaultParam, @PathVariable String sopImprovementId) throws Exception {
		return ResponseEntity.ok(improvementService.getImprovement(defaultParam, sopImprovementId));
	}
	
	/**
	 * 개선 등록(multi)
	 * @param List<ImprovementModel>
	 * @return
	 */
	@PostMapping(value="/improvements")
	public ResponseEntity<Integer> insertImprovements(@RequestBody List<ImprovementModel> improvementModels) throws Exception {
		return ResponseEntity.ok(improvementService.insertImprovements(improvementModels));
	}
	
	/**
	 * 개선 등록(single)
	 * @param ImprovementModel
	 * @return
	 */
	@PostMapping(value="/improvement")
	public ResponseEntity<String> insertImprovement(@RequestBody ImprovementModel improvementModel) throws Exception {
		return ResponseEntity.ok(improvementService.insertImprovement(improvementModel));
	}
	
	/**
	 * 개선 수정
	 * @param ImprovementModel
	 * @return
	 */
	@PutMapping(value="/improvement")
	public ResponseEntity<String> updateImprovement(@RequestBody ImprovementModel improvementModel) throws Exception {
		return ResponseEntity.ok(improvementService.updateImprovement(improvementModel));
	}
	
	/**
	 * 개선 삭제
	 * @param sopImprovementId
	 * @return
	 */
	@DeleteMapping(value="/improvement/{sopImprovementId}")
	public ResponseEntity<Integer> deleteImprovement(@PathVariable String sopImprovementId) throws Exception {
		return ResponseEntity.ok(improvementService.deleteImprovement(sopImprovementId));
	}
	
	/**
	 * 개선 결재
	 * @param ImprovementModel
	 * @return
	 */
	@PutMapping(value="/improvement/approval")
	public ResponseEntity<String> approvalImprovement(@RequestBody ImprovementModel improvementModel) throws Exception {
		return ResponseEntity.ok(improvementService.approvalImprovement(improvementModel));
	}
	
	/**
	 * 개선이행률 - 업무 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/improvement/task/status")
	public ResponseEntity<List<ImprovementRateModel>> getImprovementTaskStatus(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(improvementService.getImprovementTaskStatus(defaultParam));
	}
    
    /**
     * 개선이행률 - 요청부서 목록
     * @param 
     * @return
     */
    @GetMapping(value = "/improvement/requestDept/status")
    public ResponseEntity<List<ImprovementRateModel>> getImprovementRequestDeptStatus(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(improvementService.getImprovementRequestDeptStatus(defaultParam));
    }
	
	/**
	 * 개선이행률 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/improvement/status")
	public ResponseEntity<List<ImprovementModel>> getImprovementStatus(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(improvementService.getImprovementStatus(defaultParam));
	}
    
    /**
     * 개선결과보고서 목록
     * @param 
     * @return
     */
    @GetMapping(value = "/improvement/print")
    public @ResponseBody byte[] getImprovementPrint(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
    	return Methods.getFileToBytes(improvementService.getImprovementPrint(defaultParam));
    }
    
    /**
     * 개선목록(점검항목 외 개선목록)
     * @param ibmTaskTypeCd, relationTableKey
     * @return
     */
    @GetMapping(value = "/improvement/others")
	public ResponseEntity<List<ImprovementOtherModel>> getOtherImprovements(@ModelAttribute ImprovementCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(improvementService.getOtherImprovements(defaultParam));
	}
}
