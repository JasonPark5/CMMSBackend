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

import com.psm.boot.mdm.model.VendorEvaluationItemModel;
import com.psm.boot.mdm.model.VendorEvaluationItemResultModel;
import com.psm.boot.mdm.model.VendorEvaluationModel;
import com.psm.boot.mdm.model.VendorEvaluationSaveModel;
import com.psm.boot.mdm.model.VendorEvaluationUserModel;
import com.psm.boot.mdm.model.VendorModel;
import com.psm.boot.mdm.model.VendorUserModel;
import com.psm.boot.mdm.service.VendorService;

@RestController
@RequestMapping("/api/mdm/cim")
public class VendorController {
	@Autowired
	private VendorService vendorService;
	
	/**
	 * 도급업체 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendors")
	public ResponseEntity<List<VendorModel>> getVendors(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendors(defaultParam));
	}
    
    /**
     * 도급업체 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/vendor/{vendorCd}")
    public ResponseEntity<VendorModel> getVendor(@ModelAttribute VendorCriteria defaultParam, @PathVariable String vendorCd) throws Exception {
    	return ResponseEntity.ok().body(vendorService.getVendor(defaultParam, vendorCd));
    }

    /**
     * 도급업체코드 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/vendor/check/{vendorCd}")
    public ResponseEntity<Integer> checkVendor(@ModelAttribute VendorCriteria defaultParam, @PathVariable String vendorCd) throws Exception {
        return ResponseEntity.ok(vendorService.checkVendor(defaultParam, vendorCd));
    }
	
	/**
	 * 도급업체 저장
	 * @param VendorModel
	 * @return
	 */
    @PostMapping(value="/vendor")
	public ResponseEntity<VendorModel> insertVendor(@RequestBody VendorModel model) throws Exception {
    	vendorService.insertVendor(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 도급업체 수정
	 * @param VendorModel
	 * @return
	 */
    @PutMapping(value="/vendor")
	public ResponseEntity<VendorModel> updateVendor(@RequestBody VendorModel model) throws Exception {
    	vendorService.updateVendor(model);
		return ResponseEntity.ok(model);
	}
	
	/**
	 * 도급업체 삭제
	 * @param VendorModel
	 * @return
	 */
    @DeleteMapping(value="/vendor/{vendorCd}")
	public ResponseEntity<Integer> deleteVendor(@PathVariable String vendorCd) throws Exception {
		return ResponseEntity.ok(vendorService.deleteVendor(vendorCd));
	}
	
	/**
	 * 도급업체 포털비밀번호 초기화
	 * @param VendorModel
	 * @return
	 */
    @PutMapping(value="/vendorpwd")
	public ResponseEntity<VendorModel> updateVendorPwdReset(@RequestBody VendorModel model) throws Exception {
    	vendorService.updateVendorPwdReset(model);
		return ResponseEntity.ok(model);
	}
    
    /**
     * 도급업체 포털비밀번호 초기화
     * @param VendorModel
     * @return
     */
    @PutMapping(value="/vendorpwd/all")
    public ResponseEntity<Integer> updateVendorPwdResetAll() throws Exception {
    	return ResponseEntity.ok(vendorService.updateVendorPwdResetAll());
    }
	
	/**
	 * 도급업체 근무인원 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendorusers")
	public ResponseEntity<List<VendorUserModel>> getVendorUsers(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendorUsers(defaultParam));
	}
	/**
	 * 도급업체 근무인원 저장
	 * @param VendorUserModel
	 * @return
	 */
	@PostMapping(value="/vendoruser")
	public ResponseEntity<Integer> saveMaterial(@RequestBody List<VendorUserModel> model) throws Exception {
		return ResponseEntity.ok(vendorService.saveVendorUser(model));
	}
	/**
	 * 도급업체 근무인원 삭제
	 * @param VendorUserModel
	 * @return
	 */
	@DeleteMapping(value="/vendoruser")
	public ResponseEntity<Integer> deleteMaterial(@RequestBody List<VendorUserModel> model) throws Exception {
		return ResponseEntity.ok(vendorService.deleteVendorUser(model));
	}

	/**
	 * 도급업체 평가항목 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendoreval/items")
	public ResponseEntity<List<VendorEvaluationItemModel>> getVendorEvaluationItems(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendorEvaluationItems(defaultParam));
	}
	/**
	 * 도급업체 평가항목 저장
	 * @param VendorEvaluationItemModel
	 * @return
	 */
	@PostMapping(value="/vendoreval/item")
	public ResponseEntity<Integer> saveVendorEvaluationItem(@RequestBody List<VendorEvaluationItemModel> model) throws Exception {
		return ResponseEntity.ok(vendorService.saveVendorEvaluationItem(model));
	}
	/**
	 * 도급업체 평가항목 삭제
	 * @param VendorEvaluationItemModel
	 * @return
	 */
	@DeleteMapping(value="/vendoreval/item")
	public ResponseEntity<Integer> deleteVendorEvaluationItem(@RequestBody List<VendorEvaluationItemModel> model) throws Exception {
		return ResponseEntity.ok(vendorService.deleteVendorEvaluationItem(model));
	}
	

	
	/**
	 * 도급업체 평가결과 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendoreval/results")
	public ResponseEntity<List<VendorEvaluationModel>> getVendorEvaluations(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendorEvaluations(defaultParam));
	}
    /**
     * 도급업체 평가결과 정보
     * @param 
     * @return
     */
    @GetMapping(value = "/vendoreval/result/{mdmVendorEvaluationId}")
    public ResponseEntity<VendorEvaluationModel> getVendorEvaluation(@ModelAttribute VendorCriteria defaultParam, @PathVariable String mdmVendorEvaluationId) throws Exception {
    	return ResponseEntity.ok().body(vendorService.getVendorEvaluation(defaultParam, mdmVendorEvaluationId));
    }
	/**
	 * 도급업체 평가결과 항목
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendoreval/resultitems")
	public ResponseEntity<List<VendorEvaluationItemResultModel>> getVendorEvaluationItemResults(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendorEvaluationItemResults(defaultParam));
	}
	/**
	 * 도급업체 평가결과 평가자
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendoreval/resultusers")
	public ResponseEntity<List<VendorEvaluationUserModel>> getVendorEvaluationUsers(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendorEvaluationUsers(defaultParam));
	}
	/**
	 * 도급업체 평가결과 이력
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/vendoreval/resulthistory")
	public ResponseEntity<List<VendorEvaluationModel>> getVendorEvaluationHistorys(@ModelAttribute VendorCriteria defaultParam) throws Exception {
		return ResponseEntity.ok().body(vendorService.getVendorEvaluationHistorys(defaultParam));
	}
	/**
	 * 도급업체 평가 저장
	 * @param 
	 * @return
	 */
    @PostMapping(value="/vendoreval/result")
	public ResponseEntity<VendorEvaluationSaveModel> insertVendorEvaluation(@RequestBody VendorEvaluationSaveModel model) throws Exception {
    	vendorService.insertVendorEvaluation(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 도급업체 평가 수정
	 * @param 
	 * @return
	 */
    @PutMapping(value="/vendoreval/result")
	public ResponseEntity<VendorEvaluationSaveModel> updateVendorEvaluation(@RequestBody VendorEvaluationSaveModel model) throws Exception {
    	vendorService.updateVendorEvaluation(model);
		return ResponseEntity.ok(model);
	}
	/**
	 * 도급업체 평가 삭제
	 * @param 
	 * @return
	 */
    @DeleteMapping(value="/vendoreval/result/{mdmVendorEvaluationId}")
	public ResponseEntity<Integer> deleteVendorEvaluation(@PathVariable String mdmVendorEvaluationId) throws Exception {
		return ResponseEntity.ok(vendorService.deleteVendorEvaluation(mdmVendorEvaluationId));
	}
	/**
	 * 도급업체 평가자 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/vendoreval/resultuser")
	public ResponseEntity<Integer> saveVendorEvaluationUser(@RequestBody List<VendorEvaluationUserModel> model) throws Exception {
		return ResponseEntity.ok(vendorService.saveVendorEvaluationUser(model));
	}
	/**
	 * 도급업체 평가결과 항목 저장
	 * @param 
	 * @return
	 */
	@PostMapping(value="/vendoreval/resultitem")
	public ResponseEntity<Integer> saveVendorEvaluationItemResult(@RequestBody VendorEvaluationSaveModel model) throws Exception {
		return ResponseEntity.ok(vendorService.saveVendorEvaluationItemResult(model));
	}
	/**
	 * 도급업체 평가결과 항목 삭제
	 * @param 
	 * @return
	 */
	@DeleteMapping(value="/vendoreval/resultitem")
	public ResponseEntity<Integer> deleteVendorEvaluationItemResult(@RequestBody List<VendorEvaluationItemResultModel> model) throws Exception {
		return ResponseEntity.ok(vendorService.deleteVendorEvaluationItemResult(model));
	}
}
