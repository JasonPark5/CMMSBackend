package com.psm.boot.min.model;

import lombok.Data;

import java.util.List;

@Data
public class EquipmentMaintainYearModel {
    // 년도
    private String year;
    private List<EquipmentMaintainMonthModel> equipmentMaintainMonthList;
}
