package com.psm.boot.sop.controller;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.base.utils.Methods;
import com.psm.boot.sop.model.WorkPermitModel;
import com.psm.boot.sop.model.WorkPermitStateModel;
import com.psm.boot.sop.service.WorkPermitService;

@RestController
@RequestMapping("/api/sop/swp")
public class WorkPermitController {
	@Autowired
	private WorkPermitService workPermitService;
	
	/**
	 * 작업허가서 목록
	 * @param WorkPermitCriteria
	 * @return
	 */
    @GetMapping(value = "/workPermits")
	public ResponseEntity<List<WorkPermitModel>> getWorkPermits(@ModelAttribute WorkPermitCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workPermitService.getWorkPermits(defaultParam));
	}
    
    /**
     * 작업허가서 상세
     * @param WorkPermitCriteria
     * @return
     */
    @GetMapping(value = "/workPermit/{sopWorkPermitId}")
    public ResponseEntity<WorkPermitModel> getWorkPermit(@ModelAttribute WorkPermitCriteria defaultParam, @PathVariable String sopWorkPermitId) throws Exception {
    	return ResponseEntity.ok().body(workPermitService.getWorkPermit(defaultParam, sopWorkPermitId));
    }

	/**
	 * 작업허가서 최신정보 (로그인자 기준)
	 * @param WorkPermitCriteria
	 * @return
	 */
    @GetMapping(value = "/workPermit/recent")
	public ResponseEntity<WorkPermitModel> getWorkPermitRecent(@ModelAttribute WorkPermitCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workPermitService.getWorkPermitRecent(defaultParam));
	}

	
	/**
	 * 작업허가서 등록
	 * @param WorkPermitModel
	 * @return
	 */
	@PostMapping(value="/workPermit")
	public ResponseEntity<String> insertWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.insertWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 수정
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit")
	public ResponseEntity<String> updateWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.updateWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 삭제
	 * @param sopWorkPermitId
	 * @return
	 */
	@DeleteMapping(value="/workPermit/{sopWorkPermitId}")
	public ResponseEntity<Integer> deleteWorkPermit(@PathVariable String sopWorkPermitId) throws Exception {
		return ResponseEntity.ok(workPermitService.deleteWorkPermit(sopWorkPermitId));
	}
	
	/**
	 * 작업허가서 결재요청시 저장
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/approval")
	public ResponseEntity<String> approvalWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.approvalWorkPermit(workPermit));
	}
	@PutMapping(value="/workPermit/approval/apprrequest")
	public ResponseEntity<Integer> updateWorkPermitApproval(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.updateWorkPermitApproval(workPermit));
	}
	
	/**
	 * 작업허가서 연장
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/over")
	public ResponseEntity<String> overWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.overWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 취소
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/cancel")
	public ResponseEntity<String> cancelWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.cancelWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 작업완료
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/complete")
	public ResponseEntity<String> completeWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.completeWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 작업허가요청
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/request")
	public ResponseEntity<String> requestWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.requestWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 작업허가요청
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/request/reject")
	public ResponseEntity<String> requestRejectWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.requestRejectWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 업체요청 승인
	 * @param WorkPermitModel
	 * @return
	 */
	@PutMapping(value="/workPermit/reqApproval")
	public ResponseEntity<String> reqApprovalWorkPermit(@RequestBody WorkPermitModel workPermit) throws Exception {
		return ResponseEntity.ok(workPermitService.reqApprovalWorkPermit(workPermit));
	}
	
	/**
	 * 작업허가서 출력
	 * @param sopWorkPermitId
	 * @return
	 */
	@GetMapping(value="/workPermit/print/{sopWorkPermitId}")
	public @ResponseBody byte[] printWorkPermit(@ModelAttribute WorkPermitCriteria defaultParam
			, @PathVariable("sopWorkPermitId") String sopWorkPermitId) throws Exception {
		return Methods.getFileToBytes(workPermitService.printWorkPermit(defaultParam, sopWorkPermitId));
	}
	
	/**
	 * 작업허가서 통계
	 * @param WorkPermitCriteria
	 * @return
	 */
    @GetMapping(value = "/workPermitState")
	public ResponseEntity<List<WorkPermitStateModel>> getWorkPermitState(@ModelAttribute WorkPermitCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workPermitService.getWorkPermitState(defaultParam));
	}
}
