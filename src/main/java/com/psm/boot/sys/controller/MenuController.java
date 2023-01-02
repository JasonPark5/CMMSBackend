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

import com.psm.boot.sys.model.MenuManualModel;
import com.psm.boot.sys.model.MenuModel;
import com.psm.boot.sys.service.MenuService;

/**
 * 시스템메뉴 관리 관련 Controller
 */
@RestController
@RequestMapping("/api/sys/men")
public class MenuController {
	@Autowired
	private MenuService menuService;

	/**
	 *시스템메뉴 중 대시보드인 것만
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/menu/dashboards")
	public ResponseEntity<List<MenuModel>> getDashboards() throws Exception {
		return ResponseEntity.ok().body(menuService.getDashboards());
	}
	/**
	 *시스템메뉴 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/menus")
	public ResponseEntity<List<MenuModel>> getMenus(@ModelAttribute MenuCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(menuService.getMenus(defaultParam));
	}
	
	/**
	 * 시스템메뉴 정보
	 * @param mstCd
	 * @return
	 */
    @GetMapping(value="/menu/{sysMenuId}")
	public ResponseEntity<MenuModel> geMenu(@ModelAttribute MenuCriteria defaultParam, @PathVariable String sysMenuId) throws Exception {
		return ResponseEntity.ok(menuService.getMenu(defaultParam, sysMenuId));
	}
	
	/**
	 * 시스템메뉴 저장
	 * @param MenuModel
	 * @return
	 */
	@PostMapping(value="/menu")
	public ResponseEntity<MenuModel> insertMenu(@RequestBody MenuModel model) throws Exception {
		menuService.insertMenu(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 시스템메뉴 수정
	 * @param MenuModel
	 * @return
	 */
	@PutMapping(value="/menu")
	public ResponseEntity<MenuModel> updateMenu(@RequestBody MenuModel model) throws Exception {
		menuService.updateMenu(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 시스템메뉴 삭제
	 * @param MenuModel
	 * @return
	 */
    @DeleteMapping(value="/menu/{sysMenuId}")
	public ResponseEntity<Integer> deleteMenu(@PathVariable String sysMenuId) throws Exception {
		return ResponseEntity.ok(menuService.deleteMenu(sysMenuId));
	}
	
	/**
	 * 시스템메뉴 매뉴얼 정보
	 * @param mstCd
	 * @return
	 */
    @GetMapping(value="/manual/{sysMenuId}")
	public ResponseEntity<MenuManualModel> getMenuManual(@ModelAttribute MenuCriteria defaultParam,@PathVariable String sysMenuId) throws Exception {
		return ResponseEntity.ok(menuService.getMenuManual(defaultParam,sysMenuId));
	}
	
	/**
	 * 시스템메뉴 저장
	 * @param MenuModel
	 * @return
	 */
	@PostMapping(value="/manual")
	public ResponseEntity<MenuManualModel> insertMenuManual(@RequestBody MenuManualModel model) throws Exception {
		menuService.insertMenuManual(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 시스템메뉴 수정
	 * @param MenuModel
	 * @return
	 */
	@PutMapping(value="/manual")
	public ResponseEntity<MenuManualModel> updateMenuManual(@RequestBody MenuManualModel model) throws Exception {
		menuService.updateMenuManual(model);
		return ResponseEntity.ok(model);
	}
}