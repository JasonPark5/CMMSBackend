package com.psm.boot.common.service;

import java.text.DecimalFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.common.controller.CommCriteria;
import com.psm.boot.common.mapper.CommonMapper;
import com.psm.boot.common.model.TaskModel;
import com.psm.boot.common.model.WeeksModel;
import com.psm.boot.sys.model.EnvSetMstModel;
import com.psm.boot.sys.service.EnvSetMstService;

@Service
public class CommService {
	@Autowired
	private CommonMapper commonMapper;
	@Autowired
	private EnvSetMstService envSetMstService;

	/**
	 * 리비전 번호 생성기
	 * @param defaultParam
	 * @return
	 * @throws Exception
	 */
    public String getRevisoinNum(String revisionNum) throws Exception {
    	CommCriteria defaultParam = new CommCriteria();
    	defaultParam.setRevisionNum(revisionNum);
    	return getRevisoinNum(defaultParam);
    }
    public String getRevisoinNum(CommCriteria defaultParam) throws Exception {
    	// 환경설정값 읽어오기 (리비전 번호 체번 포맷)
    	EnvSetMstModel _model = envSetMstService.getEnvSetMst("REVISION_FORMAT");
    	String revision = "";
    	double plusn = 0;
    	double n = 0;
    	if(_model.getAttrVal02().equals("#.#")) {
    		plusn = 0.1;
    	} else if(_model.getAttrVal02().equals("#.##")) {
    		plusn = 0.01;
    	} else if(_model.getAttrVal02().equals("#.###")) {
    		plusn = 0.001;
    	} else if(_model.getAttrVal02().equals("#")) {
    		plusn = 1;
    	}
		DecimalFormat df = new DecimalFormat(_model.getAttrVal02());
    	if (StringUtil.isEmpty(defaultParam.getRevisionNum())) {
        	n = Double.parseDouble(_model.getAttrVal03());
        	if (n > 0) {
        		revision = _model.getAttrVal01() + df.format(plusn + n - plusn);
        	} else {
        		revision = _model.getAttrVal01() + df.format(plusn);
        	}
    	} else {
    		n = Double.parseDouble(defaultParam.getRevisionNum().replace(_model.getAttrVal01(), "")) + plusn;
    		revision = _model.getAttrVal01() + df.format(n);
    	}
		return revision;
    }


	/**
	 * 년도별 주차 조회
	 * @param defaultParam
	 * @return
	 * @throws Exception
	 */
    public List<WeeksModel> getWeeks(CommCriteria defaultParam) throws Exception {
    	return commonMapper.getWeeks(defaultParam);
    }
    
    /**
     * 로그인자 업무 조회
     * @param defaultParam
     * @return
     * @throws Exception
     */
    public List<TaskModel> getTasks(CommCriteria defaultParam) throws Exception {
    	return commonMapper.getTasks(defaultParam);
    }
    
}
