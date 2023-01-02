package com.psm.boot.sys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.base.security.exception.ExceptionCode;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.sys.model.LangModel;
import com.psm.boot.sys.service.LangService;

@RestController
@RequestMapping("/api/system")
public class LangController {

    @Autowired
    private LangService langService;

    @PostMapping("/langs")
    public ResponseEntity<LangModel> langs(@RequestBody LangCriteria langCriteria) throws Exception {
        if (langCriteria == null || langCriteria.getLang() == null) {
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "Fail", ExceptionCode.UNAUTHORIZED.name());
        }

        return ResponseEntity.ok().body(langService.getLangInfo(langCriteria));
    }
    
    @GetMapping("/lang/json")
    public void genLangJson() throws Exception {
    	langService.genLangJson();
//    	return ResponseEntity.ok().body();
    }
}
