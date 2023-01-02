package com.psm.boot.base.security.service;

import javax.xml.bind.ValidationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.exception.RestAuthException;
import com.psm.boot.base.security.mapper.UserTokenStoreMapper;
import com.psm.boot.base.security.model.token.UserTokenStore;
import com.psm.boot.base.security.util.StringUtil;

@Service
public class UserTokenStoreService {
    @Autowired
    private UserTokenStoreMapper userTokenStoreMapper;

    /**
     * 사용자토큰정보 저장
     * 
     * @param userId
     * @param refreshToken
     * @param accessToken
     * @param ipAddr
     * @param expiredTime
     * @return
     * @throws RestAuthException
     * @throws Exception
     */
    @Transactional
    public UserTokenStore insert(String userId, String refreshToken, String accessToken, String ipAddr, String expiredTime) throws RestAuthException {
    	try {
            UserTokenStore userTokenStore = userTokenStoreMapper.getUserTokenStore(userId);
            if (userTokenStore == null) {
                return this.createUserToken(new UserTokenStore(userId, refreshToken, accessToken, ipAddr, expiredTime));
            } else {
                userTokenStore.updateInfo(new UserTokenStore(userId, refreshToken, accessToken, ipAddr, expiredTime));
                userTokenStoreMapper.updateUserTokenStore(userTokenStore);
                return userTokenStore;
            }
        } catch (Exception e) {
            // 사용자 인증에 실패했습니다. 토큰 정보를 저장할 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 정보를 저장할 수 없습니다.", "ERROR_INSERT_USER_TOKEN_STORE");
        }
    }

    @Transactional(rollbackFor = ValidationException.class)
    private UserTokenStore createUserToken(UserTokenStore userTokenStore) throws RestAuthException {
        try {
            Integer returnValue = userTokenStoreMapper.createUserTokenStore(userTokenStore);
            if (StringUtil.isEmpty(returnValue) || returnValue.intValue() == 0) {
                // 사용자 인증에 실패했습니다. 토큰 정보를 저장할 수 없습니다.
                throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 정보를 저장할 수 없습니다.", "ERROR_INSERT_USER_TOKEN_STORE");
            } else {
                userTokenStore = userTokenStoreMapper.getUserTokenStore(userTokenStore.getUserId());
            }
            return userTokenStore;
        } catch (Exception e) {
            // 사용자 인증에 실패했습니다. 토큰 정보를 저장할 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 정보를 저장할 수 없습니다.", "ERROR_INSERT_USER_TOKEN_STORE");
        }
    }

    /**
     * 사용자ID로 토큰정보 찾기
     * 
     * @param userId
     * @return
     * @throws RestAuthException
     * @throws Exception
     */
    @Transactional
    public UserTokenStore getUserTokenStore(String userCd) throws RestAuthException {
        try {
            return userTokenStoreMapper.getUserTokenStore(userCd);
        } catch (Exception e) {
            // 사용자 인증에 실패했습니다. 토큰 정보를 가져올 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 정보를 가져올 수 없습니다.", "ERROR_GET_USER_TOKEN_STORE");
        }
    }

    /**
     * 사용자ID로 토큰정보 삭제
     * 
     * @param userId
     * @throws RestAuthException
     * @throws Exception
     */
    @Transactional
    public void removeUserTokenStore(String userId) throws RestAuthException {
        try {
            UserTokenStore userTokenStore = userTokenStoreMapper.getUserTokenStore(userId);

            if (userTokenStore != null) {
                userTokenStoreMapper.removeUserTokenStore(userId);
            }
        } catch (Exception e) {
            // 사용자 인증에 실패했습니다. 토큰 정보를 가져올 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 정보를 가져올 수 없습니다.", "ERROR_GET_USER_TOKEN_STORE");
        }
    }

    /**
     * 사용자ID의 토큰 정보 초기화
     * 
     * @param userId
     * @throws RestAuthException
     * @throws Exception
     */
    @Transactional
    public void clearLoginInfo(String userId) throws RestAuthException {
        try {
            userTokenStoreMapper.clearUserTokenStore(userId);
        } catch (Exception e) {
            // 사용자 인증에 실패했습니다. 토큰 정보를 초기화할 수 없습니다.
            throw new RestAuthException(HttpStatus.UNAUTHORIZED, "사용자 인증에 실패했습니다. 토큰 정보를 초기화할 수 없습니다.", "ERROR_CLEAR_USER_TOKEN_STORE");
        }
    }

}
