package com.psm.boot.base.security.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.mapper.LoginUserMapper;
import com.psm.boot.base.security.model.LoginUserModel;
import com.psm.boot.base.security.model.UserInfoDeptModel;
import com.psm.boot.base.security.model.UserInfoModel;
import com.psm.boot.base.security.model.UserInfoUserModel;
import com.psm.boot.base.security.model.UserInfoVendorModel;
import com.psm.boot.common.model.LogModel;
import com.psm.boot.common.service.LogService;
import com.psm.boot.mdm.controller.UserCriteria;
import com.psm.boot.mdm.model.UserModel;
import com.psm.boot.mdm.service.DeptService;
import com.psm.boot.mdm.service.UserService;
import com.psm.boot.mdm.service.VendorService;
import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.sys.model.EnvSetMstModel;
import com.psm.boot.sys.service.EnvSetMstService;

@Service
@Transactional
public class LoginUserService {
    @Autowired
    private LoginUserMapper loginUserMapper;
    @Autowired
    private LogService logService;
    @Autowired
    private UserService userService;
    @Autowired
    private DeptService deptService;
    @Autowired
    private VendorService vendorService;
	@Autowired
	private EnvSetMstService envSetMstService;
	@Autowired
	private ApprovalMapper approvalMapper;	
    
    public LoginUserModel getUserByLoginId(String loginId) throws Exception {
        return this.loginUserMapper.getUserByLoginId(loginId);
    }
    
    public LoginUserModel getUserByUserId(String userId) throws Exception {
        return this.loginUserMapper.getUserByUserId(userId);
    }

    public UserInfoModel getUserByToken(String token, String deviceTypeCd) throws Exception {
        String userId = token;
        UserModel user = userService.getUserInfo(new UserCriteria(), userId, deviceTypeCd);
        UserInfoModel userInfoModel = null;
        if (user != null && user.getUserId() != null && !user.getUserId().equals("")) {
        	userInfoModel = new UserInfoModel();
        	// 결함관리 사용여부
        	EnvSetMstModel _env = envSetMstService.getEnvSetMst("DEFECT_MANAGE");
        	user.setDefectManageFlag(_env.getAttrVal01());
        	// 결재 서명여부
        	EnvSetMstModel _env2 = envSetMstService.getEnvSetMst("APPROVE_SIGNATURE");
        	user.setApproveSignature(_env2.getAttrVal01());
        	
//        	user.setApproveSignaturePath(approvalMapper.getApprovalSignature(user.getUserId()));
        	// 사용자 정보 셋팅
        	userInfoModel.setUser(user);
//        	// 부서 리스트
//        	userInfoModel.setDepts(deptService.getDepts(new DeptCriteria()));
//        	// 업체 리스트
//        	userInfoModel.setVendors(vendorService.getVendors(new VendorCriteria()));
        	
//            List<UserAuthGrp> userAuthGrps = userAuthGrpService.getUserAuthGrps(user.getUserId(), user.getDeptCd());
//            userInfoModel.setUserAuthGrps(userAuthGrps);
//            for (UserAuthGrp userAuthGrp : userAuthGrps) {
//            	userInfoModel.getAuths().add(userAuthGrp.getAuthGrpNm());
//            }
//            userInfoModel.setDeptAuthGrp(userAuthGrpService.getAuth(user.getUserId()));

            LogModel log = new LogModel("login", user.getUserId(), null, null, user.getUserId() + ':' + user.getUserName() + " Login", null, null);
            logService.createLog(log);
        } else {
        	LogModel log = new LogModel("loginFailed", userId, null, null, userId + ':' + " Login has been Failed", null, null);
            logService.createLog(log);
        }
        return userInfoModel;
    }
    
    public List<UserInfoDeptModel> getUserInfoDepts() throws Exception {
        return this.loginUserMapper.getUserInfoDepts();
    }
    
    public List<UserInfoUserModel> getUserInfoUsers() throws Exception {
    	return this.loginUserMapper.getUserInfoUsers();
    }
    
    public List<UserInfoVendorModel> getUserInfoVendors() throws Exception {
    	return this.loginUserMapper.getUserInfoVendors();
    }
    
    
}
