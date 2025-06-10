package com.psm.boot.base.utils;

/**
 * code 상수 관리
 */
public class CodeVal {
	
	/* ####### 공통 ####### */
	
	/**
	 * [공정별 자재 일취급량 단위]㎖
	 */
	public final static String VOLUME_UNIT_1 = "1";
	
	/**
	 * [공정별 자재 일취급량 단위]ℓ
	 */
	public final static String VOLUME_UNIT_2 = "2";
	
	/**
	 * [공정별 자재 일취급량 단위]㎥
	 */
	public final static String VOLUME_UNIT_3 = "3";
	
	/**
	 * [공정별 자재 일취급량 단위]g
	 */
	public final static String VOLUME_UNIT_4 = "4";
	
	/**
	 * [공정별 자재 일취급량 단위]㎏
	 */
	public final static String VOLUME_UNIT_5 = "5";
	
	/**
	 * [공정별 자재 일취급량 단위]ton
	 */
	public final static String VOLUME_UNIT_6 = "6";
	
	/**
	 * [비산성/휘발성 구분]비산성
	 */
	public final static String MALEFICENCE_TYPE_1 = "MT00000001";
	
	/**
	 * [비산성/휘발성 구분]휘발성
	 */
	public final static String MALEFICENCE_TYPE_2 = "MT00000002";
	
	/**
	 * [휘발성 등급]1(저)
	 */
	public final static String VOLATILITY_GRADE_1 = "1";
	
	/**
	 * [휘발성 등급]2(중)
	 */
	public final static String VOLATILITY_GRADE_2 = "2";
	
	/**
	 * [휘발성 등급]3(고)
	 */
	public final static String VOLATILITY_GRADE_3 = "3";
	
	/**
	 * [노출수준]하
	 */
	public final static String EXPOSURE_LEVEL_1 = "1";
	
	/**
	 * [노출수준]중
	 */
	public final static String EXPOSURE_LEVEL_2 = "2";
	
	/**
	 * [노출수준]상
	 */
	public final static String EXPOSURE_LEVEL_3 = "3";
	
	/**
	 * [노출수준]최상
	 */
	public final static String EXPOSURE_LEVEL_4 = "4";
	
	/**
	 * [유해성]하
	 */
	public final static String TOXIC_1 = "1";
	
	/**
	 * [유해성]중
	 */
	public final static String TOXIC_2 = "2";
	
	/**
	 * [유해성]상
	 */
	public final static String TOXIC_3 = "3";
	
	/**
	 * [유해성]최상
	 */
	public final static String TOXIC_4 = "4";

    /* ####### 개선 ####### */
	
	/**
	 * [개선진행단계]요청중
	 */
	public final static String SOP_IBM_STEP_1 = "IS00000001";
	
	/**
	 * [개선진행단계]조치부서 접수중
	 */
	public final static String SOP_IBM_STEP_2 = "IS00000005";
	
	/**
	 * [개선진행단계]조치부서 조치중
	 */
	public final static String SOP_IBM_STEP_3 = "IS00000010";
	
	/**
	 * [개선진행단계]요청부서 검토중
	 */
	public final static String SOP_IBM_STEP_4 = "IS00000015";
	
	/**
	 * [개선진행단계]개선완료
	 */
	public final static String SOP_IBM_STEP_5 = "IS00000020";
	
    /**
     * [개선관리]업무분류 - HAZOP
     */
    public final static String SOP_IBM_TASK_1 = "ITT0000001";
    
    /**
     * [개선관리]업무분류 - K-PSR
     */
    public final static String SOP_IBM_TASK_2 = "ITT0000005";
    
    /**
     * [개선관리]업무분류 - Check-list
     */
    public final static String SOP_IBM_TASK_3 = "ITT0000010";
    
    /**
     * [개선관리]업무분류 - 3단계 판단법
     */
    public final static String SOP_IBM_TASK_32 = "ITT0000013";
    
    /**
     * [개선관리]업무분류 - JSA
     */
    public final static String SOP_IBM_TASK_4 = "ITT0000015";
    
    /**
     * [개선관리]업무분류 - KRAS
     */
    public final static String SOP_IBM_TASK_5 = "ITT0000020";
    
    /**
     * [개선관리]업무분류 - 4M
     */
    public final static String SOP_IBM_TASK_15 = "ITT0000023";
    
