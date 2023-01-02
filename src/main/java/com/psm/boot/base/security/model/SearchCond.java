package com.psm.boot.base.security.model;

import java.io.Serializable;

import lombok.Data;

@Data
public class SearchCond implements Serializable {

    private static final long serialVersionUID = 1L;
    private String searchText = "";
    private Boolean useFlag;

    protected SearchCond() {

    }

    public SearchCond(String searchText) {
        super();
        this.searchText = searchText;
    }

    public SearchCond(String searchText, Boolean useFlag) {
        super();
        this.searchText = searchText;
        this.useFlag = useFlag;
    }
}
