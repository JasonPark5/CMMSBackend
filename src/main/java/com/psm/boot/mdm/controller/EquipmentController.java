package com.psm.boot.mdm.controller;

import java.util.List;

import com.psm.boot.mdm.model.*;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.WorkOrderResultBreakdownModel;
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

import com.psm.boot.mdm.service.EquipmentService;

@RestController
@RequestMapping("/api/mdm/fim")
public class EquipmentController {
	@Autowired
	private EquipmentService equipmentService;
	
	/**
	 * 설비마스터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equipments")
	public ResponseEntity<List<EquipmentModel>> getEquipments(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipments(defaultParam));
	}

	/**
	 * 설비마스터 목록
	 * @param
	 * @return
	 */
    @GetMapping(value = "/equipment/revs")
	public ResponseEntity<List<EquipmentModel>> getEquipmentRevs(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentRevs(defaultParam));
	}
    /**
     * 설비마스터 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/equipment")
    public ResponseEntity<EquipmentModel> getEquipment(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(equipmentService.getEquipment(defaultParam));
    }
    /**
     * 설비마스터 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/equipment/check/{equipmentNo}")
    public ResponseEntity<Integer> checkEquipment(@ModelAttribute EquipmentCriteria defaultParam, @PathVariable String equipmentNo) throws Exception {
        return ResponseEntity.ok(equipmentService.checkEquipment(defaultParam, equipmentNo));
    }
	
	/**
	 * 설비마스터 저장
	 * @param EquipmentModel
	 * @return
	 */
    @PostMapping(value="/equipment")
	public ResponseEntity<EquipmentModel> insertEquipment(@RequestBody EquipmentModel model) throws Exception {
    	equipmentService.insertEquipment(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 설비마스터 수정
	 * @param EquipmentModel
	 * @return
	 */
    @PutMapping(value="/equipment")
	public ResponseEntity<EquipmentModel> updateEquipment(@RequestBody EquipmentModel model) throws Exception {
    	equipmentService.updateEquipment(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 설비마스터 상세 가동상태 수정
	 * @param EquipmentModel
	 * @return
	 */
	@PutMapping(value="/equipment/status")
	public ResponseEntity<EquipmentModel> updateEquipmentStatus(@RequestBody EquipmentModel model) throws Exception {
		equipmentService.updateEquipmentStatus(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 설비마스터 목록
	 * @param
	 * @return
	 */
    @GetMapping(value = "/equipment/operation/revs")
	public ResponseEntity<List<EquipmentModel>> getEquipmentOperationRevs(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentOperationRevs(defaultParam));
	}
	/**
	  * 설비마스터 정보
	  * @param
	  * @return
	  */
	 @GetMapping(value = "/equipment/operation")
	 public ResponseEntity<EquipmentModel> getEquipmentOperation(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentOperation(defaultParam));
	 }

	/**
	 * 설비마스터 가동시간 수정
	 * @param EquipmentModel
	 * @return
	 */
    @PutMapping(value="/equipment/operation")
	public ResponseEntity<EquipmentModel> updateEquipmentOperation(@RequestBody EquipmentModel model) throws Exception {
    	equipmentService.updateEquipmentOperation(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 설비마스터 점검항목 초기화
	 * @param EquipmentModel
	 * @return
	 */
    @PutMapping(value="/equipment/resetitem/daily")
	public ResponseEntity<EquipmentModel> resetEquipmentDailyItemByEquipmentCd(@RequestBody EquipmentModel model) throws Exception {
    	equipmentService.resetEquipmentDailyItemByEquipmentCd(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 설비마스터 점검항목 초기화
	 * @param EquipmentModel
	 * @return
	 */
    @PutMapping(value="/equipment/resetitem/deterior")
	public ResponseEntity<EquipmentModel> resetEquipmentDeteriorItemByEquipmentCd(@RequestBody EquipmentModel model) throws Exception {
    	equipmentService.resetEquipmentDeteriorItemByEquipmentCd(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 설비마스터별 세부항목 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equipment/specs")
	public ResponseEntity<List<EquipmentSpecModel>> getEquipmentSpecs(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentSpecs(defaultParam));
	}
	/**
	 * 설비마스터별 세부항목 저장
	 * @param EquipmentSpecModel
	 * @return
	 */
	@PostMapping(value="/equipment/spec")
	public ResponseEntity<Integer> saveEquipmentSpec(@RequestBody List<EquipmentSpecModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.saveEquipmentSpec(model));
	}
	/**
	 * 설비마스터별 세부항목 삭제
	 * @param EquipmentSpecModel
	 * @return
	 */
	@DeleteMapping(value="/equipment/spec")
	public ResponseEntity<Integer> deleteEquipmentSpec(@RequestBody List<EquipmentSpecModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.deleteEquipmentSpec(model));
	}

	/**
	 * 설비마스터별 등급정보 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equipment/ranks")
	public ResponseEntity<List<EquipmentRankModel>> getEquipmentRanks(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentRanks(defaultParam));
	}
    @GetMapping(value = "/equipment/rank")
	public ResponseEntity<EquipmentRankModel> getEquipmentRank(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentRank(defaultParam));
	}
	/**
	 * 설비마스터별 등급정보 저장
	 * @param EquipmentSpecModel
	 * @return
	 */
	@PostMapping(value="/equipment/rank")
	public ResponseEntity<Integer> saveEquipmentRank(@RequestBody EquipmentRankModel model) throws Exception {
		return ResponseEntity.ok(equipmentService.saveEquipmentRank(model));
	}

	
	/**
	 * 설비마스터별 자재 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equipment/materials")
	public ResponseEntity<List<EquipmentMaterialModel>> getEquipmentMaterials(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentMaterials(defaultParam));
	}
	/**
	 * 설비마스터별 자재 저장
	 * @param EquipmentMaterialModel
	 * @return
	 */
	@PostMapping(value="/equipment/material")
	public ResponseEntity<Integer> saveEquipmentMaterial(@RequestBody List<EquipmentMaterialModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.saveEquipmentMaterial(model));
	}
	/**
	 * 설비마스터별 자재 삭제
	 * @param EquipmentMaterialModel
	 * @return
	 */
	@DeleteMapping(value="/equipment/material")
	public ResponseEntity<Integer> deleteEquipmentMaterial(@RequestBody List<EquipmentMaterialModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.deleteEquipmentMaterial(model));
	}

	
	/**
	 * 설비마스터별 PSM목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equipment/psm")
	public ResponseEntity<List<EquipmentPsmModel>> getEquipmentPsm(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentPsm(defaultParam));
	}
	
	/**
	 * 설비마스터별 인허가현황
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equipment/license")
	public ResponseEntity<List<EquipmentLicenseModel>> getEquipmentLicense(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentLicense(defaultParam));
	}
	/**
	 * 설비 qr url 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/equipment/qr")
	public ResponseEntity<String> getQrUrl() throws Exception {
		return ResponseEntity.ok().body(equipmentService.getQrUrl());
	}
	/**
	 * 설비별 고장정보
	 * @param
	 * @return
	 */
    @GetMapping(value = "/equipment/breakdown")
	public ResponseEntity<List<EquipmentBreakdownModel>> getEquipmentBreakdowns(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentBreakdowns(defaultParam));
	}
    @GetMapping(value = "/equipment/breakdown/prev")
	public ResponseEntity<EquipmentBreakdownModel> getPrevBreakdownDate(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getPrevBreakdownDate(defaultParam));
	}
	/**
	 * 설비별 고장정보 저장
	 * @param
	 * @return
	 */
	@PutMapping(value="/equipment/breakdown")
	public ResponseEntity<Integer> saveEquipmentBreakdown(@RequestBody List<EquipmentBreakdownModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.saveEquipmentBreakdown(model));
	}
	/**
	 * 설비별 고장정보 삭제
	 * @param EquipmentBreakdownModel
	 * @return
	 */
	@DeleteMapping(value="/equipment/breakdown")
	public ResponseEntity<Integer> deleteEquipmentBreakdown(@RequestBody List<EquipmentBreakdownModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.deleteEquipmentBreakdown(model));
	}
	/**
	 * 설비별 비가동정보
	 * @param
	 * @return
	 */
    @GetMapping(value = "/equipment/operate")
	public ResponseEntity<List<EquipmentOperationModel>> getEquipmentOperates(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentOperates(defaultParam));
	}
	/**
	 * 설비별 비가동정보 저장
	 * @param
	 * @return
	 */
	@PutMapping(value="/equipment/operate")
	public ResponseEntity<Integer> saveEquipmentOperate(@RequestBody List<EquipmentOperationModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.saveEquipmentOperate(model));
	}
	/**
	 * 설비별 비가동정보 삭제
	 * @param EquipmentOperationModel
	 * @return
	 */
	@DeleteMapping(value="/equipment/operate")
	public ResponseEntity<Integer> deleteEquipmentOperate(@RequestBody List<EquipmentOperationModel> model) throws Exception {
		return ResponseEntity.ok(equipmentService.deleteEquipmentOperate(model));
	}

	/**
	 * 설비별 설비관리대장 정보
	 * @param
	 * @return
	 */
	@GetMapping(value = "/equipment/manageLog")
	public ResponseEntity<EquipmentModel> getEquipmentManageLog(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentManageLog(defaultParam));
	}
	/**
	 * 설비관리대장
	 * @param
	 * @return
	 */
	@GetMapping(value = "/equipment/manageLogs")
	public ResponseEntity<List<EquipmentManageLogModel>> getEquipmentManageLogs(@ModelAttribute EquipmentCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentService.getEquipmentManageLogs(defaultParam));
	}

}