    /**
     * [개선관리]업무분류 - CHARM
     */
    public final static String SOP_IBM_TASK_16 = "ITT0000024";
    
    /**
     * [개선관리]업무분류 - 변경관리
     */
    public final static String SOP_IBM_TASK_6 = "ITT0000025";
    
    /**
     * [개선관리]업무분류 - 가동전점검
     */
    public final static String SOP_IBM_TASK_7 = "ITT0000030";
    
    /**
     * [개선관리]업무분류 - 자체감사
     */
    public final static String SOP_IBM_TASK_8 = "ITT0000035";
    
    /**
     * [개선관리]업무분류 - 사고관리
     */
    public final static String SOP_IBM_TASK_9 = "ITT0000040";
    
    /**
     * [개선관리]업무분류 - 아차사고
     */
    public final static String SOP_IBM_TASK_10 = "ITT0000045";
    
    /**
     * [개선관리]업무분류 - 유해위험기계기구
     */
    public final static String SOP_IBM_TASK_11 = "ITT0000050";
    
    /**
     * [개선관리]업무분류 - 설비점검
     */
    public final static String SOP_IBM_TASK_12 = "ITT0000055";
    
    /**
     * [개선관리]업무분류 - 안전관찰
     */
    public final static String SOP_IBM_TASK_13 = "ITT0000060";
    
    /**
     * [개선관리]업무분류 - 순회점검
     */
    public final static String SOP_IBM_TASK_14 = "ITT0000065";
    
    /**
     * [개선관리]업무분류 - 내부심사 체크리스트 결과
     */
    public final static String SOP_IBM_TASK_24 = "ITT0000150";
    
    /**
     * [개선관리]업무분류 - 외부심사 결과
     */
    public final static String SOP_IBM_TASK_25 = "ITT0000155";
    
    /**
     * [개선관리]업무분류 - 준수평가표
     */
    public final static String SOP_IBM_TASK_26 = "ITT0000160";
    
    /**
     * [개선관리]업무분류 - 합동점검
     */
    public final static String SOP_IBM_TASK_27 = "ITT0000165";
    
    /**
     * [개선관리]업무분류 - 근골격계
     */
    public final static String SOP_IBM_TASK_28 = "ITT0000170";
    
    /**
     * [개선관리]업무분류 - 작업환경측정
     */
    public final static String SOP_IBM_TASK_29 = "ITT0000175";
    
    /**
     * [개선관리]업무분류 - 소방점검
     */
    public final static String SOP_IBM_TASK_30 = "ITT0000180";
    
    /**
     * [개선관리]업무분류 - 직무스트레스
     */
    public final static String SOP_IBM_TASK_31 = "ITT0000185";
    
    /**
     * [개선관리]업무분류 - 작업 전 안전점검
     */
    public final static String SOP_IBM_TASK_33 = "ITT0000195"; 
    
    /**
     * [개선관리]업무분류 - 위험물저장소 정기점검
     */
    public final static String SOP_IBM_TASK_34 = "ITT0000205";
    
    /**
     * [개선관리]업무분류 - 산업안전보건위원회
     */
    public final static String SOP_IBM_TASK_50 = "ITT0000225";
    
    /**
     * [개선관리]업무분류 - 산업안전보건위원회 그 외
     */
    public final static String SOP_IBM_TASK_UNDER_50 = "ITTU000255";

    /**
     * [개선관리]업무분류 - 모니터링 및 성과평가
     */
    public final static String SOP_IBM_TASK_40 = "ITT0000230";
    
    /**
     * [개선관리]개선구분 - 개선
     */
    public final static String SOP_IBM_CLASS_1 = "IC00000001";
    
    /**
     * [개선관리]개선구분 - 즉시조치
     */
    public final static String SOP_IBM_CLASS_2 = "IC00000005";
    
    /**
     * [개선관리]업무분류 - 중장비 점검
     */
    public final static String SOP_IBM_TASK_35 = "ITT0000200";
    
    
    /* ####### 위험성평가 ####### */
    
    /**
     * [위험성평가]평가기법 - HAZOP
     */
    public final static String RAM_TECHNIQUE_1 = "RT00000001";
    
    /**
     * [위험성평가]평가기법 - K-PSR
     */
    public final static String RAM_TECHNIQUE_2 = "RT00000005";
    
