package com.psm.boot.sys.service;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.sys.controller.CodeCriteria;
import com.psm.boot.sys.mapper.CodeMapper;
import com.psm.boot.sys.model.CodeDomainModel;
import com.psm.boot.sys.model.CodeGrpModel;
import com.psm.boot.sys.model.CodeMstModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CodeService {
	@Autowired
	private CodeMapper comCodeMapper;

    public List<CodeDomainModel> selectCodeDomainList(CodeCriteria defaultParam) throws Exception {
		return comCodeMapper.selectCodeDomainList(defaultParam);
    }    
    public CodeDomainModel selectCodeDomain(CodeCriteria defaultParam, String domainCd) throws Exception {
    	defaultParam.setSrchDomainCd(domainCd);
        return comCodeMapper.selectCodeDomain(defaultParam);
    }    
	public int saveCodeDomain(List<CodeDomainModel> model) throws Exception {
		int result = 0;
		for (CodeDomainModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += comCodeMapper.insertCodeDomain(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += comCodeMapper.updateCodeDomain(dom);
			}
		}
		return result;
	}	
	public void insertCodeDomain(CodeDomainModel model) throws Exception {
		comCodeMapper.insertCodeDomain(model);
	}	
	public void updateCodeDomain(CodeDomainModel model) throws Exception {
		comCodeMapper.updateCodeDomain(model);
	}	
	public int deleteCodeDomain(List<CodeDomainModel> model) throws Exception {
		int result = 0;
		for (CodeDomainModel dom : model) {
			result += comCodeMapper.deleteCodeDomain(dom);
		}
		return result;
	}

    public List<CodeGrpModel> selectCodeGrpList(CodeCriteria defaultParam, String domainCd) throws Exception {
    	defaultParam.setSrchDomainCd(domainCd);
    	return comCodeMapper.selectCodeGrpList(defaultParam);
    }   
    public List<CodeGrpModel> selectCodeGrpList(CodeCriteria defaultParam) throws Exception {
    	return comCodeMapper.selectCodeGrpList(defaultParam);
    }   
    public CodeGrpModel selectCodeGrp(CodeCriteria defaultParam, String codeGrpCd) throws Exception {
    	defaultParam.setSrchCodeGrpCd(codeGrpCd);
        return comCodeMapper.selectCodeGrp(defaultParam);
    }    
    public int validCodeMst(CodeCriteria defaultParam) throws Exception {
    	return comCodeMapper.validCodeMst(defaultParam);
    }   
	public int saveCodeGrp(List<CodeGrpModel> model) throws Exception {
		int result = 0;
		for (CodeGrpModel grp : model) {
			if (grp.getEditFlag().equals("C")) {
				result += comCodeMapper.insertCodeGrp(grp);
			} else if (grp.getEditFlag().equals("U")) {
				result += comCodeMapper.updateCodeGrp(grp);
			}
		}
		return result;
	}	
	public void insertCodeGrp(CodeGrpModel model) throws Exception {
		comCodeMapper.insertCodeGrp(model);
	}	
	public void updateCodeGrp(CodeGrpModel model) throws Exception {
		comCodeMapper.updateCodeGrp(model);
	}	
	public int deleteCodeGrp(List<CodeGrpModel> model) throws Exception {
		int result = 0;
		for (CodeGrpModel dom : model) {
			result += comCodeMapper.deleteCodeGrp(dom);
		}
		return result;
	}

	@Cacheable(cacheNames="sysCodeMstList", key="'CDLIST' + #codeGrpCd + 'ATTRVAL' + #defaultParam.getAttrVal1() + 'LANG' + #defaultParam.getLang() + 'USE' + #defaultParam.getSrchUseFlag()")
    public List<CodeMstModel> selectCodeMstList(CodeCriteria defaultParam, String codeGrpCd) throws Exception {
    	defaultParam.setSrchCodeGrpCd(codeGrpCd);
    	return comCodeMapper.selectCodeMstList(defaultParam);
    }
    public List<CodeMstModel> selectCodeMstMngList(CodeCriteria defaultParam, String codeGrpCd) throws Exception {
    	defaultParam.setSrchCodeGrpCd(codeGrpCd);
    	return comCodeMapper.selectCodeMstList(defaultParam);
    }
    public List<CodeMstModel> selectCodeMstLangList(CodeCriteria defaultParam, String codeGrpCd) throws Exception {
    	defaultParam.setSrchCodeGrpCd(codeGrpCd);
    	return comCodeMapper.selectCodeMstLangList(defaultParam);
    }
    
    public List<CodeMstModel> selectCodeMstList(CodeCriteria defaultParam, String codeGrpCd, String attrVal1) throws Exception {
    	defaultParam.setSrchCodeGrpCd(codeGrpCd);
    	defaultParam.setAttrVal1(attrVal1);
    	return comCodeMapper.selectCodeMstList(defaultParam);
    }
    public List<CodeMstModel> selectCodeMstMultiList(CodeCriteria defaultParam) throws Exception {
    	return comCodeMapper.selectCodeMstList(defaultParam);
    }
    public CodeMstModel selectCodeMst(CodeCriteria defaultParam, String codeGrpCd, String code) throws Exception {
    	defaultParam.setSrchCodeGrpCd(codeGrpCd);
    	defaultParam.setSrchCode(code);
        return comCodeMapper.selectCodeMst(defaultParam);
    }    
	@CacheEvict(cacheNames = {"sysCodeMstList"}, allEntries = true)
	public int saveCodeMst(List<CodeMstModel> model) throws Exception {
		int result = 0;
		for (CodeMstModel mst : model) {
			if ("C".equals(mst.getEditFlag())) {
				result += comCodeMapper.insertCodeMst(mst);

				mst.setCodeName("");
				// en
				mst.setLangs("en");
				result += comCodeMapper.insertCodeMst(mst);
				// ja
				mst.setLangs("ja");
				result += comCodeMapper.insertCodeMst(mst);
				// zh_cn
				mst.setLangs("zh_cn");
				result += comCodeMapper.insertCodeMst(mst);
				// zh_tw
				mst.setLangs("zh_tw");
				result += comCodeMapper.insertCodeMst(mst);
				
			} else if ("U".equals(mst.getEditFlag())) {
				result += comCodeMapper.updateCodeMst(mst);
				comCodeMapper.updateCodeMstByKr(mst); // 다국어 국문제외 정보 업데이트(code_name은 미 업데이트)
			}
		}
		return result;
	}	
	@CacheEvict(cacheNames = {"sysCodeMstList"}, allEntries = true)
	public int updateCodeMstLanguage(List<CodeMstModel> model) throws Exception {
		int result = 0;
		for (CodeMstModel mst : model) {
			if (StringUtil.isNotEmpty(mst.getCodeNameKr())) {
				mst.setLangs("kr");
				mst.setCodeName(mst.getCodeNameKr());
				result += comCodeMapper.updateCodeMstLanguage(mst);
			}
			if (StringUtil.isNotEmpty(mst.getCodeNameEn())) {
				mst.setLangs("en");
				mst.setCodeName(mst.getCodeNameEn());
				result += comCodeMapper.updateCodeMstLanguage(mst);
			}
			if (StringUtil.isNotEmpty(mst.getCodeNameJa())) {
				mst.setLangs("ja");
				mst.setCodeName(mst.getCodeNameJa());
				result += comCodeMapper.updateCodeMstLanguage(mst);
			}
			if (StringUtil.isNotEmpty(mst.getCodeNameZhCn())) {
				mst.setLangs("zh_cn");
				mst.setCodeName(mst.getCodeNameZhCn());
				result += comCodeMapper.updateCodeMstLanguage(mst);
			}
			if (StringUtil.isNotEmpty(mst.getCodeNameZhTw())) {
				mst.setLangs("zh_tw");
				mst.setCodeName(mst.getCodeNameZhTw());
				result += comCodeMapper.updateCodeMstLanguage(mst);
			}
		}
		return result;
	}	
	
	
	@CacheEvict(cacheNames = {"sysCodeMstList"}, allEntries = true)
	public void updateCodeMst(CodeMstModel model) throws Exception {
		comCodeMapper.updateCodeMst(model);
		comCodeMapper.updateCodeMstByKr(model); // 다국어 국문제외 정보 업데이트(code_name은 미 업데이트)
	}	
	@CacheEvict(cacheNames = {"sysCodeMstList"}, allEntries = true)
	public int deleteCodeMst(List<CodeMstModel> model) throws Exception {
		int result = 0;
		for (CodeMstModel mst : model) {
			result += comCodeMapper.deleteCodeMst(mst);
		}
		return result;
	}
}