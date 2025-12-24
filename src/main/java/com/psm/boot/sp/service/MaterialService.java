package com.psm.boot.sp.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sp.controller.MaterialCriteria;
import com.psm.boot.sp.mapper.MaterialMapper;
import com.psm.boot.sp.model.MaterialConductItemModel;
import com.psm.boot.sp.model.MaterialConductModel;
import com.psm.boot.sp.model.MaterialInModel;
import com.psm.boot.sp.model.MaterialInOutMode;
import com.psm.boot.sp.model.MaterialModel;
import com.psm.boot.sp.model.MaterialOutModel;
import com.psm.boot.mdm.model.EquipmentModel;

@Service
public class MaterialService {
	@Autowired
	private MaterialMapper materialMapper;

	// 자재마스터
    public List<MaterialModel> getMaterials(MaterialCriteria defaultParam) throws Exception {
		return materialMapper.getMaterials(defaultParam);
    }
    public MaterialModel getMaterial(MaterialCriteria defaultParam) throws Exception {
    	MaterialModel model = materialMapper.getMaterial(defaultParam);
    	model.setMaterialInData(materialMapper.getMaterialIns(defaultParam));
    	model.setMaterialOutData(materialMapper.getMaterialOuts(defaultParam));
    	model.setMaterialOutInputData(materialMapper.getMaterialOutsInput(defaultParam));
    	model.setMaterialEquipments(materialMapper.getMaterialEquipments(defaultParam));
		return model;
    }
	@Transactional
	public void insertMaterial(MaterialModel model) throws Exception {
		materialMapper.insertMaterial(model);
//		saveMaterialIn(model.getMaterialInData());
//		saveMaterialOut(model.getMaterialOutData());
		// 입고 저장
		 if (CollectionUtils.isNotEmpty(model.getMaterialInData())) {
			for (MaterialInModel dom : model.getMaterialInData()) {
				dom.setMaterialCd(model.getMaterialCd());
				if ("C".equals(dom.getEditFlag())) {
					materialMapper.insertMaterialIn(dom);
				} else if ("U".equals(dom.getEditFlag())) {
					materialMapper.updateMaterialIn(dom);
				}
			}
		 }
		 if (CollectionUtils.isNotEmpty(model.getMaterialOutInputData())) {
			 for(MaterialOutModel out : model.getMaterialOutInputData()) {
				 out.setMaterialCd(model.getMaterialCd());
				 if ("C".equals(out.getEditFlag())) {
					materialMapper.insertMaterialOut(out);
				 } else if ("U".equals(out.getEditFlag())) {
					materialMapper.updateMaterialOut(out);
				 }
			 }
		 }
		//실재고 업데이트
//		if (model.getMaterialInData().size() > 0 || model.getMaterialOutData().size() > 0 ) {
//		if (model.getMaterialInData().size() > 0) {
			materialMapper.updateMaterialStock(model.getMaterialCd());
//		}
	}	

	@Transactional
	public void updateMaterial(MaterialModel model) throws Exception {
		materialMapper.updateMaterial(model);
		// 입고 저장
		 if (CollectionUtils.isNotEmpty(model.getMaterialInData())) {
			for (MaterialInModel dom : model.getMaterialInData()) {
				dom.setMaterialCd(model.getMaterialCd());
				if ("C".equals(dom.getEditFlag())) {
					materialMapper.insertMaterialIn(dom);
				} else if ("U".equals(dom.getEditFlag())) {
					materialMapper.updateMaterialIn(dom);
				}
			}
		 } 
		if (CollectionUtils.isNotEmpty(model.getMaterialOutInputData())) {
		 for(MaterialOutModel out : model.getMaterialOutInputData()) {
			 out.setMaterialCd(model.getMaterialCd());
			 if ("C".equals(out.getEditFlag())) {
				materialMapper.insertMaterialOut(out);
			 } else if ("U".equals(out.getEditFlag())) {
				materialMapper.updateMaterialOut(out);
			 }
		 }
	 }
	 
		//실재고 업데이트
//			if (model.getMaterialInData().size() > 0 || model.getMaterialOutData().size() > 0) {
//		if (model.getMaterialInData().size() > 0) {
			materialMapper.updateMaterialStock(model.getMaterialCd());
//		}
	}	
	@Transactional
	public int deleteMaterial(String materialCd) throws Exception {
		MaterialModel model = new MaterialModel();
		model.setMaterialCd(materialCd);
		return materialMapper.deleteMaterial(model);
	}

	// 자재 입고
    public List<MaterialInModel> getMaterialIns(MaterialCriteria defaultParam) throws Exception {
		return materialMapper.getMaterialIns(defaultParam);
    }
	@Transactional
	public int saveMaterialIn(List<MaterialInModel> model) throws Exception {
		int result = 0;
		for (MaterialInModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += materialMapper.insertMaterialIn(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += materialMapper.updateMaterialIn(dom);
			}
		}
		//실재고 업데이트
		if (model.size() > 0) {
			materialMapper.updateMaterialStock(model.get(0).getMaterialCd());
		}
		return result;
	}	
	@Transactional
	public int deleteMaterialIn(List<MaterialInModel> model) throws Exception {
		int result = 0;
		for (MaterialInModel dom : model) {
			result += materialMapper.deleteMaterialIn(dom);
		}
		//실재고 업데이트
		if (model.size() > 0) {
			materialMapper.updateMaterialStock(model.get(0).getMaterialCd());
		}
		return result;
	}

