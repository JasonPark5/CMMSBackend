package com.psm.boot.im.controller;

import com.psm.boot.base.utils.aws.AwsS3Downloader;
import com.psm.boot.im.model.CalibrationModel;
import com.psm.boot.im.service.CalibrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/im")
public class CalibrationController {
    @Autowired
    private CalibrationService calibrationService;

    /**
     * 계측기 저장
     * @param CalibrationModel
     * @return Integer
     */
    @PostMapping(value="/calibration")
    public ResponseEntity<String> insert(@RequestBody CalibrationModel _req) throws Exception {
        return ResponseEntity.ok(calibrationService.insertCalibration(_req));
    }

    /**
     * 계측기 수정
     * @param String calibrationId
     * @param CalibrationModel _req
     * @return
     */
    @PutMapping(value="/calibration")
    public ResponseEntity<String> update(String calibrationId, @RequestBody CalibrationModel _req) throws Exception {
        calibrationService.updateCalibration(_req);
        return ResponseEntity.ok(_req.getCalibrationId());
    }

    /**
     * 계측기 상세 정보
     * @param String calibrationId
     * @return CalibrationModel
     */
    @GetMapping(value = "/calibration/{calibrationId}")
    public ResponseEntity<CalibrationModel> getCalibration(@PathVariable String calibrationId) throws Exception {
        return ResponseEntity.ok().body(calibrationService.getCalibration(calibrationId));
    }

    /**
     * 계측기 목록
     * @param
     * @return Array<CalibrationModel>
     */
    @GetMapping(value = "/calibrations")
    public ResponseEntity<List<CalibrationModel>> getCalibrations(@ModelAttribute CalibrationCriteria params) throws Exception {
        return ResponseEntity.ok().body(calibrationService.getCalibrations(params));
    }
    /**
     * 계측기 삭제
     * @param calibrationId
     * @return Integer
     */
    @DeleteMapping(value = "/calibration/{calibrationId}")
    public ResponseEntity<String>  deleteCalibration(@PathVariable String calibrationId) throws Exception {
        calibrationService.deleteCalibration(calibrationId);
        return ResponseEntity.ok().body(calibrationId);
    }
}
