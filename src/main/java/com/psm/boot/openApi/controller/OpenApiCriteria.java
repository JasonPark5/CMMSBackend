package com.psm.boot.openApi.controller;

import lombok.Data;

@Data
public class OpenApiCriteria {
    public String searchNm;
    public String searchCnd;
    public Double lat;
    public Double lon;
}
