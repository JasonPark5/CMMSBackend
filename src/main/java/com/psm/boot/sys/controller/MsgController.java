package com.psm.boot.sys.controller;

import com.psm.boot.sys.model.MsgDtlModel;
import com.psm.boot.sys.model.MsgMstModel;
import com.psm.boot.sys.service.MsgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 메시지 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys/msg")
public class MsgController {
	@Autowired
	private MsgService msgService;
	
	/**
	 * 메시지 마스터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/msts")
	public ResponseEntity<List<MsgMstModel>> selectMsgMstList(@ModelAttribute MsgCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(msgService.selectMsgMstList(defaultParam));
	}
	
	/**
	 * 메시지 마스터 저장
	 * @param MsgMstModel
	 * @return
	 */
	@PostMapping(value="/mst")
	public ResponseEntity<Integer> saveMsgMst(@RequestBody List<MsgMstModel> model) throws Exception {
		return ResponseEntity.ok(msgService.saveMsgMst(model));
	}
	
	/**
	 * 메시지 마스터 삭제
	 * @param MsgMstModel
	 * @return
	 */
	@DeleteMapping(value="/mst")
	public ResponseEntity<Integer> deleteMsgMst(@RequestBody List<MsgMstModel> model) throws Exception {
		return ResponseEntity.ok(msgService.deleteMsgMst(model));
	}

	
	/**
	 * 메시지 상세 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/dtls/{mstCd}")
	public ResponseEntity<List<MsgDtlModel>> selectMsgDtlList(@ModelAttribute MsgCriteria defaultParam, @PathVariable String mstCd) throws Exception {
		return ResponseEntity.ok().body(msgService.selectMsgDtlList(defaultParam, mstCd));
	}

    
	/**
	 * 메시지 양식 다운로드
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/dtlsdown")
	public byte[] excelDownMsgs(@ModelAttribute MsgCriteria defaultParam) throws Exception {
    	return msgService.excelDownMsgs(defaultParam);
	}
	/**
	 * 메시지 엑셀 저장
	 * @param LblMstModel
	 * @return
	 */
    @PostMapping(value="/dtlsdown")
	public ResponseEntity<Integer> excelUpdateMsgDtl(@RequestBody List<MsgDtlModel> model) throws Exception {
		return ResponseEntity.ok(msgService.excelUpdateMsgDtl(model));
	}
	
	/**
	 * 메시지 상세 정보
	 * @param mstCd
	 * @return
	 */
    @GetMapping(value="/dtl/{msgCd}")
	public ResponseEntity<MsgDtlModel> selectMsgDtl(@ModelAttribute MsgCriteria defaultParam, @PathVariable String msgCd) throws Exception {
		return ResponseEntity.ok(msgService.selectMsgDtl(defaultParam, msgCd));
	}
	
	/**
	 * 메시지 상세 저장
	 * @param MsgDtlModel
	 * @return
	 */
	@PostMapping(value="/dtl")
	public ResponseEntity<MsgDtlModel> insertLblDtl(@RequestBody MsgDtlModel model) throws Exception {
		msgService.insertMsgDtl(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 메시지 상세 수정
	 * @param MsgDtlModel
	 * @return
	 */
	@PutMapping(value="/dtl")
	public ResponseEntity<MsgDtlModel> updateMsgDtl(@RequestBody MsgDtlModel model) throws Exception {
		msgService.updateMsgDtl(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 메시지 상세 삭제
	 * @param MsgDtlModel
	 * @return
	 */
    @DeleteMapping(value="/dtl/{msgCd}")
	public ResponseEntity<Integer> deleteMsgDtl(@PathVariable String msgCd) throws Exception {
		return ResponseEntity.ok(msgService.deleteMsgDtl(msgCd));
	}
}