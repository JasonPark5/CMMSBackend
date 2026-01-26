package com.psm.boot.base.devtool.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = false)
@Data
public class GeneratorCriteria extends ParamModel {
	public String tableId;
}
