package com.psm.boot.psi.service;

import com.psm.boot.common.service.CommService;
import com.psm.boot.psi.controller.DiagramCriteria;
import com.psm.boot.psi.mapper.DiagramMapper;
import com.psm.boot.psi.model.DiagramKindModel;
import com.psm.boot.psi.model.DiagramModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiagramService {
	@Autowired
	private DiagramMapper diagramMapper;
	@Autowired
	private CommService commService;

    public List<DiagramModel> getDiagrams(DiagramCriteria defaultParam) throws Exception {
		return diagramMapper.getDiagrams(defaultParam);
    }
    public List<DiagramModel> getDiagramRevs(DiagramCriteria defaultParam) throws Exception {
		return diagramMapper.getDiagramRevs(defaultParam);
    }

    public List<DiagramKindModel> getDiagramKinds(DiagramCriteria defaultParam) throws Exception {
		return diagramMapper.getDiagramKinds(defaultParam);
    }
    public DiagramModel getDiagram(DiagramCriteria defaultParam, String psiDiagramId) throws Exception {
    	defaultParam.setPsiDiagramId(psiDiagramId);
		return diagramMapper.getDiagram(defaultParam);
    }
	public void insertDiagram(DiagramModel model) throws Exception {
		if (model.getSysRevision() == 1) {
			model.setRevisionNum(commService.getRevisoinNum(""));
		}
		diagramMapper.insertDiagram(model);
	}	
	public void updateDiagram(DiagramModel model) throws Exception {
		diagramMapper.updateDiagram(model);
	}	
	public int deleteDiagram(String psiDiagramId) throws Exception {
		DiagramCriteria model = new DiagramCriteria();
		model.setPsiDiagramId(psiDiagramId);
		return diagramMapper.deleteDiagram(model);
	}
}
