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

import com.psm.boot.sys.model.EnvSetMstModel;
import com.psm.boot.sys.service.EnvSetMstService;

/**
 * 환경설정 관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class EnvSetMstController {
	@Autowired
	private EnvSetMstService envSetMstService;
	
	/**
	 * 환경설정 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/envs")
	public ResponseEntity<List<EnvSetMstModel>> getEnvSetMsts(@ModelAttribute EnvSetMstCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(envSetMstService.getEnvSetMsts(defaultParam));
	}
	
	/**
	 * 환경설정 정보
	 * @param taskClassNm
	 * @return
	 */
    @GetMapping(value="/env/{envCd}")
	public ResponseEntity<EnvSetMstModel> getEnvSetMst(@ModelAttribute EnvSetMstCriteria defaultParam, @PathVariable String envCd) throws Exception {
		return ResponseEntity.ok(envSetMstService.getEnvSetMst(defaultParam, envCd));
	}
	
	/**
	 * 환경설정 저장
	 * @param EnvSetMstModel
	 * @return
	 */
	@PostMapping(value="/env")
	public ResponseEntity<EnvSetMstModel> insertEnvSetMst(@RequestBody EnvSetMstModel model) throws Exception {
		envSetMstService.insertEnvSetMst(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 환경설정 수정
	 * @param EnvSetMstModel
	 * @return
	 */
	@PutMapping(value="/env")
	public ResponseEntity<EnvSetMstModel> updateEnvSetMst(@RequestBody EnvSetMstModel model) throws Exception {
		envSetMstService.updateEnvSetMst(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 환경설정 삭제
	 * @param EnvSetMstModel
	 * @return
	 */
    @DeleteMapping(value="/env/{envCd}")
	public ResponseEntity<Integer> deleteEnvSetMst(@PathVariable String envCd) throws Exception {
		return ResponseEntity.ok(envSetMstService.deleteEnvSetMst(envCd));
	}
}