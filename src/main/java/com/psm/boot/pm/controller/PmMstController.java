package com.psm.boot.pm.controller;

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

import com.psm.boot.pm.model.PmMstAllModel;
import com.psm.boot.pm.model.PmMstEquipModel;
import com.psm.boot.pm.model.PmMstMaterialModel;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.pm.model.PmMstRecomModel;
import com.psm.boot.pm.model.PmMstServiceModel;
import com.psm.boot.pm.model.PmMstStepModel;
import com.psm.boot.pm.model.PmMstToolModel;
import com.psm.boot.pm.model.PmMstWorkerModel;
import com.psm.boot.pm.service.PmMstService;

@RestController
@RequestMapping("/api/pm")
public class PmMstController {
	@Autowired
	private PmMstService pmMstService;
	
	/**
	 * PM마스터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/msts")
	public ResponseEntity<List<PmMstModel>> getPmMsts(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(pmMstService.getPmMsts(defaultParam));
	}
    
    /**
     * PM마스터 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/mst")
    public ResponseEntity<PmMstAllModel> getPmMst(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(pmMstService.getPmMst(defaultParam));
    }
	
	/**
	 * PM마스터 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/mst")
	public ResponseEntity<String> insertPmMst(@RequestBody PmMstAllModel model) throws Exception {
		return ResponseEntity.ok(pmMstService.insertPmMst(model));
	}
	
	/**
	 * PM마스터 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/mst")
	public ResponseEntity<String> updatePmMst(@RequestBody PmMstAllModel model) throws Exception {
		return ResponseEntity.ok(pmMstService.updatePmMst(model));
	}
	
	/**
	 * PM마스터 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/mst/{pmMstId}")
	public ResponseEntity<Integer> deletePmMst(@PathVariable String pmMstId) throws Exception {
		return ResponseEntity.ok(pmMstService.deletePmMst(pmMstId));
	}

	
	/**
	 * PM마스터별 대상설 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/mst/equips")
	public ResponseEntity<List<PmMstEquipModel>> getPmMstEquips(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(pmMstService.getPmMstEquips(defaultParam));
	}
	/**
	 * PM마스터별 대상설비 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/mst/equip")
	public ResponseEntity<Integer> insertPmMstEquip(@RequestBody List<PmMstEquipModel> model) throws Exception {
		return ResponseEntity.ok(pmMstService.insertPmMstEquip(model));
	}
	/**
	 * PM마스터별 대상설비 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/mst/equip")
	public ResponseEntity<Integer> deletePmMstEquip(@RequestBody List<PmMstEquipModel> model) throws Exception {
		return ResponseEntity.ok(pmMstService.deletePmMstEquip(model));
	}
}
