package com.psm.boot.test.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class WorkOrderPlanCostTestModel extends BaseModel {
    // 작업계획 일련번호
    private String workPlanId;

    // 코스트센터 코드
    private String costCenterCd;
    private String costCenterNo;
    private String costCenterName;

    // 정산율
    private int calculatePercent;
    // 정산금액
    private int calculateCost;

    // 비고
    private String remark;
}
