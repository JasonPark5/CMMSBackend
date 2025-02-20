package com.psm.boot.base.devtool.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.builder.ToStringBuilder;

@Data
@EqualsAndHashCode(callSuper=false)
public class GeneratorTableInfoModel {
	private String num;
	private String oricolname;
	
	private String colname;

	private String datastr;

	private String datastr2;

	private String oridatastr;
	
	private String columnType;
	
	private String isNullable;
	
	private String columnDefault;

	private String comments;

	private String contactlinks;

	private String pkey;

	@Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}