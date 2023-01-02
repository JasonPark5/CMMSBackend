package com.psm.boot.base.utils;

/**
 * 진행상태 상수 관리
 */
public class StepVal {

    /* ####### 위험성평가 ####### */
	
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

}
