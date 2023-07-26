package com.psm.boot.sys.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.StepperGrpModel;
import com.psm.boot.sys.model.StepperMstModel;
import com.psm.boot.sys.service.StepperService;

/**
 * 스탭퍼 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys/stepper")
public class StepperController {
	@Autowired
	private StepperService stepperService;
	
	
	/**
	 * 스탭퍼 그룹 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/grps")
	public ResponseEntity<List<StepperGrpModel>> getStepperGrps(@ModelAttribute StepperCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(stepperService.getStepperGrps(defaultParam));
	}

	/**
	 * 스탭퍼 그룹 상세조회
	 * @param
	 * @return
	 */
    @GetMapping(value = "/grp/{stepperGrpCd}")
	public ResponseEntity<StepperGrpModel> getStepperGrp(@ModelAttribute StepperCriteria defaultParam, @PathVariable String stepperGrpCd) throws Exception {
		return ResponseEntity.ok().body(stepperService.getStepperGrp(defaultParam, stepperGrpCd));
	}

	/**
	 * 스탭퍼 그룹 저장
	 * @param StepperGrpModel
	 * @return
	 */
	@PostMapping(value="/grp")
	public ResponseEntity<Integer> saveStepperGrp(@RequestBody List<StepperGrpModel> model) throws Exception {
		return ResponseEntity.ok(stepperService.saveStepperGrp(model));
	}
	
	/**
	 * 스탭퍼 그룹 삭제
	 * @param StepperGrpModel
	 * @return
	 */
	@DeleteMapping(value="/grp")
	public ResponseEntity<Integer> deleteStepperGrp(@RequestBody List<StepperGrpModel> model) throws Exception {
		return ResponseEntity.ok(stepperService.deleteStepperGrp(model));
	}
	
	/**
	 * 스탭퍼 마스터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/msts/{stepperGrpCd}")
	public ResponseEntity<List<StepperMstModel>> getStepperMsts(@ModelAttribute StepperCriteria defaultParam, @PathVariable String stepperGrpCd) throws Exception {
		return ResponseEntity.ok().body(stepperService.getStepperMsts(defaultParam, stepperGrpCd));
	}
	
	/**
	 * 스탭퍼 마스터 정보
	 * @param mstCd
	 * @return
	 */
    @GetMapping(value="/mst/{StepperGrpCd}/{stepperMstCd}")
	public ResponseEntity<StepperMstModel> selectStepperMst(@ModelAttribute StepperCriteria defaultParam, @PathVariable String StepperGrpCd, @PathVariable String stepperMstCd) throws Exception {
		return ResponseEntity.ok(stepperService.getStepperMst(defaultParam, StepperGrpCd, stepperMstCd));
	}
	
	/**
	 * 스탭퍼 마스터 저장
	 * @param StepperMstModel
	 * @return
	 */
	@PostMapping(value="/mst")
	public ResponseEntity<Integer> saveStepperMst(@RequestBody List<StepperMstModel> model) throws Exception {
		return ResponseEntity.ok(stepperService.saveStepperMst(model));
	}
	
	/**
	 * 스탭퍼 마스터 삭제
	 * @param StepperMstModel
	 * @return
	 */
	@DeleteMapping(value="/mst")
	public ResponseEntity<Integer> deleteStepperMst(@RequestBody List<StepperMstModel> model) throws Exception {
		return ResponseEntity.ok(stepperService.deleteStepperMst(model));
	}
}