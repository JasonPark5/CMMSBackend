package com.psm.boot.sts.controller;

import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.sts.model.CheckStatusModel;
import com.psm.boot.sts.service.StatisticalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sts")
public class StatisticalController {

    @Autowired
    StatisticalService statisticalService;

    /**
   	 * 설비별 점검/정비 현황
   	 * @param
   	 * @return
   	 */
       @GetMapping(value = "/wha/checkstatus")
   	public ResponseEntity<List<CheckStatusModel>> getCheckStatus(@ModelAttribute StatisticalCriteria defaultParam) throws Exception {
   		return ResponseEntity.ok().body(statisticalService.getCheckStatus(defaultParam));
   	}
}
