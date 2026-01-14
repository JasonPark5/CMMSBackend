package com.psm.boot.test.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.test.controller.WorkRequestTestCriteria;
import com.psm.boot.test.model.WorkRequestDetailTestModel;
import com.psm.boot.test.model.WorkRequestEquipTestModel;
import com.psm.boot.test.model.WorkRequestListTestModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface WorkRequestTestMapper {
    List<WorkRequestListTestModel> getWorkRequests(WorkRequestTestCriteria defaultParam) throws Exception;
    WorkRequestDetailTestModel getWorkRequest(@Param("woRequestId") String woRequestId,
                                              @Param("lang") String lang) throws Exception;
    List<WorkRequestEquipTestModel> getRequestEquipList(@Param("woRequestId") String woRequestId) throws Exception;
    void insertWorkRequest(WorkRequestDetailTestModel model) throws Exception;
    void insertWoRequestEquipment(WorkRequestEquipTestModel equip) throws Exception;
    void updateWorkRequest(WorkRequestDetailTestModel model) throws Exception;
    void updateWorkRequestStep(WorkRequestDetailTestModel model);
    void updateWoRequestEquipment(WorkRequestEquipTestModel equip) throws Exception;
    void updateWorkRequestRetrieveStep(WorkRequestDetailTestModel step4);
    int deleteWorkRequest(WorkRequestDetailTestModel model) throws Exception;
    void deleteWoRequestEquipment(WorkRequestEquipTestModel delEquip) throws Exception;
}
