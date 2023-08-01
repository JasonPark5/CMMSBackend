package com.psm.boot.sys.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.HolidayModel;
import com.psm.boot.sys.service.HolidayService;

/**
 * 휴무일 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class HolidayController {
	@Autowired
	private HolidayService holidayService;
	
	/**
	 * 휴무일 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/holidays")
	public ResponseEntity<List<HolidayModel>> getHolidays(@ModelAttribute HolidayCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(holidayService.getHolidays(defaultParam));
	}
	
	/**
	 * 휴무일 저장
	 * @param CodeDomainModel
	 * @return
	 */
	@PostMapping(value="/holiday")
	public ResponseEntity<Integer> saveHoliday(@RequestBody List<HolidayModel> model) throws Exception {
		return ResponseEntity.ok(holidayService.saveHoliday(model));
	}
	
	/**
	 * 휴무일 삭제
	 * @param CodeDomainModel
	 * @return
	 */
	@DeleteMapping(value="/holiday")
	public ResponseEntity<Integer> deleteHoliday(@RequestBody List<HolidayModel> model) throws Exception {
		return ResponseEntity.ok(holidayService.deleteHoliday(model));
	}
}