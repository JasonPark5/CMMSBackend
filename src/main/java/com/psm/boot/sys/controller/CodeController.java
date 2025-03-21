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

import com.psm.boot.sys.model.CodeDomainModel;
import com.psm.boot.sys.model.CodeGrpModel;
import com.psm.boot.sys.model.CodeMstModel;
import com.psm.boot.sys.service.CodeService;

/**
 * 공통코드 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys/code")
public class CodeController {
	@Autowired
	private CodeService codeService;

	/**
	 * 공통코드 도메인 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/domains")
	public ResponseEntity<List<CodeDomainModel>> selectCodeDomainList(@ModelAttribute CodeCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeDomainList(defaultParam));
	}

	/**
	 * 공통코드 도메인 정보
	 * @param mstCd
	 * @return
	 */
	@GetMapping(value="/domain/{domainCd}")
	public ResponseEntity<CodeDomainModel> selectCodeDomain(@ModelAttribute CodeCriteria defaultParam, @PathVariable String domainCd) throws Exception {
		return ResponseEntity.ok(codeService.selectCodeDomain(defaultParam, domainCd));
	}

	/**
	 * 공통코드 도메인 저장
	 * @param CodeDomainModel
	 * @return
	 */
	@PostMapping(value="/domain")
	public ResponseEntity<Integer> saveCodeDomain(@RequestBody List<CodeDomainModel> model) throws Exception {
		return ResponseEntity.ok(codeService.saveCodeDomain(model));
	}

	/**
	 * 공통코드 도메인 수정
	 * @param CodeDomainModel
	 * @return
	 */
	@PutMapping(value="/domain")
	public ResponseEntity<CodeDomainModel> updateCodeDomain(CodeDomainModel model) throws Exception {
		codeService.updateCodeDomain(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 공통코드 도메인 삭제
	 * @param CodeDomainModel
	 * @return
	 */
	@DeleteMapping(value="/domain")
	public ResponseEntity<Integer> deleteCodeDomain(@RequestBody List<CodeDomainModel> model) throws Exception {
		return ResponseEntity.ok(codeService.deleteCodeDomain(model));
	}

	/**
	 * 공통코드 그룹 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/grps/{domainCd}")
	public ResponseEntity<List<CodeGrpModel>> selectCodeGrpList(@ModelAttribute CodeCriteria defaultParam, @PathVariable String domainCd) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeGrpList(defaultParam, domainCd));
	}
	/**
	 * 기초코드관리-사용자용코드관리
	 * @param
	 * @return
	 */
	@GetMapping(value = "/usegrps")
	public ResponseEntity<List<CodeGrpModel>> selectCodeGrpList(@ModelAttribute CodeCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeGrpList(defaultParam));
	}

	/**
	 * 공통코드 그룹 정보
	 * @param codeGrpCd
	 * @return
	 */
	@GetMapping(value="/grp/{codeGrpCd}")
	public ResponseEntity<CodeGrpModel> selectCodeGrp(@ModelAttribute CodeCriteria defaultParam, @PathVariable String codeGrpCd) throws Exception {
		return ResponseEntity.ok(codeService.selectCodeGrp(defaultParam, codeGrpCd));
	}

	/**
	 * 공통코드 마스터 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/msts/valid")
	public ResponseEntity<Integer> validCodeMst(@ModelAttribute CodeCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(codeService.validCodeMst(defaultParam));
	}

	/**
	 * 공통코드 그룹 저장
	 * @param CodeGrpModel
	 * @return
	 */
	@PostMapping(value="/grp")
	public ResponseEntity<Integer> saveCodeGrp(@RequestBody List<CodeGrpModel> model) throws Exception {
		return ResponseEntity.ok(codeService.saveCodeGrp(model));
	}

	/**
	 * 공통코드 그룹 수정
	 * @param CodeGrpModel
	 * @return
	 */
	@PutMapping(value="/grp")
	public ResponseEntity<CodeGrpModel> updateCodeGrp(CodeGrpModel model) throws Exception {
		codeService.updateCodeGrp(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 공통코드 그룹 삭제
	 * @param CodeGrpModel
	 * @return
	 */
	@DeleteMapping(value="/grp")
	public ResponseEntity<Integer> deleteCodeGrp(@RequestBody List<CodeGrpModel> model) throws Exception {
		return ResponseEntity.ok(codeService.deleteCodeGrp(model));
	}

	/**
	 * 공통코드 마스터 목록(관리화면)
	 * @param
	 * @return
	 */
	@GetMapping(value = "/mstsmng/{codeGrpCd}")
	public ResponseEntity<List<CodeMstModel>> selectCodeMstMngList(@ModelAttribute CodeCriteria defaultParam, @PathVariable String codeGrpCd) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeMstMngList(defaultParam, codeGrpCd));
	}
	@GetMapping(value = "/mstslang/{codeGrpCd}")
	public ResponseEntity<List<CodeMstModel>> selectCodeMstLangList(@ModelAttribute CodeCriteria defaultParam, @PathVariable String codeGrpCd) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeMstLangList(defaultParam, codeGrpCd));
	}

	/**
	 * 공통코드 마스터 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/msts/{codeGrpCd}")
	public ResponseEntity<List<CodeMstModel>> selectCodeMstList(@ModelAttribute CodeCriteria defaultParam, @PathVariable String codeGrpCd) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeMstList(defaultParam, codeGrpCd));
	}

	/**
	 * 공통코드 마스터 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/msts/{codeGrpCd}/{attrVal1}")
	public ResponseEntity<List<CodeMstModel>> selectCodeMstList(@ModelAttribute CodeCriteria defaultParam, @PathVariable String codeGrpCd
			, @PathVariable String attrVal1) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeMstList(defaultParam, codeGrpCd, attrVal1));
	}

	/**
	 * 공통코드 마스터 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/msts/multi")
	public ResponseEntity<List<CodeMstModel>> selectCodeMstMultiList(@ModelAttribute CodeCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(codeService.selectCodeMstMultiList(defaultParam));
	}

	/**
	 * 공통코드 마스터 정보
	 * @param mstCd
	 * @return
	 */
	@GetMapping(value="/mst/{codeGrpCd}/{mstCd}")
	public ResponseEntity<CodeMstModel> selectCodeMst(@ModelAttribute CodeCriteria defaultParam, @PathVariable String codeGrpCd, @PathVariable String mstCd) throws Exception {
		return ResponseEntity.ok(codeService.selectCodeMst(defaultParam, codeGrpCd, mstCd));
	}

	/**
	 * 공통코드 마스터 저장
	 * @param CodeMstModel
	 * @return
	 */
	@PostMapping(value="/mst")
	public ResponseEntity<Integer> saveCodeMst(@RequestBody List<CodeMstModel> model) throws Exception {
		return ResponseEntity.ok(codeService.saveCodeMst(model));
	}

	/**
	 * 공통코드 마스터 저장
	 * @param CodeMstModel
	 * @return
	 */
	@PostMapping(value="/lang")
	public ResponseEntity<Integer> saveCodeMstLang(@RequestBody List<CodeMstModel> model) throws Exception {
		return ResponseEntity.ok(codeService.updateCodeMstLanguage(model));
	}

	/**
	 * 공통코드 마스터 수정
	 * @param CodeMstModel
	 * @return
	 */
	@PutMapping(value="/mst")
	public ResponseEntity<CodeMstModel> updateCodeMst(CodeMstModel model) throws Exception {
		codeService.updateCodeMst(model);
		return ResponseEntity.ok(model);
	}

	/**
	 * 공통코드 마스터 삭제
	 * @param CodeMstModel
	 * @return
	 */
	@DeleteMapping(value="/mst")
	public ResponseEntity<Integer> deleteCodeMst(@RequestBody List<CodeMstModel> model) throws Exception {
		return ResponseEntity.ok(codeService.deleteCodeMst(model));
	}
}