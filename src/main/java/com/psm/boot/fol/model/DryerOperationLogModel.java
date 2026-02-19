package com.psm.boot.fol.model;

import com.psm.boot.base.model.BaseModel;
import lombok.Data;

import java.util.List;

@Data
public class DryerOperationLogModel extends BaseModel {
    // 건조기 운영일지 일련번호
    private String dryerLogId;
    private String operationLogName;
    private String writeUserId;
    private String writeUserName;

    // 작성상태
    private String writeStatusCd;
    private String writeStatusName;

    // 운영일지 일자
    private String logDt;

    // 야간 근무자 아이디
    private String nightWorkerId;
    private String nightWorkerName;

    // 조간 근무자 아이디
    private String dayWorkerId;
    private String dayWorkerName;

    // 석간 근무자 아이디
    private String eveningWorkerId;
    private String eveningWorkerName;

    // 대상 설비
    private String equipmentCd;
    private String equipmentName;

    private List<DryerOperationLogDetailModel> detailList;
    private List<DryerOperationLogDetailModel> detailDeleteList;
}
