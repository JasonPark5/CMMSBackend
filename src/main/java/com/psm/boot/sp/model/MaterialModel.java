package com.psm.boot.sp.model;

import java.util.List;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.mdm.model.EquipmentModel;

import lombok.Data;

@Data
public class MaterialModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 정비자재 일련번호
	private String materialCd;
	private String materialNo;

	// 정비자재명
	private String materialName;

	// 자재 단위
	private String materialUnitCd;
	private String materialUnitName;

	// 자재 규격
	private String materialStandard;

	// 자재 재질
	private String materialQuality;

	// 대표단가
	private int price;

	// 제조사
	private String vendorCd;
	private String vendorName;

	// 안전재고량
	private float safetyStock;

	// 현재재고량
	private float realStock;

	// 재주문점(ROP)
	private float ropStock;

	// 대체 자재
	private String supplantMaterialCd;

	private String delFlag;

	private List<MaterialInModel> materialInData;
	private List<MaterialOutModel> materialOutData;
	private List<MaterialOutModel> materialOutInputData;
	private List<EquipmentModel> materialEquipments;

	// 관련 설비명
	private String relatedEquipmentNames;
}
