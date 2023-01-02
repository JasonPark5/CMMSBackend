package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.UserFavoriteCriteria;
import com.psm.boot.sys.mapper.UserFavoriteMapper;
import com.psm.boot.sys.model.UserFavoriteModel;

@Service
@Transactional
public class UserFavoriteService {
	@Autowired
	private UserFavoriteMapper userFavoriteMapper;

    public List<UserFavoriteModel> getUserFavorites(UserFavoriteCriteria defaultParam) throws Exception {
		return userFavoriteMapper.getUserFavorites(defaultParam);
    }
    
	public int insertUserFavorite(UserFavoriteModel model) throws Exception {
		return userFavoriteMapper.insertUserFavorite(model);
	}
	
	public int saveUserFavorites(List<UserFavoriteModel> model) throws Exception {
		int result = 0;
		userFavoriteMapper.deleteUserFavoriteByUser(model.get(0));
		int cnt = 1;
		for (UserFavoriteModel dom : model) {
			dom.setSortOrder(cnt);
			result += userFavoriteMapper.insertUserFavorite(dom);
			cnt++;
		}
		return result;
	}	
	
	public int deleteUserFavoriteByUser(UserFavoriteModel model) throws Exception {
		return userFavoriteMapper.deleteUserFavoriteByUser(model);
	}
	
	public int deleteUserFavoriteByMenu(UserFavoriteModel model) throws Exception {
		return userFavoriteMapper.deleteUserFavoriteByMenu(model);
	}
}