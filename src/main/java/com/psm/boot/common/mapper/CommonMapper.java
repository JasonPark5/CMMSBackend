package com.psm.boot.common.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.common.controller.CommCriteria;
import com.psm.boot.common.model.TaskModel;
import com.psm.boot.common.model.WeeksModel;

@DefaultConnMapper
public interface CommonMapper {
	List<WeeksModel> getWeeks(CommCriteria defaultParam);
	List<TaskModel> getTasks(CommCriteria defaultParam);
}
