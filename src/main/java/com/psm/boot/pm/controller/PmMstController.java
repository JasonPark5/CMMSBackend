package com.psm.boot.pm.controller;

import java.util.List;

import com.psm.boot.mdm.model.SwsModel;
import com.psm.boot.pm.model.*;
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
	 * PM마스터 목록 (캘린더)
	 * @param
	 * @return
	 */
    @GetMapping(value = "/msts/calendar")
	public ResponseEntity<PmCalendarModel> getPmMstsCalendar(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(pmMstService.getPmMstsCalendar(defaultParam));
	}

    /**
     * PM마스터 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/mst")
    public ResponseEntity<PmMstModel> getPmMst(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(pmMstService.getPmMst(defaultParam));
    }
	
	/**
	 * PM마스터 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/mst")
	public ResponseEntity<String> insertPmMst(@RequestBody PmMstModel model) throws Exception {
		return ResponseEntity.ok(pmMstService.insertPmMst(model));
	}
	
	/**
	 * PM마스터 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/mst")
	public ResponseEntity<String> updatePmMst(@RequestBody PmMstModel model) throws Exception {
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
	 * 작업지시 추천목록 예방점검
	 * @param
	 * @return
	 */
    @GetMapping(value="/recomm/check")
	public ResponseEntity<List<PmRecommCheckModel>> recommPmCheck(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok(pmMstService.recommPmCheck(defaultParam));
	}

	/**
	 * 작업지시 추천목록 일상점검
	 * @param
	 * @return
	 */
    @GetMapping(value="/recomm/daily")
	public ResponseEntity<List<PmRecommDailyModel>> recommPmDaily(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok(pmMstService.recommPmDaily(defaultParam));
	}

	/**
	 * PM마스터 저장
	 * @param
	 * @return
	 */
    @PostMapping(value="/mst/copy")
	public ResponseEntity<PmMstModel> copyPmMst(@RequestBody PmMstModel model) throws Exception {
    	pmMstService.copyPmMst(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * PM마스터 작업계획 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/mst/works")
	public ResponseEntity<List<PmMstWorkModel>> getPmMstWorks(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(pmMstService.getPmMstWorks(defaultParam));
	}
	/**
	 * PM마스터 작업계획 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/mst/work")
	public ResponseEntity<PmMstWorkModel> getPmMstWork(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(pmMstService.getPmMstWork(defaultParam));
	}
	/**
	 * PM마스터 작업계획 저장
	 * @param
	 * @return
	 */
	@PostMapping(value="/mst/work")
	public ResponseEntity<String> insertPmMstWork(@RequestBody PmMstWorkModel model) throws Exception {
		return ResponseEntity.ok(pmMstService.insertPmMstWork(model));
	}
	/**
	 * PM마스터 작업계획 저장
	 * @param
	 * @return
	 */
	@PutMapping(value="/mst/work")
	public ResponseEntity<String> updatePmMstWork(@RequestBody PmMstWorkModel model) throws Exception {
		return ResponseEntity.ok(pmMstService.updatePmMstWork(model));
	}
	/**
	 * PM마스터 작업계획 삭제
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/mst/work/{mdmPmMstWorkId}")
	public ResponseEntity<Integer> deletePmMstWork(@PathVariable("mdmPmMstWorkId") String mdmPmMstWorkId) throws Exception {
		return ResponseEntity.ok(pmMstService.deletePmMstWork(mdmPmMstWorkId));
	}

	/**
	 * PM마스터 설비 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/mst/equips")
	public ResponseEntity<List<PmMstEquipModel>> getPmMstEquipments(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(pmMstService.getPmMstEquipments(defaultParam));
	}
	/**
	 * PM마스터 설비 저장
	 * @param
	 * @return
	 */
	@PostMapping(value="/mst/equip")
	public ResponseEntity<Integer> insertPmMstEquipment(@RequestBody List<PmMstEquipModel> model) throws Exception {
		return ResponseEntity.ok(pmMstService.insertPmMstEquipment(model));
	}
	/**
	 * PM마스터 설비 삭제
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/mst/equip")
	public ResponseEntity<Integer> deletePmMstEquipment(@RequestBody List<PmMstEquipModel> model) throws Exception {
		return ResponseEntity.ok(pmMstService.deletePmMstEquipment(model));
	}

	/**
	 * PM마스터 비용정산 삭제
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/mst/cost")
	public ResponseEntity<Integer> deletePmMstCost(@RequestBody List<PmMstCostModel> model) throws Exception {
		return ResponseEntity.ok(pmMstService.deletePmMstCost(model));
	}
}
