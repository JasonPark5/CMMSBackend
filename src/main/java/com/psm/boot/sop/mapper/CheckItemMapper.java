package com.psm.boot.sop.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sop.controller.CheckItemCriteria;
import com.psm.boot.sop.model.CheckItemModel;

@DefaultConnMapper
public interface CheckItemMapper {
	List<CheckItemModel> getCheckItems(CheckItemCriteria defaultParam) throws Exception;
	int insertCheckItem(CheckItemModel checkItemModel) throws Exception;
	int updateCheckItem(CheckItemModel checkItemModel) throws Exception;
}
