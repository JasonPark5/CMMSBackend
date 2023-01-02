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

import com.psm.boot.mdm.model.SopChemModel;
import com.psm.boot.mdm.model.SopListModel;
import com.psm.boot.mdm.model.SopMmModel;
import com.psm.boot.mdm.model.SopModel;
import com.psm.boot.mdm.model.SopStepHazardFactorModel;
import com.psm.boot.mdm.model.SopStepModel;
import com.psm.boot.mdm.service.SopService;

@RestController
@RequestMapping("/api/mdm/sop")
public class SopController {
	@Autowired
	private SopService sopService;

	/**
	 * 안전작업표준정보-작업단계
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/sopsteps")
	public ResponseEntity<List<SopListModel>> getSopStepList(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSopStepList(defaultParam));
	}
	/**
	 * 안전작업표준정보-유해위험요인
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/sophazards")
	public ResponseEntity<List<SopListModel>> getSoplisthazard(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSoplisthazard(defaultParam));
	}
	/**
	 * 안전작업표준정보-유해위험요인별 원인/결과까지
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/sophazardreasons")
	public ResponseEntity<List<SopListModel>> getSoplisthazardreason(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSoplisthazardreason(defaultParam));
	}   
    /**
     * 안전작업표준정보-단위공정별 유해위험요인
     * 
     * 공정 - 작업 - 작업단계 별 유해위험요인이 summary되어 표시
     * @param 
     * @return
     */
    @GetMapping(value = "/sopprocesshazards")
    public ResponseEntity<List<SopListModel>> getSoplistProcesshazards(@ModelAttribute SopCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(sopService.getSoplistProcesshazards(defaultParam));
    }   
    /**
     * 안전작업표준정보-단위공정별 유해위험요인 원인 / 결과
     * 
     * 공정 - 작업 - 작업단계 별 유해위험요인이 summary되어 원인/결과를 표시
     * @param 
     * @return
     */
    @GetMapping(value = "/sopprocesshazardreasons")
    public ResponseEntity<List<SopListModel>> getSoplistProcesshazardreasons(@ModelAttribute SopCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(sopService.getSoplistProcesshazardreasons(defaultParam));
    }   
    /**
     * 안전작업표준정보-단위공정/작업별 유해위험요인
     * 
     * 공정 - 작업 - 작업 별 유해위험요인이 summary되어 표시
     * @param 
     * @return
     */
    @GetMapping(value = "/processsophazard")
    public ResponseEntity<List<SopListModel>> getProcessSophazard(@ModelAttribute SopCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(sopService.getProcessSophazard(defaultParam));
    }   
	
	/**
	 * 안전작업표준 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/sops")
	public ResponseEntity<List<SopModel>> getSops(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSops(defaultParam));
	}
    @GetMapping(value = "/sops/revs")
	public ResponseEntity<List<SopModel>> getSopRevs(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSopRevs(defaultParam));
	}    
    /**
     * 안전작업표준 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/sop/{mdmSopId}")
    public ResponseEntity<SopModel> getSop(@ModelAttribute SopCriteria defaultParam, @PathVariable String mdmSopId) throws Exception {
    	return ResponseEntity.ok().body(sopService.getSop(defaultParam, mdmSopId));
    }
    /**
     * 안전작업표준 번호 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/sop/check/{sopNo}")
    public ResponseEntity<Integer> checkSop(@ModelAttribute SopCriteria defaultParam, @PathVariable String sopNo) throws Exception {
        return ResponseEntity.ok(sopService.checkSop(defaultParam, sopNo));
    }	
	/**
	 * 안전작업표준 저장
	 * @param SopModel
	 * @return
	 */
    @PostMapping(value="/sop")
	public ResponseEntity<SopModel> insertSop(@RequestBody SopModel model) throws Exception {
    	sopService.insertSop(model);
		return ResponseEntity.ok(model);
	}	
	/**
	 * 안전작업표준 수정
	 * @param SopModel
	 * @return
	 */
    @PutMapping(value="/sop")
	public ResponseEntity<SopModel> updateSop(@RequestBody SopModel model) throws Exception {
    	sopService.updateSop(model);
		return ResponseEntity.ok(model);
	}	
	/**
	 * 안전작업표준 삭제
	 * @param SopModel
	 * @return
	 */
    @DeleteMapping(value="/sop/{mdmSopId}")
	public ResponseEntity<Integer> deleteSop(@PathVariable String mdmSopId) throws Exception {
		return ResponseEntity.ok(sopService.deleteSop(mdmSopId));
	}
	
