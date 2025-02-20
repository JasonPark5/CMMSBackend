package com.psm.boot.base.devtool.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.builder.ToStringBuilder;

@Data
@EqualsAndHashCode(callSuper=false)
public class GeneratorTableIndexModel {
	private String num;
	private String tableName;
	
	private String indexName;

	private String columnName;

	@Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}