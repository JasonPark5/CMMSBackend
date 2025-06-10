package com.psm.boot.base.utils.model;

import lombok.Data;

import java.util.List;

@Data
public class ChemApiItemResultModel {
    private List<ChemApiItemModel> items;
    private String result_msg;
    private String date;
    private String api_version;
    private String create;
    private String casno;
    private String mttrid;
    private String mttrnm2kor;
    private String neurochemid;
    private String limitRepval;
    private String page;
    private int count;
    private int total;
}
