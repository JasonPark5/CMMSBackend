package com.psm.boot.base.devtool.model;

import org.apache.commons.lang3.builder.ToStringBuilder;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class GeneratorTableInfoModel {
	private String oricolname;
	
	private String colname;

	private String datastr;

	private String oridatastr;

	private String comments;

	private String contactlinks;

	private String pkey;

	@Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}