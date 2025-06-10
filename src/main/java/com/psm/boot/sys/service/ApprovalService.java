package com.psm.boot.sys.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.psm.boot.sys.model.*;
import com.psm.boot.wod.model.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.min.mapper.EquipmentPlanMapper;
import com.psm.boot.sop.mapper.WorkPermitMapper;
import com.psm.boot.sp.mapper.MaterialMapper;
import com.psm.boot.sp.model.MaterialOutModel;
import com.psm.boot.sys.controller.ApprovalCriteria;
import com.psm.boot.sys.mapper.ApprovalMapper;
import com.psm.boot.wod.controller.WorkOrderCriteria;
import com.psm.boot.wod.mapper.WorkOrderMapper;
import com.psm.boot.wod.mapper.WorkOrderResultMapper;
import com.psm.boot.wod.mapper.WorkRequestMapper;

@Service
@Transactional
public class ApprovalService {
	@Autowired
	private ApprovalMapper approvalMapper;
	@Autowired
	private EnvSetMstService envSetMstService;
	@Autowired
	private WorkPermitMapper workPermitMapper;
	@Autowired
	private EquipmentPlanMapper equipmentPlanMapper;
	@Autowired
	private WorkRequestMapper workRequestMapper;
	@Autowired
	private WorkOrderMapper workOrderMapper;
	@Autowired
	private WorkOrderResultMapper workOrderResultMapper;

	@Autowired
	private MaterialMapper materialMapper;
	

	// 결재유형관리
    public List<ApprovalTypeModel> getApprovalTypes(ApprovalCriteria defaultParam) throws Exception {
		return approvalMapper.getApprovalTypes(defaultParam);
    }
    public ApprovalTypeModel getApprovalType(ApprovalCriteria defaultParam, String approvalTypeCd) throws Exception {
    	defaultParam.setApprovalTypeCd(approvalTypeCd);
    	return approvalMapper.getApprovalType(defaultParam);
    }
	public void insertApprovalType(ApprovalTypeModel model) throws Exception {
		approvalMapper.insertApprovalType(model);
	}
	public void updateApprovalType(ApprovalTypeModel model) throws Exception {
		approvalMapper.updateApprovalType(model);
	}
	public int deleteApprovalType(String approvalTypeCd) throws Exception {
		ApprovalCriteria defaultParam = new ApprovalCriteria();
    	defaultParam.setApprovalTypeCd(approvalTypeCd);
		return approvalMapper.deleteApprovalType(defaultParam);
	}

	// 최근결재라인
    public List<ApprovalLineModel> getApprovalLastLines(ApprovalCriteria defaultParam) throws Exception {
    	List<ApprovalLineModel> _list = approvalMapper.getApprovalLastLines(defaultParam);
    	if (defaultParam.getPassFlag().equals("Y")) {
    		return _list;
    	} else {
        	int icnt=0;
        	boolean isReturn = false;
        	for(ApprovalLineModel list: _list) {
        		if (list.getApprovalKindCd().equals("AKC0000010")) {
        			isReturn = true;
        			break;
        		}
        		icnt++;
        	}
        	if (isReturn) {
            	List<ApprovalLineModel> _result = new ArrayList<ApprovalLineModel>();
            	for(int i=icnt; i<_list.size(); i++) {
            		if (_list.get(i).getApprovalKindCd().equals("AKC0000010")) {
                		_list.get(i).setApprovalKindCd("AKC0000001");
                		_list.get(i).setApprovalKindName("상신");
            		}
            		_result.add(_list.get(i));
            	}
        		return _result;
        	} else {
        		return _list;
        	}
    	}
    }


