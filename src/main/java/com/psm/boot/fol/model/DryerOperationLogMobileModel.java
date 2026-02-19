package com.psm.boot.fol.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class DryerOperationLogMobileModel extends BaseModel {
    // 건조기 운영일지 상세 일련번호
    private String dryerLogDtlId;
    // 건조기 운영일지 마스터 항목 일련번호
    private String dryerLogId;

    // 시간 (HH:mm)
    private String logTime;

    // 구분 (A/B..)
    private String logType;

    // 건조기 운영일지 정보
    private String operationLogName;
    private String writeUserId;
    private String writeUserName;

    // 운영일지 일자
    private String logDt;

    // 야간 근무자 아이디
    private String nightWorkerId;
    private String nightWorkerName;

    // 조간 근무자 아이디
    private String dayWorkerId;
    private String dayWorkerName;

    // 석간 근무자 아이디
    private String eveningWorkerId;
    private String eveningWorkerName;

    // 대상 설비
    private String equipmentCd;
    private String equipmentName;

    // 연소로 S/T 온도(℃)
    private Double furnaceStTempC;

    // 연소로 부하율(%)
    private Double furnaceLoadPct;

    // 보조로 부하율(%)
    private Double auxFurnaceLoadPct;

    // 연소로 수위(%)
    private Double furnaceWaterLevelPct;

    // 냉각수 수위(%)
    private Double coolingWaterLevelPct;

    // 송풍기 Hz
    private Double blowerHz;

    // 건조기 차압(-)
    private Double dryerDiffPressure;

    // STEAM 사용량(Disk)
    private Double steamUsageDisk;

    // STEAM 사용량(Jacket)
    private Double steamUsageJacket;

    // 냉각탑 온도 설정(℃)
    private Double coolingTowerTempSetC;

    // 냉각탑 온도 현재(℃)
    private Double coolingTowerTempCurC;

    // 1단 콘덴샤 온도 상(℃)
    private Double condenser1TempUpperC;

    // 1단 콘덴샤 온도 하(℃)
    private Double condenser1TempLowerC;

    // 2단 콘덴샤 온도 상(℃)
    private Double condenser2TempUpperC;

    // 2단 콘덴샤 온도 하(℃)
    private Double condenser2TempLowerC;

    // 3단 콘덴샤 온도 상(℃)
    private Double condenser3TempUpperC;

    // 3단 콘덴샤 온도 하(℃)
    private Double condenser3TempLowerC;

    // 오니 투입 Hz
    private Double sludgeFeedHz;

    // 오니 투입량(Kg)
    private Double sludgeFeedQtyKg;

    // 속도(Hz)
    private Double diskSpeedHz;

    // RPM
    private Double rotatorRpm;

    // 부하율(A)
    private Double loadAmpereA;

    // 온도 전(℃)
    private Double tempFrontC;

    // 온도 중(℃)
    private Double tempMidC;

    // 온도 후(℃)
    private Double tempRearC;

    // GATE 높이(㎝)
    private Double gateHeightCm;

    // 함수율(%)
    private Double materialMoisturePct;

    // 드럼 선별기 온도(℃)
    private Double drumSeparatorTempC;

    // 드럼 선별기 함수율(%)
    private Double drumSeparatorMoisturePct;

    // 사료생산량(Ton/H)
    private Double feedProductionTph;

    // 사료 재고량(Kg)
    private Double feedStockQtyKg;
}
