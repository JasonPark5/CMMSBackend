package com.psm.boot.mdm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.mdm.model.SwsEquipmentModel;
import com.psm.boot.mdm.model.SwsLocationModel;
import com.psm.boot.mdm.model.SwsMaterialModel;
import com.psm.boot.mdm.model.SwsModel;
import com.psm.boot.mdm.model.SwsServiceModel;
import com.psm.boot.mdm.model.SwsStepModel;
import com.psm.boot.mdm.model.SwsToolModel;
import com.psm.boot.mdm.model.SwsWorkerModel;
import com.psm.boot.mdm.service.SwsService;

@RestController
@RequestMapping("/api/mdm/sws")
public class SwsController {
	@Autowired
	private SwsService swsService;
	/**
	 * 안전작업표준 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/swss")
	public ResponseEntity<List<SwsModel>> getSwss(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwss(defaultParam));
	}
    @GetMapping(value = "/sws/revs")
	public ResponseEntity<List<SwsModel>> getSwsRevs(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsRevs(defaultParam));
	}    
    /**
     * 안전작업표준 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/sws")
    public ResponseEntity<SwsModel> getSws(@ModelAttribute SwsCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(swsService.getSws(defaultParam));
    }
	/**
	 * 안전작업표준 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/sws")
	public ResponseEntity<SwsModel> insertSws(@RequestBody SwsModel model) throws Exception {
    	swsService.insertSws(model);
		return ResponseEntity.ok(model);
	}	
	/**
	 * 안전작업표준 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/sws")
	public ResponseEntity<SwsModel> updateSws(@RequestBody SwsModel model) throws Exception {
    	swsService.updateSws(model);
		return ResponseEntity.ok(model);
	}	
	/**
	 * 안전작업표준 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/sws/{mdmSwsId}")
	public ResponseEntity<Integer> deleteSws(@PathVariable String mdmSwsId) throws Exception {
		return ResponseEntity.ok(swsService.deleteSws(mdmSwsId));
	}
	
	/**
	 * 안전작업표준 작업단계 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/steps")
	public ResponseEntity<List<SwsStepModel>> getSwsSteps(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsSteps(defaultParam));
	}
	/**
	 * 안전작업표준 작업단계 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/step")
	public ResponseEntity<Integer> saveSwpStep(@RequestBody List<SwsStepModel> model) throws Exception {
		return ResponseEntity.ok(swsService.saveSwpStep(model));
	}
	/**
	 * 안전작업표준 작업단계 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/step")
	public ResponseEntity<Integer> deleteSwsStep(@RequestBody List<SwsStepModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsStep(model));
	}

	/**
	 * 안전작업표준 설비 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/equips")
	public ResponseEntity<List<SwsEquipmentModel>> getSwsEquipments(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsEquipments(defaultParam));
	}
	/**
	 * 안전작업표준 설비 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/equip")
	public ResponseEntity<Integer> insertSwsEquipment(@RequestBody List<SwsEquipmentModel> model) throws Exception {
		return ResponseEntity.ok(swsService.insertSwsEquipment(model));
	}
	/**
	 * 안전작업표준 설비 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/equip")
	public ResponseEntity<Integer> deleteSwsEquipment(@RequestBody List<SwsEquipmentModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsEquipment(model));
	}

	/**
	 * 안전작업표준 장소 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/locs")
	public ResponseEntity<List<SwsLocationModel>> getSwsLocations(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsLocations(defaultParam));
	}
	/**
	 * 안전작업표준 장소 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/loc")
	public ResponseEntity<Integer> insertSwsLocation(@RequestBody List<SwsLocationModel> model) throws Exception {
		return ResponseEntity.ok(swsService.insertSwsLocation(model));
	}
	/**
	 * 안전작업표준 장소 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/loc")
	public ResponseEntity<Integer> deleteSwsLocation(@RequestBody List<SwsLocationModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsLocation(model));
	}

	/**
	 * 안전작업표준 작업자재 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/materials")
	public ResponseEntity<List<SwsMaterialModel>> getSwsMaterials(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsMaterials(defaultParam));
	}
	/**
	 * 안전작업표준 작업자재 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/material")
	public ResponseEntity<Integer> saveSwsMaterial(@RequestBody List<SwsMaterialModel> model) throws Exception {
		return ResponseEntity.ok(swsService.saveSwsMaterial(model));
	}
	/**
	 * 안전작업표준 작업자재 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/material")
	public ResponseEntity<Integer> deleteSwsMaterial(@RequestBody List<SwsMaterialModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsMaterial(model));
	}

	/**
	 * 안전작업표준 용역서비스 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/services")
	public ResponseEntity<List<SwsServiceModel>> getSwsServices(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsServices(defaultParam));
	}
	/**
	 * 안전작업표준 용역서비스 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/service")
	public ResponseEntity<Integer> saveSwsService(@RequestBody List<SwsServiceModel> model) throws Exception {
		return ResponseEntity.ok(swsService.saveSwsService(model));
	}
	/**
	 * 안전작업표준 용역서비스 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/service")
	public ResponseEntity<Integer> deleteSwsService(@RequestBody List<SwsServiceModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsService(model));
	}

	/**
	 * 안전작업표준 공구 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/tools")
	public ResponseEntity<List<SwsToolModel>> getSwsTools(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsTools(defaultParam));
	}
	/**
	 * 안전작업표준 공구 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/tool")
	public ResponseEntity<Integer> saveSwsTool(@RequestBody List<SwsToolModel> model) throws Exception {
		return ResponseEntity.ok(swsService.saveSwsTool(model));
	}
	/**
	 * 안전작업표준 공구 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/tool")
	public ResponseEntity<Integer> deleteSwsTool(@RequestBody List<SwsToolModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsTool(model));
	}

	/**
	 * 안전작업표준 작업자 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/workers")
	public ResponseEntity<List<SwsWorkerModel>> getSwsWorkers(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsWorkers(defaultParam));
	}
	/**
	 * 안전작업표준 작업자 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/worker")
	public ResponseEntity<Integer> saveSwsWorker(@RequestBody List<SwsWorkerModel> model) throws Exception {
		return ResponseEntity.ok(swsService.saveSwsWorker(model));
	}
	/**
	 * 안전작업표준 작업자 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/worker")
	public ResponseEntity<Integer> deleteSwsWorker(@RequestBody List<SwsWorkerModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsWorker(model));
	}
}
