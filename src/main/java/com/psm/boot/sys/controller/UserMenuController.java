package com.psm.boot.sys.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.AuthMenuModel;
import com.psm.boot.sys.service.UserMenuService;

@RestController
@RequestMapping("/api/sys/auth/user")
public class UserMenuController {
    @Autowired
    UserMenuService userMenuService;
	
    @GetMapping("/usermenus/{empNo}")
    public ResponseEntity<List<AuthMenuModel>> getUserMenus(@PathVariable String empNo, @ModelAttribute UserMenuCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(userMenuService.getUserMenus(empNo, defaultParam));
    }

}
