package com.psm.boot.sys.controller;

import lombok.Data;

@Data
public class LangCriteria {

    private String lang;

    private String divide;
    
    private String languageKey;

    public LangCriteria() {
        super();
    }

    public LangCriteria(String lang) {
        super();
        this.lang = lang;
    }

}