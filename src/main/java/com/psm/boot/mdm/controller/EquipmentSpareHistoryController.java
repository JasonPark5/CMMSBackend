package com.psm.boot.mdm.controller;

import com.psm.boot.mdm.model.EquipmentBomInModel;
import com.psm.boot.mdm.model.EquipmentBomOutModel;
import com.psm.boot.mdm.model.EquipmentSpareHistoryModel;
import com.psm.boot.mdm.service.EquipmentSpareHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm/equipment")
public class EquipmentSpareHistoryController {

    @Autowired
    private EquipmentSpareHistoryService equipmentSpareHistoryService;

    /**
     * 예비부품 목록
     * @param
     * @return
     */
    @GetMapping(value = "/spareparts")
    public ResponseEntity<List<EquipmentSpareHistoryModel>> getEquipmentSpareHistories(@ModelAttribute EquipmentSpareHistoryCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(equipmentSpareHistoryService.getEquipmentSpareHistories(defaultParam));
    }

    /**
     * 예비부품 정보
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/sparepart/{equipmentBomCd}")
    public ResponseEntity<EquipmentSpareHistoryModel> getEquipmentSpareHistory(@ModelAttribute EquipmentSpareHistoryCriteria defaultParam, @PathVariable String equipmentBomCd) throws Exception {
        return ResponseEntity.ok(equipmentSpareHistoryService.getEquipmentSpareHistory(defaultParam, equipmentBomCd));
    }


    /**
     * 예비부품 입고 저장
     * @param models
     * @return
     */
    @PostMapping(value="/sparepart/in")
    public ResponseEntity<Integer> saveEquipmentBomIn(@RequestBody List<EquipmentBomInModel> models) throws Exception {
        return ResponseEntity.ok(equipmentSpareHistoryService.saveEquipmentBomIn(models));
    }

    /**
     * 예비부품 입고 삭제
     * @param models
     * @return
     */
    @DeleteMapping(value="/sparepart/in")
    public ResponseEntity<Integer> deleteEquipmentBomIn(@RequestBody List<EquipmentBomInModel> models) throws Exception {
        return ResponseEntity.ok(equipmentSpareHistoryService.deleteEquipmentBomIn(models));
    }


    /**
     * 예비부품 입고 저장
     * @param models
     * @return
     */
    @PostMapping(value="/sparepart/out")
    public ResponseEntity<Integer> saveEquipmentBomOut(@RequestBody List<EquipmentBomOutModel> models) throws Exception {
        return ResponseEntity.ok(equipmentSpareHistoryService.saveEquipmentBomOut(models));
    }

    /**
     * 예비부품 입고 삭제
     * @param models
     * @return
     */
    @DeleteMapping(value="/sparepart/out")
    public ResponseEntity<Integer> deleteEquipmentBomOut(@RequestBody List<EquipmentBomOutModel> models) throws Exception {
        return ResponseEntity.ok(equipmentSpareHistoryService.deleteEquipmentBomOut(models));
    }


}
