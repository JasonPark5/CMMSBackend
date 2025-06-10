package com.psm.boot.base.utils;

/**
 * 진행상태 상수 관리
 */
public class StepVal {

    /* ####### 위험성평가 ####### */
	
	/**
	 * [위험성평가] 평가계획
	 */
	public final static String RAM_1 = "RRS0000001";
	
	/**
	 * [위험성평가] 평가실행
	 */
	public final static String RAM_2 = "RRS0000005";
	
	/**
	 * [위험성평가] 감소대책 계획 및 실행
	 */
	public final static String RAM_3 = "RRS0000010";
	
	/**
	 * [위험성평가] 평가완료
	 */
	public final static String RAM_4 = "RRS0000015";
	
    /**
     * [위험성평가]HAZOP - 평가계획
     */
    public final static String RAM_HAZOP_1 = "RHS000001";
	
    /**
     * [위험성평가]HAZOP - 평가실행
     */
    public final static String RAM_HAZOP_2 = "RHS000005";
    
    /**
     * [위험성평가]HAZOP - 감소대책 계획 및 실행
     */
    public final static String RAM_HAZOP_3 = "RHS000010";
    
    /**
     * [위험성평가]HAZOP - 평가완료
     */
    public final static String RAM_HAZOP_4 = "RHS000015";

    /**
     * [위험성평가]CHECKLIST - 평가계획
     */
    public final static String RAM_CHECKLIST_1 = "RCS000001";

    /**
     * [위험성평가]CHECKLIST - 평가실행
     */
    public final static String RAM_CHECKLIST_2 = "RCS000005";

    /**
     * [위험성평가]CHECKLIST - 감소대책 계획 및 실행
     */
    public final static String RAM_CHECKLIST_3 = "RCS000010";

    /**
     * [위험성평가]CHECKLIST - 평가완료
     */
    public final static String RAM_CHECKLIST_4 = "RCS000015";


    /**
     * [위험성평가]K-PSR - 평가계획
     */
    public final static String RAM_KPSR_1 = "RKS000001";
    
    /**
     * [위험성평가]K-PSR - 평가실행
     */
    public final static String RAM_KPSR_2 = "RKS000005";
    
    /**
     * [위험성평가]K-PSR - 감소대책 계획 및 실행
     */
    public final static String RAM_KPSR_3 = "RKS000010";
    
    /**
     * [위험성평가]K-PSR - 평가완료
     */
    public final static String RAM_KPSR_4 = "RKS000015";
    
    /**
     * [위험성평가]JSA - 평가계획
     */
    public final static String RAM_JSA_1 = "RJS000001";
    
    /**
     * [위험성평가]JSA - 평가실행
     */
    public final static String RAM_JSA_2 = "RJS000005";
    
    /**
     * [위험성평가]JSA - 감소대책 계획 및 실행
     */
    public final static String RAM_JSA_3 = "RJS000010";
    
    /**
     * [위험성평가]JSA - 평가완료
     */
    public final static String RAM_JSA_4 = "RJS000015";
    
    /**
     * [위험성평가]KRAS - 평가계획
     */
    public final static String RAM_KRAS_1 = "RKRS00001";
    
    /**
     * [위험성평가]KRAS - 평가실행
     */
    public final static String RAM_KRAS_2 = "RKRS00005";
    
    /**
     * [위험성평가]KRAS - 감소대책 계획 및 실행
     */
    public final static String RAM_KRAS_3 = "RKRS00010";
    
    /**
     * [위험성평가]KRAS - 평가완료
     */
    public final static String RAM_KRAS_4 = "RKRS00015";
    
    /**
     * [위험성평가]4M - 평가계획
     */
    public final static String RAM_4M_1 = "R4RS00001";
    
    /**
     * [위험성평가]4M - 평가실행
     */
    public final static String RAM_4M_2 = "R4RS00005";
    
    /**
     * [위험성평가]4M - 감소대책 계획 및 실행
     */
    public final static String RAM_4M_3 = "R4RS00010";
    
    /**
     * [위험성평가]4M - 평가완료
     */
    public final static String RAM_4M_4 = "R4RS00015";
    
    /**
     * [위험성평가]CHARM - 평가계획
     */
    public final static String RAM_CHARM_1 = "RCRS00001";
    
    /**
     * [위험성평가]CHARM - 평가실행
     */
    public final static String RAM_CHARM_2 = "RCRS00005";
    
    /**
     * [위험성평가]CHARM - 감소대책 계획 및 실행
     */
    public final static String RAM_CHARM_3 = "RCRS00010";
    
