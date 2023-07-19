package com.psm.boot.mdm.service;

import java.util.List;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.base.utils.AES256Util;
import com.psm.boot.mdm.controller.UserCriteria;
import com.psm.boot.mdm.mapper.UserMapper;
import com.psm.boot.mdm.model.UserModel;
import com.psm.boot.sys.model.EnvSetMstModel;
import com.psm.boot.sys.service.EnvSetMstService;

@Service
public class UserService {
	@Autowired
	private UserMapper userMapper;
	@Autowired
	private EnvSetMstService envSetMstService;

    public List<UserModel> getUsers(UserCriteria userCriteria) throws Exception {
		return userMapper.getUsers(userCriteria);
    }
    
    public UserModel getUser(UserCriteria userCriteria, String userId) throws Exception {
    	userCriteria.setUserId(userId);
    	return userMapper.getUser(userCriteria);
    }
    
    public UserModel getUserInfo(UserCriteria userCriteria, String userId, String deviceTypeCd) throws Exception {
    	userCriteria.setUserId(userId);
    	userCriteria.setDeviceTypeCd(deviceTypeCd);
    	return userMapper.getUser(userCriteria);
    }

    public int checkLoginId(UserCriteria defaultParam) throws Exception {
        return userMapper.checkLoginId(defaultParam);
    }
	public void insertUser(UserModel model) throws Exception {
    	EnvSetMstModel _model = envSetMstService.getEnvSetMst("USER_PASSWORD_INIT");
		model.setLoginPwd(DigestUtils.sha256Hex(_model.getAttrVal01()));
		userMapper.insertUser(model);
	}	
	public void updateUser(UserModel model) throws Exception {
		if (!StringUtil.isEmpty(model.getLoginPwd())) {
			model.setLoginPwd(DigestUtils.sha256Hex(model.getLoginPwd()));
		}
		userMapper.updateUser(model);
	}	
	public int deleteUser(String userId) throws Exception {
		UserModel model = new UserModel();
		model.setUserId(userId);
		return userMapper.deleteUser(model);
	}

	public String changeUserPw(UserModel model) throws Exception {
		String result = "";
        AES256Util aes256Util = new AES256Util();
        model.setUserId(model.getUserId());
		UserCriteria _param = new UserCriteria();
		_param.setUserId(model.getUserId());
		UserModel _result = userMapper.checkLoginPw(_param);

        String sha256hex = DigestUtils.sha256Hex(aes256Util.fullDecode(model.getOripassword()));
        if (!sha256hex.equalsIgnoreCase(_result.getLoginPwd())) {
        	result = "W";
        } else {
    		model.setLoginPwd(DigestUtils.sha256Hex(aes256Util.fullDecode(model.getPassword())));
        	userMapper.updateUserPw(model);
        	result = "S";
        }
		return result;
	}
	
	public int nextChangeUserPw(UserModel model) throws Exception {
		return userMapper.updateUserPwDate(model);
	}

	public String changeUserPwInit(UserModel model) throws Exception {
		String result = "";
        AES256Util aes256Util = new AES256Util();
        model.setLoginId(model.getLoginId());
		UserCriteria _param = new UserCriteria();
		_param.setLoginId(model.getLoginId());
		UserModel _result = userMapper.checkLoginPwInit(_param);

        String sha256hex = DigestUtils.sha256Hex(aes256Util.fullDecode(model.getOripassword()));
        if (!sha256hex.equalsIgnoreCase(_result.getLoginPwd())) {
        	result = "W";
        } else {
    		model.setLoginPwd(DigestUtils.sha256Hex(aes256Util.fullDecode(model.getPassword())));
    		model.setUserId(_result.getUserId());
        	userMapper.updateUserPw(model);
        	result = "S";
        }
		return result;
	}

	public void updateUserPwdReset(UserModel model) throws Exception {
    	EnvSetMstModel _model = envSetMstService.getEnvSetMst("USER_PASSWORD_INIT");
		model.setPassword(DigestUtils.sha256Hex(_model.getAttrVal01()));
		userMapper.updateUserPwdReset(model);
	}

	public void saveCycleUser(List<UserModel> model) throws Exception {
		if (CollectionUtils.isNotEmpty(model)) {
			for (UserModel userModel : model) {
				if ("U".equals(userModel.getEditFlag())) {
					userMapper.updateCycleUser(userModel);
				}
			}
		}
	}
}