    /**
     * [위험성평가]평가기법 - Check-list
     */
    public final static String RAM_TECHNIQUE_3 = "RT00000010";
    
    /**
     * [위험성평가]평가기법 - JSA
     */
    public final static String RAM_TECHNIQUE_4 = "RT00000015";
    
    /**
     * [위험성평가]평가기법 - KRAS
     */
    public final static String RAM_TECHNIQUE_5 = "RT00000020";
    
    /**
     * [위험성평가]평가기법 - 4M
     */
    public final static String RAM_TECHNIQUE_6 = "RT00000025";
    
    /**
     * [위험성평가]평가기법 - CHARM
     */
    public final static String RAM_TECHNIQUE_7 = "RT00000030";
    
    /**
     * [위험성평가]평가기법 - 3단계 판단법
     */
    public final static String RAM_TECHNIQUE_8 = "RT00000035";
    

    /* ####### 작업허가서 ####### */
    
    /**
     * [작업허가서]허가서/작업 구분 - 일반
     */
    public final static String SWP_WORK_TYPE_1 = "SWT0000001";
    
    /**
     * [작업허가서]허가서/작업 구분 - 화기
     */
    public final static String SWP_WORK_TYPE_2 = "SWT0000005";
    
    /**
     * [작업허가서]허가서/작업 구분 - 밀폐공간
     */
    public final static String SWP_WORK_TYPE_3 = "SWT0000010";
    
    /**
     * [작업허가서]허가서/작업 구분 - 정전
     */
    public final static String SWP_WORK_TYPE_4 = "SWT0000015";
    
    /**
     * [작업허가서]허가서/작업 구분 - 방사선
     */
    public final static String SWP_WORK_TYPE_5 = "SWT0000020";
    
    /**
     * [작업허가서]허가서/작업 구분 - 굴착
     */
    public final static String SWP_WORK_TYPE_6 = "SWT0000025";
    
    /**
     * [작업허가서]허가서/작업 구분 - 고소
     */
    public final static String SWP_WORK_TYPE_7 = "SWT0000030";
    
    /**
     * [작업허가서]허가서/작업 구분 - 중장비
     */
    public final static String SWP_WORK_TYPE_8 = "SWT0000035";

    
    /**
     * [작업허가서]허가서 구분 - 일반
     */
    public final static String SWP_PERMIT_TYPE_1 = "SPT0000001";
    
    /**
     * [작업허가서]허가서 구분 - 화기
     */
    public final static String SWP_PERMIT_TYPE_2 = "SPT0000005";
    
    
    /**
     * [작업허가서]보충작업 구분 - 밀폐공간
     */
    public final static String SWP_SUPPLYMENT_TYPE_1 = "SSWT000001";
    
    /**
     * [작업허가서]보충작업 구분 - 정전
     */
    public final static String SWP_SUPPLYMENT_TYPE_2 = "SSWT000005";
    
    /**
     * [작업허가서]보충작업 구분 - 방사선
     */
    public final static String SWP_SUPPLYMENT_TYPE_3 = "SSWT000010";
    
    /**
     * [작업허가서]보충작업 구분 - 굴착
     */
    public final static String SWP_SUPPLYMENT_TYPE_4 = "SSWT000015";
    
    /**
     * [작업허가서]보충작업 구분 - 고소
     */
    public final static String SWP_SUPPLYMENT_TYPE_5 = "SSWT000020";
    
    /**
     * [작업허가서]보충작업 구분 - 중장비
     */
    public final static String SWP_SUPPLYMENT_TYPE_6 = "SSWT000025";
    
    /**
     * [작업허가서]작업허가요청 - 승인
     */
    public final static String SWP_REQEUST_1 = "SWR0000001";
    
    /**
     * [작업허가서]작업허가요청 - 연장
     */
    public final static String SWP_REQEUST_2 = "SWR0000005";
    
    /**
     * [작업허가서]작업허가요청 - 취소
     */
    public final static String SWP_REQEUST_3 = "SWR0000010";
    
    /**
     * [작업허가서]작업허가요청 - 완료
     */
    public final static String SWP_REQEUST_4 = "SWR0000015";

    /* ####### 변경관리 ####### */
    
    /**
     * [변경관리]체크리스트 타입 - 설비별
     */
    public final static String MOC_CHECKLIST_TYPE_1 = "MCT0000001";
    
