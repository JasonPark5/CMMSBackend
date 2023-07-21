package com.psm.boot.main.service;

import com.psm.boot.main.controller.MainMobileCriteria;
import com.psm.boot.main.model.MainMobileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.main.mapper.MainMapper;

@Service
public class MainService {
	@Autowired
	private MainMapper mainMapper;

	public MainMobileModel getMobileList(MainMobileCriteria defaultParam) throws Exception {
		MainMobileModel mobile = mainMapper.getMobileCount(defaultParam);
		mobile.setNoticeList(mainMapper.getMobileNoticeList(defaultParam));
		return mobile;
	}

}
