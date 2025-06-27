package com.psm.boot.mdm.controller;

import com.psm.boot.base.model.ParamModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class UserManualCriteria extends ParamModel {
    private String userManualId;
    private String deleteFlag;
    private String groupId;
}
