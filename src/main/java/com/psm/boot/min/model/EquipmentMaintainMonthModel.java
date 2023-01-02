package com.psm.boot.min.model;

import lombok.Data;

import java.util.List;

@Data
public class EquipmentMaintainMonthModel {
    private String year;
    private String month;
    private List<EquipmentMaintainModel> equipmentMaintainList;
}
