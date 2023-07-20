package com.psm.boot.sts.service;

import com.psm.boot.pm.controller.PmMstCriteria;
import com.psm.boot.pm.mapper.PmMstMapper;
import com.psm.boot.pm.model.PmMstModel;
import com.psm.boot.sts.controller.StatisticalCriteria;
import com.psm.boot.sts.mapper.StatisticalMapper;
import com.psm.boot.sts.model.CheckStatusModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticalService {
    @Autowired
   	private StatisticalMapper statisticalMapper;

    public List<CheckStatusModel> getCheckStatus(StatisticalCriteria defaultParam) throws Exception {
    		return statisticalMapper.getCheckStatus(defaultParam);
        }
}
