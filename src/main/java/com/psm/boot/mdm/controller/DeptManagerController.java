package com.psm.boot.mdm.controller;

import com.psm.boot.mdm.model.DeptManagerModel;
import com.psm.boot.mdm.service.DeptManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm/dept")
public class DeptManagerController {
	@Autowired
	private DeptManagerService deptManagerService;

	/**
	 * 부서별 관리감독자 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/managers")
	public ResponseEntity<List<DeptManagerModel>> getDeptManagers(@ModelAttribute DeptManagerCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(deptManagerService.getDeptManagers(defaultParam));
	}
	
	/**
	 * 부서별 관리감독자 저장
	 * @param StepperGrpModel
	 * @return
	 */
	@PostMapping(value="/manager")
	public ResponseEntity<Integer> saveDeptManager(@RequestBody List<DeptManagerModel> model) throws Exception {
		return ResponseEntity.ok(deptManagerService.saveDeptManager(model));
	}
	
	/**
	 * 부서별 관리감독자 삭제
	 * @param StepperGrpModel
	 * @return
	 */
	@DeleteMapping(value="/manager")
	public ResponseEntity<Integer> deleteDeptManager(@RequestBody List<DeptManagerModel> model) throws Exception {
		return ResponseEntity.ok(deptManagerService.deleteDeptManager(model));
	}
}
