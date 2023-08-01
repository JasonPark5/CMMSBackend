package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.HolidayCriteria;
import com.psm.boot.sys.model.HolidayModel;

@DefaultConnMapper
public interface HolidayMapper {
	List<HolidayModel> getHolidays(HolidayCriteria defaultParam) throws Exception;
	int insertHoliday(HolidayModel codemst) throws Exception;
	int updateHoliday(HolidayModel codemst) throws Exception;
	int deleteHoliday(HolidayModel codemst) throws Exception;
}