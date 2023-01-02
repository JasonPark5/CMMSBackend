package com.psm.boot.mdm.service;

import java.util.List;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.controller.VendorCriteria;
import com.psm.boot.mdm.mapper.VendorMapper;
import com.psm.boot.mdm.model.VendorEvaluationItemModel;
import com.psm.boot.mdm.model.VendorEvaluationItemResultModel;
import com.psm.boot.mdm.model.VendorEvaluationModel;
import com.psm.boot.mdm.model.VendorEvaluationSaveModel;
import com.psm.boot.mdm.model.VendorEvaluationUserModel;
import com.psm.boot.mdm.model.VendorModel;
import com.psm.boot.mdm.model.VendorUserModel;

@Service
public class VendorService {
	@Autowired
	private VendorMapper vendorMapper;
	@Autowired
	private UploadService uploadService;

    public List<VendorModel> getVendors(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendors(defaultParam);
    }
    public VendorModel getVendor(VendorCriteria defaultParam, String VendorCd) throws Exception {
    	defaultParam.setVendorCd(VendorCd);
		return vendorMapper.getVendor(defaultParam);
    }
    public int checkVendor(VendorCriteria defaultParam, String VendorCd) throws Exception {
    	defaultParam.setVendorCd(VendorCd);
        return vendorMapper.checkVendor(defaultParam);
    }
	public void insertVendor(VendorModel model) throws Exception {
		model.setPortalPw(DigestUtils.sha256Hex(model.getPortalId()));
		vendorMapper.insertVendor(model);
	}	
	public void updateVendor(VendorModel model) throws Exception {
		vendorMapper.updateVendor(model);
	}	
	public int deleteVendor(String vendorCd) throws Exception {
		VendorModel model = new VendorModel();
		model.setVendorCd(vendorCd);
		return vendorMapper.deleteVendor(model);
	}

	public void updateVendorPwdReset(VendorModel model) throws Exception {
		String tranBizNo = StringUtil.isNotEmpty(model.getBizNo()) ? model.getBizNo().replaceAll("-", "") : "";
		model.setPortalPw(DigestUtils.sha256Hex(tranBizNo));
		vendorMapper.updateVendorPwdReset(model);
	}	

	@Transactional
	public int updateVendorPwdResetAll() throws Exception {
		VendorCriteria defaultParam = new VendorCriteria();
		defaultParam.setUseFlag("Y");
		List<VendorModel> vendors = vendorMapper.getVendors(defaultParam);
		if (CollectionUtils.isNotEmpty(vendors)) {
			for (VendorModel vendor : vendors) {
				String tranBizNo = StringUtil.isNotEmpty(vendor.getBizNo()) ? vendor.getBizNo().replaceAll("-", "") : "";
				vendor.setPortalPw(DigestUtils.sha256Hex(tranBizNo));
				vendorMapper.updateVendorPwdReset(vendor);
			}
		}
		return 1;
	}	

