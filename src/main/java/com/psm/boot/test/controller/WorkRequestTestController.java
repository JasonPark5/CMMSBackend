package com.psm.boot.test.controller;

import com.psm.boot.test.model.WorkRequestDetailTestModel;
import com.psm.boot.test.model.WorkRequestListTestModel;
import com.psm.boot.test.service.WorkRequestTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test/wod")
public class WorkRequestTestController {
    @Autowired
    private WorkRequestTestService workRequestTestService;

    /**
     * 작업요청 목록
     * @param defaultParam 검색 파라미터 객체
     * @return 작업요청 목록 리스트
     */
    @GetMapping(value = "/worequests")
    public ResponseEntity<List<WorkRequestListTestModel>> getWorkRequests(@ModelAttribute WorkRequestTestCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(workRequestTestService.getWorkRequests(defaultParam));
    }

    /**
     * 작업요청 상세정보
     * @param woRequestId 작업요청 일련번호
     * @return 작업요청 상세 정보
     */
    @GetMapping(value="/worequest/{woRequestId}")
    public ResponseEntity<WorkRequestDetailTestModel> getWorkRequest(
            @PathVariable String woRequestId,
            @RequestParam(name = "lang", required = false, defaultValue = "kr") String lang)
            throws Exception {
        return ResponseEntity.ok().body(workRequestTestService.getWorkRequest(woRequestId, lang));
    }

    /**
     * 작업요청 저장
     * @param model 작업요청 모델
     * @return 작업요청 상세 정보
     */
    @PostMapping(value="/workreq")
    public ResponseEntity<WorkRequestDetailTestModel> insertWorkRequest(
            @RequestBody WorkRequestDetailTestModel model) throws Exception {
        workRequestTestService.insertWorkRequest(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 작업요청 수정
     * @param 업데이트된 작업요청 모델
     * @return
     */
    @PutMapping(value="/workreq")
    public ResponseEntity<WorkRequestDetailTestModel> updateWorkRequest(
            @RequestBody WorkRequestDetailTestModel model) throws Exception {
        workRequestTestService.updateWorkRequest(model);
        return ResponseEntity.ok(model);
    }

    /**
     * 작업요청 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/workreq/{woRequestId}")
    public ResponseEntity<Integer> deleteWorkRequest(@PathVariable String woRequestId) throws Exception {
        return ResponseEntity.ok(workRequestTestService.deleteWorkRequest(woRequestId));
    }
}
