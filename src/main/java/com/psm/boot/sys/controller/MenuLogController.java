package com.psm.boot.sys.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.MenuLogModel;
import com.psm.boot.sys.service.MenuLogService;

@RestController
@RequestMapping("/api/sys/log")
public class MenuLogController {

    @Autowired
    private MenuLogService service;

    @GetMapping("/menulogs")
    public ResponseEntity<List<MenuLogModel>> getMenuLogs(@ModelAttribute MenuLogCriteria param) throws Exception {
        return ResponseEntity.ok().body(service.getMenuLogs(param));
    }

    @GetMapping("/menulogs/status")
    public ResponseEntity<List<MenuLogModel>> getMenuLogStatus(@ModelAttribute MenuLogCriteria param) throws Exception {
        return ResponseEntity.ok().body(service.getMenuLogStatus(param));
    }

    @GetMapping("/menulogs/status/data")
    public ResponseEntity<List<MenuLogModel>> getMenuLogDataStatus(@ModelAttribute MenuLogCriteria param) throws Exception {
        return ResponseEntity.ok().body(service.getMenuLogDataStatus(param));
    }

    @PostMapping("/menulog")
    public ResponseEntity<Integer> insertMenuLog(@RequestBody MenuLogModel model) throws Exception {
        return ResponseEntity.ok().body(service.insertMenuLog(model));
    }
}
