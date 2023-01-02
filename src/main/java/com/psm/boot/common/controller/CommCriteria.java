package com.psm.boot.common.controller;

import com.psm.boot.base.model.ParamModel;

import lombok.Data;

@Data
public class CommCriteria extends ParamModel {
    public String revisionNum;
    public String year;
    public String userId;

    public CommCriteria() {
    }
    public CommCriteria(String year) {
    	super();
    	this.year = year;
    }
}
