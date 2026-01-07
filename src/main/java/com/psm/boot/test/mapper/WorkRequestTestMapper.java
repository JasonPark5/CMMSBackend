package com.psm.boot.test.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.test.controller.WorkRequestTestCriteria;
import com.psm.boot.test.model.WorkRequestDetailTestModel;
import com.psm.boot.test.model.WorkRequestEquipModel;
import com.psm.boot.test.model.WorkRequestListTestModel;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@DefaultConnMapper
public interface WorkRequestTestMapper {
    List<WorkRequestListTestModel> getWorkRequests(WorkRequestTestCriteria defaultParam) throws Exception;
    WorkRequestDetailTestModel getWorkRequest(@Param("woRequestId") String woRequestId,
                                              @Param("lang") String lang) throws Exception;
    List<WorkRequestEquipModel> getRequestEquipList(@Param("woRequestId") String woRequestId,
                                                    @Param("lang") String lang) throws Exception;
    void insertWorkRequest(WorkRequestDetailTestModel model) throws Exception;
    void insertWoRequestEquipment(WorkRequestEquipModel equip) throws Exception;
    void updateWorkRequest(WorkRequestDetailTestModel model) throws Exception;
    void updateWoRequestEquipment(WorkRequestEquipModel equip) throws Exception;
    int deleteWorkRequest(WorkRequestDetailTestModel model) throws Exception;
    void deleteWoRequestEquipment(WorkRequestEquipModel delEquip) throws Exception;
}
