package com.psm.boot.mdm.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.mdm.controller.ToolCriteria;
import com.psm.boot.mdm.model.ToolModel;

import java.util.List;

@DefaultConnMapper
public interface ToolMapper {
	List<ToolModel> getTools(ToolCriteria defaultParam) throws Exception;
	ToolModel getTool(ToolCriteria defaultParam) throws Exception;
	int getToolExist(ToolModel model) throws Exception;
	int insertTool(ToolModel model) throws Exception;
	int updateTool(ToolModel model) throws Exception;
	int deleteTool(ToolModel model) throws Exception;
}
