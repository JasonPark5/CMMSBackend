package com.psm.boot.sys.controller;
import java.util.List;

import com.psm.boot.sys.model.*;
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

import com.psm.boot.sys.service.ApprovalService;

/**
 * 결재관련 Controller
 */
@RestController
@RequestMapping("/api/sys/appr")
public class ApprovalController {
	@Autowired
	private ApprovalService approvalService;
	
	/**
	 * 결재유형관리 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/types")
	public ResponseEntity<List<ApprovalTypeModel>> getApprovalTypes(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalTypes(defaultParam));
	}
	
	/**
	 * 결재유형관리 정보
	 * @param approvalTypeCd
	 * @return
	 */
    @GetMapping(value="/type/{approvalTypeCd}")
	public ResponseEntity<ApprovalTypeModel> getApprovalType(@ModelAttribute ApprovalCriteria defaultParam, @PathVariable String approvalTypeCd) throws Exception {
		return ResponseEntity.ok(approvalService.getApprovalType(defaultParam, approvalTypeCd));
	}
	
	/**
	 * 결재유형관리 저장
	 * @param ApprovalTypeModel
	 * @return
	 */
	@PostMapping(value="/type")
	public ResponseEntity<ApprovalTypeModel> insertApprovalType(@RequestBody ApprovalTypeModel model) throws Exception {
		approvalService.insertApprovalType(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 결재유형관리 수정
	 * @param ApprovalTypeModel
	 * @return
	 */
	@PutMapping(value="/type")
	public ResponseEntity<ApprovalTypeModel> updateApprovalType(@RequestBody ApprovalTypeModel model) throws Exception {
		approvalService.updateApprovalType(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 결재유형관리 삭제
	 * @param approvalTypeCd
	 * @return
	 */
    @DeleteMapping(value="/type/{approvalTypeCd}")
	public ResponseEntity<Integer> deleteApprovalType(@PathVariable String approvalTypeCd) throws Exception {
		return ResponseEntity.ok(approvalService.deleteApprovalType(approvalTypeCd));
	}
	
	/**
	 * 최근결재라인
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/lines/last")
	public ResponseEntity<List<ApprovalLineModel>> getApprovalLastLines(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalLastLines(defaultParam));
	}

	
	/**
	 * 결재요청 저장
	 * @param ApprovalRequestModel
	 * @return
	 */
	@PostMapping(value="/request")
	public ResponseEntity<ApprovalRequestSaveModel> insertApprovalRequest(@RequestBody ApprovalRequestSaveModel model) throws Exception {
		String sysApprovalRequestId = approvalService.insertApprovalRequest(model);
		model.setSysApprovalRequestId(sysApprovalRequestId);
		return ResponseEntity.ok(model);
	}
	/**
	 * 결재요청 저장(재상신)
	 * @param ApprovalRequestModel
	 * @return
	 */
	@PutMapping(value="/request/re")
	public ResponseEntity<ApprovalRequestSaveModel> updateApprovalRequest(@RequestBody ApprovalRequestSaveModel model) throws Exception {
		String sysApprovalRequestId = approvalService.updateApprovalRequest(model);
		model.setSysApprovalRequestId(sysApprovalRequestId);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 결재이력
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/lines")
	public ResponseEntity<List<ApprovalLineModel>> getApprovalLines(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalLines(defaultParam));
	}
	
	/**
	 * 결재목록-결재할문서
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/list/todo")
	public ResponseEntity<List<ApprovalListModel>> getApprovalListByTodo(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalListByTodo(defaultParam));
	}
	
	/**
	 * 결재알림건수
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/list/mycnt")
	public ResponseEntity<ApprovalCountModel> getApprovalCount(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalCount(defaultParam));
	}
	
	/**
	 * 결재정보
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/info")
	public ResponseEntity<ApprovalRequestModel> getApprovalInfo(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalInfo(defaultParam));
	}
	
	/**
	 * 결재처리
	 * @param 
	 * @return
	 */
	@PutMapping(value="/request")
	public ResponseEntity<Integer> saveApprovalLine(@RequestBody ApprovalRequestSaveModel model) throws Exception {
		return ResponseEntity.ok(approvalService.saveApprovalLine(model));
	}
	
	/**
	 * 결재반려
	 * @param 
	 * @return
	 */
	@PutMapping(value="/request/return")
	public ResponseEntity<Integer> returnApprovalLine(@RequestBody ApprovalRequestSaveModel model) throws Exception {
		return ResponseEntity.ok(approvalService.returnApprovalLine(model));
	}

	/**
	 * 결재처리
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/request/retrieve/{sysApprovalRequestId}")
	public ResponseEntity<Integer> retrieveApproval(@PathVariable("sysApprovalRequestId") String sysApprovalRequestId) throws Exception {
		return ResponseEntity.ok(approvalService.retrieveApproval(sysApprovalRequestId));
	}

	/**
	 * 최근 결재 사인이미지
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/signature")
	public ResponseEntity<String> getApprovalSignature(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok(approvalService.getApprovalSignature(defaultParam));
	}

	/**
	 * 결재이양자 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/transfers")
	public ResponseEntity<List<ApprovalTransferModel>> getApprovalTransfers(@ModelAttribute ApprovalCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(approvalService.getApprovalTransfers(defaultParam));
	}

	/**
	 * 결재이양자 저장
	 * @param
	 * @return
	 */
	@PostMapping(value="/transfer")
	public ResponseEntity<Integer> saveApprovalTransfer(@RequestBody List<ApprovalTransferModel> model) throws Exception {
		return ResponseEntity.ok(approvalService.saveApprovalTransfer(model));
	}

	/**
	 * 결재이양자 삭제
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/transfer")
	public ResponseEntity<Integer> deleteApprovalTransfer(@RequestBody List<ApprovalTransferModel> model) throws Exception {
		return ResponseEntity.ok(approvalService.deleteApprovalTransfer(model));
	}
}