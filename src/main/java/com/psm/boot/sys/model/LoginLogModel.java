package com.psm.boot.sys.model;

import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Data
public class LoginLogModel  {
    private String plantName;
    private String empNo;
    private String deptName;
    // 로그번호
    private String sysLoginLogId;
    private String deviceType;

    // 로그타입
    private String loginType;
    private String loginTypeName;

    // 사용자코드
    private String connUserId;

    // 사용자이름
    private String connUserNm;

    // 사용자토큰
    private String connUserToken;

    // 에러여부
    private String connErrorYn;

    // 에러메시지
    private String connErrorMsg;

    // 사용자IP
    private String connIp;

    // 입력일시
    private String insertDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

    // 로그아웃일시
    private String logoutDt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

}