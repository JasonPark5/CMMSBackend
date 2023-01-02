package com.psm.boot.sop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sop.model.GasModel;
import com.psm.boot.sop.service.GasService;

@RestController
@RequestMapping("/api/sop/swp")
public class GasController {
	@Autowired
	private GasService gasService;
	
	/**
	 * 가스 목록
	 * @param GasCriteria
	 * @return
	 */
    @GetMapping(value = "/gases")
	public ResponseEntity<List<GasModel>> getGases(@ModelAttribute GasCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(gasService.getGases(defaultParam));
	}
	
	/**
	 * 가스 저장
	 * @param List<GasModel>
	 * @return
	 */
	@PutMapping(value="/gas")
	public ResponseEntity<Integer> saveGas(@RequestBody List<GasModel> gasModels) throws Exception {
		return ResponseEntity.ok(gasService.saveGas(gasModels));
	}

}
