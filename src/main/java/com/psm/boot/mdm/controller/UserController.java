package com.psm.boot.mdm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.mdm.model.UserModel;
import com.psm.boot.mdm.service.UserService;

@RestController
@RequestMapping("/api/mdm/hrm")
public class UserController {
	@Autowired
	private UserService userService;
	
	/**
	 * 사용자 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/users")
	public ResponseEntity<List<UserModel>> getUsers(@ModelAttribute UserCriteria userCriteria) throws Exception {
		return ResponseEntity.ok().body(userService.getUsers(userCriteria));
	}
    
    /**
     * 사용자 목록
     * @param 
     * @return
     */
    @GetMapping(value = "/user/{userId}")
    public ResponseEntity<UserModel> getUser(@ModelAttribute UserCriteria userCriteria, @PathVariable String userId) throws Exception {
    	return ResponseEntity.ok().body(userService.getUser(userCriteria, userId));
    }

    /**
     * 사용자 로그인아이디 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/user/check/loginid")
    public ResponseEntity<Integer> checkLoginId(@ModelAttribute UserCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(userService.checkLoginId(defaultParam));
    }
	
	/**
	 * 사용자 저장
	 * @param DeptModel
	 * @return
	 */
    @PostMapping(value="/user")
	public ResponseEntity<UserModel> insertUser(@RequestBody UserModel model) throws Exception {
    	userService.insertUser(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 사용자 수정
	 * @param DeptModel
	 * @return
	 */
    @PutMapping(value="/user")
	public ResponseEntity<UserModel> updateUser(@RequestBody UserModel model) throws Exception {
    	userService.updateUser(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 사용자 삭제
	 * @param DeptModel
	 * @return
	 */
    @DeleteMapping(value="/user/{userId}")
	public ResponseEntity<Integer> deleteUser(@PathVariable String userId) throws Exception {
		return ResponseEntity.ok(userService.deleteUser(userId));
	}

	
	/**
	 * 비밀번호 변경
	 * @param 
	 * @return
	 */
    @PostMapping(value="/changepw")
	public ResponseEntity<String> changeUserPw(@RequestBody UserModel model) throws Exception {
		return ResponseEntity.ok(userService.changeUserPw(model));
	}
	
	/**
	 * 사용자 비밀번호 초기화
	 * @param UserModel
	 * @return
	 */
    @PutMapping(value="/resetpwd")
	public ResponseEntity<UserModel> updateUserPwdReset(@RequestBody UserModel model) throws Exception {
    	userService.updateUserPwdReset(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 사용자별 검진주기 저장
	 * @param model
	 * @return
	 */
	@PostMapping(value="/user/cycle")
	public ResponseEntity<List<UserModel>> saveCycleUser(@RequestBody List<UserModel> model) throws Exception {
		userService.saveCycleUser(model);
		return ResponseEntity.ok(model);
	}
}
