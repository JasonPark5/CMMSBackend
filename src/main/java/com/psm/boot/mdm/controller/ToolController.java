package com.psm.boot.mdm.controller;

import com.psm.boot.mdm.model.ToolModel;
import com.psm.boot.mdm.service.ToolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm")
public class ToolController {
	@Autowired
	private ToolService toolService;

	/**
	 * 공기구 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/tools")
	public ResponseEntity<List<ToolModel>> getTools(@ModelAttribute ToolCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(toolService.getTools(defaultParam));
	}
    @GetMapping(value = "/tool")
	public ResponseEntity<ToolModel> getTool(@ModelAttribute ToolCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(toolService.getTool(defaultParam));
	}
	/**
	 * 공기구 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/tool")
	public ResponseEntity<Integer> saveTool(@RequestBody List<ToolModel> model) throws Exception {
		return ResponseEntity.ok(toolService.saveTool(model));
	}
	/**
	 * 공기구 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/tool")
	public ResponseEntity<Integer> deleteTool(@RequestBody List<ToolModel> model) throws Exception {
		return ResponseEntity.ok(toolService.deleteTool(model));
	}
}
