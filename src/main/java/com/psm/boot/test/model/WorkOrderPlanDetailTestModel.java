package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.wod.model.WorkOrderResultWorkModel;
import lombok.Data;

import java.io.InputStream;
import java.util.List;

@Data
public class WorkOrderPlanDetailTestModel extends BaseModel {
    // 사업장코드
    private String plantCd;
    private String plantName;

    // 작업계획 일련번호
    private String workPlanId;
    private String workPlanName;
    private String workResultId;
    private String workOrderNo;

    // 선행 작업계획 일련번호
    private String preWorkPlanId;

    // 정비오더 발행부서; work_dept_cd
    private String woIssueDeptCd;
    private String woIssueDeptName;

    private String woWorkReqStepCd;
    private String preWoWorkPlanStepCd;

    // 작업요청 일련번호, 요청일
    private String woRequestId;
    private String woRequestDt;
    // 요청부서
    private String requestDeptCd;
    private String requestDeptName;
    // 요청서 발행일
    private String requestIssueDt;
    // 요청인
    private String requestUserId;
    private String requestUserName;

    // 작업 유형코드
    private String woWorkTypeCd;
    private String woWorkTypeName;

    // 작업계획자
    private String planUserId;
    private String planUserName;

    // 대상 설비
    private String equipmentCd;
    private String equipmentNo;
    private String equipmentName;

    // 기능위치
    private String funcLocationCd;
    private String funcLocationName;

    // 작업요청 세부사항
    private String remark;

    // 안전작업허가서 발행여부
    private String swpFlag;

    // 작업진행 상태
    private String woWorkPlanStepCd;
    private String woWorkPlanStepName;

    private String planDtm;
    private String[] planDts;
    private String planDtsStr;
    // 목표 시작일
    private String planStartDtm;
    private String planStartDt;
    // 목표 시작시간
    private String planStartTime;
    // 목표 완료일
    private String planEndDtm;
    private String planEndDt;
    // 목표 종료시간
    private String planEndTime;

    private String resultStartDt;
    private String resultEndDt;
    private String[] resultDts;
    private String resultDtsStr;

    // 안전작업 표준 일련번호
    private String mdmSwsId;

    private String copyFlag;

    private String otherWorkPlanId;

    private String refusalReason;

    private String companionFlag;

    private String costCenterCd;
    private String costCenterNo;
    private String costCenterName;

    private String pmMstId;

    private String dailyCheckId;
    private String minEquipmentCheckId;

    private String approvalDt;

    private String workDepts;
    private String workDeptsName;

    // 지시일
    private String instructDate;

    // 지시내용
    private String instructContent;

    // 지시자/담당자
    private String instructUserId;
    private String instructUserName;


    // 작업지시 사진
    private String instructSrc;
    private InputStream instructStream;

    private List<WorkOrderPlanEquipTestModel> equipList;

    private List<WorkOrderPlanCostTestModel> costList;

    private List<WorkOrderPlanWorkTestModel> workList;

    private List<WorkOrderResultWorkModel> workResultList;

    private String workPlanTotal;

    private String workOprTypeCd;
    private String workOprTypeName;

    private String ordSysApprovalRequestId;
    private String resSysApprovalRequestId;

    private String ordApprovalStatusCd;
    private String resApprovalStatusCd;

    private String ordApprovalStatusName;
    private String resApprovalStatusName;

    private String reciptFlag;

    // 결재관련
    private String approvalTypeCd2;
    private String approvalStatusCd2;
    private String approvalStatusName2;
    private String sysApprovalRequestId2;
    // 출력관련
    private String emergencyFlag;
    private String userName;
    private String userId;
    private String userDeptName;
    private InputStream signStream1;
    private InputStream signStream2;
    private String approvalName1;
    private String approvalName2;
    private String approvalDt1;
    private String approvalDt2;
}