    public List<VendorUserModel> getVendorUsers(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendorUsers(defaultParam);
    }
	@Transactional
	public int saveVendorUser(List<VendorUserModel> model) throws Exception {
		int result = 0;
		for (VendorUserModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				String tempKey = dom.getVendorUserCd();
				result += vendorMapper.insertVendorUser(dom);
				String key = dom.getVendorUserCd();
				uploadService.updateTaskKeyForTable(new UploadModel("VENDOR_USER_EDCATION", key, tempKey));
			} else if (dom.getEditFlag().equals("U")) {
				result += vendorMapper.updateVendorUser(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteVendorUser(List<VendorUserModel> model) throws Exception {
		int result = 0;
		for (VendorUserModel dom : model) {
			result += vendorMapper.deleteVendorUser(dom);
		}
		return result;
	}

    public List<VendorEvaluationItemModel> getVendorEvaluationItems(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendorEvaluationItems(defaultParam);
    }
	@Transactional
	public int saveVendorEvaluationItem(List<VendorEvaluationItemModel> model) throws Exception {
		int result = 0;
		for (VendorEvaluationItemModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += vendorMapper.insertVendorEvaluationItem(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += vendorMapper.updateVendorEvaluationItem(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteVendorEvaluationItem(List<VendorEvaluationItemModel> model) throws Exception {
		int result = 0;
		for (VendorEvaluationItemModel dom : model) {
			result += vendorMapper.deleteVendorEvaluationItem(dom);
		}
		return result;
	}
	

	// 평가
    public List<VendorEvaluationModel> getVendorEvaluations(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendorEvaluations(defaultParam);
    }
    public VendorEvaluationModel getVendorEvaluation(VendorCriteria defaultParam, String mdmVendorEvaluationId) throws Exception {
    	defaultParam.setMdmVendorEvaluationId(mdmVendorEvaluationId);
    	VendorEvaluationModel model = vendorMapper.getVendorEvaluation(defaultParam);
    	String[] _dates = new String[2];
    	_dates[0] = model.getEvaluationStartDate();
    	_dates[1] = model.getEvaluationEndDate();
    	model.setEvaluationPeriod(_dates);
    	return model;
    }
    public List<VendorEvaluationItemResultModel> getVendorEvaluationItemResults(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendorEvaluationItemResults(defaultParam);
    }
    public List<VendorEvaluationModel> getVendorEvaluationHistorys(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendorEvaluationHistorys(defaultParam);
    }
    public List<VendorEvaluationUserModel> getVendorEvaluationUsers(VendorCriteria defaultParam) throws Exception {
		return vendorMapper.getVendorEvaluationUsers(defaultParam);
    }
	@Transactional
	public void insertVendorEvaluation(VendorEvaluationSaveModel model) throws Exception {
		VendorEvaluationModel _data = model.getEvaluationData();
		vendorMapper.insertVendorEvaluation(_data);
		for (VendorEvaluationUserModel dom : model.getEvaluationUsers()) {
			dom.setMdmVendorEvaluationId(_data.getMdmVendorEvaluationId());
			vendorMapper.insertVendorEvaluationUser(dom);
		}
	}	
	@Transactional
	public void updateVendorEvaluation(VendorEvaluationSaveModel model) throws Exception {
		VendorEvaluationModel _data = model.getEvaluationData();
		vendorMapper.updateVendorEvaluation(_data);
		vendorMapper.deleteVendorEvaluationUser(_data.getMdmVendorEvaluationId());
		for (VendorEvaluationUserModel dom : model.getEvaluationUsers()) {
			vendorMapper.insertVendorEvaluationUser(dom);
		}
	}	
	@Transactional
	public int deleteVendorEvaluation(String mdmVendorEvaluationId) throws Exception {
		vendorMapper.deleteVendorEvaluationUser(mdmVendorEvaluationId);
		vendorMapper.deleteVendorEvaluationItemResultAll(mdmVendorEvaluationId);
		return vendorMapper.deleteVendorEvaluation(mdmVendorEvaluationId);
	}
	@Transactional
	public int saveVendorEvaluationUser(List<VendorEvaluationUserModel> model) throws Exception {
		int result = 0;
		vendorMapper.deleteVendorEvaluationUser(model.get(0).getMdmVendorEvaluationId());
		for (VendorEvaluationUserModel dom : model) {
			result += vendorMapper.insertVendorEvaluationUser(dom);
		}
		return result;
	}	
	@Transactional
	public int saveVendorEvaluationItemResult(VendorEvaluationSaveModel model) throws Exception {
		int result = 0;
		for (VendorEvaluationItemResultModel dom : model.getItemSaveData()) {
			if (dom.getEditFlag().equals("C")) {
				result += vendorMapper.insertVendorEvaluationItemResult(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += vendorMapper.updateVendorEvaluationItemResult(dom);
			}
		}
		vendorMapper.updateVendorEvaluationScore(model.getEvaluationData());
		return result;
	}	
	@Transactional
	public int deleteVendorEvaluationItemResult(List<VendorEvaluationItemResultModel> model) throws Exception {
		int result = 0;
		for (VendorEvaluationItemResultModel dom : model) {
			result += vendorMapper.deleteVendorEvaluationItemResult(dom);
		}
		return result;
	}
	
	// 파트너사이트 용
    public VendorModel getVendorInfo(VendorCriteria defaultParam, String VendorCd) throws Exception {
    	defaultParam.setVendorCd(VendorCd);
		return vendorMapper.getVendorInfo(defaultParam);
    }
}
