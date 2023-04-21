package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class EquipmentDeteriorItemModel extends BaseModel {
    // 점검항목 id
    private String checkItemId;

    // 사업장코드
    private String plantCd;

    // 설비유형 코드
    private String equipmentTypeCd;

    // 열화관리 파트 cd
    private String checkItemPartCd;

    // 열화관리 파트명
    private String checkItemPartName;

    // 측정기준
    private String checkStandard;

    // 점검주기
    private String checkItemCycleCd;

    // 순번
    private int sortOrder;
}
