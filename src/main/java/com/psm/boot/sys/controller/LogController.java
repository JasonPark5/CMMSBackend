package com.psm.boot.sys.controller;

import com.psm.boot.common.service.LogService;
import com.psm.boot.sys.model.BatchLogModel;
import com.psm.boot.sys.model.DefectModel;
import com.psm.boot.sys.model.LoginLogModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 시스템로그 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys/log")
public class LogController{

    @Autowired
    private LogService logService;

    /**
     * 로그인 로그 목록
     * @param
     * @return
     */
    @GetMapping(value = "/logins")
    public ResponseEntity<List<LoginLogModel>> getLogLogins(@ModelAttribute LoginLogCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(logService.getLogLogins(defaultParam));
    }

    /**
     * 로그인 배치 목록
     * @param
     * @return
     */
    @GetMapping(value = "/batches")
    public ResponseEntity<List<BatchLogModel>> getLogBatches(@ModelAttribute BatchLogCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(logService.getLogBatches(defaultParam));
    }
}
