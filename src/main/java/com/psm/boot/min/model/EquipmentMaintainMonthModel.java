package com.psm.boot.min.model;

import java.util.List;

import lombok.Data;

@Data
public class EquipmentMaintainMonthModel {
    private String year;
    private String month;
    private List<EquipmentMaintainModel> equipmentMaintainList;
}
