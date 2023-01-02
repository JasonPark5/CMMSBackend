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

import com.psm.boot.sys.model.DefectModel;
import com.psm.boot.sys.service.DefectService;

/**
 * 결함 관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class DefectController {
	@Autowired
	private DefectService defectService;
	
	/**
	 * 결함 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/defects")
	public ResponseEntity<List<DefectModel>> getDefects(@ModelAttribute DefectCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(defectService.getDefects(defaultParam));
	}
	
	/**
	 * 결함 정보
	 * @param taskClassNm
	 * @return
	 */
    @GetMapping(value="/defect")
	public ResponseEntity<DefectModel> getDefect(@ModelAttribute DefectCriteria defaultParam) throws Exception {
		return ResponseEntity.ok(defectService.getDefect(defaultParam));
	}
	
	/**
	 * 결함 저장
	 * @param DefectModel
	 * @return
	 */
	@PostMapping(value="/defect")
	public ResponseEntity<DefectModel> insertDefect(@RequestBody DefectModel model) throws Exception {
		defectService.insertDefect(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 결함 수정
	 * @param DefectModel
	 * @return
	 */
	@PutMapping(value="/defect")
	public ResponseEntity<DefectModel> updateDefect(@RequestBody DefectModel model) throws Exception {
		defectService.updateDefect(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 결함 삭제
	 * @param DefectModel
	 * @return
	 */
    @DeleteMapping(value="/defect/{sysDefectId}")
	public ResponseEntity<Integer> deleteDefect(@PathVariable String sysDefectId) throws Exception {
		return ResponseEntity.ok(defectService.deleteDefect(sysDefectId));
	}
}