package com.psm.boot.sys.controller;

import lombok.Data;

@Data
public class LangCriteria {

    private String lang;

    private String divide;

    public LangCriteria() {
        super();
    }

    public LangCriteria(String lang) {
        super();
        this.lang = lang;
    }

}