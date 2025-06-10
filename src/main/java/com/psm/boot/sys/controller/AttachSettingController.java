package com.psm.boot.sys.controller;

import com.psm.boot.sys.model.AttachSettingModel;
import com.psm.boot.sys.service.AttachSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 첨부파일 설정관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class AttachSettingController {
	@Autowired
	private AttachSettingService attachSettingService;
	
	/**
	 * 첨부파일 설정 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/attachsettings")
	public ResponseEntity<List<AttachSettingModel>> selectAttachSettingList(@ModelAttribute AttachSettingCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(attachSettingService.selectAttachSettingList(defaultParam));
	}
	
	/**
	 * 첨부파일 설정 정보
	 * @param taskClassNm
	 * @return
	 */
    @GetMapping(value="/attachsetting/{taskClassCd}")
	public ResponseEntity<AttachSettingModel> selectAttachSetting(@ModelAttribute AttachSettingCriteria defaultParam, @PathVariable String taskClassCd) throws Exception {
		return ResponseEntity.ok(attachSettingService.selectAttachSetting(defaultParam, taskClassCd));
	}

    /**
     * 첨부파일 설정코드 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/attachsetting/check/{taskClassCd}")
    public ResponseEntity<Integer> checkTaskClassCd(@ModelAttribute AttachSettingCriteria defaultParam, @PathVariable String taskClassCd) throws Exception {
        return ResponseEntity.ok(attachSettingService.checkTaskClassCd(defaultParam, taskClassCd));
    }
	
	/**
	 * 첨부파일 설정정보 저장
	 * @param AttachSettingModel
	 * @return
	 */
	@PostMapping(value="/attachsetting")
	public ResponseEntity<AttachSettingModel> insertAttachSetting(@RequestBody AttachSettingModel model) throws Exception {
		attachSettingService.insertAttachSetting(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 첨부파일 설정 수정
	 * @param AttachSettingModel
	 * @return
	 */
	@PutMapping(value="/attachsetting")
	public ResponseEntity<AttachSettingModel> updateAttachSetting(@RequestBody AttachSettingModel model) throws Exception {
		attachSettingService.updateAttachSetting(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 첨부파일 설정 삭제
	 * @param AttachSettingModel
	 * @return
	 */
    @DeleteMapping(value="/attachsetting/{taskClassCd}")
	public ResponseEntity<Integer> deleteAttachSetting(@PathVariable String taskClassCd) throws Exception {
		return ResponseEntity.ok(attachSettingService.deleteAttachSetting(taskClassCd));
	}
}