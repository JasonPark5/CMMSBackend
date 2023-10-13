package com.psm.boot.mdm.controller;

import java.util.List;

import com.psm.boot.mdm.model.*;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.model.WorkOrderPlanModel;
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
	  * 정비오더 정보
	  * @param
	  * @return
	  */
	 @GetMapping(value = "/sws/copy")
	 public ResponseEntity<SwsModel> getSwsCopy(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsCopy(defaultParam));
	 }
	/**
	 * 안전작업표준 저장
	 * @param
	 * @return
	 */
    @PostMapping(value="/sws/copy")
	public ResponseEntity<SwsModel> copySws(@RequestBody SwsModel model) throws Exception {
    	swsService.copySws(model);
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
	 * 안전작업표준 작업계획 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/works")
	public ResponseEntity<List<SwsWorkModel>> getSwsWorks(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsWorks(defaultParam));
	}
	/**
	 * 안전작업표준 작업계획 목록
	 * @param
	 * @return
	 */
    @GetMapping(value = "/work")
	public ResponseEntity<SwsWorkModel> getSwsWork(@ModelAttribute SwsCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(swsService.getSwsWork(defaultParam));
	}
	/**
	 * 안전작업표준 작업계획 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/work")
	public ResponseEntity<String> insertSwpWork(@RequestBody SwsWorkModel model) throws Exception {
		return ResponseEntity.ok(swsService.insertSwpWork(model));
	}
	/**
	 * 안전작업표준 작업계획 저장
	 * @param
	 * @return
	 */
	@PutMapping(value="/work")
	public ResponseEntity<String> updateSwpWork(@RequestBody SwsWorkModel model) throws Exception {
		return ResponseEntity.ok(swsService.updateSwpWork(model));
	}
	/**
	 * 안전작업표준 작업계획 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/work/{mdmSwsWorkId}")
	public ResponseEntity<Integer> deleteSwsWork(@PathVariable("mdmSwsWorkId") String mdmSwsWorkId) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsWork(mdmSwsWorkId));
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
//	/**
//	 * 안전작업표준 비용정산 저장
//	 * @param
//	 * @return
//	 */
//	@PostMapping(value="/equip")
//	public ResponseEntity<Integer> insertSwsCost(@RequestBody List<SwsCostModel> model) throws Exception {
//		return ResponseEntity.ok(swsService.insertSwsCost(model));
//	}

	/**
	 * 안전작업표준 비용정산 삭제
	 * @param
	 * @return
	 */
	@DeleteMapping(value="/cost")
	public ResponseEntity<Integer> deleteSwsCost(@RequestBody List<SwsCostModel> model) throws Exception {
		return ResponseEntity.ok(swsService.deleteSwsCost(model));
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
