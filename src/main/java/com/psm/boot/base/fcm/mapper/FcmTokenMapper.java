package com.psm.boot.base.fcm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.base.fcm.model.FcmMessage;
import com.psm.boot.base.fcm.model.FcmTokenModel;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.model.LoginLog;
import org.apache.ibatis.annotations.Param;

import javax.xml.bind.ValidationException;
import java.util.List;

@DefaultConnMapper
public interface FcmTokenMapper {

    List<FcmTokenModel> getFcmTokens() throws Exception;
    int getFindToken(@Param("userId") String userId) throws RestAuthException;
    int insertFcmToken(FcmTokenModel fcmTokenModel) throws RestAuthException;
    int updateFcmToken(FcmTokenModel fcmTokenModel) throws RestAuthException;

}
