package com.psm.boot.sys.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.BatchSettingModel;
import com.psm.boot.sys.service.BatchSettingService;

/**
 * 배치관리 설정관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class BatchSettingController {
	@Autowired
	private BatchSettingService batchSettingService;
	
	/**
	 * 배치관리 설정 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/batchsettings")
	public ResponseEntity<List<BatchSettingModel>> getBatchSettings(@ModelAttribute BatchSettingCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(batchSettingService.getBatchSettings(defaultParam));
	}
	
	/**
	 * 배치관리 설정 정보
	 * @param batchId
	 * @return
	 */
    @GetMapping(value="/batchsetting/{batchId}")
	public ResponseEntity<BatchSettingModel> getBatchSetting(@ModelAttribute BatchSettingCriteria defaultParam, @PathVariable String batchId) throws Exception {
		return ResponseEntity.ok(batchSettingService.getBatchSetting(defaultParam, batchId));
	}

    /**
     * 배치관리 클래스네임 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/batchsetting/check/{batchClassName}")
    public ResponseEntity<Integer> checkBatchClassName(@ModelAttribute BatchSettingCriteria defaultParam, @PathVariable String batchClassName) throws Exception {
        return ResponseEntity.ok(batchSettingService.checkBatchClassName(defaultParam, batchClassName));
    }
	
	/**
	 * 배치관리 설정정보 저장
	 * @param BatchSettingModel
	 * @return
	 */
	@PostMapping(value="/batchsetting")
	public ResponseEntity<BatchSettingModel> insertBatchSetting(@RequestBody BatchSettingModel model) throws Exception {
		batchSettingService.insertBatchSetting(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 배치관리 설정 수정
	 * @param BatchSettingModel
	 * @return
	 */
	@PutMapping(value="/batchsetting")
	public ResponseEntity<BatchSettingModel> updateBatchSetting(@RequestBody BatchSettingModel model) throws Exception {
		batchSettingService.updateBatchSetting(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 배치관리 설정 삭제
	 * @param BatchSettingModel
	 * @return
	 */
    @DeleteMapping(value="/batchsetting/{batchId}")
	public ResponseEntity<Integer> deleteBatchSetting(@PathVariable String batchId) throws Exception {
		return ResponseEntity.ok(batchSettingService.deleteBatchSetting(batchId));
	}
}