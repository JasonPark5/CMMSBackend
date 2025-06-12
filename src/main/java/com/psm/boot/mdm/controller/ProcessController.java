package com.psm.boot.mdm.controller;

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

import com.psm.boot.mdm.model.ProcessModel;
import com.psm.boot.mdm.service.ProcessService;

@RestController
@RequestMapping("/api/mdm/pim")
public class ProcessController {
	@Autowired
	private ProcessService processService;
	
	/**
	 * 공정 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/processes")
	public ResponseEntity<List<ProcessModel>> getProcesses(@ModelAttribute ProcessCriteria criteria) throws Exception {
		return ResponseEntity.ok().body(processService.getProcesses(criteria));
	}
    
    /**
     * 공정 상세
     * @param 
     * @return
     */
    @GetMapping(value = "/process/{processCd}")
    public ResponseEntity<ProcessModel> getProcess(@ModelAttribute ProcessCriteria criteria, @PathVariable String processCd) throws Exception {
    	return ResponseEntity.ok().body(processService.getProcess(criteria, processCd));
    }
    
    /**
     * 공정코드 명검색
     * @param 
     * @return
     */
    @GetMapping(value = "/processnames/{processCd}")
    public ResponseEntity<ProcessModel> getProcessByCodes(@ModelAttribute ProcessCriteria criteria, @PathVariable String processCd) throws Exception {
    	return ResponseEntity.ok().body(processService.getProcessByCodes(criteria, processCd));
    }

    /**
     * 공정코드 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/process/check/{processCd}")
    public ResponseEntity<Integer> checkProcessCd(@ModelAttribute ProcessCriteria defaultParam, @PathVariable String processCd) throws Exception {
        return ResponseEntity.ok(processService.checkProcessCd(defaultParam, processCd));
    }
	
	/**
	 * 공정 저장
	 * @param ProcessModel
	 * @return
	 */
    @PostMapping(value="/process")
	public ResponseEntity<ProcessModel> insertProcess(@RequestBody ProcessModel model) throws Exception {
    	processService.insertProcess(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 공정 수정
	 * @param ProcessModel
	 * @return
	 */
    @PutMapping(value="/process")
	public ResponseEntity<ProcessModel> updateProcess(@RequestBody ProcessModel model) throws Exception {
    	processService.updateProcess(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 공정 삭제
	 * @param processCd
	 * @return
	 */
    @DeleteMapping(value="/process/{processCd}")
	public ResponseEntity<Integer> deleteProcess(@PathVariable String processCd) throws Exception {
		return ResponseEntity.ok(processService.deleteProcess(processCd));
	}
    
    /**
	 * 상위공정 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/upprocesses")
	public ResponseEntity<List<ProcessModel>> getUpProcesses() throws Exception {
		return ResponseEntity.ok().body(processService.getUpProcesses());
	}

}
