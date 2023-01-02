package com.psm.boot.sop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sop.model.MapModel;
import com.psm.boot.sop.service.MapService;

@RestController
@RequestMapping("/api/sop/swp")
public class MapController {
	@Autowired
	private MapService mapService;
	
	/**
	 * 지도 목록
	 * @param MapCriteria
	 * @return
	 */
    @GetMapping(value = "/maps")
	public ResponseEntity<List<MapModel>> getMaps(@ModelAttribute MapCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(mapService.getMaps(defaultParam));
	}
    
    /**
     * 지도 상세
     * @param MapCriteria
     * @return
     */
    @GetMapping(value = "/map/{sopMapId}")
    public ResponseEntity<MapModel> getMap(@ModelAttribute MapCriteria defaultParam, @PathVariable String sopMapId) throws Exception {
    	return ResponseEntity.ok().body(mapService.getMap(defaultParam, sopMapId));
    }
    
    /**
     * 지도 저장
     * @param List<MapModel>
     * @return
     */
    @PostMapping(value="/map")
    public ResponseEntity<String> insertMap(@RequestBody MapModel mapModel) throws Exception {
    	return ResponseEntity.ok(mapService.insertMap(mapModel));
    }
	
	/**
	 * 지도 저장
	 * @param List<MapModel>
	 * @return
	 */
	@PutMapping(value="/map")
	public ResponseEntity<String> updateMap(@RequestBody MapModel mapModel) throws Exception {
		return ResponseEntity.ok(mapService.updateMap(mapModel));
	}
	
	/**
	 * 지도 사업장 최신 데이터
	 * @param MapCriteria
	 * @return
	 */
    @GetMapping(value = "/map/recent")
	public ResponseEntity<MapModel> getMapRecent(@ModelAttribute MapCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(mapService.getMapRecent(defaultParam));
	}

}
