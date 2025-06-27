package com.psm.boot.mdm.controller;


import com.psm.boot.mdm.model.UserManualModel;
import com.psm.boot.mdm.service.UserManualService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/um")
public class UserManualController {
    @Autowired
    private UserManualService service;
    /**
     * 사용자매뉴얼 목록
     * @param
     * @return
     */
    @GetMapping(value = "/userManuals")
    public ResponseEntity<List<UserManualModel>> getUserManuals() throws Exception {
        return ResponseEntity.ok().body(service.getUserManuals());
    }

    @GetMapping(value = "/userManuals/revs")
    public ResponseEntity<List<UserManualModel>> getUserManualRevs(@ModelAttribute UserManualCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(service.getUserManualRevs(defaultParam));
    }

    /**
     * 사용자매뉴얼 상세
     * @param
     * @return
     */
    @GetMapping(value = "/userManual/{userManualId}")
    public ResponseEntity<UserManualModel> getUserManual(@ModelAttribute UserManualCriteria defaultParam, @PathVariable String userManualId) throws Exception {
        return ResponseEntity.ok().body(service.getUserManual(defaultParam, userManualId));
    }

    /**
     * 사용자매뉴얼 저장
     * @param
     * @return
     */
    @PostMapping(value = "/userManual")
    public ResponseEntity<UserManualModel> insertUserManual(@RequestBody UserManualModel model) throws Exception {
        service.insertUserManual(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 사용자매뉴얼 수정
     * @param
     * @return
     */
    @PutMapping(value = "/userManual")
    public ResponseEntity<UserManualModel> updateUserManual(@RequestBody UserManualModel model) throws Exception {
        service.updateUserManual(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 사용자매뉴얼 삭제
     * @param
     * @return
     */
    @DeleteMapping(value = "/userManual/{userManualId}")
    public ResponseEntity<Integer> deleteUserManual(@PathVariable String userManualId) throws Exception {
        return ResponseEntity.ok(service.deleteUserManual(userManualId));
    }

    /**
     * 사용자매뉴얼 PDF
     * @param
     * @return
     */
    @GetMapping(value = "/userManualPdf/{userManualId}")
    public ResponseEntity<UserManualModel> getUserManualPdf(@ModelAttribute UserManualCriteria defaultParam, @PathVariable String userManualId) throws Exception {
        return ResponseEntity.ok().body(service.getUserManualPdf(defaultParam, userManualId));
    }
}
