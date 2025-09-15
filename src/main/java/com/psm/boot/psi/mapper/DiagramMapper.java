package com.psm.boot.psi.mapper;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.psi.controller.DiagramCriteria;
import com.psm.boot.psi.model.DiagramKindModel;
import com.psm.boot.psi.model.DiagramModel;

import java.util.List;

@DefaultConnMapper
public interface DiagramMapper {
	List<DiagramModel> getDiagrams(DiagramCriteria defaultParam) throws Exception;
	List<DiagramModel> getDiagramRevs(DiagramCriteria defaultParam) throws Exception;
	List<DiagramKindModel> getDiagramKinds(DiagramCriteria defaultParam) throws Exception;
	DiagramModel getDiagram(DiagramCriteria defaultParam) throws Exception;
	int insertDiagram(DiagramModel model) throws Exception;
	int updateDiagram(DiagramModel model) throws Exception;
	int deleteDiagram(DiagramCriteria defaultParam) throws Exception;
}