    public List<MaterialOutModel> getMaterialOutsStatus(MaterialCriteria defaultParam) throws Exception {
			return materialMapper.getMaterialOutsStatus(defaultParam);
    }
	// 자재 출고
    public List<MaterialOutModel> getMaterialOuts(MaterialCriteria defaultParam) throws Exception {
			return materialMapper.getMaterialOuts(defaultParam);
    }

    public List<MaterialOutModel> getMaterialOutsInput(MaterialCriteria defaultParam) throws Exception {
			return materialMapper.getMaterialOutsInput(defaultParam);
    }

    @Transactional
	public int saveMaterialOut(List<MaterialOutModel> model) throws Exception {
		int result = 0;
		for (MaterialOutModel out : model) {
			if (out.getEditFlag().equals("C")) {
				result += materialMapper.insertMaterialOut(out);
			} else if (out.getEditFlag().equals("U")) {
				result += materialMapper.updateMaterialOut(out);
			}
		}
		//실재고 업데이트
		if (model.size() > 0) {
			materialMapper.updateMaterialStock(model.get(0).getMaterialCd());
		}
		return result;
	}	
    
//	@Transactional
//	public void insertMaterialOut(List<MaterialOutModel> model) throws Exception {
//		materialMapper.insertMaterialOut(model);
//		//실재고 업데이트
//		materialMapper.updateMaterialStock(model.getMaterialCd());
//	}	

	@Transactional
	public int deleteMaterialOut(String materialOutCd) throws Exception {
		MaterialOutModel model = new MaterialOutModel();
		model.setMaterialOutCd(materialOutCd);
		materialMapper.deleteMaterialOut(model);
		//실재고 업데이트
		return materialMapper.updateMaterialStock(model.getMaterialCd());
	}

	// 자재 실사이력
    public List<MaterialConductItemModel> getMaterialConductItemsHis(MaterialCriteria defaultParam) throws Exception {
		return materialMapper.getMaterialConductItemsHis(defaultParam);
    }


	// 자재실사 마스터
    public List<MaterialConductModel> getMaterialConducts(MaterialCriteria defaultParam) throws Exception {
		return materialMapper.getMaterialConducts(defaultParam);
    }
    public MaterialConductModel getMaterialConduct(MaterialCriteria defaultParam) throws Exception {
    	MaterialConductModel model = materialMapper.getMaterialConduct(defaultParam);
    	List<String> conductDts = new ArrayList<String>();
    	conductDts.add(model.getConductStartDt());
    	conductDts.add(model.getConductEndDt());
    	model.setConductDts(conductDts);
    	model.setConductItem(materialMapper.getMaterialConductItems(defaultParam));
		return model;
    }
	@Transactional
	public int deleteMaterialConduct(String conductId) throws Exception {
		MaterialCriteria defaultParam = new MaterialCriteria();
		defaultParam.setConductId(conductId);
		List<MaterialConductItemModel> model = materialMapper.getMaterialConductItems(defaultParam);
		materialMapper.deleteMaterialConduct(conductId);
		int result = 0;
		for (MaterialConductItemModel dom : model) {
			//실재고 업데이트
			materialMapper.updateMaterialStock(dom.getMaterialCd());
		}
		return result;
	}
	@Transactional
	public void insertMaterialConduct(MaterialConductModel model) throws Exception {
		model.setConductStartDt(model.getConductDts().get(0));
		model.setConductEndDt(model.getConductDts().get(1));
		materialMapper.insertMaterialConduct(model);
		// 실사 자재 저장
		for (MaterialConductItemModel dom : model.getConductItem()) {
			if ("C".equals(dom.getEditFlag())) {
				materialMapper.insertMaterialConductItem(dom);
			} else if ("U".equals(dom.getEditFlag())) {
				materialMapper.updateMaterialConductItem(dom);
			}
			//실재고 업데이트
			materialMapper.updateMaterialStock(dom.getMaterialCd());
		}
	}	
	@Transactional
	public void updateMaterialConduct(MaterialConductModel model) throws Exception {
		materialMapper.updateMaterialConduct(model);
		// 실사 자재 저장
        if (CollectionUtils.isNotEmpty(model.getConductItem())) {
            for (MaterialConductItemModel dom : model.getConductItem()) {
                if ("C".equals(dom.getEditFlag())) {
                    materialMapper.insertMaterialConductItem(dom);
                } else if ("U".equals(dom.getEditFlag())) {
                    materialMapper.updateMaterialConductItem(dom);
                }
                //실재고 업데이트
                materialMapper.updateMaterialStock(dom.getMaterialCd());
            }
        }
	}	
	@Transactional
	public int deleteMaterialConductItem(List<MaterialConductItemModel> model) throws Exception {
		int result = 0;
		for (MaterialConductItemModel dom : model) {
			result += materialMapper.deleteMaterialConductItem(dom);
			//실재고 업데이트
			materialMapper.updateMaterialStock(dom.getMaterialCd());
		}
		return result;
	}


	// 자재 입출고 이력
    public List<MaterialInOutMode> getMaterialInOuts(MaterialCriteria defaultParam) throws Exception {
		return materialMapper.getMaterialInOuts(defaultParam);
    }

    @Transactional
	public int insertMaterialEquipment(List<EquipmentModel> models) throws Exception {
		int result = 0;
		for (EquipmentModel model : models) {
			result += materialMapper.insertMaterialEquipment(model);
		}
		return result;
	}
    
    @Transactional
	public int deleteMaterialEquipment(List<EquipmentModel> models) throws Exception {
		int result = 0;
		for (EquipmentModel model : models) {
			result += materialMapper.deleteMaterialEquipment(model);
		}
		return result;
	}
}
