package com.psm.boot.base.devtool.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class GeneratorModel {
	private String resultStr;

    public GeneratorModel() {
    }

    public GeneratorModel(String resultStr) {
        this.resultStr = resultStr;
    }
}