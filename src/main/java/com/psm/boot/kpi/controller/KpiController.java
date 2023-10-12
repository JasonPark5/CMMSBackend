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
	 * 안전보건 목표 목록
	 * @param KpiCriteria
	 * @return 
	 */
    @GetMapping(value = "/targets")
	public ResponseEntity<List<KpiTargetModel>> getKpiTargets(@ModelAttribute KpiCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(kpiService.getKpiTargets(defaultParam));
	}
    
    /**
     * 안전보건 목표 목록
     * @param KpiCriteria
     * @return 
     */
    @GetMapping(value = "/target/{kpiTargetId}")
    public ResponseEntity<KpiTargetModel> getKpiTarget(@ModelAttribute KpiCriteria defaultParam, @PathVariable String kpiTargetId) throws Exception {
    	return ResponseEntity.ok().body(kpiService.getKpiTarget(defaultParam, kpiTargetId));
    }
	
	/**
	 * 안전보건 목표 등록
	 * @param KpiTargetModel
	 * @return
	 */
    @PostMapping(value="/target")
	public ResponseEntity<String> insertKpiTarget(@RequestBody KpiTargetModel model) throws Exception {
		return ResponseEntity.ok(kpiService.insertKpiTarget(model));
	}
    
    /**
     * 안전보건 목표 수정
     * @param KpiTargetModel
     * @return
     */
    @PutMapping(value="/target")
    public ResponseEntity<String> updateKpiTarget(@RequestBody KpiTargetModel model) throws Exception {
    	return ResponseEntity.ok(kpiService.updateKpiTarget(model));
    }
    
    /**
     * 안전보건 목표 삭제
     * @param kpiTargetId
     * @return
     */
    @DeleteMapping(value="/target/{kpiTargetId}")
    public ResponseEntity<Integer> deleteKpiTarget(@PathVariable String kpiTargetId) throws Exception {
    	return ResponseEntity.ok(kpiService.deleteKpiTarget(kpiTargetId));
    }
    
    /**
     * 안전보건 목표 결과 목록
     * @param KpiCriteria
     * @return
     */
    @GetMapping(value = "/target/plan")
    public ResponseEntity<KpiTargetPlanModel> getKpiTargetPlan(@ModelAttribute KpiCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(kpiService.getKpiTargetPlan(defaultParam));
    }

    /**
     * 안전보건 목표 결과 목록
     * @param KpiCriteria
     * @return
     */
    @GetMapping(value = "/target/results")
    public ResponseEntity<List<KpiTargetResultModel>> getKpiTargetResults(@ModelAttribute KpiCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(kpiService.getKpiTargetResults(defaultParam));
    }
    
    /**
     * 안전보건 목표 결과 저장
     * @param List<KpiTargetResultModel>
     * @return
     */
    @PutMapping(value="/target/result")
    public ResponseEntity<Integer> saveKpiTargetResult(@RequestBody List<KpiTargetResultModel> models) throws Exception {
    	return ResponseEntity.ok(kpiService.saveKpiTargetResult(models));
    }
    
    /**
     * 안전보건 목표 결과 삭제
     * @param List<KpiTargetResultModel>
     * @return
     */
    @DeleteMapping(value="/target/result")
    public ResponseEntity<Integer> deleteKpiTargetResult(@RequestBody List<KpiTargetResultModel> models) throws Exception {
    	return ResponseEntity.ok(kpiService.deleteKpiTargetResult(models));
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
