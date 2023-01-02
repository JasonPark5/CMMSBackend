package com.psm.boot.mdm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.psm.boot.mdm.model.EquipmentClassModel;
import com.psm.boot.mdm.service.EquipmentClassService;

@RestController
@RequestMapping("/api/mdm/equipment")
public class EquipmentClassController {

    @Autowired
    private EquipmentClassService equipmentClassService;

    /**
     * 설비유형 목록
     * @param
     * @return
     */
    @GetMapping(value = "/classess")
    public ResponseEntity<List<EquipmentClassModel>> getEquipmentClasses(@ModelAttribute EquipmentClassCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(equipmentClassService.getEquipmentClasses(defaultParam));
    }

    /**
     * 설비유형 정보
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/class/{equipmentTypeCd}/{plantCd}")
    public ResponseEntity<EquipmentClassModel> getEquipmentClass(@ModelAttribute EquipmentClassCriteria defaultParam, @PathVariable String equipmentTypeCd, @PathVariable String plantCd) throws Exception {
        return ResponseEntity.ok(equipmentClassService.getEquipmentClass(defaultParam, equipmentTypeCd, plantCd));
    }

    /**
     * 설비유형 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/class/check/{equipmentTypeCd}/{plantCd}")
    public ResponseEntity<Integer> checkEquipmentClass(@ModelAttribute EquipmentClassCriteria defaultParam, @PathVariable String equipmentTypeCd, @PathVariable String plantCd) throws Exception {
        return ResponseEntity.ok(equipmentClassService.checkEquipmentClass(defaultParam, equipmentTypeCd, plantCd));
    }


    /**
     * 설비유형 등록
     * @param equipmentClass
     * @return
     */
    @PostMapping(value="/class")
    public ResponseEntity<EquipmentClassModel> insertEquipmentClass(@RequestBody EquipmentClassModel equipmentClass) throws Exception {
        return ResponseEntity.ok(equipmentClassService.insertEquipmentClass(equipmentClass));
    }

    /**
     * 설비유형 수정
     * @param equipmentClass
     * @return
     */
    @PutMapping(value="/class")
    public ResponseEntity<EquipmentClassModel> updateEquipmentClass(@RequestBody EquipmentClassModel equipmentClass) throws Exception {
        return ResponseEntity.ok(equipmentClassService.updateEquipmentClass(equipmentClass));
    }

}
