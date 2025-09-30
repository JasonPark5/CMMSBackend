package com.psm.boot.im.controller;

import com.psm.boot.base.utils.aws.AwsS3Downloader;
import com.psm.boot.im.model.InstrumentModel;
import com.psm.boot.im.service.InstrumentService;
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


@RestController
@RequestMapping("/api/im")
public class InstrumentController {
    @Autowired
    private InstrumentService instrumentService;


    /**
     * 계측기 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/instrument/check/{instrumentSerial}")
    public ResponseEntity<Integer> checkInstrumentSerial(@PathVariable String instrumentSerial) throws Exception {
        return ResponseEntity.ok(instrumentService.checkInstrumentSerial(instrumentSerial));
    }

    /**
     * 계측기 저장
     * @param InstrumentModel
     * @return Integer
     */
    @PostMapping(value="/instrument")
    public ResponseEntity<String> insert(@RequestBody InstrumentModel _req) throws Exception {

        return ResponseEntity.ok(instrumentService.insertInstrument(_req));
    }

    /**
     * 계측기 수정
     * @param String instrumentId
     * @param InstrumentModel _req
     * @return
     */
    @PutMapping(value="/instrument/{instrumentId}")
    public ResponseEntity<String> update(@PathVariable("instrumentId") String instrumentId, @RequestBody InstrumentModel _req) throws Exception {
        instrumentService.updateInstrument(instrumentId, _req);
        return ResponseEntity.ok(instrumentId);
    }

    /**
     * 계측기 상세 정보
     * @param String instrumentId
     * @return InstrumentModel
     */
    @GetMapping(value = "/instrument/{instrumentId}")
    public ResponseEntity<InstrumentModel> get(@PathVariable String instrumentId) throws Exception {
        return ResponseEntity.ok().body(instrumentService.getInstrument(instrumentId));
    }

    /**
     * 계측기 목록
     * @param
     * @return Array<InstrumentModel>
     */
    @GetMapping(value = "/instruments")
    public ResponseEntity<InstrumentModel[]> get(@ModelAttribute InstrumentCriteria params) throws Exception {
        return ResponseEntity.ok().body(instrumentService.getInstruments(params));
    }

    /**
     * 계측기 삭제
     * @param instrumentId
     * @return Integer
     */
    @DeleteMapping(value = "/instrument/{instrumentId}")
    public ResponseEntity<Integer>  delete(@PathVariable String instrumentId) throws Exception {
        return ResponseEntity.ok().body(instrumentService.deleteInstrument(instrumentId));
    }
}
