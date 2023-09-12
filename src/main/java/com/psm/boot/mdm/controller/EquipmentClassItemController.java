package com.psm.boot.mdm.controller;

import com.psm.boot.mdm.model.EquipmentClassInsItemModel;
import com.psm.boot.mdm.model.EquipmentClassItemModel;
import com.psm.boot.mdm.service.EquipmentClassItemService;
import com.psm.boot.min.model.EquipmentDailyItemModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm/equipment")
public class EquipmentClassItemController {

    @Autowired
    private EquipmentClassItemService equipmentClassItemService;

    /**
     * 설비유형별 일상점검항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/daily/items/{equipmentTypeCd}/{plantCd}")
    public ResponseEntity<List<EquipmentDailyItemModel>> getEquipmentDailyItems(@ModelAttribute EquipmentClassItemCriteria defaultParam, @PathVariable String equipmentTypeCd, @PathVariable String plantCd
    ) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentDailyItems(defaultParam, equipmentTypeCd, plantCd));
    }


    /**
     * 설비유형별 일상점검항목 등록
     * @param equipmentDailyItems
     * @return
     */
    @PostMapping(value="/daily/item")
    public ResponseEntity<EquipmentDailyItemModel> saveEquipmentDailyItem(@RequestBody List<EquipmentDailyItemModel> equipmentDailyItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.saveEquipmentDailyItem(equipmentDailyItems));
    }

    /**
     * 설비유형별 일상점검항목 삭제
     * @param equipmentDailyItems
     * @return
     */
    @DeleteMapping(value="/daily/item")
    public ResponseEntity<Integer> deleteEquipmentDailyItem(@RequestBody List<EquipmentDailyItemModel> equipmentDailyItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentDailyItem(equipmentDailyItems));
    }


    /**
     * 설비유형별 예방점검항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/deterior/items/{equipmentTypeCd}/{plantCd}")
    public ResponseEntity<List<EquipmentClassInsItemModel>> getEquipmentDeteriorItems(@ModelAttribute EquipmentClassItemCriteria defaultParam, @PathVariable String equipmentTypeCd, @PathVariable String plantCd
    ) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentDeteriorItems(defaultParam, equipmentTypeCd, plantCd));
    }


    /**
     * 설비유형별 예방점검항목 등록
     * @param equipmentDeterItems
     * @return
     */
    @PostMapping(value="/deterior/item")
    public ResponseEntity<EquipmentClassInsItemModel> saveEquipmentDeteriorItem(@RequestBody List<EquipmentClassInsItemModel> equipmentDeterItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.saveEquipmentDeteriorItem(equipmentDeterItems));
    }

    /**
     * 설비유형별 예방점검항목 삭제
     * @param equipmentDeterItems
     * @return
     */
    @DeleteMapping(value="/deterior/item")
    public ResponseEntity<Integer> deleteEquipmentDeteriorItem(@RequestBody List<EquipmentClassInsItemModel> equipmentDeterItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentDeteriorItem(equipmentDeterItems));
    }

    /**
     * 설비별 점검항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/item/equipments")
    public ResponseEntity<List<EquipmentDailyItemModel>> getEquipmentByItems(@ModelAttribute EquipmentClassItemCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentByItems(defaultParam));
    }


    /**
     * 설비별 점검항목 등록
     * @param equipmentDailyItems
     * @return
     */
    @PostMapping(value="/item/equipment")
    public ResponseEntity<EquipmentDailyItemModel> saveEquipmentByItem(@RequestBody List<EquipmentDailyItemModel> equipmentDailyItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.saveEquipmentByItem(equipmentDailyItems));
    }

    /**
     * 설비별 점검항목 삭제
     * @param equipmentDailyItems
     * @return
     */
    @DeleteMapping(value="/item/equipment")
    public ResponseEntity<Integer> deleteEquipmentByItem(@RequestBody List<EquipmentDailyItemModel> equipmentDailyItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentByItem(equipmentDailyItems));
    }
    /**
     * 설비유형별 세부항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/class/items")
    public ResponseEntity<List<EquipmentClassItemModel>> getEquipmentClassItems(@ModelAttribute EquipmentClassItemCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentClassItems(defaultParam));
    }

    /**
     * 설비유형별 세부항목 등록
     * @param equipmentClassItems
     * @return
     */
    @PostMapping(value="/class/item")
    public ResponseEntity<EquipmentClassItemModel> saveEquipmentClassItem(@RequestBody List<EquipmentClassItemModel> equipmentClassItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.saveEquipmentClassItem(equipmentClassItems));
    }

    /**
     * 설비유형별 세부항목 삭제
     * @param equipmentClassItems
     * @return
     */
    @DeleteMapping(value="/class/item")
    public ResponseEntity<Integer> deleteEquipmentClassItem(@RequestBody List<EquipmentClassItemModel> equipmentClassItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentClassItem(equipmentClassItems));
    }
}
