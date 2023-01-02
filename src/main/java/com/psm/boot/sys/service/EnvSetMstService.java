package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.EnvSetMstCriteria;
import com.psm.boot.sys.mapper.EnvSetMstMapper;
import com.psm.boot.sys.model.EnvSetMstModel;

@Service
@Transactional
public class EnvSetMstService {
	@Autowired
	private EnvSetMstMapper envSetMstMapper;

    public List<EnvSetMstModel> getEnvSetMsts(EnvSetMstCriteria defaultParam) throws Exception {
		return envSetMstMapper.getEnvSetMsts(defaultParam);
    }

    public EnvSetMstModel getEnvSetMst(EnvSetMstCriteria defaultParam, String envCd) throws Exception {
    	defaultParam.setEnvCd(envCd);
    	return envSetMstMapper.getEnvSetMst(defaultParam);
    }
    /**
     * 환경설정 값 가져오기(backEnd)
     * @param envCd
     * @return
     * @throws Exception
     */
	@Cacheable(cacheNames="sysEnvSetMst", key="'ENVCD' + #envCd")
    public EnvSetMstModel getEnvSetMst(String envCd) throws Exception {
		EnvSetMstCriteria defaultParam = new EnvSetMstCriteria();
    	defaultParam.setEnvCd(envCd);
    	return envSetMstMapper.getEnvSetMst(defaultParam);
    }

	@CacheEvict(cacheNames = {"sysEnvSetMst"}, allEntries = true)
	public void insertEnvSetMst(EnvSetMstModel model) throws Exception {
		envSetMstMapper.insertEnvSetMst(model);
	}

	@CacheEvict(cacheNames = {"sysEnvSetMst"}, allEntries = true)
	public void updateEnvSetMst(EnvSetMstModel model) throws Exception {
		envSetMstMapper.updateEnvSetMst(model);
	}

	@CacheEvict(cacheNames = {"sysEnvSetMst"}, allEntries = true)
	public int deleteEnvSetMst(String envCd) throws Exception {
		EnvSetMstCriteria defaultParam = new EnvSetMstCriteria();
    	defaultParam.setEnvCd(envCd);
		return envSetMstMapper.deleteEnvSetMst(defaultParam);
	}
}