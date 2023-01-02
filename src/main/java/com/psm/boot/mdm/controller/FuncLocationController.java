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

import com.psm.boot.mdm.model.FuncLocationModel;
import com.psm.boot.mdm.service.FuncLocationService;

@RestController
@RequestMapping("/api/mdm/loc")
public class FuncLocationController {
	@Autowired
	private FuncLocationService funcLocationService;
	
	/**
	 * 기능위치 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/funclocs")
	public ResponseEntity<List<FuncLocationModel>> getFuncLocations(@ModelAttribute FuncLocationCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(funcLocationService.getFuncLocations(defaultParam));
	}
    
    /**
     * 기능위치 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/funcloc")
    public ResponseEntity<FuncLocationModel> getFuncLocation(@ModelAttribute FuncLocationCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(funcLocationService.getFuncLocation(defaultParam));
    }
	
	/**
	 * 기능위치 저장
	 * @param DeptModel
	 * @return
	 */
    @PostMapping(value="/funcloc")
	public ResponseEntity<FuncLocationModel> insertFuncLocation(@RequestBody FuncLocationModel model) throws Exception {
    	funcLocationService.insertFuncLocation(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 기능위치 수정
	 * @param DeptModel
	 * @return
	 */
    @PutMapping(value="/funcloc")
	public ResponseEntity<FuncLocationModel> updateFuncLocation(@RequestBody FuncLocationModel model) throws Exception {
    	funcLocationService.updateFuncLocation(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 기능위치 삭제
	 * @param DeptModel
	 * @return
	 */
    @DeleteMapping(value="/funcloc/{funcLocationCd}")
	public ResponseEntity<Integer> deleteFuncLocation(@PathVariable String funcLocationCd) throws Exception {
		return ResponseEntity.ok(funcLocationService.deleteFuncLocation(funcLocationCd));
	}

}
