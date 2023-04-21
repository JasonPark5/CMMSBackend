package com.psm.boot.min.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.mdm.model.EquipmentClassModel;
import com.psm.boot.mdm.model.EquipmentModel;
import com.psm.boot.sop.model.ImprovementModel;

import lombok.Data;

@Data
public class DailyModel extends BaseModel {
    // 일상점검 일련 번호
    private String dailyCheckId;

    // 사업장 코드
    private String plantCd;
    private String plantName;

    // 계획수립/점검중/점검완료
    private String checkStatusCd;
    private String checkStatusName;

    // 결재요청번호
    private String sysApprovalRequestId;

    // 라인일련번호
    private String processCd;
    private String processName;
    
    private String funcLocationCd;
    private String funcLocationName;

    // 점검부서
    private String checkDeptCd;
    private String checkDeptName;

    // 점검자 ID
    private String checkUserId;
    private String checkUserName;

    // 점검명
    private String dailyName;

    // 점검월
    private String checkDate;

    // 유틸리티 여부
    private String utilityFlag;
    private String utilityFlagName;

    private String equipmentTypeCd;
    private String equipmentTypeName;

    private String itemType;
    private String equipmentName;

    private List<EquipmentClassModel> equipTypeList;

    private List<EquipmentModel> equipList;
    // 점검항목별 결과
    private List<DailyResultModel> dailyResultModelList;
    // 점검항목별 결과
    private List<DailyImproveModel> dailyImproveModelList;
    // 모바일용 점검 개선리스트
    private List<ImprovementModel> mobileImproveModelList;
}