    /**
     * [변경관리]체크리스트 타입 - 정비·운전
     */
    public final static String MOC_CHECKLIST_TYPE_2 = "MCT0000005";
    
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 공정안전자료 업데이트
     */
    public final static String MOC_RELATED_TASK_TYPE_1 = "RT00000001";
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 위험성평가 결과
     */
    public final static String MOC_RELATED_TASK_TYPE_2 = "RT00000005";
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 교육 결과
     */
    public final static String MOC_RELATED_TASK_TYPE_3 = "RT00000010";
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 가동전 점검 결과
     */
    public final static String MOC_RELATED_TASK_TYPE_4 = "RT00000015";
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 안전작업 허가서
     */
    public final static String MOC_RELATED_TASK_TYPE_5 = "RT00000020";
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 기타
     */
    public final static String MOC_RELATED_TASK_TYPE_6 = "RT00000025";
    
    /**
     * [변경관리]변경관리 관련업무 타입 - 인허가
     */
    public final static String MOC_RELATED_TASK_TYPE_7 = "RT00000030";
    
    /**
     * [변경관리]변경관리 발의 타입 - 정상
     */
    public final static String MOC_TYPE_1 = "MT00000001";
    
    /**
     * [변경관리]변경관리 발의 타입 - 임시
     */
    public final static String MOC_TYPE_2 = "MT00000005";
    
    /**
     * [변경관리]변경관리 발의 타입 - 비상
     */
    public final static String MOC_TYPE_3 = "MT00000010";

    // 설비점검
    /**
     * [설비점검]진행상태 타입 - 계획수립
     */
    public final static String MIN_CHECK_STATUS_TYPE_1 = "MCSC000005";

    /**
     * [설비점검]진행상태 타입 - 점검중
     */
    public final static String MIN_CHECK_STATUS_TYPE_2 = "MCSC000010";

    /**
     * [설비점검]진행상태 타입 - 점검완료
     */
    public final static String MIN_CHECK_STATUS_TYPE_3 = "MCSC000015";

    /**
     * [설비점검]진행상태 타입 - 지연
     */
    public final static String MIN_CHECK_STATUS_TYPE_4 = "MCSC000020";

    /**
     * [공정사고]진행상태 타입 - 작성중
     */
    public final static String IIM_PROCESS_ACCIDENT_STATUS_TYPE_1 = "ISPC000001";

    /**
     * [공정사고]진행상태 타입 - 사고등록
     */
    public final static String IIM_PROCESS_ACCIDENT_STATUS_TYPE_2 = "ISPC000002";

    /**
     * [공정사고]진행상태 타입 - 사고접수
     */
    public final static String IIM_PROCESS_ACCIDENT_STATUS_TYPE_3 = "ISPC000003";

    /**
     * [공정사고]진행상태 타입 - 조사중
     */
    public final static String IIM_PROCESS_ACCIDENT_STATUS_TYPE_4 = "ISPC000004";

    /**
     * [공정사고]진행상태 타입 - 종결
     */
    public final static String IIM_PROCESS_ACCIDENT_STATUS_TYPE_5 = "ISPC000005";

    /**
     * [교육]진행상태 타입 - 계획작성중
     */
    public final static String EDU_PLAN_STATUS_TYPE_1 = "ESC000001";

    /**
     * [교육]진행상태 타입 - 계확완료
     */
    public final static String EDU_PLAN_STATUS_TYPE_2 = "ESC000005";
    /**
     * [교육]진행상태 타입 - 결과
     */
    public final static String EDU_RESULT__STATUS_TYPE_1 = "ESC000010";

    /**
     * [공정사고]진행상태 타입 - 작성중
     */
    public final static String IIM_NEAR_ACCIDENT_STATUS_TYPE_1 = "ISNC000001";

    /**
     * [공정사고]진행상태 타입 - 등록완료
     */
    public final static String IIM_NEAR_ACCIDENT_STATUS_TYPE_2 = "ISNC000002";
    /**
     * [CTO]체크리스트 결과 코드 - 해당없음
     */
    public final static String CTO_SELECT_VALUE_1 = "CGB0000003";

    /* ####### 순회 ####### */
    
    /**
     * [순회 진행단계]계획중
     */
    public final static String PATROL_STEP_1 = "PS00000001";
    
