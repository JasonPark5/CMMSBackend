package com.psm.boot.sys.controller;

import com.psm.boot.sys.model.SequenceModel;
import com.psm.boot.sys.service.SequenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 시퀀스 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class SequenceController {
	@Autowired
	private SequenceService sequenceService;
	
	/**
	 * 시퀀스 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/sequences")
	public ResponseEntity<List<SequenceModel>> getSequences(@ModelAttribute SequenceCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(sequenceService.getSequences(defaultParam));
	}
	
	/**
	 * 시퀀스 정보
	 * @param sequenceId
	 * @return
	 */
    @GetMapping(value="/sequence/{sequenceId}")
	public ResponseEntity<SequenceModel> getSequence(@ModelAttribute SequenceCriteria defaultParam, @PathVariable String sequenceId) throws Exception {
		return ResponseEntity.ok(sequenceService.getSequence(defaultParam, sequenceId));
	}

    /**
     * 시퀀스코드 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/sequence/check/{sequenceId}")
    public ResponseEntity<Integer> checkSequence(@ModelAttribute SequenceCriteria defaultParam, @PathVariable String sequenceId) throws Exception {
        return ResponseEntity.ok(sequenceService.checkSequence(defaultParam, sequenceId));
    }
	
	/**
	 * 시퀀스정보 저장
	 * @param SequenceModel
	 * @return
	 */
    @PostMapping(value="/sequence")
	public ResponseEntity<SequenceModel> insertSequence(@RequestBody SequenceModel model) throws Exception {
		sequenceService.insertSequence(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 시퀀스 수정
	 * @param SequenceModel
	 * @return
	 */
    @PutMapping(value="/sequence")
	public ResponseEntity<SequenceModel> updateSequence(@RequestBody SequenceModel model) throws Exception {
		sequenceService.updateSequence(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 시퀀스 삭제
	 * @param SequenceModel
	 * @return
	 */
    @DeleteMapping(value="/sequence/{sequenceId}")
	public ResponseEntity<Integer> deleteSequence(@PathVariable String sequenceId) throws Exception {
		return ResponseEntity.ok(sequenceService.deleteSequence(sequenceId));
	}
}