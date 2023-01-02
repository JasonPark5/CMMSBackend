package com.psm.boot.base.utils.model;

import lombok.Data;

@Data
public class ChemApiTokenModel {
    private String token_type;
    private String access_token;
    private String expires_in;
}
