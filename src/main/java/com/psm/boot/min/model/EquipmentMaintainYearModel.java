package com.psm.boot.min.model;

import java.util.List;

import lombok.Data;

@Data
public class EquipmentMaintainYearModel {
    // 년도
    private String year;
    private List<EquipmentMaintainMonthModel> equipmentMaintainMonthList;
}
