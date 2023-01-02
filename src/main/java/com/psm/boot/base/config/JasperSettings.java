package com.psm.boot.base.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "jasper")
public class JasperSettings {
	// sheetNameExp 
	private String sheetNameExp;
	// hazop 
	private String hazop;
	// hazop 개선 
	private String hazopImpr;
	// hazop 폴더 위치
	private String hazopSub;
    // jsa 
    private String jsa;
	// jsa 개선 
	private String jsaImpr;
    // jsa 폴더 위치
    private String jsaSub;
	// kras 
	private String kras;
	// kras 개선 
	private String krasImpr;
	// kras 폴더 위치
	private String krasSub;
	// kpsr 
	private String kpsr;
	// kpsr 개선 
	private String kpsrImpr;
	// kpsr 폴더 위치
	private String kpsrSub;
	// 4M 
	private String fm;
	// 4M 개선 
	private String fmImpr;
	// 4M 폴더 위치
	private String fmSub;
	// 4M 협력업체
	private String fmVendor;
	// 4M 개선 협력업체
	private String fmImprVendor;
	// CHARM 
	private String charm;
	// CHARM 개선 
	private String charmImpr;
	// CHARM 폴더 위치
	private String charmSub;
	// checklist
	private String checklist;
	// checklist 개선
	private String checklistImpr;
	// checklist 폴더 위치
	private String checklistSub;
	// 가동전점검 보고서
	private String preStartup;
	// 가동전점검 폴더 위치
	private String preStartupSub;
	// 개선결과
	private String impr;
	// 안전보건정보 
	private String safeHealSurvey;
	// 안전보건정보 폴더 위치
	private String safeHealSurveySub;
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


	public String getSheetNameExp() {
		return sheetNameExp;
	}

	public void setSheetNameExp(String sheetNameExp) {
		this.sheetNameExp = sheetNameExp;
	}

	public String getHazop() {
		return hazop;
	}

	public void setHazop(String hazop) {
		this.hazop = hazop;
	}

	public String getHazopImpr() {
		return hazopImpr;
	}

	public void setHazopImpr(String hazopImpr) {
		this.hazopImpr = hazopImpr;
	}

	public String getHazopSub() {
		return hazopSub;
	}

	public void setHazopSub(String hazopSub) {
		this.hazopSub = hazopSub;
	}

	public String getJsa() {
		return jsa;
	}

	public void setJsa(String jsa) {
		this.jsa = jsa;
	}

	public String getJsaImpr() {
		return jsaImpr;
	}

	public void setJsaImpr(String jsaImpr) {
		this.jsaImpr = jsaImpr;
	}

	public String getJsaSub() {
		return jsaSub;
	}

	public void setJsaSub(String jsaSub) {
		this.jsaSub = jsaSub;
	}

	public String getKras() {
		return kras;
	}

	public void setKras(String kras) {
		this.kras = kras;
	}

	public String getKrasImpr() {
		return krasImpr;
	}

	public void setKrasImpr(String krasImpr) {
		this.krasImpr = krasImpr;
	}

	public String getKrasSub() {
		return krasSub;
	}

	public void setKrasSub(String krasSub) {
		this.krasSub = krasSub;
	}

	public String getKpsr() {
		return kpsr;
	}

	public void setKpsr(String kpsr) {
		this.kpsr = kpsr;
	}

	public String getKpsrImpr() {
		return kpsrImpr;
	}

	public void setKpsrImpr(String kpsrImpr) {
		this.kpsrImpr = kpsrImpr;
	}

	public String getKpsrSub() {
		return kpsrSub;
	}

	public void setKpsrSub(String kpsrSub) {
		this.kpsrSub = kpsrSub;
	}

	public String getFm() {
		return fm;
	}

	public void setFm(String fm) {
		this.fm = fm;
	}

	public String getFmImpr() {
		return fmImpr;
	}

	public void setFmImpr(String fmImpr) {
		this.fmImpr = fmImpr;
	}

	public String getFmSub() {
		return fmSub;
	}

	public void setFmSub(String fmSub) {
		this.fmSub = fmSub;
	}

	public String getFmVendor() {
		return fmVendor;
	}

	public void setFmVendor(String fmVendor) {
		this.fmVendor = fmVendor;
	}

	public String getFmImprVendor() {
		return fmImprVendor;
	}

	public void setFmImprVendor(String fmImprVendor) {
		this.fmImprVendor = fmImprVendor;
	}

	public String getCharm() {
		return charm;
	}

	public void setCharm(String charm) {
		this.charm = charm;
	}

	public String getCharmImpr() {
		return charmImpr;
	}

	public void setCharmImpr(String charmImpr) {
		this.charmImpr = charmImpr;
	}

	public String getCharmSub() {
		return charmSub;
	}

	public void setCharmSub(String charmSub) {
		this.charmSub = charmSub;
	}

	public String getPreStartup() {
		return preStartup;
	}

	public void setPreStartup(String preStartup) {
		this.preStartup = preStartup;
	}

	public String getPreStartupSub() {
		return preStartupSub;
	}

	public void setPreStartupSub(String preStartupSub) {
		this.preStartupSub = preStartupSub;
	}

	public String getImpr() {
		return impr;
	}

	public void setImpr(String impr) {
		this.impr = impr;
	}

	public String getSafeHealSurvey() {
		return safeHealSurvey;
	}

	public void setSafeHealSurvey(String safeHealSurvey) {
		this.safeHealSurvey = safeHealSurvey;
	}

	public String getSafeHealSurveySub() {
		return safeHealSurveySub;
	}

	public void setSafeHealSurveySub(String safeHealSurveySub) {
		this.safeHealSurveySub = safeHealSurveySub;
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

	public String getChecklist() {
		return checklist;
	}

	public void setChecklist(String checklist) {
		this.checklist = checklist;
	}

	public String getChecklistImpr() {
		return checklistImpr;
	}

	public void setChecklistImpr(String checklistImpr) {
		this.checklistImpr = checklistImpr;
	}

	public String getChecklistSub() {
		return checklistSub;
	}

	public void setChecklistSub(String checklistSub) {
		this.checklistSub = checklistSub;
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
	
}
