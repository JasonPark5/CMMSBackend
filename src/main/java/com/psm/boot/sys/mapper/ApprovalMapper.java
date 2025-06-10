package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.sys.model.*;
import org.apache.ibatis.annotations.Param;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.ApprovalCriteria;

@DefaultConnMapper
public interface ApprovalMapper {
	// 결재유형관리
	List<ApprovalTypeModel> getApprovalTypes(ApprovalCriteria defaultParam) throws Exception;
	ApprovalTypeModel getApprovalType(ApprovalCriteria defaultParam) throws Exception;
	int insertApprovalType(ApprovalTypeModel model) throws Exception;
	int updateApprovalType(ApprovalTypeModel model) throws Exception;
	int deleteApprovalType(ApprovalCriteria defaultParam) throws Exception;
	
	// 최근결재라인
	List<ApprovalLineModel> getApprovalLastLines(ApprovalCriteria defaultParam) throws Exception;

	// 결재요청 저장
	int insertApprovalRequest(ApprovalRequestModel model) throws Exception;
	// 결재라인 저장
	int insertApprovalLine(ApprovalLineModel model) throws Exception;

	// 결재이력
	List<ApprovalLineModel> getApprovalLines(ApprovalCriteria defaultParam) throws Exception;
	int getLastLineCount(ApprovalCriteria defaultParam) throws Exception;

	// 결재목록-결재할문서
	List<ApprovalListModel> getApprovalListByTodo(ApprovalCriteria defaultParam) throws Exception;

	// 결재정보
	ApprovalRequestModel getApprovalInfo(ApprovalCriteria defaultParam) throws Exception;

	int updateApprovalLine(ApprovalLineModel model) throws Exception;
	int updateApprovalLineNotUpdateSig(ApprovalLineModel model) throws Exception;
	int updateApprovalRequest(ApprovalRequestModel model) throws Exception;

	// 결재현황-업무연결
	int insertApprovalConnect(ApprovalConnectModel model) throws Exception;
	int deleteApprovalLineReturn(ApprovalCriteria defaultParam) throws Exception;

	// 나의 결재건수
	ApprovalCountModel getApprovalCount(ApprovalCriteria defaultParam) throws Exception;

	int deleteApprovalRequest(@Param("sysApprovalRequestId") String sysApprovalRequestId) throws Exception;
	int deleteApprovalConnect(@Param("sysApprovalRequestId") String sysApprovalRequestId) throws Exception;
	int deleteApprovalLine(@Param("sysApprovalRequestId") String sysApprovalRequestId) throws Exception;

	String getApprovalSignature(@Param("userId") String userId) throws Exception;
	
	ApprovalExistModel getApprovalExist(@Param("approvalTypeCd") String approvalTypeCd, @Param("approvalConnId") String approvalConnId) throws Exception;

	// 결재이양자 목록
	List<ApprovalTransferModel> getApprovalTransfers(ApprovalCriteria defaultParam) throws Exception;
	List<ApprovalTransferModel> getApprovalTransfersByUser(@Param("userId") String userId) throws Exception;
	int insertApprovalTransfer(ApprovalTransferModel model) throws Exception;
	int updateApprovalTransfer(ApprovalTransferModel model) throws Exception;
	int deleteApprovalTransfer(ApprovalTransferModel model) throws Exception;

}