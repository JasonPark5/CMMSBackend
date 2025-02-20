package com.psm.boot.sys.model;

import java.util.HashMap;
import java.util.List;

import lombok.Data;

@Data
public class LangModel {

//    private List<LblDtlModel> label;
    private List<HashMap<String, Object>> label;

//    private List<MsgDtlModel> message;
    private List<HashMap<String, Object>> message;

    private List<HashMap<String, Object>> lang;

}