package com.psm.boot.base.fcm.model;


import com.psm.boot.base.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class FcmTokenModel extends BaseModel {
    // 토큰seq
    private String sysFcmTokenId;

    // 사용자코드
    private String userId;

    // 클라이언트 토큰
    private String clientToken;

}
