package com.psm.boot.sys.model;

import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
public class BatchLogModel {
    private String batchHisId;

    private String batchClassName;

    private String batchName;

    private String successYn;

    private int resultCnt;

    private String exceptions;

    private String startDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

    private String endDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());


}