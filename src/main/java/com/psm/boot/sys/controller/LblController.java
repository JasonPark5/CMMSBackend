package com.psm.boot.sys.controller;

import com.psm.boot.sys.model.LblDtlModel;
import com.psm.boot.sys.model.LblMstModel;
import com.psm.boot.sys.service.LblService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 라벨 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys/label")
public class LblController {
	@Autowired
	private LblService lblService;
	
	/**
	 * 라벨 마스터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/msts")
	public ResponseEntity<List<LblMstModel>> selectLblMstList(@ModelAttribute LblCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(lblService.selectLblMstList(defaultParam));
	}
	
	/**
	 * 라벨 마스터 저장
	 * @param LblMstModel
	 * @return
	 */
	@PostMapping(value="/mst")
	public ResponseEntity<Integer> saveStepperGrp(@RequestBody List<LblMstModel> model) throws Exception {
		return ResponseEntity.ok(lblService.saveLblMst(model));
	}
	
	/**
	 * 라벨 마스터 삭제
	 * @param LblMstModel
	 * @return
	 */
	@DeleteMapping(value="/mst")
	public ResponseEntity<Integer> deleteLblMst(@RequestBody List<LblMstModel> model) throws Exception {
		return ResponseEntity.ok(lblService.deleteLblMst(model));
	}

	
	/**
	 * 라벨 상세 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/dtls/{mstCd}")
	public ResponseEntity<List<LblDtlModel>> selectLblDtlList(@ModelAttribute LblCriteria defaultParam, @PathVariable String mstCd) throws Exception {
		return ResponseEntity.ok().body(lblService.selectLblDtlList(defaultParam, mstCd));
	}
    
	/**
	 * 라벨 양식 다운로드
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/dtlsdown")
	public byte[] excelDownLbls(@ModelAttribute LblCriteria defaultParam) throws Exception {
    	return lblService.excelDownLbls(defaultParam);
	}
	/**
	 * 라벨 엑셀 저장
	 * @param LblMstModel
	 * @return
	 */
    @PostMapping(value="/dtlsdown")
	public ResponseEntity<Integer> excelUpdateLblDtl(@RequestBody List<LblDtlModel> model) throws Exception {
		return ResponseEntity.ok(lblService.excelUpdateLblDtl(model));
	}
	
	/**
	 * 라벨 상세 정보
	 * @param mstCd
	 * @return
	 */
    @GetMapping(value="/dtl/{lblCd}")
	public ResponseEntity<LblDtlModel> selectLblDtl(@ModelAttribute LblCriteria defaultParam, @PathVariable String lblCd) throws Exception {
		return ResponseEntity.ok(lblService.selectLblDtl(defaultParam, lblCd));
	}
	
	/**
	 * 라벨 상세 저장
	 * @param LblDtlModel
	 * @return
	 */
	@PostMapping(value="/dtl")
	public ResponseEntity<LblDtlModel> insertLblDtl(@RequestBody LblDtlModel model) throws Exception {
		lblService.insertLblDtl(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 라벨 상세 수정
	 * @param LblDtlModel
	 * @return
	 */
	@PutMapping(value="/dtl")
	public ResponseEntity<LblDtlModel> updateLblDtl(@RequestBody LblDtlModel model) throws Exception {
		lblService.updateLblDtl(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 라벨 상세 삭제
	 * @param LblDtlModel
	 * @return
	 */
    @DeleteMapping(value="/dtl/{lblCd}")
	public ResponseEntity<Integer> deleteLblDtl(@PathVariable String lblCd) throws Exception {
		return ResponseEntity.ok(lblService.deleteLblDtl(lblCd));
	}
}