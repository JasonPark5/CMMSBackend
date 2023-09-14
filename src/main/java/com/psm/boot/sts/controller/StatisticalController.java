package com.psm.boot.sts.controller;

import com.psm.boot.sts.model.CheckStatusModel;
import com.psm.boot.sts.model.StatisticalModel;
import com.psm.boot.sts.service.StatisticalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/sts")
public class StatisticalController {

    @Autowired
    StatisticalService statisticalService;

    /**
   	 * W/O 발행건수
   	 * @param
   	 * @return
   	 */
       @GetMapping(value = "/rpa/workorder")
   	public ResponseEntity<List<StatisticalModel>> getWOMonthCount(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
   		return ResponseEntity.ok().body(statisticalService.getWOMonthCount(defaultParam));
   	}

    /**
   	 * 설비별 점검/정비 현황
   	 * @param
   	 * @return
   	 */
       @GetMapping(value = "/wha/checkstatus")
   	public ResponseEntity<List<CheckStatusModel>> getCheckStatus(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
   		return ResponseEntity.ok().body(statisticalService.getCheckStatus(defaultParam));
   	}

	/**
	 * 설비별 수선비용
	 * @param
	 * @return
	 */
    @GetMapping(value = "/wha/repaircost")
	public ResponseEntity<List<StatisticalModel>> getMonthRepairCost(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthRepairCost(defaultParam));
	}

	/**
	 * 설비별 고장시간
	 * @param
	 * @return
	 */
    @GetMapping(value = "/wha/breaktime")
	public ResponseEntity<List<StatisticalModel>> getMonthBreakTime(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthBreakTime(defaultParam));
	}

	/**
	 * 설비별 MTBF 성과지표
	 * @param
	 * @return
	 */
    @GetMapping(value = "/wha/mttrmtbf")
	public ResponseEntity<List<HashMap<String, Object>>> getEquipmentMttrMtbf(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getEquipmentMttrMtbf(defaultParam));
	}
	/**
	 * 설비별 MTBF 성과지표 그래프
	 * @param
	 * @return
	 */
    @GetMapping(value = "/wha/mttrmtbf/graph")
	public ResponseEntity<List<HashMap<String, Object>>> getEquipmentMttrMtbfGraph(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getEquipmentMttrMtbfGraph(defaultParam));
	}

	/**
	 * PM 이행율 년도별 그래프
	 * @param
	 * @return
	 */
    @GetMapping(value = "/pma/pmyear")
	public ResponseEntity<List<HashMap<String, Object>>> getPmYearGraph(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getPmYearGraph(defaultParam));
	}


	/**
	 * PM 이행율 월별 그래프
	 * @param
	 * @return
	 */
    @GetMapping(value = "/pma/pmmonth")
	public ResponseEntity<List<HashMap<String, Object>>> getPmMonthGraph(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getPmMonthGraph(defaultParam));
	}


	/**
	 * 부서별 PM 이행율
	 * @param
	 * @return
	 */
    @GetMapping(value = "/pma/pmdept")
	public ResponseEntity<List<HashMap<String, Object>>> getPmDept(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getPmDept(defaultParam));
	}

	/**
	 * 기능위치별 고장 발생건수
	 * @param
	 * @return
	 */
    @GetMapping(value = "/bka/locationtype")
	public ResponseEntity<List<StatisticalModel>> getMonthLocationTypeBreakCount(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthLocationTypeBreakCount(defaultParam));
	}

	/**
	 * 부서별 고장 발생건수
	 * @param
	 * @return
	 */
    @GetMapping(value = "/bka/dept")
	public ResponseEntity<List<StatisticalModel>> getMonthDeptBreakCount(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthDeptBreakCount(defaultParam));
	}

	/**
	 * 설비유형별 고장 발생건수
	 * @param
	 * @return
	 */
    @GetMapping(value = "/bka/equiptype")
	public ResponseEntity<List<StatisticalModel>> getMonthEquipTypeBreakCount(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthEquipTypeBreakCount(defaultParam));
	}

	/**
	 * 고장유형별 고장 발생건수
	 * @param
	 * @return
	 */
    @GetMapping(value = "/bka/breaktype")
	public ResponseEntity<List<StatisticalModel>> getMonthBreakTypeBreakCount(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthBreakTypeBreakCount(defaultParam));
	}

	/**
	 * 설비별 고장 발생건수
	 * @param
	 * @return
	 */
    @GetMapping(value = "/bka/equip")
	public ResponseEntity<List<HashMap<String, Object>>> getMonthEquipBreakCount(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getMonthEquipBreakCount(defaultParam));
	}

	/**
	 * 설비 유지관리 현황
	 * @param
	 * @return
	 */
    @GetMapping(value = "/eck/equipcheck")
	public ResponseEntity<List<HashMap<String, Object>>> getEquipCheckStatus(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(statisticalService.getEquipCheckStatus(defaultParam));
	}
}
