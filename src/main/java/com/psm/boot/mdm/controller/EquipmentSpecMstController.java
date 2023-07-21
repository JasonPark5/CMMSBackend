package com.psm.boot.mdm.controller;

import com.psm.boot.mdm.model.EquipmentSpecMstModel;
import com.psm.boot.mdm.service.EquipmentSpecMstService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm/fim/equipment/spec")
public class EquipmentSpecMstController {

    @Autowired
    private EquipmentSpecMstService equipmentSpecMstService;

    /**
     * 설비특성 목록
     * @param
     * @return
     */
    @GetMapping(value = "/msts")
    public ResponseEntity<List<EquipmentSpecMstModel>> getMstEquipmentSpecMsts(@ModelAttribute EquipmentSpecMstCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(equipmentSpecMstService.getMstEquipmentSpecMsts(defaultParam));
    }

    /**
     * 설비특성 저장
     * @param List<EquipmentSpecMstModel>
     * @return
     */
    @PutMapping(value="/mst")
    public ResponseEntity<Integer> saveMstEquipmentSpecMst(@RequestBody List<EquipmentSpecMstModel> models) throws Exception {
        return ResponseEntity.ok(equipmentSpecMstService.saveMstEquipmentSpecMst(models));
    }

}
