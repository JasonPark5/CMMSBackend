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

import com.psm.boot.mdm.model.EquipmentBomModel;
import com.psm.boot.mdm.service.EquipmentBomService;

@RestController
@RequestMapping("/api/mdm/bom")
public class EquipmentBomController {
	@Autowired
	private EquipmentBomService equipmentBomService;
	
	/**
	 * 기능위치 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/boms")
	public ResponseEntity<List<EquipmentBomModel>> getEquipmentBoms(@ModelAttribute EquipmentBomCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(equipmentBomService.getEquipmentBoms(defaultParam));
	}
    
    /**
     * 기능위치 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/bom")
    public ResponseEntity<EquipmentBomModel> getEquipmentBom(@ModelAttribute EquipmentBomCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(equipmentBomService.getEquipmentBom(defaultParam));
    }
	
	/**
	 * 기능위치 저장
	 * @param DeptModel
	 * @return
	 */
    @PostMapping(value="/bom")
	public ResponseEntity<EquipmentBomModel> insertEquipmentBom(@RequestBody EquipmentBomModel model) throws Exception {
    	equipmentBomService.insertEquipmentBom(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 기능위치 수정
	 * @param DeptModel
	 * @return
	 */
    @PutMapping(value="/bom")
	public ResponseEntity<EquipmentBomModel> updateEquipmentBom(@RequestBody EquipmentBomModel model) throws Exception {
    	equipmentBomService.updateEquipmentBom(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 기능위치 삭제
	 * @param DeptModel
	 * @return
	 */
    @DeleteMapping(value="/bom/{equipmentBomCd}")
	public ResponseEntity<Integer> deleteEquipmentBom(@PathVariable String equipmentBomCd) throws Exception {
		return ResponseEntity.ok(equipmentBomService.deleteEquipmentBom(equipmentBomCd));
	}

}
