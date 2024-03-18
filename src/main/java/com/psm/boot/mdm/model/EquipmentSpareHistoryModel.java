package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import com.psm.boot.sp.model.MaterialInModel;
import com.psm.boot.sp.model.MaterialOutModel;
import com.psm.boot.sys.model.CodeMstModel;
import lombok.Data;

import java.util.List;

@Data
public class EquipmentSpareHistoryModel extends BaseModel {
	// 사업장코드
	private String plantCd;
	private String plantName;

	// 설비코드
	private String equipmentCd;
	private String equipmentNo;
	private String equipmentNum;

	// 설비명
	private String equipmentName;
	private String equipmentBomCd;

	// 자재명
	private String equipmentBomName;
	// 자재 구분
	private String equipmentBomTypeName;

	// 단위
	private String materialUnitCd;
	private String materialUnitName;

	private String inoutType;
	// 입고일
	private String inoutDt;

	// 입고수량
	private float inoutStock;

	private String mergeEquipment;
	private String mergeBom;

	private float realStock;

	private List<EquipmentBomInModel> equipInList;
	private List<EquipmentBomOutModel> equipOutList;
}
