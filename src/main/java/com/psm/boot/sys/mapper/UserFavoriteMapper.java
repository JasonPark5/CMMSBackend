package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.UserFavoriteCriteria;
import com.psm.boot.sys.model.UserFavoriteModel;

@DefaultConnMapper
public interface UserFavoriteMapper {
	List<UserFavoriteModel> getUserFavorites(UserFavoriteCriteria defaultParam) throws Exception;
	int insertUserFavorite(UserFavoriteModel lblmst) throws Exception;
	int deleteUserFavoriteByUser(UserFavoriteModel lblmst) throws Exception;
	int deleteUserFavoriteByMenu(UserFavoriteModel lblmst) throws Exception;
}