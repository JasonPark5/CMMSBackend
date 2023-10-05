package com.psm.boot.kpi.controller;

import com.psm.boot.kpi.model.KpiMstDetailModel;
import com.psm.boot.kpi.model.KpiMstModel;
import com.psm.boot.kpi.service.KpiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/kpi")
public class KpiController {
	@Autowired
	private KpiService kpiService;
	
	/**
	 * KPI 지표 목록
	 * @param KpiCriteria
	 * @return 
	 */
    @GetMapping(value = "/msts")
	public ResponseEntity<List<KpiMstDetailModel>> getKpiMsts(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getKpiMsts(defaultParam));
	}
	
	/**
	 * KPI 지표 저장
	 * @param List<KpiModel>
	 * @return
	 */
    @PutMapping(value="/mst")
	public ResponseEntity<Integer> saveKpiMst(@RequestBody List<KpiMstModel> models) throws Exception {
		return ResponseEntity.ok(kpiService.saveKpiMst(models));
	}
	
	
	/**
	  * KPI 지표 세부항목 목록
	  * @param KpiCriteria
	  * @return
	  */
	 @GetMapping(value = "/mst/details")
	 public ResponseEntity<List<KpiMstDetailModel>> getKpiMstDetails(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getKpiMstDetails(defaultParam));
	 }
	 
	 /**
	  * KPI 지표 세부항목 수정
	  * @param List<KpiMstDetailModel>
	  * @return
	  */
	 @PutMapping(value="/mst/detail")
	 public ResponseEntity<Integer> saveKpiMstDetail(@RequestBody List<KpiMstDetailModel> models) throws Exception {
		return ResponseEntity.ok(kpiService.saveKpiMstDetail(models));
	 }
	/**
	 * 코스트센터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/operationrate")
	public ResponseEntity<List<HashMap<String, Object>>> getOperationRate(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getOperationRate(defaultParam));
	}
}
