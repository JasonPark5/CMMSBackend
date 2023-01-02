package com.psm.boot.sys.controller;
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

import com.psm.boot.sys.model.AuthDeptModel;
import com.psm.boot.sys.model.AuthGrpModel;
import com.psm.boot.sys.model.AuthMenuAddModel;
import com.psm.boot.sys.model.AuthMenuModel;
import com.psm.boot.sys.model.AuthPlantModel;
import com.psm.boot.sys.model.AuthUserModel;
import com.psm.boot.sys.service.AuthService;

/**
 * 권한관련 Controller
 */
@RestController
@RequestMapping("/api/sys/auth")
public class AuthController {
	@Autowired
	private AuthService authService;
	
	/**
	 * 권한그룹 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/grps")
	public ResponseEntity<List<AuthGrpModel>> getAuthGrps(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getAuthGrps(defaultParam));
	}
	/**
	 * 권한그룹 정보
	 * @param 
	 * @return
	 */
    @GetMapping(value="/grp/{sysAuthGrpId}")
	public ResponseEntity<AuthGrpModel> getAuthGrp(@ModelAttribute AuthCriteria defaultParam, @PathVariable String sysAuthGrpId) throws Exception {
		return ResponseEntity.ok(authService.getAuthGrp(defaultParam, sysAuthGrpId));
	}
	/**
	 * 권한그룹 저장
	 * @param AuthGrpModel
	 * @return
	 */
	@PostMapping(value="/grp")
	public ResponseEntity<AuthGrpModel> insertAuthGrp(@RequestBody AuthGrpModel model) throws Exception {
		authService.insertAuthGrp(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 권한그룹 수정
	 * @param AuthGrpModel
	 * @return
	 */
	@PutMapping(value="/grp")
	public ResponseEntity<AuthGrpModel> updateAuthGrp(@RequestBody AuthGrpModel model) throws Exception {
		authService.updateAuthGrp(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 권한그룹 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/grp/{sysAuthGrpId}")
	public ResponseEntity<Integer> deleteAuthGrp(@PathVariable String sysAuthGrpId) throws Exception {
		return ResponseEntity.ok(authService.deleteAuthGrp(sysAuthGrpId));
	}

	/**
	 * 권한그룹별 메뉴 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/menus")
	public ResponseEntity<List<AuthMenuModel>> getAuthMenus(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getAuthMenus(defaultParam, "N"));
	}
	/**
	 * 권한그룹별 메뉴 저장
	 * @param AuthMenuModel
	 * @return
	 */
	@PostMapping(value="/menu")
	public ResponseEntity<Integer> saveAuthMenu(@RequestBody List<AuthMenuModel> model) throws Exception {
		return ResponseEntity.ok(authService.saveAuthMenu(model));
	}
	/**
	 * 권한그룹별 메뉴 추가/삭제
	 * @param AuthMenuModel
	 * @return
	 */
	@PostMapping(value="/menu/add")
	public ResponseEntity<Integer> addAuthMenu(@RequestBody AuthMenuAddModel model) throws Exception {
		return ResponseEntity.ok(authService.addAuthMenu(model));
	}
	/**
	 * 권한그룹별 메뉴 삭제
	 * @param AuthMenuModel
	 * @return
	 */
	@DeleteMapping(value="/menu")
	public ResponseEntity<Integer> deleteAuthMenu(@RequestBody List<AuthMenuModel> model) throws Exception {
		return ResponseEntity.ok(authService.deleteAuthMenu(model));
	}

	/**
	 * 권한그룹별 부서 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/depts")
	public ResponseEntity<List<AuthDeptModel>> getAuthDepts(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getAuthDepts(defaultParam));
	}
	/**
	 * 권한그룹별 부서 저장
	 * @param AuthDeptModel
	 * @return
	 */
	@PostMapping(value="/dept")
	public ResponseEntity<Integer> insertAuthDept(@RequestBody List<AuthDeptModel> model) throws Exception {
		return ResponseEntity.ok(authService.insertAuthDept(model));
	}
	/**
	 * 권한그룹별 부서 삭제
	 * @param AuthDeptModel
	 * @return
	 */
	@DeleteMapping(value="/dept")
	public ResponseEntity<Integer> deleteAuthDept(@RequestBody List<AuthDeptModel> model) throws Exception {
		return ResponseEntity.ok(authService.deleteAuthDept(model));
	}

	/**
	 * 권한그룹별 사용자 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/users")
	public ResponseEntity<List<AuthUserModel>> getAuthUsers(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getAuthUsers(defaultParam));
	}
	/**
	 * 권한그룹별 사용자 저장
	 * @param AuthUserModel
	 * @return
	 */
	@PostMapping(value="/user")
	public ResponseEntity<Integer> insertAuthUser(@RequestBody List<AuthUserModel> model) throws Exception {
		return ResponseEntity.ok(authService.insertAuthUser(model));
	}
	/**
	 * 권한그룹별 사용자 삭제
	 * @param AuthUserModel
	 * @return
	 */
	@DeleteMapping(value="/user")
	public ResponseEntity<Integer> deleteAuthUser(@RequestBody List<AuthUserModel> model) throws Exception {
		return ResponseEntity.ok(authService.deleteAuthUser(model));
	}

	/**
	 * 부서별 권한 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/deptauths")
	public ResponseEntity<List<AuthDeptModel>> getDeptAuths(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getDeptAuths(defaultParam));
	}
	/**
	 * 부서별 권한 저장
	 * @param AuthDeptModel
	 * @return
	 */
	@PostMapping(value="/deptauth")
	public ResponseEntity<Integer> insertDeptAuth(@RequestBody List<AuthDeptModel> model) throws Exception {
		return ResponseEntity.ok(authService.insertDeptAuth(model));
	}

	/**
	 * 사용자별 권한 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/userauths")
	public ResponseEntity<List<AuthUserModel>> getUserAuths(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getUserAuths(defaultParam));
	}
	/**
	 * 사용자별 권한 저장
	 * @param AuthUserModel
	 * @return
	 */
	@PostMapping(value="/userauth")
	public ResponseEntity<Integer> insertUserAuth(@RequestBody List<AuthUserModel> model) throws Exception {
		return ResponseEntity.ok(authService.insertUserAuth(model));
	}

	/**
	 * 부서별 사업장권한
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plant/depts")
	public ResponseEntity<List<AuthPlantModel>> getDeptPlants(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getDeptPlants(defaultParam));
	}
	/**
	 * 사용자별 사업장권한
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/plant/users")
	public ResponseEntity<List<AuthPlantModel>> getUserPlants(@ModelAttribute AuthCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(authService.getUserPlants(defaultParam));
	}
	/**
	 * 사업장권한 저장
	 * @param AuthPlantModel
	 * @return
	 */
	@PostMapping(value="/plant")
	public ResponseEntity<Integer> insertAuthPlant(@RequestBody List<AuthPlantModel> model) throws Exception {
		return ResponseEntity.ok(authService.insertAuthPlant(model));
	}
}