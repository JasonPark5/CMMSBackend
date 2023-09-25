package com.psm.boot.mdm.service;

import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.UploadService;
import com.psm.boot.mdm.controller.ToolCriteria;
import com.psm.boot.mdm.mapper.ToolMapper;
import com.psm.boot.mdm.model.ToolModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ToolService {
	@Autowired
	private ToolMapper toolMapper;
	@Autowired
	private UploadService uploadService;

    public List<ToolModel> getTools(ToolCriteria defaultParam) throws Exception {
		return toolMapper.getTools(defaultParam);
    }
    public ToolModel getTool(ToolCriteria defaultParam) throws Exception {
		return toolMapper.getTool(defaultParam);
    }
	@Transactional
	public int saveTool(List<ToolModel> model) throws Exception {
		int result = 0;
		for (ToolModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				String tempKey = dom.getToolId();
				result += toolMapper.insertTool(dom);
				String key = dom.getToolId();
				uploadService.updateTaskKeyForTable(new UploadModel("TOOL_PICTURE", key, tempKey));
			} else if (dom.getEditFlag().equals("U")) {
				result += toolMapper.updateTool(dom);
			}
		}
		return result;
	}	
	@Transactional
	public int deleteTool(List<ToolModel> model) throws Exception {
		int result = 0;
		for (ToolModel dom : model) {
			result += toolMapper.deleteTool(dom);
		}
		return result;
	}
}
