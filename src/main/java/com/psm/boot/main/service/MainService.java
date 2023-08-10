package com.psm.boot.main.service;

import com.psm.boot.main.controller.MainCriteria;
import com.psm.boot.main.controller.MainMobileCriteria;
import com.psm.boot.main.model.MainMobileModel;
import com.psm.boot.main.model.MainWoPmModel;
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

	public MainWoPmModel getMainWo(MainCriteria defaultParam) throws Exception {
		return mainMapper.getMainWo(defaultParam);
	}
	public MainWoPmModel getMainPm(MainCriteria defaultParam) throws Exception {
		return mainMapper.getMainPm(defaultParam);
	}

}
