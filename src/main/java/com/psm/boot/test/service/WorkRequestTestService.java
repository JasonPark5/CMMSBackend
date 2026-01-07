package com.psm.boot.test.service;

import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.sys.model.ApprovalExistModel;
import com.psm.boot.test.controller.WorkRequestTestCriteria;
import com.psm.boot.test.mapper.WorkRequestTestMapper;
import com.psm.boot.test.model.WorkRequestDetailTestModel;
import com.psm.boot.test.model.WorkRequestEquipModel;
import com.psm.boot.test.model.WorkRequestListTestModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WorkRequestTestService {
    @Autowired
    private WorkRequestTestMapper workRequestTestMapper;
    @Autowired
    private ApprovalMapper approvalMapper;

    // 정비요청 목록 불러오기
    public List<WorkRequestListTestModel> getWorkRequests(WorkRequestTestCriteria defaultParam) throws Exception {
        return workRequestTestMapper.getWorkRequests(defaultParam);
    }

    // 정비요청 상세정보 불러오기
    public WorkRequestDetailTestModel getWorkRequest(String woRequestId, String lang) throws Exception {
        WorkRequestDetailTestModel woReqDetailTestModel = workRequestTestMapper.getWorkRequest(woRequestId, lang);
        woReqDetailTestModel.setEquipList(workRequestTestMapper.getRequestEquipList(woRequestId, lang));
        return woReqDetailTestModel;
    }

    // 정비요청 저장하기
    @Transactional
    public void insertWorkRequest(WorkRequestDetailTestModel model) throws Exception {
        workRequestTestMapper.insertWorkRequest(model);
        for (WorkRequestEquipModel equip : model.getEquipList()) {
            if (equip.getEditFlag().equals("C")) {
                equip.setWoRequestId(model.getWoRequestId());
                workRequestTestMapper.insertWoRequestEquipment(equip);
            }
        }
    }

    // 정비요청 수정하기
    @Transactional
    public void updateWorkRequest(WorkRequestDetailTestModel model) throws Exception {
        workRequestTestMapper.updateWorkRequest(model);
        for (WorkRequestEquipModel equip : model.getEquipList()) {
                equip.setWoRequestId(model.getWoRequestId());
            if ("C".equals(equip.getEditFlag())) {
                workRequestTestMapper.insertWoRequestEquipment(equip);
            } else if ("U".equals(equip.getEditFlag())) {
                workRequestTestMapper.updateWoRequestEquipment(equip);
            }
        }
        for (WorkRequestEquipModel delEquip : model.getEquipDeleteList()) {
            delEquip.setWoRequestId(model.getWoRequestId());
            workRequestTestMapper.deleteWoRequestEquipment(delEquip);
        }
    }
    // 정비요청 삭제하기
    @Transactional
    public int deleteWorkRequest(String woRequestId) throws Exception {
        WorkRequestDetailTestModel model = new WorkRequestDetailTestModel();
        model.setWoRequestId(woRequestId);

        ApprovalExistModel existModel = approvalMapper.getApprovalExist("APTC001007", woRequestId);
        if (existModel != null) {
            approvalMapper.deleteApprovalRequest(existModel.getSysApprovalRequestId());
            approvalMapper.deleteApprovalConnect(existModel.getSysApprovalRequestId());
            approvalMapper.deleteApprovalLine(existModel.getSysApprovalRequestId());
        }
        return workRequestTestMapper.deleteWorkRequest(model);
    }
}
