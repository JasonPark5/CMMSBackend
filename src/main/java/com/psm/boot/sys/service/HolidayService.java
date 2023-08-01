package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.HolidayCriteria;
import com.psm.boot.sys.mapper.HolidayMapper;
import com.psm.boot.sys.model.HolidayModel;

@Service
@Transactional
public class HolidayService {
	@Autowired
	private HolidayMapper holidayMapper;

    public List<HolidayModel> getHolidays(HolidayCriteria defaultParam) throws Exception {
		return holidayMapper.getHolidays(defaultParam);
    }      
	public int saveHoliday(List<HolidayModel> model) throws Exception {
		int result = 0;
		for (HolidayModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += holidayMapper.insertHoliday(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += holidayMapper.updateHoliday(dom);
			}
		}
		return result;
	}		
	public int deleteHoliday(List<HolidayModel> model) throws Exception {
		int result = 0;
		for (HolidayModel dom : model) {
			result += holidayMapper.deleteHoliday(dom);
		}
		return result;
	}
}