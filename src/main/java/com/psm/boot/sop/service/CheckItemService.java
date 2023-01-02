package com.psm.boot.sop.service;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sop.controller.CheckItemCriteria;
import com.psm.boot.sop.mapper.CheckItemMapper;
import com.psm.boot.sop.model.CheckItemModel;

@Service
public class CheckItemService {
	@Autowired
	private CheckItemMapper checkItemMapper;

    public List<CheckItemModel> getCheckItems(CheckItemCriteria defaultParam) throws Exception {
		return checkItemMapper.getCheckItems(defaultParam);
    }

	@Transactional
	public int saveCheckItem(List<CheckItemModel> checkItemModels) throws Exception {
		if (CollectionUtils.isNotEmpty(checkItemModels)) {
			for (CheckItemModel checkItem : checkItemModels) {
				if ("U".equals(checkItem.getEditFlag())) {
					// 위험형태 수정
					checkItemMapper.updateCheckItem(checkItem);
				} else if ("C".equals(checkItem.getEditFlag())) {
					// 위험형태 등록
					checkItemMapper.insertCheckItem(checkItem);
				}
			}
		}
		return 1;
	}

}
