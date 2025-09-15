package com.psm.boot.psi.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;

@Data
public class DiagramCriteria extends ParamModel {
    public String plantCd;
    public String processCd;
    public String deptCd;
    public String deptName;
    public String processName;
    public String diagramTitle;
    public String diagramClassCd;
    public String psiDiagramId;
    public String useFlag;
    public String deleteFlag;
    public String groupId;
}