    /**
     * [위험성평가]CHARM - 평가완료
     */
    public final static String RAM_CHARM_4 = "RCRS00015";


    /* ####### 작업허가서 ####### */
    
    /**
     * [작업허가서] - 작성중
     */
    public final static String SWP_1 = "SS00000001";
    
    /**
     * [작업허가서] - 승인완료
     */
    public final static String SWP_2 = "SS00000005";
    
    /**
     * [작업허가서] - 연장
     */
    public final static String SWP_3 = "SS00000010";
    
    /**
     * [작업허가서] - 취소
     */
    public final static String SWP_4 = "SS00000015";
    
    /**
     * [작업허가서] - 작업완료
     */
    public final static String SWP_5 = "SS00000020";


    /* ####### 변경관리 ####### */
    
    /**
     * [변경관리-정상] - 발의
     */
    public final static String MOC_NORMAL_1 = "MS00000001";
    
    /**
     * [변경관리-정상] - 검토(위원회)
     */
    public final static String MOC_NORMAL_2 = "MS00000005";
    
    /**
     * [변경관리-정상] - Punch list (실시 포함)
     */
    public final static String MOC_NORMAL_3 = "MS00000015";
    
    /**
     * [변경관리-정상] - 완료
     */
    public final static String MOC_NORMAL_4 = "MS00000020";

    /* ####### 법규준수평가표 ####### */
	
    /**
     * [법규준수평가표] 작성중
     */
    public final static String LAW_COMPLIANCE_EVAL_TABLE_1 = "CETS000001";
    
    /**
     * [법규준수평가표] 완료
     */
    public final static String LAW_COMPLIANCE_EVAL_TABLE_2 = "CETS000005";
    
    /* ####### 법령검토 ####### */
    
    /**
     * [법령검토] 작성중
     */
    public final static String LAW_CHECK_1 = "LS00000001";
    
    /**
     * [법령검토] 검토중
     */
    public final static String LAW_CHECK_2 = "LS00000005";
    
    /**
     * [법령검토] 검토완료
     */
    public final static String LAW_CHECK_3 = "LS00000010";
    
    /* ####### 근골격계 ####### */
    
    /**
     * [조사계획] 작성중
     */
    public final static String MUSCLE_SYSTEM_PLAN_1 = "HI00000001";
    
    /**
     * [조사계획] 유해요인 조사
     */
    public final static String MUSCLE_SYSTEM_PLAN_2 = "HI00000005";
    
    /**
     * [조사계획] 조사완료
     */
    public final static String MUSCLE_SYSTEM_PLAN_3 = "HI00000007";


    /**
     * [조사계획] 설문조사
     */
    public final static String MUSCLE_SYSTEM_PLAN_4 = "HI00000010";

    /**
     * [단위작업] 작성중
     */
    public final static String MUSCLE_SYSTEM_SOP_1 = "HMS000001";
    
    /**
     * [단위작업] 조사중
     */
    public final static String MUSCLE_SYSTEM_SOP_2 = "HMS000005";
    
    /**
     * [단위작업] 완료
     */
    public final static String MUSCLE_SYSTEM_SOP_3 = "HMS000010";
    
    /**
     * [설문조사] 작성중
     */
    public final static String MUSCLE_SYSTEM_SURVEY_1 = "MS00000001";
    
    /**
     * [설문조사] 설문완료
     */
    public final static String MUSCLE_SYSTEM_SURVEY_2 = "MS00000005";
    
    /* ####### 소방 ####### */
    
    /**
     * [소방설비점검] 작성중
     */
    public final static String FIRE_FIGHTING_CHECK_1 = "FFC0000001";
    
    /**
     * [소방설비점검] 완료
     */
    public final static String FIRE_FIGHTING_CHECK_2 = "FFC0000005";

    /* ####### 안전보건관리비 ####### */

    /**
     * [월별 안전건관리비 실적] - 작성중
     */
    public final static String SMF_MONTHLY_1 = "SM00000001";

    /**
     * [월별 안전건관리비 실적] - 검토중
     */
    public final static String SMF_MONTHLY_2 = "SM00000005";

    /**
     * [월별 안전건관리비 실적] - 검토완료
     */
    public final static String SMF_MONTHLY_3 = "SM00000010";
    
    /* ####### 작업 전 안전점검 ####### */
    
    /**
     * [작업 전 안전점검] - 작성중
     */
    public final static String PWC_PRE_WORK_CHECK_1 = "PWC000001";
    
    /**
     * [작업 전 안전점검] - 완료
     */
    public final static String PWC_PRE_WORK_CHECK_2 = "PWC000005";
    
    /* ####### 뇌심혈관계 ####### */
    
