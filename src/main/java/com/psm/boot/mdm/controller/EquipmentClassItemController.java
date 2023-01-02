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
     * 설비별 일상점검항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/daily/item/equipments")
    public ResponseEntity<List<EquipmentDailyItemModel>> getEquipmentByDailyItems(@ModelAttribute EquipmentClassItemCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentByDailyItems(defaultParam));
    }


    /**
     * 설비유형별 일상점검항목 등록
     * @param equipmentDailyItems
     * @return
     */
    @PostMapping(value="/daily/item/equipment")
    public ResponseEntity<EquipmentDailyItemModel> saveEquipmentByDailyItem(@RequestBody List<EquipmentDailyItemModel> equipmentDailyItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.saveEquipmentByDailyItem(equipmentDailyItems));
    }

    /**
     * 설비유형별 일상점검항목 삭제
     * @param equipmentDailyItems
     * @return
     */
    @DeleteMapping(value="/daily/item/equipment")
    public ResponseEntity<Integer> deleteEquipmentByDailyItem(@RequestBody List<EquipmentDailyItemModel> equipmentDailyItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentByDailyItem(equipmentDailyItems));
    }
    /**
     * 설비유형별 세부항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/class/items/{equipmentTypeCd}/{plantCd}")
    public ResponseEntity<List<EquipmentClassItemModel>> getEquipmentClassItems(@ModelAttribute EquipmentClassItemCriteria defaultParam, @PathVariable String equipmentTypeCd, @PathVariable String plantCd) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentClassItems(defaultParam, equipmentTypeCd, plantCd));
    }


    /**
     * 설비유형별 세부항목 등록
     * @param equipmentClassItems
     * @return
     */
    @PostMapping(value="/class/item")
    public ResponseEntity<EquipmentClassItemModel> insertEquipmentClassItem(@RequestBody List<EquipmentClassItemModel> equipmentClassItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.insertEquipmentClassItem(equipmentClassItems));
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

    /**
     * 설비유형별 점검항목 목록
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/class/insitems/{equipmentTypeCd}/{plantCd}")
    public ResponseEntity<List<EquipmentClassInsItemModel>> getEquipmentClassInsItems(@ModelAttribute EquipmentClassInsItemCriteria defaultParam, @PathVariable String equipmentTypeCd, @PathVariable String plantCd) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.getEquipmentClassInsItems(defaultParam, equipmentTypeCd, plantCd));
    }


    /**
     * 설비유형별 점검항목 등록
     * @param equipmentClassInsItems
     * @return
     */
    @PostMapping(value="/class/insitem")
    public ResponseEntity<EquipmentClassInsItemModel> insertEquipmentClassInsItem(@RequestBody List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.insertEquipmentClassInsItem(equipmentClassInsItems));
    }


    /**
     * 설비유형별 점검항목 삭제
     * @param equipmentClassInsItems
     */
    @DeleteMapping(value="/class/insitem")
    public ResponseEntity<Integer> deleteEquipmentClassInsItem(@RequestBody List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentClassInsItem(equipmentClassInsItems));
    }
    /**
     * 점검항목상세 정보
     * @param
     * @return
     */
    @GetMapping(value = "/class/infoitems")
    public ResponseEntity<List<EquipmentClassInsItemModel>> getEquipmentClassInfoItems(@ModelAttribute EquipmentClassItemCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(equipmentClassItemService.getEquipmentClassInfoItems(defaultParam));
    }

    /**
     * 점검항목상세 등록
     * @param equipmentClassInsItems
     * @return
     */
    @PostMapping(value="/class/infoitem")
    public ResponseEntity<EquipmentClassInsItemModel> insertEquipmentClassInfoItem(@RequestBody List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.insertEquipmentClassInfoItem(equipmentClassInsItems));
    }

    /**
     * 점검항목상세 삭제
     * @param equipmentClassInsItems
     */
    @DeleteMapping(value="/class/infoitem")
    public ResponseEntity<Integer> deleteEquipmentClassInfoItem(@RequestBody List<EquipmentClassInsItemModel> equipmentClassInsItems) throws Exception {
        return ResponseEntity.ok(equipmentClassItemService.deleteEquipmentClassInfoItem(equipmentClassInsItems));
    }
}
