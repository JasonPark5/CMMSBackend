package com.psm.boot.sop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sop.model.CheckItemModel;
import com.psm.boot.sop.service.CheckItemService;

@RestController
@RequestMapping("/api/sop/swp")
public class CheckItemController {
	@Autowired
	private CheckItemService checkItemService;
	
	/**
	 * 조치항목 목록
	 * @param CheckItemCriteria
	 * @return
	 */
    @GetMapping(value = "/checkItems")
	public ResponseEntity<List<CheckItemModel>> getCheckItems(@ModelAttribute CheckItemCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(checkItemService.getCheckItems(defaultParam));
	}
	
	/**
	 * 조치항목 저장
	 * @param List<CheckItemModel>
	 * @return
	 */
	@PutMapping(value="/checkItem")
	public ResponseEntity<Integer> saveCheckItem(@RequestBody List<CheckItemModel> CheckItemModels) throws Exception {
		return ResponseEntity.ok(checkItemService.saveCheckItem(CheckItemModels));
	}

}
