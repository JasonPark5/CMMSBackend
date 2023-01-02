package com.psm.boot.mdm.model;

import lombok.Data;

@Data
public class SparePartsModel {
    // 예비품 번호
    private String spareSeq;
    // 사업장
    private String plantCd;
    // 예비품명
    private String spareName;
    // 용도
    private String sparePurpose;
    // 용량
    private String spareVolume;
    // 동력
    private String sparePower;
    // 등록수량
    private String registeredQuantity;
    // 제조회사
    private String vendorCd;
    //
    private String editFlag;
}
