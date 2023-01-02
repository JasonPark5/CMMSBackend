package com.psm.boot.mdm.controller;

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

import com.psm.boot.mdm.model.DeptModel;
import com.psm.boot.mdm.service.DeptService;

@RestController
@RequestMapping("/api/mdm/dim")
public class DeptController {
	@Autowired
	private DeptService deptService;
	
	/**
	 * 부서 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/depts")
	public ResponseEntity<List<DeptModel>> getDepts(@ModelAttribute DeptCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(deptService.getDepts(defaultParam));
	}
    
    /**
     * 부서 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/dept/{deptCd}")
    public ResponseEntity<DeptModel> getDept(@ModelAttribute DeptCriteria defaultParam, @PathVariable String deptCd) throws Exception {
    	return ResponseEntity.ok().body(deptService.getDept(defaultParam, deptCd));
    }

    /**
     * 부서코드 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/dept/check/{deptCd}")
    public ResponseEntity<Integer> checkDept(@ModelAttribute DeptCriteria defaultParam, @PathVariable String deptCd) throws Exception {
        return ResponseEntity.ok(deptService.checkDept(defaultParam, deptCd));
    }
	
	/**
	 * 부서 저장
	 * @param DeptModel
	 * @return
	 */
    @PostMapping(value="/dept")
	public ResponseEntity<DeptModel> insertDept(@RequestBody DeptModel model) throws Exception {
    	deptService.insertDept(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 부서 수정
	 * @param DeptModel
	 * @return
	 */
    @PutMapping(value="/dept")
	public ResponseEntity<DeptModel> updateDept(@RequestBody DeptModel model) throws Exception {
    	deptService.updateDept(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 부서 삭제
	 * @param DeptModel
	 * @return
	 */
    @DeleteMapping(value="/dept/{deptCd}")
	public ResponseEntity<Integer> deleteDept(@PathVariable String deptCd) throws Exception {
		return ResponseEntity.ok(deptService.deleteDept(deptCd));
	}

}
