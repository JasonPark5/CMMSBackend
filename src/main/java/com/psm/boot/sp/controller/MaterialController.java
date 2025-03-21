package com.psm.boot.sp.controller;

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

import com.psm.boot.sp.model.MaterialConductItemModel;
import com.psm.boot.sp.model.MaterialConductModel;
import com.psm.boot.sp.model.MaterialInModel;
import com.psm.boot.sp.model.MaterialInOutMode;
import com.psm.boot.sp.model.MaterialModel;
import com.psm.boot.sp.model.MaterialOutModel;
import com.psm.boot.mdm.model.EquipmentModel;
import com.psm.boot.sp.service.MaterialService;

@RestController
@RequestMapping("/api/sp")
public class MaterialController {
	@Autowired
	private MaterialService materialService;
	
	/**
	 * 자재마스터 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/materials")
	public ResponseEntity<List<MaterialModel>> getMaterials(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterials(defaultParam));
	}
    
    /**
     * 자재마스터 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/material")
    public ResponseEntity<MaterialModel> getMaterial(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(materialService.getMaterial(defaultParam));
    }
	
	/**
	 * 자재마스터 저장
	 * @param DeptModel
	 * @return
	 */
    @PostMapping(value="/material")
	public ResponseEntity<MaterialModel> insertMaterial(@RequestBody MaterialModel model) throws Exception {
    	materialService.insertMaterial(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 자재마스터 수정
	 * @param DeptModel
	 * @return
	 */
    @PutMapping(value="/material")
	public ResponseEntity<MaterialModel> updateMaterial(@RequestBody MaterialModel model) throws Exception {
    	materialService.updateMaterial(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 자재마스터 삭제
	 * @param DeptModel
	 * @return
	 */
    @DeleteMapping(value="/material/{materialCd}")
	public ResponseEntity<Integer> deleteMaterial(@PathVariable String materialCd) throws Exception {
		return ResponseEntity.ok(materialService.deleteMaterial(materialCd));
	}
	
	/**
	 * 자재마스터 입고 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/material/ins")
	public ResponseEntity<List<MaterialInModel>> getMaterialIns(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialIns(defaultParam));
	}
	/**
	 * 자재마스터 입고 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/material/in")
	public ResponseEntity<Integer> saveMaterialIn(@RequestBody List<MaterialInModel> model) throws Exception {
		return ResponseEntity.ok(materialService.saveMaterialIn(model));
	}
	/**
	 * 자재마스터 입고 삭제
	 * @param SopModel
	 * @return
	 */
	@DeleteMapping(value="/material/in")
	public ResponseEntity<Integer> deleteMaterialIn(@RequestBody List<MaterialInModel> model) throws Exception {
		return ResponseEntity.ok(materialService.deleteMaterialIn(model));
	}
	
	/**
	 * 설비별 자재 출고 이력
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/material/outs/status")
	public ResponseEntity<List<MaterialOutModel>> getMaterialOutsStatus(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialOutsStatus(defaultParam));
	}
	/**
	 * 자재마스터 출고 목록(w/o)
	 * @param
	 * @return
	 */
    @GetMapping(value = "/material/outs")
	public ResponseEntity<List<MaterialOutModel>> getMaterialOuts(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialOuts(defaultParam));
	}

	/**
	 * 자재마스터 출고 목록 (직접추가)
	 * @param
	 * @return
	 */
    @GetMapping(value = "/material/outs/input")
	public ResponseEntity<List<MaterialOutModel>> getMaterialOutsInput(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialOutsInput(defaultParam));
	}
	
	/**
	 * 자재마스터 출고 저장
	 * @param DeptModel
	 * @return
	 */
    @PostMapping(value="/material/out")
	public ResponseEntity<Integer> saveMaterialOut(@RequestBody List<MaterialOutModel> model) throws Exception {
		return ResponseEntity.ok(materialService.saveMaterialOut(model));
	}
	
	/**
	 * 자재마스터 출고 삭제
	 * @param DeptModel
	 * @return
	 */
    @DeleteMapping(value="/material/out/{materialOutCd}")
	public ResponseEntity<Integer> deleteMaterialOut(@PathVariable String materialOutCd) throws Exception {
		return ResponseEntity.ok(materialService.deleteMaterialOut(materialOutCd));
	}
	
	/**
	 * 자재마스터 실사이력 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/material/conducthis")
	public ResponseEntity<List<MaterialConductItemModel>> getMaterialConductItemsHis(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialConductItemsHis(defaultParam));
	}
	
	/**
	 * 자재마스터 입출고 이력 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/material/inouthis")
	public ResponseEntity<List<MaterialInOutMode>> getMaterialInOuts(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialInOuts(defaultParam));
	}

	
	/**
	 * 자재마스터 실사 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/material/conducts")
	public ResponseEntity<List<MaterialConductModel>> getMaterialConducts(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(materialService.getMaterialConducts(defaultParam));
	}
    
    /**
     * 자재마스터 실사 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/material/conduct")
    public ResponseEntity<MaterialConductModel> getMaterialConduct(@ModelAttribute MaterialCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(materialService.getMaterialConduct(defaultParam));
    }
	
	/**
	 * 자재마스터 실사 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/material/conduct")
	public ResponseEntity<MaterialConductModel> insertMaterialConduct(@RequestBody MaterialConductModel model) throws Exception {
    	materialService.insertMaterialConduct(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 자재마스터 실사 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/material/conduct")
	public ResponseEntity<MaterialConductModel> updateMaterialConduct(@RequestBody MaterialConductModel model) throws Exception {
    	materialService.updateMaterialConduct(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 자재마스터 실사 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/material/conduct/{conductId}")
	public ResponseEntity<Integer> deleteMaterialConduct(@PathVariable String conductId) throws Exception {
		return ResponseEntity.ok(materialService.deleteMaterialConduct(conductId));
	}
	/**
	 * 자재마스터 실사자재 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/material/conduct/item/del")
	public ResponseEntity<Integer> deleteMaterialConductItem(@RequestBody List<MaterialConductItemModel> model) throws Exception {
		return ResponseEntity.ok(materialService.deleteMaterialConductItem(model));
	}
	/**
	 * 자재마스터 관련설비 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/material/equipment")
	public ResponseEntity<Integer> insertMaterialEquipment(@RequestBody List<EquipmentModel> models) throws Exception {
		return ResponseEntity.ok(materialService.insertMaterialEquipment(models));
	}
	/**
	 * 자재마스터 관련설비 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/material/equipment")
	public ResponseEntity<Integer> deleteMaterialEquipment(@RequestBody List<EquipmentModel> models) throws Exception {
		return ResponseEntity.ok(materialService.deleteMaterialEquipment(models));
	}
}