	/**
	 * 안전작업표준 작업단계 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/steps/{mdmSopId}")
	public ResponseEntity<List<SopStepModel>> getSopSteps(@ModelAttribute SopCriteria defaultParam, @PathVariable String mdmSopId) throws Exception {
		return ResponseEntity.ok().body(sopService.getSopSteps(defaultParam, mdmSopId));
	}
    /**
     * 안전작업표준 작업단계 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/step/{mdmSopId}/{jobStepNo}")
    public ResponseEntity<SopStepModel> getSopStep(@ModelAttribute SopCriteria defaultParam, @PathVariable String mdmSopId, @PathVariable String jobStepNo) throws Exception {
    	return ResponseEntity.ok().body(sopService.getSopStep(defaultParam, mdmSopId, jobStepNo));
    }
	/**
	 * 안전작업표준 작업단계 저장
	 * @param SopModel
	 * @return
	 */
	@PostMapping(value="/step")
	public ResponseEntity<Integer> saveSopStep(@RequestBody List<SopStepModel> model) throws Exception {
		return ResponseEntity.ok(sopService.saveSopStep(model));
	}
	/**
	 * 안전작업표준 작업단계 삭제
	 * @param SopModel
	 * @return
	 */
	@DeleteMapping(value="/step")
	public ResponseEntity<Integer> deleteSopStep(@RequestBody List<SopStepModel> model) throws Exception {
		return ResponseEntity.ok(sopService.deleteSopStep(model));
	}

	/**
	 * 안전작업표준 작업단계별 유해위험요인 저장
	 * @param SopStepHazardFactorModel
	 * @return
	 */
	@PostMapping(value="/hazard")
	public ResponseEntity<Integer> saveSopStepHazardFactor(@RequestBody List<SopStepHazardFactorModel> model) throws Exception {
		return ResponseEntity.ok(sopService.saveSopStepHazardFactor(model));
	}
	/**
	 * 안전작업표준 작업단계별 유해위험요인 삭제
	 * @param SopStepHazardFactorModel
	 * @return
	 */
	@DeleteMapping(value="/hazard")
	public ResponseEntity<Integer> deleteSopStepHazardFactor(@RequestBody List<SopStepHazardFactorModel> model) throws Exception {
		return ResponseEntity.ok(sopService.deleteSopStepHazardFactor(model));
	}

	/**
	 * 안전작업표준 설비/기계장비 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/mms")
	public ResponseEntity<List<SopMmModel>> getSopMms(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSopMms(defaultParam));
	}
	/**
	 * 안전작업표준 설비/기계장비 저장
	 * @param SopMmModel
	 * @return
	 */
	@PostMapping(value="/mm")
	public ResponseEntity<Integer> insertSopMm(@RequestBody List<SopMmModel> model) throws Exception {
		return ResponseEntity.ok(sopService.insertSopMm(model));
	}
	/**
	 * 안전작업표준 설비/기계장비 삭제
	 * @param SopMmModel
	 * @return
	 */
	@DeleteMapping(value="/mm")
	public ResponseEntity<Integer> deleteSopMm(@RequestBody List<SopMmModel> model) throws Exception {
		return ResponseEntity.ok(sopService.deleteSopMm(model));
	}

	/**
	 * 안전작업표준 화학자재 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/chems")
	public ResponseEntity<List<SopChemModel>> getSopChems(@ModelAttribute SopCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sopService.getSopChems(defaultParam));
	}
	/**
	 * 안전작업표준 화학자재 저장
	 * @param SopChemModel
	 * @return
	 */
	@PostMapping(value="/chem")
	public ResponseEntity<Integer> insertSopChem(@RequestBody List<SopChemModel> model) throws Exception {
		return ResponseEntity.ok(sopService.insertSopChem(model));
	}
	/**
	 * 안전작업표준 화학자재 삭제
	 * @param SopChemModel
	 * @return
	 */
	@DeleteMapping(value="/chem")
	public ResponseEntity<Integer> deleteSopChem(@RequestBody List<SopChemModel> model) throws Exception {
		return ResponseEntity.ok(sopService.deleteSopChem(model));
	}
}
