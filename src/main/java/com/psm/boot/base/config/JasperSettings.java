package com.psm.boot.base.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "jasper")
public class JasperSettings {
	// sheetNameExp 
	private String sheetNameExp;
	// 개선결과
	private String impr;
	// 공정사고
	private String accident;
	// 공정사고 폴더위치
	private String accidentSub;
	// 작업허가서(일반)
	private String workPermitNormal;
	// 작업허가서 폴더위치
	private String workPermitSub;
	// 보충작업 밀폐
	private String supWorkConfinedSpace;
	// 보충작업 밀폐 폴더위치
	private String supWorkConfinedSpaceSub;
	// 보충작업 정전
	private String supWorkBlackout;
	// 보충작업 정전 폴더위치
	private String supWorkBlackoutSub;
	// 보충작업 방사선
	private String supWorkRadiation;
	// 보충작업 방사선 폴더위치
	private String supWorkRadiationSub;
	// 보충작업 굴착
	private String supWorkExcavation;
	// 보충작업 굴착 폴더위치
	private String supWorkExcavationSub;
	// 보충작업 고소
	private String supWorkHighPlace;
	// 보충작업 고소 폴더위치
	private String supWorkHighPlaceSub;
	// 보충작업 중장비
	private String supWorkHeavyEquipment;
	// 보충작업 중장비 폴더위치
	private String supWorkHeavyEquipmentSub;
	// 기기정비 이력기록서
	private String equipMaintain;
	// 작업허가서 폴더위치
	private String equipMaintainSub;
	// TBM
	private String tbm;
	// TBM 폴더위치
	private String tbmSub;
	// 시설 자체점검
	private String facilitySelfCheck;
	// 시설 자체점검 폴더위치
	private String facilitySelfCheckSub;
	// 기기중요도 등급 및 점검주기
	private String equipCheckCycle;
	// 기기중요도 등급 및 점검주기 폴더위치
	private String equipCheckCycleSub;
	// 설비점검 결과서
	private String equipCheckResult;
	// 설비점검 결과서 폴더위치
	private String equipCheckResultSub;
	// 교육 결과서
	private String educationResult;
	// 교육 결과서 폴더위치
	private String educationResultSub;
	// 교육 연명부
	private String educationTargetUsers;
	// 교육 연명부 2
	private String educationSecTargetUsers;
	// 입출고 관리대장
	private String inout;
	// 입출고 관리대장 폴더위치
	private String inoutSub;
	// 저장보관 관리대장
	private String save;
	// 저장보관 관리대장 폴더위치
	private String saveSub;
	// 모든 작업계획서
	private String workAllPlan;
	// 모든 작업계획서 폴더위치
	private String workAllPlanSub;
	// 작업계획서
	private String workPlan;
	// 작업계획서 폴더위치
	private String workPlanSub;
	// 작업지시서
	private String workInstruct;
	// 작업지시서 폴더위치
	private String workInstructSub;
	// 테이블정의서
	private String erd;
	private String erdSub;
	private String erdIndex;


	public String getSheetNameExp() {
		return sheetNameExp;
	}

	public void setSheetNameExp(String sheetNameExp) {
		this.sheetNameExp = sheetNameExp;
	}

	public String getImpr() {
		return impr;
	}

	public void setImpr(String impr) {
		this.impr = impr;
	}

	public String getAccident() {
		return accident;
	}

	public void setAccident(String accident) {
		this.accident = accident;
	}

	public String getAccidentSub() {
		return accidentSub;
	}

	public void setAccidentSub(String accidentSub) {
		this.accidentSub = accidentSub;
	}

	public String getWorkPermitNormal() {
		return workPermitNormal;
	}

	public void setWorkPermitNormal(String workPermitNormal) {
		this.workPermitNormal = workPermitNormal;
	}

	public String getWorkPermitSub() {
		return workPermitSub;
	}

