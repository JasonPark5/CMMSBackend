package com.psm.boot.sys.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.common.model.UploadEncryptModel;
import com.psm.boot.sys.model.ExcelUploadSettingModel;
import com.psm.boot.sys.service.ExcelUploadSettingService;

/**
 * Excel Upload 설정관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class ExcelUploadSettingController {
	@Autowired
	private ExcelUploadSettingService excelUploadSettingService;

	/**
	 * Excel Upload 설정 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/excelUploadSettings")
	public ResponseEntity<List<ExcelUploadSettingModel>> getExcelUploadSettings(@ModelAttribute ExcelUploadSettingCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(excelUploadSettingService.getExcelUploadSettings(defaultParam));
	}

	/**
	 * Excel Upload 설정 정보
	 * @param taskClassNm
	 * @return
	 */
	@GetMapping(value="/excelUploadSetting/{taskClassCd}")
	public ResponseEntity<ExcelUploadSettingModel> getExcelUploadSetting(@ModelAttribute ExcelUploadSettingCriteria defaultParam, @PathVariable String taskClassCd) throws Exception {
		return ResponseEntity.ok(excelUploadSettingService.getExcelUploadSetting(defaultParam, taskClassCd));
	}

	/**
	 * Excel Upload 설정코드 중복체크
	 * @param defaultParam
	 * @return
	 */
	@GetMapping(value="/excelUploadSetting/check/{taskClassCd}")
	public ResponseEntity<Integer> checkTaskClassCd(@ModelAttribute ExcelUploadSettingCriteria defaultParam, @PathVariable String taskClassCd) throws Exception {
		return ResponseEntity.ok(excelUploadSettingService.checkTaskClassCd(defaultParam, taskClassCd));
	}

	// excel upload 파일명 중복체크
	@GetMapping(value="/excelUpload/check")
	public ResponseEntity<Integer> checkFileName(@ModelAttribute ExcelUploadSettingModel model) throws Exception {
		return ResponseEntity.ok(excelUploadSettingService.checkFileName(model));
	}

	// 업로드한 엑셀파일정보 테이블에 입력
	@PostMapping(value="/excelUpload")
	public ResponseEntity<Integer> insertExcelUpload(@RequestBody ExcelUploadSettingModel model) throws Exception {
		return ResponseEntity.ok(excelUploadSettingService.insertExcelUpload(model));
	}

	/**
	 * Excel Upload 설정정보 저장
	 * @param AttachSettingModel
	 * @return
	 */
	@PostMapping(value="/excelUploadSetting")
	public ResponseEntity<String> insertExcelUploadSetting(@RequestBody ExcelUploadSettingModel model) throws Exception {
		return ResponseEntity.ok(excelUploadSettingService.insertExcelUploadSetting(model));
	}

	/**
	 * Excel Upload 설정 수정
	 * @param AttachSettingModel
	 * @return
	 */
	@PutMapping(value="/excelUploadSetting")
	public ResponseEntity<String> updateExcelUploadSetting(@RequestBody ExcelUploadSettingModel model) throws Exception {
		return ResponseEntity.ok(excelUploadSettingService.updateExcelUploadSetting(model));
	}

	/**
	 * Excel Upload 설정 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/excelUpload/template")
	public @ResponseBody UploadEncryptModel getExcelUploadTemplate(@ModelAttribute ExcelUploadSettingCriteria defaultParam) throws Exception {
		return excelUploadSettingService.getExcelUploadTemplate(defaultParam);
	}
}