    /**
     * [뇌심혈관계] - 종합조사표 작성중
     */
    public final static String BCS_1 = "HBCS000001";
    
    /**
     * [뇌심혈관계] - 위험평가 확인중
     */
    public final static String BCS_2 = "HBCS000005";
    
    /**
     * [뇌심혈관계] - 업무적합성 평가서 작성중
     */
    public final static String BCS_3 = "HBCS000010";
    
    /**
     * [뇌심혈관계] - 사후관리
     */
    public final static String BCS_4 = "HBCS000015";
    
    /**
     * [안전관리자업무] - 점검중
     */
    public final static String SMD_SAFETY_CHECK_STEP_1 = "MCSC000010";

    /**
     * [안전관리자업무] - 점검완료
     */
    public final static String SMD_SAFETY_CHECK_STEP_2 = "MCSC000015";
    
    
    /* ####### 밀폐공간 작업장비 대여 ####### */
    /**
     * [밀폐공간 작업장비 대여] 장비대여신청
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_STEP_1 = "CSE0000001";
    
    /**
     * [밀폐공간 작업장비 대여] 신청중
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_STEP_2 = "CSE0000002";
    
    /**
     * [밀폐공간 작업장비 대여] 신청완료
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_STEP_3 = "CSE0000003";
    
    /**
     * [밀폐공간 작업장비 대여] 대여중
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_STEP_4 = "CSE0000004";
    /**
     * [밀폐공간 작업장비 대여] 반납완료
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_STEP_5 = "CSE0000005";
    
    /**
     * [밀폐공간 작업장비 대여] 장비대여 및 반납
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_STEP_6 = "CSE0000006";
    
    
    /* ####### 소방공사관리 ####### */
    /**
     * [소방공사관리] 작성중
     */
    public final static String FIRE_FIGHTING_PERMIT_STEP_1 = "FFP0000001";
    
    /**
     * [소방공사관리] 완료
     */
    public final static String FIRE_FIGHTING_PERMIT_STEP_2 = "FFP0000005";
    
    
    /* ####### 소방 이슈점검 ####### */
    /**
     * [소방 이슈점검] 계획수립중
     */
    public final static String FIRE_FIGHTING_ISSUE_CHECK_STEP_1 = "FFI0000001";
    
    /**
     * [소방 이슈점검] 점검중
     */
    public final static String FIRE_FIGHTING_ISSUE_CHECK_STEP_2 = "FFI0000005";
    
    /**
     * [소방 이슈점검] 검토중
     */
    public final static String FIRE_FIGHTING_ISSUE_CHECK_STEP_3 = "FFI0000010";
    
    /**
     * [소방 이슈점검] 완료
     */
    public final static String FIRE_FIGHTING_ISSUE_CHECK_STEP_4 = "FFI0000015";
    
    
    /* ####### 소방 연간 훈련·교육 계획 ####### */
    /**
     * [소방 연간 훈련·교육 계획] 작성중
     */
    public final static String FIRE_FIGHTING_TRANING_EDU_YEAR_STEP_1 = "FFTEY00001";
    /**
     * [소방 연간 훈련·교육 계획] 완료
     */
    public final static String FIRE_FIGHTING_TRANING_EDU_YEAR_STEP_2 = "FFTEY00005";
    
    
    /* ####### 소방 훈련·교육 계획/결과 ####### */
    /**
     * [소방 훈련·교육 계획/결과] 계획수립중
     */
    public final static String FIRE_FIGHTING_TRANING_EDU_STEP_1 = "FFTE000001";
    
    /**
     * [소방 훈련·교육 계획/결과] 평가실시중
     */
    public final static String FIRE_FIGHTING_TRANING_EDU_STEP_2 = "FFTE000005";

    /**
     * [소방 훈련·교육 계획/결과] 완료
     */
    public final static String FIRE_FIGHTING_TRANING_EDU_STEP_3 = "FFTE000010";
    
    
    /* ####### 인허가현황 ####### */
    /**
     * [인허가현황] 작성중
     */
    public final static String LICENSE_REQUEST_1 = "RSC0000001";
    /**
     * [인허가현황] 요청
     */
    public final static String LICENSE_REQUEST_2 = "RSC0000002";
    /**
     * [인허가현황] 검토 및 진행중
     */
    public final static String LICENSE_REQUEST_3 = "RSC0000003";
    /**
     * [인허가현황] 기각
     */
    public final static String LICENSE_REQUEST_4 = "RSC0999999";
    /**
     * [인허가현황] 완료
     */
    public final static String LICENSE_REQUEST_5 = "RSC1000000";
}
