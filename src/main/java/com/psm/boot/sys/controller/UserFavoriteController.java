package com.psm.boot.sys.controller;
import java.util.List;

import com.psm.boot.sys.model.UserFavoriteMobileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.UserFavoriteModel;
import com.psm.boot.sys.service.UserFavoriteService;

/**
 * 사용자 즐겨찾기 관련 Controller
 */
@RestController
@RequestMapping("/api/sys")
public class UserFavoriteController {
	@Autowired
	private UserFavoriteService userFavoriteService;
	
	/**
	 * 사용자 즐겨찾기  목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/favorites")
	public ResponseEntity<List<UserFavoriteModel>> getUserFavorites(@ModelAttribute UserFavoriteCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(userFavoriteService.getUserFavorites(defaultParam));
	}
	
	/**
	 * 사용자 즐겨찾기 일괄저장(순서변경)
	 * @param UserFavoriteModel
	 * @return
	 */
	@PostMapping(value="/favorites")
	public ResponseEntity<Integer> saveUserFavorites(@RequestBody List<UserFavoriteModel> model) throws Exception {
		return ResponseEntity.ok(userFavoriteService.saveUserFavorites(model));
	}
	
	/**
	 * 사용자 즐겨찾기 저장(메뉴)
	 * @param UserFavoriteModel
	 * @return
	 */
	@PostMapping(value="/favorite")
	public ResponseEntity<Integer> insertUserFavorite(@RequestBody UserFavoriteModel model) throws Exception {
		return ResponseEntity.ok(userFavoriteService.insertUserFavorite(model));
	}
	
	/**
	 * 사용자 즐겨찾기 삭제-메뉴
	 * @param UserFavoriteModel
	 * @return
	 */
	@PutMapping(value="/favorite")
	public ResponseEntity<Integer> deleteUserFavoriteByMenu(@RequestBody UserFavoriteModel model) throws Exception {
		return ResponseEntity.ok(userFavoriteService.deleteUserFavoriteByMenu(model));
	}

	/**
	 * 사용자 즐겨찾기  목록(모바일)
	 * @param
	 * @return
	 */
    @GetMapping(value = "/favorites/mobile")
	public ResponseEntity<List<UserFavoriteMobileModel>> getUserMobileFavorites(@ModelAttribute UserFavoriteCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(userFavoriteService.getUserMobileFavorites(defaultParam));
	}
	/**
	 * 사용자 즐겨찾기 저장(모바일 메뉴)
	 * @param
	 * @return
	 */
	@PostMapping(value="/favorite/mobile")
	public ResponseEntity<List<UserFavoriteMobileModel>> insertUserMobileFavorite(@RequestBody UserFavoriteMobileModel model) throws Exception {
		return ResponseEntity.ok(userFavoriteService.insertUserMobileFavorite(model));
	}
	/**
	 * 사용자 즐겨찾기 삭제(모바일 메뉴)
	 * @param
	 * @return
	 */
	@PutMapping(value="/favorite/mobile")
	public ResponseEntity<List<UserFavoriteMobileModel>> deleteUserMobileFavoriteByMenu(@RequestBody UserFavoriteMobileModel model) throws Exception {
		return ResponseEntity.ok(userFavoriteService.deleteUserMobileFavoriteByMenu(model));
	}

	/**
	 * 사용자 즐겨찾기 일괄저장(순서변경-모바일 메뉴)
	 * @param
	 * @return
	 */
	@PostMapping(value="/favorites/mobile")
	public ResponseEntity<Integer> saveUserMobileFavorites(@RequestBody List<UserFavoriteMobileModel> model) throws Exception {
		return ResponseEntity.ok(userFavoriteService.saveUserMobileFavorites(model));
	}
}