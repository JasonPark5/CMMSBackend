package com.psm.boot.sts.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.sts.controller.StatisticalCriteria;
import com.psm.boot.sts.model.CheckStatusModel;

import java.util.List;

@DefaultConnMapper
public interface StatisticalMapper {

    List<CheckStatusModel> getCheckStatus(StatisticalCriteria defaultParam) throws Exception;
}
