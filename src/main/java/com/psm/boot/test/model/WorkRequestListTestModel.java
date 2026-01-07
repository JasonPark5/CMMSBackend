package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkRequestListTestModel extends BaseModel {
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
    // 긴급작업여부
    private String emergencyFlag;
    private String emergencyName;
    // 정비오더 발행부서
    private String woIssueDeptCd;
    private String woIssueDeptName;
}