	// 결재요청 저장
    @Transactional
	public String insertApprovalRequest(ApprovalRequestSaveModel model) throws Exception {
    	ApprovalRequestModel _model = model.getApprovalRequestModel();
    	String result = "";
		ApprovalExistModel _exist = approvalMapper.getApprovalExist(_model.getApprovalTypeCd(), _model.getApprovalConnId());
			if (_exist == null) {
	    	String dt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
			_model.setRequestDt(dt);
			approvalMapper.insertApprovalRequest(_model);
			insertApprovalLine(model.getApprovalLineModel(), _model.getSysApprovalRequestId(), dt, model.getElectronSignature());
			
			ApprovalConnectModel _result = new ApprovalConnectModel();
			_result.setSysApprovalRequestId(_model.getSysApprovalRequestId());
			_result.setApprovalTypeCd(_model.getApprovalTypeCd());
			_result.setApprovalConnId(_model.getApprovalConnId());
			approvalMapper.insertApprovalConnect(_result);
	    	
	    	// 업무별 상태변경 (결재업무 추가시 상태변경 호출)
	    	switch(_model.getApprovalTypeCd()) {
	    		case "APTC000004": // 작업요청 승인요청
	    			WorkRequestModel _step = new WorkRequestModel();
	    			_step.setWoRequestId(_model.getApprovalConnId());
	    			_step.setWoWorkReqStepCd("WWRSC00002"); // 승인요청 중
	    			_step.setChgUserId(model.getRegUserId());
	    			workRequestMapper.updateWorkRequestStep(_step);
	    			break;
	    		case "APTC000005": // 정비오더 승인요청
	    			WorkOrderPlanModel _step2 = new WorkOrderPlanModel();
	    			_step2.setWorkPlanId(_model.getApprovalConnId());
	    			_step2.setWoWorkPlanStepCd("WWPSC00002"); // 승인요청 중
	    			_step2.setChgUserId(model.getRegUserId());
	    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step2);
	    			break;
	    		case "APTC000006": // 작업결과 승인요청
	    			WorkOrderPlanModel _step3 = new WorkOrderPlanModel();
	    			_step3.setWorkPlanId(_model.getApprovalConnId());
	    			_step3.setWoWorkPlanStepCd("WWPSC00004"); // 승인요청 중
	    			_step3.setChgUserId(model.getRegUserId());
	    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step3);
	    			break;
	    	}
    		result = _model.getSysApprovalRequestId();
		} else {
    		result = "DUPLICATE";
    		model.setApprovalExistModel(_exist);
		}
    	
		return result;
	}
	// 결재요청 저장(재상신)
    @Transactional
	public String updateApprovalRequest(ApprovalRequestSaveModel model) throws Exception {
    	ApprovalRequestModel _model = model.getApprovalRequestModel();
    	String dt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
		_model.setApprovalStatusCd("ASC0000001");
		_model.setSysApprovalRequestId(model.getSysApprovalRequestId());
		approvalMapper.updateApprovalRequest(_model);
		
		ApprovalCriteria param = new ApprovalCriteria();
		param.setApprovalKindCd("AKC0000009");
		param.setSysApprovalRequestId(model.getSysApprovalRequestId());
		approvalMapper.deleteApprovalLineReturn(param);
		
		insertApprovalLine(model.getApprovalLineModel(), _model.getSysApprovalRequestId(), dt, model.getElectronSignature());
    	

		ApprovalRequestModel requestModel = approvalMapper.getApprovalInfo(new ApprovalCriteria(_model.getSysApprovalRequestId()));
    	// 업무별 상태변경 (결재업무 추가시 상태변경 호출)
    	switch(requestModel.getApprovalTypeCd()) {
    		case "APTC000004": // 작업요청 승인요청
    			WorkRequestModel _step = new WorkRequestModel();
    			_step.setWoRequestId(requestModel.getApprovalConnId());
    			_step.setWoWorkReqStepCd("WWRSC00002"); // 승인요청 중
    			_step.setChgUserId(requestModel.getRegUserId());
    			workRequestMapper.updateWorkRequestStep(_step);
    			break;
    		case "APTC000005": // 작업계획 승인요청
    			WorkOrderPlanModel _step2 = new WorkOrderPlanModel();
    			_step2.setWorkPlanId(_model.getApprovalConnId());
    			_step2.setWoWorkPlanStepCd("WWPSC00002"); // 승인요청 중
    			_step2.setChgUserId(model.getRegUserId());
    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step2);
    			break;
    		case "APTC000006": // 작업결과 승인요청
    			WorkOrderPlanModel _step3 = new WorkOrderPlanModel();
    			_step3.setWorkPlanId(_model.getApprovalConnId());
    			_step3.setWoWorkPlanStepCd("WWPSC00004"); // 승인요청 중
    			_step3.setChgUserId(model.getRegUserId());
    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step3);
    			break;
    	}
		return _model.getSysApprovalRequestId();
	}
	// 결재라인 저장
	private void insertApprovalLine(List<ApprovalLineModel> model, String sysApprovalRequestId, String dt, String electronSignature) throws Exception {
		for (ApprovalLineModel dom : model) {
			dom.setSysApprovalRequestId(sysApprovalRequestId);
			if (dom.getApprovalStatusCd().equals("ASC0000000")) {
				// 결재요청일경우 결재일시 현시간 저장
				dom.setApprovalDt(dt);
				dom.setElectronSignature(electronSignature);
			} else {
				dom.setApprovalDt(null);
			}
			approvalMapper.insertApprovalLine(dom);
		}
	}

	// 결재이력
    public List<ApprovalLineModel> getApprovalLines(ApprovalCriteria defaultParam) throws Exception {
		return approvalMapper.getApprovalLines(defaultParam);
    }

	// 결재목록-결재할문서
    public List<ApprovalListModel> getApprovalListByTodo(ApprovalCriteria defaultParam) throws Exception {
		return approvalMapper.getApprovalListByTodo(defaultParam);
    }
    
    // 결재정보
    public ApprovalRequestModel getApprovalInfo(ApprovalCriteria defaultParam) throws Exception {
		EnvSetMstModel _env = envSetMstService.getEnvSetMst("APPROVE_SIGNATURE");
		ApprovalRequestModel model = approvalMapper.getApprovalInfo(defaultParam);
		model.setSignatureFlag(_env.getAttrVal01());
    	return model;
    }

    // 나의 결재건수
    public ApprovalCountModel getApprovalCount(ApprovalCriteria defaultParam) throws Exception {
    	return approvalMapper.getApprovalCount(defaultParam);
    }

	// 결재처리(결재라인)
    @Transactional
	public int saveApprovalLine(ApprovalRequestSaveModel model) throws Exception {
    	int result = 0;
    	ApprovalLineModel _modellineUser = model.getApprovalUser();
    	ApprovalLineModel _modellineNext = model.getApprovalNext();
    	ApprovalRequestModel _modelRequest = model.getApprovalRequestModel();
    	
    	String dt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    	
    	_modellineUser.setApprovalDt(dt);
    	result += approvalMapper.updateApprovalLine(_modellineUser);
    	if (StringUtil.isEmpty(_modellineNext.getSysApprovalRequestId())) { // 최종완료
    		ApprovalRequestModel _model = new ApprovalRequestModel();
    		_model.setApprovalStatusCd("ASC9999999");
    		_model.setSysApprovalRequestId(_modellineUser.getSysApprovalRequestId());
        	result += approvalMapper.updateApprovalRequest(_model);
        	
        	// 업무별 상태변경 (결재업무 추가시 상태변경 호출)
        	switch(_modelRequest.getApprovalTypeCd()) {
	    		case "APTC000001": // 작업허가서 승인완료 처리
	        		workPermitMapper.updateWorkPermitStatus(_modelRequest.getApprovalConnId());
	    			break;
        		case "APTC000003": // 예방점검 완료 처리
					equipmentPlanMapper.updateDailyPlanStatus(_modelRequest.getApprovalConnId());
        			break;
        		case "APTC000004": // 작업요청
        			WorkRequestModel _step = new WorkRequestModel();
        			_step.setWoRequestId(_modelRequest.getApprovalConnId());
        			_step.setWoWorkReqStepCd("WWRSC00003"); // 승인 완료
        			_step.setChgUserId(model.getRegUserId());
        			workRequestMapper.updateWorkRequestStep(_step);
        			WorkOrderCriteria _woparam = new WorkOrderCriteria();
        			_woparam.setWoRequestId(_modelRequest.getApprovalConnId());
        			List<WorkOrderPlanModel> _plans = workOrderMapper.getWorkOrderPlanByRequest(_woparam);
        			for (WorkOrderPlanModel _dom : _plans) {
        				_dom.setRegDt(null);
        				_dom.setRegUserId(null);
        				workOrderMapper.insertWorkOrderPlan(_dom);
        				WorkOrderPlanEquipModel _equip = new WorkOrderPlanEquipModel();
        				_equip.setWorkPlanId(_dom.getWorkPlanId());
        				_equip.setMainEquipFlag("Y");
        				_equip.setEquipmentCd(_dom.getEquipmentCd());
        				workOrderMapper.insertWorkOrderPlanEquip(_equip);
        			}
        			break;
        		case "APTC000005": // 작업계획 승인요청
        			WorkOrderPlanModel _step2 = new WorkOrderPlanModel();
        			_step2.setWorkPlanId(_modelRequest.getApprovalConnId());
        			_step2.setWoWorkPlanStepCd("WWPSC00003"); // 승인요청 중
        			_step2.setChgUserId(model.getRegUserId());
        			workOrderMapper.updateWorkOrderPlanByStepAppr(_step2);
        			// 작업계획 정보를 작업결과에 COPY
        			// 작업결과 마스터 저장
        			WorkOrderCriteria param = new WorkOrderCriteria();
        			param.setWorkPlanId(_modelRequest.getApprovalConnId());
        			WorkOrderResultModel _mst = workOrderResultMapper.getWorkOrderResultByPlan(param);
        			_mst.setRegUserId(model.getRegUserId());
        			workOrderResultMapper.insertWorkOrderResult(_mst);
        			// 작업결과별 대상설비 저장
        			param.setWorkResultId(_mst.getWorkResultId());
        			for(WorkOrderResultEquipModel _equip: workOrderResultMapper.getWorkOrderResultEquipByPlan(param)) {
        				workOrderResultMapper.insertWorkOrderResultEquip(_equip);
        			}
        			// 정산규칙 저장
        			for(WorkOrderResultCostModel _cost: workOrderResultMapper.getWorkOrderResultCostByPlan(param)) {
        				workOrderResultMapper.insertWorkOrderResultCost(_cost);
        			}
        			// 작업결과별 작업계획 저장
        			for(WorkOrderResultWorkModel _work: workOrderResultMapper.getWorkOrderResultWorkByPlan(param)) {
            			param.setWorkPlanWorkId(_work.getWorkPlanWorkId());
        				workOrderResultMapper.insertWorkOrderResultWork(_work);
            			param.setWorkResultWorkId(_work.getWorkResultWorkId());
            			// 작업계획별 소요자재 저장
            			for(WorkOrderResultMaterialModel _material: workOrderResultMapper.getWorkOrderResultMaterialByPlan(param)) {
            				workOrderResultMapper.insertWorkOrderResultMaterial(_material);
            			}
            			// 작업계획별 서비스(외주) 저장
            			for(WorkOrderResultServiceModel _service: workOrderResultMapper.getWorkOrderResultServiceByPlan(param)) {
            				workOrderResultMapper.insertWorkOrderResultService(_service);
            			}
            			// 작업계획별 공기구 저장
            			for(WorkOrderResultToolModel _tool: workOrderResultMapper.getWorkOrderResultToolByPlan(param)) {
            				workOrderResultMapper.insertWorkOrderResultTool(_tool);
            			}
            			// 작업계획별 예비품 저장
            			for(WorkOrderResultSpareModel _spare: workOrderResultMapper.getWorkOrderResultSpareByPlan(param)) {
            				workOrderResultMapper.insertWorkOrderResultSpare(_spare);
            			}
            			// 작업계획별 작업자 저장
            			for(WorkOrderResultWorkerModel _worker: workOrderResultMapper.getWorkOrderResultWorkerByPlan(param)) {
            				workOrderResultMapper.insertWorkOrderResultWorker(_worker);
							param.setWorkPlanWorkerId(_worker.getWorkPlanWorkerId());
							for (WorkOrderResultWorkerDailyModel _daily : workOrderResultMapper.getWorkOrderResultWorkerDailyByPlan(param)) {
								_daily.setWorkResultWorkerId(_worker.getWorkResultWorkerId());
								_daily.setWorkResultWorkId(_work.getWorkResultWorkId());
								workOrderResultMapper.insertWorkOrderResultDaily(_daily);
							}
            			}
        			}
        			break;
        		case "APTC000006": // 작업결과 승인요청
        			WorkOrderPlanModel _step3 = new WorkOrderPlanModel();
        			_step3.setWorkPlanId(_modelRequest.getApprovalConnId());
        			_step3.setWoWorkPlanStepCd("WWPSC00009"); //  작업완료
        			_step3.setChgUserId(model.getRegUserId());
        			workOrderMapper.updateWorkOrderPlanByStepAppr(_step3);
        			
        			// 자재출고 이력 저장
        			for(MaterialOutModel _out:  materialMapper.getMaterialOutTargets(_modelRequest.getApprovalConnId())) {
        				materialMapper.insertMaterialOut(_out);
        				materialMapper.updateMaterialStock(_out.getMaterialCd());
        			}
        			break;
        	}
        	
    	} else {
        	result += approvalMapper.updateApprovalLine(_modellineNext);
    	}
		return result;
	}
    
    // 결재반려
    @Transactional
	public int returnApprovalLine(ApprovalRequestSaveModel model) throws Exception {
    	ApprovalLineModel _modellineUser = model.getApprovalUser();
    	ApprovalRequestModel _modelRequest = model.getApprovalRequestModel();
    	
    	String dt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    	
    	_modellineUser.setApprovalDt(dt);
    	approvalMapper.updateApprovalRequest(_modelRequest);

    	
    	// 업무별 상태변경 (결재업무 추가시 상태변경 호출)
    	switch(_modelRequest.getApprovalTypeCd()) {
    		case "APTC000004": // 작업요청 상신
    			WorkRequestModel _step = new WorkRequestModel();
    			_step.setWoRequestId(_modelRequest.getApprovalConnId());
    			_step.setWoWorkReqStepCd("WWRSC00001"); // 작성 중
    			_step.setChgUserId(_modellineUser.getApprovalUserId());
    			workRequestMapper.updateWorkRequestRetrieveStep(_step);
    			break;
    		case "APTC000005": // 작업계획 승인요청
    			WorkOrderPlanModel _step2 = new WorkOrderPlanModel();
    			_step2.setWorkPlanId(_modelRequest.getApprovalConnId());
    			_step2.setWoWorkPlanStepCd("WWPSC00001"); // 작업계획 중
    			_step2.setChgUserId(_modellineUser.getRegUserId());
    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step2);
    			break;
    		case "APTC000006": // 작업결과 승인요청
    			WorkOrderPlanModel _step3 = new WorkOrderPlanModel();
    			_step3.setWorkPlanId(_modelRequest.getApprovalConnId());
    			_step3.setWoWorkPlanStepCd("WWPSC00003"); // 작업결과
    			_step3.setChgUserId(_modellineUser.getRegUserId());
    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step3);
    			break;
    	}
    	
		return approvalMapper.updateApprovalLine(_modellineUser);
	}


	@Transactional
	public int retrieveApproval(String sysApprovalRequestId) throws Exception {
		ApprovalRequestModel requestModel = approvalMapper.getApprovalInfo(new ApprovalCriteria(sysApprovalRequestId));
		List<ApprovalLineModel> lineList = approvalMapper.getApprovalLines(new ApprovalCriteria(sysApprovalRequestId))
				.stream().filter(h -> h.getApprovalStatusCd().equals("ASC0000001")).collect(Collectors.toList());
		int result = 0;

		if (CollectionUtils.isNotEmpty(lineList)) {
			result += approvalMapper.deleteApprovalRequest(sysApprovalRequestId);
			result += approvalMapper.deleteApprovalConnect(sysApprovalRequestId);
			result += approvalMapper.deleteApprovalLine(sysApprovalRequestId);
//			for (ApprovalLineModel model : lineList) {
//				/**
//				 * 결재승인 한 경우 다음 결재자에게 메일 전송 처리
//				 */
//				MailVo mail = new MailVo();
//
//				mail.setTitle("[EHS - 결재회수] "
//						+ requestModel.getApprovalRequestName()
//						+ "" // + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + ")"
//				);
//				mail.setRecipientsId(new String[] {model.getApprovalUserId()});
//				mail.setContents("EHS에서 알림드립니다.<br/>\""+ requestModel.getApprovalRequestName() + "\" 업무 결재 회수되었습니다.");
//				mailService.sendMail(mail);
//			}
		}
    	// 업무별 상태변경 (결재업무 추가시 상태변경 호출)
    	switch(requestModel.getApprovalTypeCd()) {
    		case "APTC000004": // 작업요청
    			WorkRequestModel _step = new WorkRequestModel();
    			_step.setWoRequestId(requestModel.getApprovalConnId());
    			_step.setWoWorkReqStepCd("WWRSC00001"); // 승인요청 중
    			_step.setChgUserId(requestModel.getRegUserId());
    			workRequestMapper.updateWorkRequestRetrieveStep(_step);
    			break;
    		case "APTC000005": // 작업계획 승인요청
    			WorkOrderPlanModel _step2 = new WorkOrderPlanModel();
    			_step2.setWorkPlanId(requestModel.getApprovalConnId());
    			_step2.setWoWorkPlanStepCd("WWPSC00001"); // 작업계획 중
    			_step2.setChgUserId(requestModel.getRegUserId());
    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step2);
    			break;
    		case "APTC000006": // 작업결과 승인요청
    			WorkOrderPlanModel _step3 = new WorkOrderPlanModel();
    			_step3.setWorkPlanId(requestModel.getApprovalConnId());
    			_step3.setWoWorkPlanStepCd("WWPSC00003"); // 작업계획 중
    			_step3.setChgUserId(requestModel.getRegUserId());
    			workOrderMapper.updateWorkOrderPlanByStepAppr(_step3);
    			break;
    	}

		return result;
	}
	
    // 최근결재 사인이미지
    public String getApprovalSignature(ApprovalCriteria defaultParam) throws Exception {
    	return approvalMapper.getApprovalSignature(defaultParam.getUserId());
    }

	// 결재이양자 목록
	public List<ApprovalTransferModel> getApprovalTransfers(ApprovalCriteria defaultParam) throws Exception {
		return approvalMapper.getApprovalTransfers(defaultParam);
	}
	// 결재이양자 저장
	@Transactional
	public int saveApprovalTransfer(List<ApprovalTransferModel> model) throws Exception {
		int result = 0;
		for (ApprovalTransferModel dom : model) {
			if (dom.getEditFlag().equals("C")) {
				result += approvalMapper.insertApprovalTransfer(dom);
			} else if (dom.getEditFlag().equals("U")) {
				result += approvalMapper.updateApprovalTransfer(dom);
			}
		}
		return result;
	}
	// 결재이양자 삭제
	@Transactional
	public int deleteApprovalTransfer(List<ApprovalTransferModel> model) throws Exception {
		int result = 0;
		for (ApprovalTransferModel dom : model) {
			result += approvalMapper.deleteApprovalTransfer(dom);
		}
		return result;
	}
}