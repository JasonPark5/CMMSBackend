package com.psm.boot.sop.model;

import lombok.Data;

@Data
public class WorkPermitPrintModel {

    private String plantCd;

    // 작업허가서 일련번호
    private String sopWorkPermitId;

    // 허가번호_(YYYYMMDD-01)
    private String permitNo;

    // 신청인 부서명
    private String applicationDeptName;

    // 신청인명
    private String applicationUserName;
    // 신청인 직책
    private String applicationJobName;

    // 허가서 구분_화기/일반
    private String permitTypeCd;

    // 허가일자
    private String permitDate;

    // 작업시작시간
    private String workStartTime;

    // 작업종료시간
    private String workEndTime;

    // 설비명_장치명
    private String equipmentName;

    // 설비명_장치번호
    private String equipmentNo;

    // 작업장소
    private String workLocation;

    // 작업개요
    private String workSummary;

    // 특별요구사항
    private String specialRequirements;

    // 작업완료시간
    private String workCompleteTime;

    // 정비부서 책임자 - 안전조치확인
    private String maintenanceDeptCheckUserName;

    // 정비부서 입회자 - 안전조치확인
    private String maintenanceDeptEntryUserName;

    // 작업완료 입회자/확인자
    private String workCompleteEntryUserName;

    // 작업완료 작업자
    private String workCompleteWorkUserName;

    // 발급자 부서명
    private String issuedDeptName;

    // 발급자명
    private String issuedUserName;
    private String issuedJobName;

    // 승인자 부서코드
    private String approvalDeptName;
    // 승인자
    private String approvalUserName;
    private String approvalJobName;

    // 관련부서 협조자1
    private String relationCooperation1DeptName;
    private String relationCooperation1UserName;
    private String relationCooperation1JobName;

    // 관련부서 협조자2
    private String relationCooperation2DeptName;
    private String relationCooperation2UserName;
    private String relationCooperation2JobName;
    
    // 조치사항
    private String actionRemark;
    
    // 보충작업 갯수
    private int supworkCnt;

}
