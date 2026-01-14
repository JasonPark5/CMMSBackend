package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class WorkRequestDetailTestModel extends BaseModel {
    // 작업요청 일련번호, 작업명
    private String woRequestId;
    private String woRequestName;
    // 사업장코드
    private String plantCd;
    private String plantName;
    // 발행 부서
    private String requestDeptCd;
    private String requestDeptName;
    // 발행인
    private String requestUserId;
    private String requestUserName;
    // 발행일
    private String woRequestDt;
    // 작업 유형코드
    private String woWorkTypeCd;
    private String woWorkTypeName;
    // 작업요청 상태
    private String woWorkReqStepCd;
    private String woWorkReqStepName;
    // 대상 설비
    private String equipmentCd;
    private String equipmentNo;
    private String equipmentName;
    // 기능위치
    private String funcLocationCd;
    private String funcLocationName;
    // 코스트센터
    private String costCenterCd;
    private String costCenterName;
    // 작업요청 세부사항
    private String remark;
    // 긴급작업여부와 사유
    private String emergencyFlag;
    private String emergencyName;
    private String emergencyReason;
    // MOC코드, 명칭
    private String mocId;
    private String mocName;
    // 일상점검 일련 번호
    private String dailyCheckId;
    // 설비점검 일련 번호
    private String minEquipmentCheckId;
    // 반려 여부, 사유
    private String isRejected;
    private String rejectionReason;
    // 고장여부
    private String breakdownFlag;
    // 고장내역
    private String breakRemark;
    // 현상
    private String phenomenons;
    // 원인
    private String causes;
    // 조치
    private String actions;
    // 정비오더 발행부서
    private String woIssueDeptCd;
    private String woIssueDeptName;

    // 설비 목록
    private List<WorkRequestEquipTestModel> equipList = new ArrayList<>();
    private List<WorkRequestEquipTestModel> equipDeleteList = new ArrayList<>();
}
