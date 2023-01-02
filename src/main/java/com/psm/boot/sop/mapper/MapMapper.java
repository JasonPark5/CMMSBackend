package com.psm.boot.sop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sop.controller.MapCriteria;
import com.psm.boot.sop.model.MapModel;
import com.psm.boot.sop.model.MapProcessModel;

@DefaultConnMapper
public interface MapMapper {
	// 지도
	List<MapModel> getMaps(MapCriteria defaultParam) throws Exception;
	MapModel getMap(MapCriteria defaultParam) throws Exception;
	int insertMap(MapModel mapModel) throws Exception;
	int updateMap(MapModel mapModel) throws Exception;
	MapModel getMapRecent(MapCriteria defaultParam) throws Exception;
	// 지도별 공정
	List<MapProcessModel> getMapProcesses(MapCriteria defaultParam) throws Exception;
	int insertMapProcess(MapProcessModel mapModel) throws Exception;
	int updateMapProcess(MapProcessModel mapModel) throws Exception;
	int deleteMapProcess(@Param("sopMapProcessId") String sopMapProcessId) throws Exception;
}
