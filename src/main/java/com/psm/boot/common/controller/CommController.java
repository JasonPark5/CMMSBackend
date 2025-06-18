package com.psm.boot.common.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.common.model.TaskModel;
import com.psm.boot.common.model.WeeksModel;
import com.psm.boot.common.service.CommService;

@RestController
@RequestMapping("/api/com")
public class CommController {
	@Autowired
	private CommService commService;
	@Value("${frontendmobile.url}")
	private String frontEndMobileUrl;
	
	/**
	 * 개정번호 생성
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/revision")
	public ResponseEntity<String> getRevisoinNum(@ModelAttribute CommCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(commService.getRevisoinNum(defaultParam));
	}
    
    /**
     * 개정번호 생성
     * @param 
     * @return
     */
    @GetMapping(value = "/weeks")
    public ResponseEntity<List<WeeksModel>> getWeeks(@ModelAttribute CommCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(commService.getWeeks(defaultParam));
    }
    
    /**
     * 업무
     * @param 
     * @return
     */
    @GetMapping(value = "/tasks")
    public ResponseEntity<List<TaskModel>> getTasks(@ModelAttribute CommCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(commService.getTasks(defaultParam));
    }
	/**
	 * Mobile HOST Name
	 * @param
	 * @return
	 */
	@GetMapping(value = "/mobile/hostname")
	public ResponseEntity<String> getMobileHostName() throws Exception {
		return ResponseEntity.ok().body(frontEndMobileUrl);
	}
}