    /**
     * [순회 진행단계]결과작성중
     */
    public final static String PATROL_STEP_2 = "PS00000005";
    
    /**
     * [순회 진행단계]완료
     */
    public final static String PATROL_STEP_3 = "PS00000010";
    
    /**
     * [순회 장소 진행단계]작성중
     */
    public final static String PATROL_PLACE_STEP_1 = "PPS0000001";
    
    /**
     * [순회 장소 진행단계]완료
     */
    public final static String PATROL_PLACE_STEP_2 = "PPS0000005";

    /* ####### 내부심사 ####### */
    
    /**
     * [내부심사 결과]준비중
     */
    public final static String INTERNAL_RESULT_1 = "IATD000001";
    
    /**
     * [내부심사 결과]심사중
     */
    public final static String INTERNAL_RESULT_2 = "IATD000005";
    
    /**
     * [내부심사 결과]심사완료
     */
    public final static String INTERNAL_RESULT_3 = "IATD000010";
    
    /* ####### 사전검토 ####### */
    
    /**
     * [사전검토]작성중
     */
    public final static String CHEM_REVIEW_1 = "MCR0000001";
    
    /**
     * [사전검토]검토중
     */
    public final static String CHEM_REVIEW_2 = "MCR0000005";
    
    /**
     * [사전검토]검토완료
     */
    public final static String CHEM_REVIEW_3 = "MCR0000010";
    
    /* ####### 규제DB업로드 ####### */
    
    /**
     * [업로드상태]업로드중
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_1 = "CUS0000001";
    
    /**
     * [업로드상태]업로드실패
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_2 = "CUS0000005";
    
    /**
     * [업로드상태]적용불가
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_3 = "CUS0000010";
    
    /**
     * [업로드상태]적용대기
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_4 = "CUS0000015";
    
    /**
     * [업로드상태]적용완료
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_5 = "CUS0000020";
    
    /**
     * [업로드상태]적용오류
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_6 = "CUS0000025";
    
    /**
     * [업로드상태]동일파일업로드
     */
    public final static String CHEM_REGUL_DB_UPLOAD_STATE_7 = "CUS0000030";
    
    /* ####### 설비마스터 ####### */
    
    /**
     * [설비유형 ] 설비
     */
    public final static String MM_EQUIP_MACHINE_TYPE_1 = "EMT0000001";
    
    /**
     * [설비유형 ] 유해위험기계기구
     */
    public final static String MM_EQUIP_MACHINE_TYPE_2 = "EMT0000002";
    
    /* ####### 밀폐공간 작업장비 대여 진행상태 ####### */
    /**
     * [밀폐공간 작업장비 대여 진행상태] 신청중
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_CD_1 = "HCSEGC0001";
    
    /**
     * [밀폐공간 작업장비 대여 진행상태] 신청완료
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_CD_2 = "HCSEGC0002";
    
    /**
     * [밀폐공간 작업장비 대여 진행상태] 대여중
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_CD_3 = "HCSEGC0003";
    
    /**
     * [밀폐공간 작업장비 대여 진행상태] 반납완료
     */
    public final static String HEA_CLOSED_SPACE_EQUIPMENT_GIVE_CD_4 = "HCSEGC0004";
    
    /* ####### 비상대응 훈련 계획/평가 진행상태 ####### */
    /**
     * [비상대응 훈련 계획/평가 진행상태] 훈련계획 중
     */
    public final static String EMERG_TRAINING_STATUS_CD_1 = "ETSC000001";
    
    /**
     * [비상대응 훈련 계획/평가 진행상태] 훈련결과 입력중
     */
    public final static String EMERG_TRAINING_STATUS_CD_2 = "ETSC000002";
    
    /**
     * [비상대응 훈련 계획/평가 진행상태] 훈련완료
     */
    public final static String EMERG_TRAINING_STATUS_CD_3 = "ETSC000003";

    /**
     * [모니터링 및 성과평가 진행상태] 평가중
     */
    public final static String PERFORMANCE_EVALUATION_STATUS_CD_1 = "PESC000001";

    /**
     * [모니터링 및 성과평가 진행상태] 평가완료
     */
    public final static String PERFORMANCE_EVALUATION_STATUS_CD_2 = "PESC000005";
}
