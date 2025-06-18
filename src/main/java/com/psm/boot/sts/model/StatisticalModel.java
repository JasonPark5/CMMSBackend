package com.psm.boot.sts.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class StatisticalModel extends BaseModel {
        // 사업장코드
    private String plantCd;
    private String plantName;

    private String equipmentCd;
    private String equipmentName;
    private String equipmentNum;

    private String equipmentTypeCd;
    private String equipmentTypeName;

    private String funcLocationCd;
    private String funcLocationName;

    private String deptCd;
    private String deptName;

    private String breakTypeName;

    private String mon1;
    private String mon2;
    private String mon3;
    private String mon4;
    private String mon5;
    private String mon6;
    private String mon7;
    private String mon8;
    private String mon9;
    private String mon10;
    private String mon11;
    private String mon12;

    private String sum;
	private String useFlag;
}
