package com.psm.boot.base.utils.model;

import lombok.Data;

import java.util.List;

@Data
public class TableHeader {
    private String name;
    private String text;
    private String type;
    private List<TableHeader> child;
}
