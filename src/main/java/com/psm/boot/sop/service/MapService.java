package com.psm.boot.sop.service;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sop.controller.MapCriteria;
import com.psm.boot.sop.mapper.MapMapper;
import com.psm.boot.sop.model.MapModel;
import com.psm.boot.sop.model.MapProcessModel;

@Service
public class MapService {
	@Autowired
	private MapMapper mapMapper;

    public List<MapModel> getMaps(MapCriteria defaultParam) throws Exception {
		return mapMapper.getMaps(defaultParam);
    }
    
    public MapModel getMap(MapCriteria defaultParam, String sopMapId) throws Exception {
    	defaultParam.setSopMapId(sopMapId);
    	MapModel map = mapMapper.getMap(defaultParam);
    	map.setMapProcesses(mapMapper.getMapProcesses(defaultParam));
    	return map;
    }
    
    @Transactional
    public String insertMap(MapModel mapModel) throws Exception {
		mapMapper.insertMap(mapModel);
    	if (CollectionUtils.isNotEmpty(mapModel.getMapProcesses())) {
    		for (MapProcessModel mapProcess : mapModel.getMapProcesses()) {
				// 지도 등록
				mapProcess.setSopMapId(mapModel.getSopMapId());
				mapMapper.insertMapProcess(mapProcess);
    		}
    	}
    	return mapModel.getSopMapId();
    }

	@Transactional
	public String updateMap(MapModel mapModel) throws Exception {
		mapMapper.updateMap(mapModel);
		
    	if (CollectionUtils.isNotEmpty(mapModel.getMapProcesses())) {
    		for (MapProcessModel mapProcess : mapModel.getMapProcesses()) {
    			if ("U".equals(mapProcess.getEditFlag())) {
    				// 지도 수정
    				mapMapper.updateMapProcess(mapProcess);
    			} else if ("C".equals(mapProcess.getEditFlag())) {
    				// 지도 등록
    				mapProcess.setSopMapId(mapModel.getSopMapId());
    				mapMapper.insertMapProcess(mapProcess);
    			}
    		}
    	}
    	if (CollectionUtils.isNotEmpty(mapModel.getDeleteMapProcesses())) {
    		for (MapProcessModel mapProcess : mapModel.getDeleteMapProcesses()) {
				mapMapper.deleteMapProcess(mapProcess.getSopMapProcessId());
    		}
    	}
    	return mapModel.getSopMapId();
	}

    public MapModel getMapRecent(MapCriteria defaultParam) throws Exception {
		return mapMapper.getMapRecent(defaultParam);
    }

}
