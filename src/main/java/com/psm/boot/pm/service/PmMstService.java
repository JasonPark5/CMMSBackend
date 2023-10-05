package com.psm.boot.pm.service;

import java.util.List;

import com.psm.boot.pm.model.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.mapper.PmMstMapper;

@Service
public class PmMstService {
	@Autowired
	private PmMstMapper pmMstMapper;
	
    public List<PmMstModel> getPmMsts(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.getPmMsts(defaultParam);
    }
    public PmCalendarModel getPmMstsCalendar(PmMstCriteria defaultParam) throws Exception {
		PmCalendarModel model = new PmCalendarModel();
		model.setCalendarList(pmMstMapper.getPmMstsCalendar(defaultParam));
		model.setWorkOrderList(pmMstMapper.getPmWorkOrderCalendar(defaultParam));
		return model;
    }
    public PmMstModel getPmMst(PmMstCriteria defaultParam) throws Exception {
    	PmMstModel model = pmMstMapper.getPmMst(defaultParam);
		model.setWorkList(pmMstMapper.getPmWorks(defaultParam));
    	return model;
    }
	@Transactional
	public String insertPmMst(PmMstModel model) throws Exception {
		pmMstMapper.insertPmMst(model);
		this.subSave(model);
		return model.getPmMstId();
	}	
	@Transactional
	public String updatePmMst(PmMstModel model) throws Exception {
		pmMstMapper.updatePmMst(model);
		this.subSave(model);
		return model.getPmMstId();
	}	
	@Transactional
	public int deletePmMst(String pmMstId) throws Exception {
		return pmMstMapper.deletePmMst(pmMstId);
	}

	public void subSave(PmMstModel model) throws Exception {
		if (CollectionUtils.isNotEmpty(model.getWorkList())) {
			for (PmMstWorkModel workModel : model.getWorkList()) {
				if ("C".equals(workModel.getEditFlag())) {
					workModel.setPmMstId(model.getPmMstId());
					pmMstMapper.insertPmWork(workModel);
				} else if ("U".equals(workModel.getEditFlag())) {
					pmMstMapper.updatePmWork(workModel);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(model.getDeleteWorkList())) {
			for (PmMstWorkModel workModel : model.getDeleteWorkList()) {
				pmMstMapper.deletePmWork(workModel.getPmMstWorkId());
			}
		}
	}

	public List<PmRecommCheckModel> recommPmCheck(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.recommPmCheck(defaultParam);
	}

	public List<PmRecommDailyModel> recommPmDaily(PmMstCriteria defaultParam) throws Exception {
		return pmMstMapper.recommPmDaily(defaultParam);
	}
//	public List<PmMstWorkModel> getPmActivities(PmMstCriteria defaultParam) throws Exception {
//		return pmMstMapper.getPmActivities(defaultParam);
//	 }
//	@Transactional
//	public Integer savePmActivity(List<PmMstWorkModel> models) throws Exception {
//		if (CollectionUtils.isNotEmpty(models)) {
//			for (PmMstWorkModel activityModel : models) {
//				if ("C".equals(activityModel.getEditFlag())) {
//					pmMstMapper.insertPmActivity(activityModel);
//				} else if ("U".equals(activityModel.getEditFlag())) {
//					pmMstMapper.updatePmActivity(activityModel);
//				}
//			}
//		}
//		return 1;
//	}
//	@Transactional
//	public int deletePmActivities(List<PmMstWorkModel> models) throws Exception {
//		if (CollectionUtils.isNotEmpty(models)) {
//			for (PmMstWorkModel activityModel : models) {
//				pmMstMapper.deletePmActivity(activityModel.getPmMstActivityId());
//			}
//		}
//		return 1;
//	}
}
