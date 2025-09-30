package com.psm.boot.im.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import javax.annotation.Nullable;

@Data
public class CalibrationModel extends BaseModel {
    // 계측기 검교정 로그(PRI)
    @Nullable
    private String calibrationId;

    // 계측기 식별 번호
    @Nullable
    private String instrumentId;

    // 검교정 기관
    @Nullable
    private String instrumentingVendor;

    @Nullable
    private  String instrumentName;

    // 결과
    private String checkResultCd;
    @Nullable
    private String checkResultName;
    // 추가조치사항
    @Nullable
    private String remark;

    // 교정일자
    private String calibrationDate;


    // 등록자 ID
    @Nullable
    private String regUserId;
    // 수정자 ID
    @Nullable
    private String chgUserId;
}
