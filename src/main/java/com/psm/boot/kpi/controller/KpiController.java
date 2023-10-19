package com.psm.boot.kpi.controller;

import com.psm.boot.kpi.model.*;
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
    @GetMapping(value = "/targets/year")
	public ResponseEntity<List<KpiTargetModel>> getKpiTargetYear(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getKpiTargetYear(defaultParam));
	}
	/**
	 * KPI 지표 목록
	 * @param KpiCriteria
	 * @return
	 */
    @GetMapping(value = "/targets")
	public ResponseEntity<List<KpiTargetModel>> getKpiTargets(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getKpiTargets(defaultParam));
	}
	
	/**
	 * KPI 지표 저장
	 * @param List<KpiTargetModel>
	 * @return
	 */
    @PutMapping(value="/target")
	public ResponseEntity<Integer> saveKpiTarget(@RequestBody List<KpiTargetModel> models) throws Exception {
		return ResponseEntity.ok(kpiService.saveKpiTarget(models));
	}

	/**
	 * 고장 강도율 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/strengthBreakRate")
	public ResponseEntity<List<HashMap<String, Object>>> getStrengthBreakRate(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getStrengthBreakRate(defaultParam));
	}
	/**
	 * 고장 도수율 목록
	 * @param
	 * @return
	 */
    @GetMapping(value = "/frequencyBreakRate")
	public ResponseEntity<List<HashMap<String, Object>>> getFrequencyBreakRate(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getFrequencyBreakRate(defaultParam));
	}
	/**
	 * 설비 가동률 목록
	 * @param
	 * @return
	 */
    @GetMapping(value = "/operationrate")
	public ResponseEntity<List<HashMap<String, Object>>> getOperationRate(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getOperationRate(defaultParam));
	}
	/**
	 * PM 수행율 목록
	 * @param
	 * @return
	 */
    @GetMapping(value = "/pmRate")
	public ResponseEntity<List<HashMap<String, Object>>> getPmRate(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getPmRate(defaultParam));
	}
}
