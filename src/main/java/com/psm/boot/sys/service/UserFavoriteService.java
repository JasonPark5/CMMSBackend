package com.psm.boot.sys.service;

import com.psm.boot.sys.controller.UserFavoriteCriteria;
import com.psm.boot.sys.mapper.UserFavoriteMapper;
import com.psm.boot.sys.model.UserFavoriteMobileModel;
import com.psm.boot.sys.model.UserFavoriteModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserFavoriteService {
	@Autowired
	private UserFavoriteMapper userFavoriteMapper;

    public List<UserFavoriteModel> getUserFavorites(UserFavoriteCriteria defaultParam) throws Exception {
		return userFavoriteMapper.getUserFavorites(defaultParam);
    }

	@Transactional
	public int insertUserFavorite(UserFavoriteModel model) throws Exception {
		return userFavoriteMapper.insertUserFavorite(model);
	}

	@Transactional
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

	@Transactional
	public int deleteUserFavoriteByMenu(UserFavoriteModel model) throws Exception {
		return userFavoriteMapper.deleteUserFavoriteByMenu(model);
	}


    public List<UserFavoriteMobileModel> getUserMobileFavorites(UserFavoriteCriteria defaultParam) throws Exception {
		return userFavoriteMapper.getUserMobileFavorites(defaultParam);
    }
	@Transactional
	public int insertUserMobileFavorite(UserFavoriteMobileModel model) throws Exception {
		return userFavoriteMapper.insertUserMobileFavorite(model);
	}
	@Transactional
	public int deleteUserMobileFavoriteByMenu(UserFavoriteMobileModel model) throws Exception {
		return userFavoriteMapper.deleteUserMobileFavoriteByMenu(model);
	}

	@Transactional
	public int saveUserMobileFavorites(List<UserFavoriteMobileModel> model) throws Exception {
		int result = 0;
		userFavoriteMapper.deleteUserMobileFavoriteByAll(model.get(0).getUserId());
		for (UserFavoriteMobileModel dom : model) {
			result += userFavoriteMapper.insertUserMobileFavorite(dom);
		}
		return result;
	}	
}