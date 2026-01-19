package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class UserManualModel extends BaseModel {
    // 사용자매뉴얼 일련번호
    private String userManualId;

    // 업무명
    private String taskName;

    // 업무키
    private String taskKey;

    // 업무개요
    private String taskSummary;

    // 삭제여부
    private String deleteFlag;

    private String groupId;

    // 시스템 개정번호
    private int sysRevision = 1;
    private String revisionNum;

    // 개정사유
    private String revisionContent;

    private String pdfDownPath;
}
