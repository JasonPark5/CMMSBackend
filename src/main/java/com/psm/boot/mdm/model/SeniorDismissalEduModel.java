package com.psm.boot.mdm.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

@Data
public class SeniorDismissalEduModel extends BaseModel {
    // 선해임 key
    private String seniorId;

    // 교육과정 일련번호
    private String eduCourseId;

    private String educationCourseName;

}
