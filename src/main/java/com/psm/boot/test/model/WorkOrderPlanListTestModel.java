package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.io.InputStream;

@Data
public class WorkOrderPlanListTestModel extends BaseModel {
    // 사업장코드
    private String plantCd;
    private String plantName;

    // 작업계획 일련번호, 작업명
    private String workPlanId;
    private String workPlanName;
    private String workResultId;
    private String workOrderNo;

    // 정비오더 발행부서
    private String woIssueDeptCd;
    private String woIssueDeptName;

    // 작업요청 일련번호, 요청일
    private String woRequestId;
    private String woRequestDt;
    // 요청부서
    private String requestDeptCd;
    private String requestDeptName;
    // 요청서 발행일
    private String requestIssueDt;

    // 작업 유형코드
    private String woWorkTypeCd;
    private String woWorkTypeName;

    // 대상 설비
    private String equipmentCd;
    private String equipmentName;

    // 결재 승인일
    private String approvalDt;
    // 결재관련
    private String approvalTypeCd2;
    private String approvalStatusCd2;
    private String approvalStatusName2;
    private String sysApprovalRequestId2;

    // 작업진행 상태
    private String woWorkPlanStepCd;
    private String woWorkPlanStepName;

    // 목표 시작, 완료일
    private String planStartDt;
    private String planEndDt;
    // 작업계획기간 표시용
    private String planDtsStr;

    // PM마스터 일련번호
    private String pmMstId;

    // 실제 시작, 완료일
    private String resultStartDt;
    private String resultEndDt;
    // 실제작업기간 표시용
    private String resultDtsStr;

    // 작업계획복사본 여부
    private String copyFlag;

    private InputStream signStream1;
    private InputStream signStream2;
    private String approvalName1;
    private String approvalName2;
    private String approvalDt1;
    private String approvalDt2;
}
