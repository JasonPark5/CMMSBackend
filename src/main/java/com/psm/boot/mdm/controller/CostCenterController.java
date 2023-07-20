package com.psm.boot.mdm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.mdm.model.CostCenterModel;
import com.psm.boot.mdm.service.CostCenterService;

@RestController
@RequestMapping("/api/mdm/cost")
public class CostCenterController {
	@Autowired
	private CostCenterService costCenterService;

	/**
	 * 코스트센터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/centers")
	public ResponseEntity<List<CostCenterModel>> getCostCenters(@ModelAttribute CostCenterCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(costCenterService.getCostCenters(defaultParam));
	}
    @GetMapping(value = "/center")
	public ResponseEntity<CostCenterModel> getCostCenter(@ModelAttribute CostCenterCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(costCenterService.getCostCenter(defaultParam));
	}
	/**
	 * 코스트센터 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/center")
	public ResponseEntity<Integer> saveCostCenter(@RequestBody List<CostCenterModel> model) throws Exception {
		return ResponseEntity.ok(costCenterService.saveCostCenter(model));
	}
	/**
	 * 코스트센터 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/center")
	public ResponseEntity<Integer> deleteCostCenter(@RequestBody List<CostCenterModel> model) throws Exception {
		return ResponseEntity.ok(costCenterService.deleteCostCenter(model));
	}
}