	public void setWorkPermitSub(String workPermitSub) {
		this.workPermitSub = workPermitSub;
	}

	public String getSupWorkConfinedSpace() {
		return supWorkConfinedSpace;
	}

	public void setSupWorkConfinedSpace(String supWorkConfinedSpace) {
		this.supWorkConfinedSpace = supWorkConfinedSpace;
	}

	public String getSupWorkConfinedSpaceSub() {
		return supWorkConfinedSpaceSub;
	}

	public void setSupWorkConfinedSpaceSub(String supWorkConfinedSpaceSub) {
		this.supWorkConfinedSpaceSub = supWorkConfinedSpaceSub;
	}

	public String getSupWorkBlackout() {
		return supWorkBlackout;
	}

	public void setSupWorkBlackout(String supWorkBlackout) {
		this.supWorkBlackout = supWorkBlackout;
	}

	public String getSupWorkBlackoutSub() {
		return supWorkBlackoutSub;
	}

	public void setSupWorkBlackoutSub(String supWorkBlackoutSub) {
		this.supWorkBlackoutSub = supWorkBlackoutSub;
	}

	public String getSupWorkRadiation() {
		return supWorkRadiation;
	}

	public void setSupWorkRadiation(String supWorkRadiation) {
		this.supWorkRadiation = supWorkRadiation;
	}

	public String getSupWorkRadiationSub() {
		return supWorkRadiationSub;
	}

	public void setSupWorkRadiationSub(String supWorkRadiationSub) {
		this.supWorkRadiationSub = supWorkRadiationSub;
	}

	public String getSupWorkExcavation() {
		return supWorkExcavation;
	}

	public void setSupWorkExcavation(String supWorkExcavation) {
		this.supWorkExcavation = supWorkExcavation;
	}

	public String getSupWorkExcavationSub() {
		return supWorkExcavationSub;
	}

	public void setSupWorkExcavationSub(String supWorkExcavationSub) {
		this.supWorkExcavationSub = supWorkExcavationSub;
	}

	public String getSupWorkHighPlace() {
		return supWorkHighPlace;
	}

	public void setSupWorkHighPlace(String supWorkHighPlace) {
		this.supWorkHighPlace = supWorkHighPlace;
	}

	public String getSupWorkHighPlaceSub() {
		return supWorkHighPlaceSub;
	}

	public void setSupWorkHighPlaceSub(String supWorkHighPlaceSub) {
		this.supWorkHighPlaceSub = supWorkHighPlaceSub;
	}

	public String getSupWorkHeavyEquipment() {
		return supWorkHeavyEquipment;
	}

	public void setSupWorkHeavyEquipment(String supWorkHeavyEquipment) {
		this.supWorkHeavyEquipment = supWorkHeavyEquipment;
	}

	public String getSupWorkHeavyEquipmentSub() {
		return supWorkHeavyEquipmentSub;
	}

	public void setSupWorkHeavyEquipmentSub(String supWorkHeavyEquipmentSub) {
		this.supWorkHeavyEquipmentSub = supWorkHeavyEquipmentSub;
	}

	public String getEquipMaintain() {
		return equipMaintain;
	}

	public void setEquipMaintain(String equipMaintain) {
		this.equipMaintain = equipMaintain;
	}

	public String getEquipMaintainSub() {
		return equipMaintainSub;
	}

	public void setEquipMaintainSub(String equipMaintainSub) {
		this.equipMaintainSub = equipMaintainSub;
	}

	public String getTbm() {
		return tbm;
	}

	public void setTbm(String tbm) {
		this.tbm = tbm;
	}

	public String getTbmSub() {
		return tbmSub;
	}

	public void setTbmSub(String tbmSub) {
		this.tbmSub = tbmSub;
	}

	public String getFacilitySelfCheck() {
		return facilitySelfCheck;
	}

	public void setFacilitySelfCheck(String facilitySelfCheck) {
		this.facilitySelfCheck = facilitySelfCheck;
	}

