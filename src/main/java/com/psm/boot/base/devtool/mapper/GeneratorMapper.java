package com.psm.boot.base.devtool.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.base.devtool.model.GeneratorTableIndexModel;
import com.psm.boot.base.devtool.model.GeneratorTableInfoModel;
import com.psm.boot.base.devtool.model.GeneratorTableListModel;

@DefaultConnMapper
public interface GeneratorMapper {
	List<GeneratorTableListModel> selectDbTables(@Param("databasename") String databasename, @Param("tableId") String tableId);
	List<GeneratorTableInfoModel> selectDbTable(@Param("databasename") String databasename, @Param("tablename") String tablename);
	List<GeneratorTableInfoModel> selectDbTableInfo(@Param("databasename") String databasename, @Param("tablename") String tablename);
	List<GeneratorTableIndexModel> selectDbTableIndex(@Param("databasename") String databasename);
}