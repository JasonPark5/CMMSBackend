package com.psm.boot.base.devtool.model;

import org.apache.commons.lang3.builder.ToStringBuilder;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class GeneratorTableListModel {
	private String tableName;

	private String tableId;

	@Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }
}