	public String getFacilitySelfCheckSub() {
		return facilitySelfCheckSub;
	}

	public void setFacilitySelfCheckSub(String facilitySelfCheckSub) {
		this.facilitySelfCheckSub = facilitySelfCheckSub;
	}

	public String getEquipCheckCycle() {
		return equipCheckCycle;
	}

	public void setEquipCheckCycle(String equipCheckCycle) {
		this.equipCheckCycle = equipCheckCycle;
	}

	public String getEquipCheckCycleSub() {
		return equipCheckCycleSub;
	}

	public void setEquipCheckCycleSub(String equipCheckCycleSub) {
		this.equipCheckCycleSub = equipCheckCycleSub;
	}

	public String getEquipCheckResult() {
		return equipCheckResult;
	}

	public void setEquipCheckResult(String equipCheckResult) {
		this.equipCheckResult = equipCheckResult;
	}

	public String getEquipCheckResultSub() {
		return equipCheckResultSub;
	}

	public void setEquipCheckResultSub(String equipCheckResultSub) {
		this.equipCheckResultSub = equipCheckResultSub;
	}

	public String getEducationResult() {
		return educationResult;
	}

	public void setEducationResult(String educationResult) {
		this.educationResult = educationResult;
	}

	public String getEducationResultSub() {
		return educationResultSub;
	}

	public void setEducationResultSub(String educationResultSub) {
		this.educationResultSub = educationResultSub;
	}

	public String getEducationTargetUsers() {
		return educationTargetUsers;
	}

	public void setEducationTargetUsers(String educationTargetUsers) {
		this.educationTargetUsers = educationTargetUsers;
	}

	public String getInout() {
		return inout;
	}

	public void setInout(String inout) {
		this.inout = inout;
	}

	public String getInoutSub() {
		return inoutSub;
	}

	public void setInoutSub(String inoutSub) {
		this.inoutSub = inoutSub;
	}

	public String getEducationSecTargetUsers() {
		return educationSecTargetUsers;
	}

	public void setEducationSecTargetUsers(String educationSecTargetUsers) {
		this.educationSecTargetUsers = educationSecTargetUsers;
	}

	public String getSave() {
		return save;
	}

	public void setSave(String save) {
		this.save = save;
	}

	public String getSaveSub() {
		return saveSub;
	}

	public void setSaveSub(String saveSub) {
		this.saveSub = saveSub;
	}

	public String getWorkAllPlan() {
		return workAllPlan;
	}

	public void setWorkAllPlan(String workAllPlan) {
		this.workAllPlan = workAllPlan;
	}

	public String getWorkAllPlanSub() {
		return workAllPlanSub;
	}

	public void setWorkAllPlanSub(String workAllPlanSub) {
		this.workAllPlanSub = workAllPlanSub;
	}

	public String getWorkPlan() {
		return workPlan;
	}

	public void setWorkPlan(String workPlan) {
		this.workPlan = workPlan;
	}

	public String getWorkPlanSub() {
		return workPlanSub;
	}

	public void setWorkPlanSub(String workPlanSub) {
		this.workPlanSub = workPlanSub;
	}

	public String getWorkInstruct() {
		return workInstruct;
	}

	public void setWorkInstruct(String workInstruct) {
		this.workInstruct = workInstruct;
	}

	public String getWorkInstructSub() {
		return workInstructSub;
	}

	public void setWorkInstructSub(String workInstructSub) {
		this.workInstructSub = workInstructSub;
	}

	public String getErd() {
		return erd;
	}

	public void setErd(String erd) {
		this.erd = erd;
	}

	public String getErdSub() {
		return erdSub;
	}

	public void setErdSub(String erdSub) {
		this.erdSub = erdSub;
	}

	public String getErdIndex() {
		return erdIndex;
	}

	public void setErdIndex(String erdIndex) {
		this.erdIndex = erdIndex;
	}
}
