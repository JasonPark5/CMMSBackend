package com.psm.boot.base.devtool.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.base.devtool.model.GeneratorModel;
import com.psm.boot.base.devtool.model.GeneratorTableListModel;
import com.psm.boot.base.devtool.service.GeneratorService;
import com.psm.boot.base.model.ParamModel;

/**
 * DB Table Generator (테이블정보로 class, insert, select, update 구문 변환)
 */
@RestController
@RequestMapping("/api/devtool")
public class GeneratorController {
	@Autowired
	private GeneratorService generatorService;
	
	/**
	 * 테이블 목록
	 * @return
	 */
	@GetMapping(value="/generators")
	public List<GeneratorTableListModel> selectDbTables() {
		return generatorService.selectDbTables();
	}
	
	/**
	 * 테이블 Generator 결과
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/generator/{tableNm}/{genType}")
	public ResponseEntity<GeneratorModel> selectDbTable(@ModelAttribute ParamModel defaultParam, @PathVariable String tableNm, @PathVariable String genType) throws Exception {
		return ResponseEntity.ok(generatorService.selectDbTable(defaultParam, tableNm, genType));
	}
}