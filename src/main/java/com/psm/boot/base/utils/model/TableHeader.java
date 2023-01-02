package com.psm.boot.base.utils.model;

import java.util.List;

import lombok.Data;

@Data
public class TableHeader {
    private String name;
    private String text;
    private String type;
    private List<TableHeader> child;
}
