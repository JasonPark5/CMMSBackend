package com.psm.boot.pm.controller;

import java.util.List;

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

//    /**
//     * PM 작업 정보
//     * @param
//     * @return
//     */
//    @GetMapping(value = "/works")
//    public ResponseEntity<List<PmMstTempModel>> getPmWorks(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
//    	return ResponseEntity.ok().body(pmMstService.getPmWorks(defaultParam));
//    }
//
//	/**
//	 * PM 작업 저장
//	 * @param
//	 * @return
//	 */
//    @PostMapping(value="/work")
//	public ResponseEntity<Integer> savePmMst(@RequestBody List<PmMstTempModel> models) throws Exception {
//		return ResponseEntity.ok(pmMstService.savePmMst(models));
//	}
//
//	/**
//	 * PM 작업 삭제
//	 * @param
//	 * @return
//	 */
//    @DeleteMapping(value="/work")
//	public ResponseEntity<Integer> deletePmWorks(@RequestBody List<PmMstTempModel> models) throws Exception {
//		return ResponseEntity.ok(pmMstService.deletePmWorks(models));
//	}

//    /**
//     * PM 작업별 activity 정보
//     * @param
//     * @return
//     */
//    @GetMapping(value = "/activities")
//    public ResponseEntity<List<PmMstWorkModel>> getPmActivities(@ModelAttribute PmMstCriteria defaultParam) throws Exception {
//    	return ResponseEntity.ok().body(pmMstService.getPmActivities(defaultParam));
//    }
//
//	/**
//	 * PM 작업별 activity 저장
//	 * @param
//	 * @return
//	 */
//    @PostMapping(value="/activity")
//	public ResponseEntity<Integer> savePmActivity(@RequestBody List<PmMstWorkModel> models) throws Exception {
//		return ResponseEntity.ok(pmMstService.savePmActivity(models));
//	}
//
//	/**
//	 * PM 작업별 activity 삭제
//	 * @param
//	 * @return
//	 */
//    @DeleteMapping(value="/activity")
//	public ResponseEntity<Integer> deletePmActivities(@RequestBody List<PmMstWorkModel> models) throws Exception {
//		return ResponseEntity.ok(pmMstService.deletePmActivities(models));
//	}
}
