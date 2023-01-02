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

import com.psm.boot.sys.model.NoticeModel;
import com.psm.boot.sys.service.NoticeService;

/**
 * 공지사항 관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class NoticeController {
	@Autowired
	private NoticeService noticeService;
	
	/**
	 * 공지사항 목록(메인 팝업)
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/main/notices")
	public ResponseEntity<List<NoticeModel>> getMainNoticePops(@ModelAttribute NoticeCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(noticeService.getMainNoticePops(defaultParam));
	}
	
	/**
	 * 공지사항 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/notices")
	public ResponseEntity<List<NoticeModel>> getNotices(@ModelAttribute NoticeCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(noticeService.getNotices(defaultParam));
	}
	
	/**
	 * 공지사항 정보
	 * @param taskClassNm
	 * @return
	 */
    @GetMapping(value="/notice/{sysNoticeId}")
	public ResponseEntity<NoticeModel> getNotice(@ModelAttribute NoticeCriteria defaultParam, @PathVariable String sysNoticeId) throws Exception {
		return ResponseEntity.ok(noticeService.getNotice(defaultParam, sysNoticeId));
	}
	
	/**
	 * 공지사항 저장
	 * @param NoticeModel
	 * @return
	 */
	@PostMapping(value="/notice")
	public ResponseEntity<NoticeModel> insertNotice(@RequestBody NoticeModel model) throws Exception {
		noticeService.insertNotice(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 공지사항 수정
	 * @param NoticeModel
	 * @return
	 */
	@PutMapping(value="/notice")
	public ResponseEntity<NoticeModel> updateNotice(@RequestBody NoticeModel model) throws Exception {
		noticeService.updateNotice(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 공지사항 삭제
	 * @param NoticeModel
	 * @return
	 */
    @DeleteMapping(value="/notice/{sysNoticeId}")
	public ResponseEntity<Integer> deleteNotice(@PathVariable String sysNoticeId) throws Exception {
		return ResponseEntity.ok(noticeService.deleteNotice(sysNoticeId));
	}
}