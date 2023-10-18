package com.psm.boot.min.model;

import com.psm.boot.base.model.BaseModel;

import lombok.Data;

@Data
public class DailyResultModel extends BaseModel {
    // 일상점검 일련 번호
    private String dailyCheckId;

    // 열화점검결과 일련 번호
    private String dailyCheckResultId;

    // 설비유형코드
    private String equipmentTypeCd;
    private String equipmentTypeName;

    private String equipmentCd;
    private String equipmentName;

    private String funcLocationCd;
    private String costCenterCd;

    // 열화관리 파트 cd
    private String checkItemPartCd;

    // 열화관리 파트명
    private String checkItemPartName;

    // 점검항목명
    private String checkItemName;
    // 측정기준
    private String checkStandard;

    // 점검방법
    private String checkItemMethod;

    // 점검주기
    private String checkItemCycleCd;
    private String checkItemCycleName;

    // 사업장코드
    private String plantCd;

    // 점검항목 id
    private String checkItemId;

    private String cycle1;
    private String cycle2;
    private String cycle3;

    // 경고 상한값
   	private float gaugeWarnUcl;

   	// 경고 하한값
   	private float gaugeWarnLcl;

   	// 실행 상한값
   	private float gaugeExecUcl;

   	// 실행 하한값
   	private float gaugeExecLcl;

   	// 순번
   	private String sortOrder;

    // 개선번호(,구분자)
    private String sopImprovementIds;

    // 개선진행상태(,구분자)
    private String ibmStepNames;

    // 즉시조치, 요청 구분
    private String ibmClassCds;

    private String ibmTooltip;

    private String cbmTypeCd;
    private String cbmTypeName;

    private String cbmFlag;

    private String tableKeys;

    // 점검항목 id
    private String day1;
    private String day2;
    private String day3;
    private String day4;
    private String day5;
    private String day6;
    private String day7;
    private String day8;
    private String day9;
    private String day10;
    private String day11;
    private String day12;
    private String day13;
    private String day14;
    private String day15;
    private String day16;
    private String day17;
    private String day18;
    private String day19;
    private String day20;
    private String day21;
    private String day22;
    private String day23;
    private String day24;
    private String day25;
    private String day26;
    private String day27;
    private String day28;
    private String day29;
    private String day30;
    private String day31;

    private String day1Name;
    private String day2Name;
    private String day3Name;
    private String day4Name;
    private String day5Name;
    private String day6Name;
    private String day7Name;
    private String day8Name;
    private String day9Name;
    private String day10Name;
    private String day11Name;
    private String day12Name;
    private String day13Name;
    private String day14Name;
    private String day15Name;
    private String day16Name;
    private String day17Name;
    private String day18Name;
    private String day19Name;
    private String day20Name;
    private String day21Name;
    private String day22Name;
    private String day23Name;
    private String day24Name;
    private String day25Name;
    private String day26Name;
    private String day27Name;
    private String day28Name;
    private String day29Name;
    private String day30Name;
    private String day31Name;


    private String day1C;
    private String day2C;
    private String day3C;
    private String day4C;
    private String day5C;
    private String day6C;
    private String day7C;
    private String day8C;
    private String day9C;
    private String day10C;
    private String day11C;
    private String day12C;
    private String day13C;
    private String day14C;
    private String day15C;
    private String day16C;
    private String day17C;
    private String day18C;
    private String day19C;
    private String day20C;
    private String day21C;
    private String day22C;
    private String day23C;
    private String day24C;
    private String day25C;
    private String day26C;
    private String day27C;
    private String day28C;
    private String day29C;
    private String day30C;
    private String day31C;

    private Boolean disable;
}
