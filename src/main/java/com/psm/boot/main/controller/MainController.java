package com.psm.boot.main.controller;

import com.psm.boot.main.model.MainMobileModel;
import com.psm.boot.main.model.MainWoPmModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.main.service.MainService;

@RestController
@RequestMapping("/api/main")
public class MainController {
	@Autowired
	private MainService mainService;


	/** 모바일 전용 */

	/**
	 * 건 수 및 개선관리, 공지사항 목록
	 * @param
	 * @return
	 */
	@GetMapping(value = "/mobile/lists")
	public ResponseEntity<MainMobileModel> getMobileList(@ModelAttribute MainMobileCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(mainService.getMobileList(defaultParam));
	}

	/**
	 * 전체 W/O 준수율
	 * @param
	 * @return
	 */
	@GetMapping(value = "/wo")
	public ResponseEntity<MainWoPmModel> getMainWo(@ModelAttribute MainCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(mainService.getMainWo(defaultParam));
	}

	/**
	 * 전체 PM 준수율
	 * @param
	 * @return
	 */
	@GetMapping(value = "/pm")
	public ResponseEntity<MainWoPmModel> getMainPm(@ModelAttribute MainCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(mainService.getMainPm(defaultParam));
	}


}
