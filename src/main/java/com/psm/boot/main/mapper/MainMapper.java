package com.psm.boot.main.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.main.controller.MainCriteria;
import com.psm.boot.main.controller.MainMobileCriteria;
import com.psm.boot.main.model.MainMobileModel;
import com.psm.boot.main.model.MainMobileNoticeModel;
import com.psm.boot.main.model.MainWoPmModel;

import java.util.List;

@DefaultConnMapper
public interface MainMapper {
    MainMobileModel getMobileCount(MainMobileCriteria defaultParam) throws Exception;
   	List<MainMobileNoticeModel> getMobileNoticeList(MainMobileCriteria defaultParam) throws Exception;
    MainWoPmModel getMainWo(MainCriteria defaultParam) throws Exception;
    MainWoPmModel getMainPm(MainCriteria defaultParam) throws Exception;

}
