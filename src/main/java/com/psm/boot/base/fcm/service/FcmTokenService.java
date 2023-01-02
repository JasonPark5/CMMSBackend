package com.psm.boot.base.fcm.service;

import com.psm.boot.base.fcm.mapper.FcmTokenMapper;
import com.psm.boot.base.fcm.model.FcmTokenModel;
import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.model.AuthRequestInfoParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.bind.ValidationException;

@Service
public class FcmTokenService {

    @Autowired
    private FcmTokenMapper fcmTokenMapper;

    public int getFindToken(String userId) throws RestAuthException {
        return fcmTokenMapper.getFindToken(userId);
    }
    public int insertFcmToken(FcmTokenModel fcmTokenModel) throws RestAuthException {
        return fcmTokenMapper.insertFcmToken(fcmTokenModel);
    }
    public int updateFcmToken(FcmTokenModel fcmTokenModel) throws RestAuthException {
        return fcmTokenMapper.updateFcmToken(fcmTokenModel);
    }
}
