package com.psm.boot.wod.controller;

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

import com.psm.boot.wod.model.WorkRequestDeptModel;
import com.psm.boot.wod.model.WorkRequestModel;
import com.psm.boot.wod.service.WorkRequestService;

@RestController
@RequestMapping("/api/wod")
public class WorkRequestController {
	@Autowired
	private WorkRequestService  workRequestService;
	
	/**
	 * 작업요청 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/workreqs")
	public ResponseEntity<List<WorkRequestModel>> getWorkRequests(@ModelAttribute WorkRequestCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workRequestService.getWorkRequests(defaultParam));
	}
    
    /**
     * 작업요청 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/workreq")
    public ResponseEntity<WorkRequestModel> getWorkRequest(@ModelAttribute WorkRequestCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(workRequestService.getWorkRequest(defaultParam));
    }
	
	/**
	 * 작업요청 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/workreq")
	public ResponseEntity<WorkRequestModel> insertWorkRequest(@RequestBody WorkRequestModel model) throws Exception {
    	workRequestService.insertWorkRequest(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 작업요청 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/workreq")
	public ResponseEntity<WorkRequestModel> updateWorkRequest(@RequestBody WorkRequestModel model) throws Exception {
    	workRequestService.updateWorkRequest(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 작업요청 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/workreq/{woRequestId}")
	public ResponseEntity<Integer> deleteWorkRequest(@PathVariable String woRequestId) throws Exception {
		return ResponseEntity.ok(workRequestService.deleteWorkRequest(woRequestId));
	}
	/**
	 * 작업요청 작업부서 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/workreq/depts")
	public ResponseEntity<List<WorkRequestDeptModel>> getWorkRequestDepts(@ModelAttribute WorkRequestCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(workRequestService.getWorkRequestDepts(defaultParam));
	}
	/**
	 * 작업요청 작업부서 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/workreq/dept")
	public ResponseEntity<Integer> insertWorkRequestDept(@RequestBody List<WorkRequestDeptModel> model) throws Exception {
		return ResponseEntity.ok(workRequestService.insertWorkRequestDept(model));
	}
	/**
	 * 작업요청 작업부서 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/workreq/dept/del")
	public ResponseEntity<Integer> deleteWorkRequestDept(@RequestBody List<WorkRequestDeptModel> model) throws Exception {
		return ResponseEntity.ok(workRequestService.deleteWorkRequestDept(model));
	}
}
