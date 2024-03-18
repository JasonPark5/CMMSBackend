package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.sp.model.MaterialOutModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentBomInModel extends BaseModel {
	// 사업장코드
	private String plantCd;

	// 설비자재 입고이력 일련번호
	private String equipmentInCd;

	// 설비자재 일련번호
	private String equipmentBomCd;

	// 입고일
	private String inDt;

	// 공급업체
	private String vendorCd;

	// 입고수량
	private Long inStock;

	// 단가
	private Long inUnitPrice;

	// 총 비용
	private Long inTotalPrice;
}
