package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class SeniorDismissalStatusEduModel extends BaseModel {
    // 선해임 key
    private String educationCourseName;

    // 교육과정 일련번호
    private String educationCycleName;

    private String eduNextDate;

    private String evaluationDate;
}
