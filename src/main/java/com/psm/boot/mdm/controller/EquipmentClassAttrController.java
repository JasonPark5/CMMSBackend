package com.psm.boot.mdm.controller;

import com.psm.boot.mdm.model.EquipmentClassAttrDefModel;
import com.psm.boot.mdm.service.EquipmentClassAttrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm/fim/equipment/class")
public class EquipmentClassAttrController {

    @Autowired
    private EquipmentClassAttrService equipmentClassAttrService;

    /**
     * 설비유형별 정의 속성 목록
     * @param
     * @return
     */
    @GetMapping(value = "/attribute")
    public ResponseEntity<List<EquipmentClassAttrDefModel>> getEquipmentClassAttrs(
            @ModelAttribute EquipmentClassAttrCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(equipmentClassAttrService.getEquipmentClassAttrs(defaultParam));
    }

    /**
     * 설비유형별 정의 속성 업데이트
     * @param
     * @return
     */
    @PostMapping(value="/attribute")
    public ResponseEntity<Integer> saveEquipmentClassAttrs(@RequestBody List<EquipmentClassAttrDefModel> models) throws Exception {
        return ResponseEntity.ok(equipmentClassAttrService.saveEquipmentClassAttrs(models));
    }

}
