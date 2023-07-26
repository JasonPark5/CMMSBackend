package com.psm.boot.sop.service;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.psm.boot.base.config.GlobalSettings;
import com.psm.boot.base.config.JasperSettings;
import com.psm.boot.base.utils.CodeVal;
import com.psm.boot.base.utils.Methods;
import com.psm.boot.base.utils.StepVal;
import com.psm.boot.sop.controller.GasCriteria;
import com.psm.boot.sop.controller.WorkPermitCriteria;
import com.psm.boot.sop.mapper.GasMapper;
import com.psm.boot.sop.mapper.WorkPermitMapper;
import com.psm.boot.sop.model.GasCheckModel;
import com.psm.boot.sop.model.GasCheckPrintModel;
import com.psm.boot.sop.model.GasCheckValueModel;
import com.psm.boot.sop.model.GasPrintModel;
import com.psm.boot.sop.model.SupplementWorkModel;
import com.psm.boot.sop.model.SupplementWorkPrintModel;
import com.psm.boot.sop.model.WorkCheckResultModel;
import com.psm.boot.sop.model.WorkCheckResultPrintModel;
import com.psm.boot.sop.model.WorkMapResultModel;
import com.psm.boot.sop.model.WorkMapResultTypeModel;
import com.psm.boot.sop.model.WorkOverResultModel;
import com.psm.boot.sop.model.WorkPermitModel;
import com.psm.boot.sop.model.WorkPermitPrintModel;
import com.psm.boot.sop.model.WorkPermitStateModel;
import com.psm.boot.sop.model.WorkPermitWorkerModel;
import com.psm.boot.sop.model.WorkProtectiveGearModel;
import com.psm.boot.sop.model.WorkSopAssessmentModel;
import com.psm.boot.sys.controller.CodeCriteria;
import com.psm.boot.sys.model.CodeMstModel;
import com.psm.boot.sys.service.CodeService;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@Service
public class WorkPermitService {
	@Autowired
	private WorkPermitMapper workPermitMapper;
	
	@Autowired
	private GasMapper gasMapper;

	@Autowired
	private CodeService codeService;

	@Autowired
	private JasperSettings jasperSettings;

    public String outputFileName = "";

	@Value("${frontendmobile.url}")
	private String frontEndMobileUrl;

	@Autowired
	private GlobalSettings globalSettings;

	public List<WorkPermitModel> getWorkPermits(WorkPermitCriteria defaultParam) throws Exception {
		return workPermitMapper.getWorkPermits(defaultParam);
    }
    
    public WorkPermitModel getWorkPermit(WorkPermitCriteria defaultParam, String sopWorkPermitId) throws Exception {
    	defaultParam.setSopWorkPermitId(sopWorkPermitId);
    	// 작업허가서 상세 조회
    	WorkPermitModel workPermit = workPermitMapper.getWorkPermit(defaultParam);
    	// 허가서 안전조치 결과 조회
    	defaultParam.setSopWorkTypeCd(CodeVal.SWP_PERMIT_TYPE_1.equals(workPermit.getPermitTypeCd()) ? CodeVal.SWP_WORK_TYPE_1: CodeVal.SWP_WORK_TYPE_2);
    	workPermit.setCheckResults(workPermitMapper.getWorkCheckResults(defaultParam));
    	// 허가서 가스농도 조회
    	defaultParam.setGases(gasMapper.getGases(new GasCriteria(workPermit.getPlantCd())));
    	if (CollectionUtils.isNotEmpty(defaultParam.getGases())) {
    		workPermit.setGases(workPermitMapper.getGasChecks(defaultParam));
    	}
    	// 허가서&보충작업 작업위치 조회
    	workPermit.setMaps(workPermitMapper.getWorkMapResults(defaultParam));
    	if (CollectionUtils.isNotEmpty(workPermit.getMaps())) {
    		for (WorkMapResultModel map : workPermit.getMaps()) {
    			defaultParam.setSopMapResultId(map.getSopMapResultId());
    			map.setResultTypes(workPermitMapper.getWorkMapResultTypes(defaultParam));
    		}
    	}
    	// 허가서 작업자 조회
    	workPermit.setWorkers(workPermitMapper.getWorkPermitWorkers(defaultParam));
    	// 작업위험성평가 조회
    	workPermit.setAssessments(workPermitMapper.getWorkSopAssessments(defaultParam));
    	// 허가서 연장정보 조회
    	workPermit.setOvers(workPermitMapper.getWorkOverResults(defaultParam));
    	// 보호구 조회
    	workPermit.setProtectiveGears(workPermitMapper.getWorkProtectiveGears(defaultParam));
    	
    	// 보충작업 조회
    	workPermit.setSupWorks(workPermitMapper.getSupWorks(defaultParam));
    	if (CollectionUtils.isNotEmpty(workPermit.getSupWorks())) {
    		for (SupplementWorkModel supWork : workPermit.getSupWorks()) {
    	    	// 보충작업 안전조치 결과 조회
    			String sopWorkTypeCd = "";
    			switch (supWork.getSupplementWorkTypeCd()) {
					case CodeVal.SWP_SUPPLYMENT_TYPE_1:
						sopWorkTypeCd = CodeVal.SWP_WORK_TYPE_3;
						break;
					case CodeVal.SWP_SUPPLYMENT_TYPE_2:
						sopWorkTypeCd = CodeVal.SWP_WORK_TYPE_4;
						break;
					case CodeVal.SWP_SUPPLYMENT_TYPE_3:
						sopWorkTypeCd = CodeVal.SWP_WORK_TYPE_5;
						break;
					case CodeVal.SWP_SUPPLYMENT_TYPE_4:
						sopWorkTypeCd = CodeVal.SWP_WORK_TYPE_6;
						break;
					case CodeVal.SWP_SUPPLYMENT_TYPE_5:
						sopWorkTypeCd = CodeVal.SWP_WORK_TYPE_7;
						break;
					case CodeVal.SWP_SUPPLYMENT_TYPE_6:
						sopWorkTypeCd = CodeVal.SWP_WORK_TYPE_8;
						break;
					default:
						break;
				}
    			defaultParam.setSopWorkTypeCd(sopWorkTypeCd);
    			defaultParam.setSupplementWorkTypeCd(supWork.getSupplementWorkTypeCd());
    			supWork.setCheckResults(workPermitMapper.getWorkCheckResults(defaultParam));

    	    	// 보충작업 가스농도 조회
    			supWork.setGases(workPermitMapper.getGasChecks(defaultParam));
    		}
    	}
    	return workPermit;
    }
	public WorkPermitModel getWorkPermitRecent(WorkPermitCriteria defaultParam) throws Exception {
		/**
		 * 자신이 작성한 최신 작업허가서 정보 setting
		 *
		 * 셋팅 항목
		 *  1. 허가서 (허가일, 허가작업일, 작업개요는 가지고 오지 않음)
		 *  2. 안전조치 요구사항 (허가서)
		 *  3. 가스농도 (허가서)
		 *  4. 보호구
		 */
		WorkPermitModel workPermit = workPermitMapper.getWorkPermitRecent(defaultParam);
		if (workPermit != null) {
			// 허가서 안전조치 결과 조회
			defaultParam.setSopWorkTypeCd(CodeVal.SWP_PERMIT_TYPE_1.equals(workPermit.getPermitTypeCd()) ? CodeVal.SWP_WORK_TYPE_1: CodeVal.SWP_WORK_TYPE_2);
			workPermit.setCheckResults(workPermitMapper.getWorkCheckResultRecents(defaultParam));
			// 허가서 가스농도 조회
			defaultParam.setGases(gasMapper.getGases(new GasCriteria(workPermit.getPlantCd())));
			if (CollectionUtils.isNotEmpty(defaultParam.getGases())) {
				workPermit.setGases(workPermitMapper.getGasCheckRecents(defaultParam));
			}
			// 보호구 조회
			workPermit.setProtectiveGears(workPermitMapper.getWorkProtectiveGearRecents(defaultParam));
		}
		return workPermit;
	}

	@Transactional
	public String insertWorkPermit(WorkPermitModel workPermit) throws Exception {
		// 허가서 등록
		workPermitMapper.insertWorkPermit(workPermit);
		
		// 허가서 안전조치 결과 등록
		if (CollectionUtils.isNotEmpty(workPermit.getCheckResults())) {
			for (WorkCheckResultModel checkResult : workPermit.getCheckResults()) {
				checkResult.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkCheckResult(checkResult);
			}
		}
		
    	// 허가서 가스농도측정 등록
		if (CollectionUtils.isNotEmpty(workPermit.getGasChecks())) {
			for (GasCheckModel gas : workPermit.getGasChecks()) {
				gas.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkGasCheck(gas);
				
				// 허가서 가스농도측정치 등록
				if (CollectionUtils.isNotEmpty(gas.getGasValues())) {
					for (GasCheckValueModel gasVal : gas.getGasValues()) {
						gasVal.setSopGasCheckId(gas.getSopGasCheckId());
						workPermitMapper.insertWorkGasCheckValue(gasVal);
					}
				}
			}
		}
		
    	// 허가서&보충작업 작업위치 등록
		if (CollectionUtils.isNotEmpty(workPermit.getMaps())) {
			for (WorkMapResultModel map : workPermit.getMaps()) {
				map.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkWorkMapResult(map);
				
		    	// 허가서&보충작업 작업위치별 허가서, 보충작업 등록
		    	if (CollectionUtils.isNotEmpty(map.getResultTypes())) {
		    		for (WorkMapResultTypeModel resultType : map.getResultTypes()) {
		    			resultType.setSopMapResultId(map.getSopMapResultId());
						workPermitMapper.insertWorkWorkMapResultType(resultType);
		    		}
		    	}
			}
		}
    	// 허가서&보충작업 작업자 등록
		if (CollectionUtils.isNotEmpty(workPermit.getWorkers())) {
			for (WorkPermitWorkerModel worker : workPermit.getWorkers()) {
				worker.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkPermitWorker(worker);
			}
		}
		// 작업위험성평가 등록
		if (CollectionUtils.isNotEmpty(workPermit.getAssessments())) {
			for (WorkSopAssessmentModel assessment : workPermit.getAssessments()) {
				assessment.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkSopAssessment(assessment);
			}
		}
    	// 허가서 연장정보 등록
		if (CollectionUtils.isNotEmpty(workPermit.getOvers())) {
			for (WorkOverResultModel over : workPermit.getOvers()) {
				over.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkOverResult(over);
			}
		}
		// 보호구 등록
		if (CollectionUtils.isNotEmpty(workPermit.getProtectiveGears())) {
			for (WorkProtectiveGearModel protectiveGear : workPermit.getProtectiveGears()) {
				protectiveGear.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkProtectiveGear(protectiveGear);
			}
		}
    	
    	// 보충작업 등록
		if (CollectionUtils.isNotEmpty(workPermit.getSupWorks())) {
			for (SupplementWorkModel supWork : workPermit.getSupWorks()) {
				supWork.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertSupWork(supWork);
				
		    	// 보충작업 안전조치 결과 등록
				if (CollectionUtils.isNotEmpty(supWork.getCheckResults())) {
					for (WorkCheckResultModel checkResult : supWork.getCheckResults()) {
						checkResult.setSopWorkPermitId(workPermit.getSopWorkPermitId());
						workPermitMapper.insertWorkCheckResult(checkResult);
					}
				}
		    	// 보충작업 가스농도측정 등록
				if (CollectionUtils.isNotEmpty(supWork.getGasChecks())) {
					for (GasCheckModel gas : supWork.getGasChecks()) {
						gas.setSopWorkPermitId(supWork.getSopWorkPermitId());
						workPermitMapper.insertWorkGasCheck(gas);
						
						// 보충작업 가스농도측정치 등록
						if (CollectionUtils.isNotEmpty(gas.getGasValues())) {
							for (GasCheckValueModel gasVal : gas.getGasValues()) {
								gasVal.setSopGasCheckId(gas.getSopGasCheckId());
								workPermitMapper.insertWorkGasCheckValue(gasVal);
							}
						}
					}
				}
			}
		}
		return workPermit.getSopWorkPermitId();
	}
	
	@Transactional
	public String updateWorkPermit(WorkPermitModel workPermit) throws Exception {
		// 허가서 수정
		workPermitMapper.updateWorkPermit(workPermit);
		
		// 허가서 안전조치 결과 수정
		if (CollectionUtils.isNotEmpty(workPermit.getCheckResults())) {
			for (WorkCheckResultModel checkResult : workPermit.getCheckResults()) {
				if ("U".equals(checkResult.getEditFlag())) {
					workPermitMapper.updateWorkCheckResult(checkResult);
				} else if ("C".equals(checkResult.getEditFlag())) {
					checkResult.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertWorkCheckResult(checkResult);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteCheckResults())) {
			for (WorkCheckResultModel checkResult : workPermit.getDeleteCheckResults()) {
				workPermitMapper.deleteWorkCheckResult(checkResult.getSopWorkPermitId(), checkResult.getSopCheckItemId());
			}
		}
		
    	// 허가서 가스농도측정 저장
		if (CollectionUtils.isNotEmpty(workPermit.getGasChecks())) {
			for (GasCheckModel gas : workPermit.getGasChecks()) {
				if ("U".equals(gas.getEditFlag())) {
					workPermitMapper.updateWorkGasCheck(gas);
				} else if ("C".equals(gas.getEditFlag())) {
					gas.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertWorkGasCheck(gas);
				}
				
				// 허가서 가스농도측정치 저장
				if (CollectionUtils.isNotEmpty(gas.getGasValues())) {
					for (GasCheckValueModel gasVal : gas.getGasValues()) {
						if ("U".equals(gasVal.getEditFlag())) {
							workPermitMapper.updateWorkGasCheckValue(gasVal);
						} else if ("C".equals(gasVal.getEditFlag())) {
							gasVal.setSopGasCheckId(gas.getSopGasCheckId());
							workPermitMapper.insertWorkGasCheckValue(gasVal);
						}
						
					}
				}
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteGasChecks())) {
			for (GasCheckModel gas : workPermit.getDeleteGasChecks()) {
				workPermitMapper.deleteWorkGasCheck(gas.getSopGasCheckId());
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteGasCheckVals())) {
			for (GasCheckValueModel gasVal : workPermit.getDeleteGasCheckVals()) {
				workPermitMapper.deleteWorkGasCheckValue(gasVal.getSopGasCheckId(), gasVal.getSopGasId());
			}
		}
		
		// 허가서&보충작업 작업위치 수정
		workPermitMapper.deleteWorkWorkMapResultTypeAll(workPermit.getSopWorkPermitId());
		if (CollectionUtils.isNotEmpty(workPermit.getMaps())) {
			for (WorkMapResultModel map : workPermit.getMaps()) {
				if ("U".equals(map.getEditFlag())) {
					workPermitMapper.updateWorkWorkMapResult(map);
				} else if ("C".equals(map.getEditFlag())) {
					map.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertWorkWorkMapResult(map);
				}

				
		    	// 허가서&보충작업 작업위치별 허가서, 보충작업 등록
		    	if (CollectionUtils.isNotEmpty(map.getResultTypes())) {
		    		for (WorkMapResultTypeModel resultType : map.getResultTypes()) {
		    			resultType.setSopMapResultId(map.getSopMapResultId());
						workPermitMapper.insertWorkWorkMapResultType(resultType);
		    		}
		    	}
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteMaps())) {
			for (WorkMapResultModel map : workPermit.getDeleteMaps()) {
				workPermitMapper.deleteWorkWorkMapResult(map.getSopMapResultId());
			}
		}
		// 허가서&보충작업 작업자 수정
		if (CollectionUtils.isNotEmpty(workPermit.getWorkers())) {
			for (WorkPermitWorkerModel worker : workPermit.getWorkers()) {
				if ("U".equals(worker.getEditFlag())) {
					workPermitMapper.updateWorkPermitWorker(worker);
				} else if ("C".equals(worker.getEditFlag())) {
					worker.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertWorkPermitWorker(worker);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteWorkers())) {
			for (WorkPermitWorkerModel worker : workPermit.getDeleteWorkers()) {
				workPermitMapper.deleteWorkPermitWorker(worker.getSopWorkPermitId(), worker.getSopWorkerId());
			}
		}
		// 작업위험성평가 수정
		if (CollectionUtils.isNotEmpty(workPermit.getAssessments())) {
			for (WorkSopAssessmentModel assessment : workPermit.getAssessments()) {
				if ("U".equals(assessment.getEditFlag())) {
					workPermitMapper.updateWorkSopAssessment(assessment);
				} else if ("C".equals(assessment.getEditFlag())) {
					assessment.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertWorkSopAssessment(assessment);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteAssessments())) {
			for (WorkSopAssessmentModel assessment : workPermit.getDeleteAssessments()) {
				workPermitMapper.deleteWorkSopAssessment(assessment.getSopWorkSopAssessmentId());
			}
		}
		// 허가서 연장정보 수정
		if (CollectionUtils.isNotEmpty(workPermit.getOvers())) {
			for (WorkOverResultModel over : workPermit.getOvers()) {
				if ("U".equals(over.getEditFlag())) {
					workPermitMapper.updateWorkOverResult(over);
				} else if ("C".equals(over.getEditFlag())) {
					over.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertWorkOverResult(over);
				}
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteOvers())) {
			for (WorkOverResultModel over : workPermit.getDeleteOvers()) {
				workPermitMapper.deleteWorkOverResult(over.getSopOverResultId());
			}
		}
		// 보호구 등록
		workPermitMapper.deleteWorkProtectiveGearAll(workPermit.getSopWorkPermitId());
		if (CollectionUtils.isNotEmpty(workPermit.getProtectiveGears())) {
			for (WorkProtectiveGearModel protectiveGear : workPermit.getProtectiveGears()) {
				protectiveGear.setSopWorkPermitId(workPermit.getSopWorkPermitId());
				workPermitMapper.insertWorkProtectiveGear(protectiveGear);
			}
		}
		
		// 보충작업 저장
		if (CollectionUtils.isNotEmpty(workPermit.getDeleteSupWorks())) {
			for (SupplementWorkModel supWork : workPermit.getDeleteSupWorks()) {
				workPermitMapper.deleteSupWork(supWork.getSopWorkPermitId(), supWork.getSupplementWorkTypeCd());
			}
		}
		if (CollectionUtils.isNotEmpty(workPermit.getSupWorks())) {
			for (SupplementWorkModel supWork : workPermit.getSupWorks()) {
				if ("U".equals(supWork.getEditFlag())) {
					// 보충작업 수정
					workPermitMapper.updateSupWork(supWork);
				} else if ("C".equals(supWork.getEditFlag())) {
					// 보충작업 등록
					supWork.setSopWorkPermitId(workPermit.getSopWorkPermitId());
					workPermitMapper.insertSupWork(supWork);
				}
				
				// 보충작업 안전조치 결과 수정
				if (CollectionUtils.isNotEmpty(supWork.getCheckResults())) {
					for (WorkCheckResultModel checkResult : supWork.getCheckResults()) {
						if ("U".equals(checkResult.getEditFlag())) {
							workPermitMapper.updateWorkCheckResult(checkResult);
						} else if ("C".equals(checkResult.getEditFlag())) {
							checkResult.setSopWorkPermitId(workPermit.getSopWorkPermitId());
							workPermitMapper.insertWorkCheckResult(checkResult);
						}
					}
				}
				// 보충작업 가스농도 수정
				if (CollectionUtils.isNotEmpty(supWork.getGasChecks())) {
					for (GasCheckModel gas : supWork.getGasChecks()) {
						if ("U".equals(gas.getEditFlag())) {
							workPermitMapper.updateWorkGasCheck(gas);
						} else if ("C".equals(gas.getEditFlag())) {
							gas.setSopWorkPermitId(supWork.getSopWorkPermitId());
							workPermitMapper.insertWorkGasCheck(gas);
						}
						
						// 보충작업 가스농도측정치 등록
						if (CollectionUtils.isNotEmpty(gas.getGasValues())) {
							for (GasCheckValueModel gasVal : gas.getGasValues()) {
								if ("U".equals(gasVal.getEditFlag())) {
									workPermitMapper.updateWorkGasCheckValue(gasVal);
								} else if ("C".equals(gasVal.getEditFlag())) {
									gasVal.setSopGasCheckId(gas.getSopGasCheckId());
									workPermitMapper.insertWorkGasCheckValue(gasVal);
								}
							}
						}
					}
				}
			}
		}
		return workPermit.getSopWorkPermitId();
	}
	
	@Transactional
	public int deleteWorkPermit(String sopWorkPermitId) throws Exception {
		// 허가서&보충작업 안전조치 결과 삭제
		workPermitMapper.deleteWorkCheckResultAll(sopWorkPermitId);
		// 허가서&보충작업 가스농도 측정치 삭제
		workPermitMapper.deleteWorkGasCheckValueAll(sopWorkPermitId);
		// 허가서&보충작업 가스농도 삭제
		workPermitMapper.deleteWorkGasCheckAll(sopWorkPermitId);
		// 허가서&보충작업 작업위치별 허가서, 보충작업 삭제
		workPermitMapper.deleteWorkWorkMapResultTypeAll(sopWorkPermitId);
		// 허가서&보충작업 작업위치 삭제
		workPermitMapper.deleteWorkWorkMapResultAll(sopWorkPermitId);
		// 허가서&보충작업 작업자 삭제
		workPermitMapper.deleteWorkPermitWorkerAll(sopWorkPermitId);
		// 작업위험성평가 삭제
		workPermitMapper.deleteWorkSopAssessmentAll(sopWorkPermitId);
		// 허가서 연장정보 삭제
		workPermitMapper.deleteWorkOverResultAll(sopWorkPermitId);
		// 보호구 삭제
		workPermitMapper.deleteWorkProtectiveGearAll(sopWorkPermitId);

    	// 보충작업 삭제
		workPermitMapper.deleteSupWorkAll(sopWorkPermitId);
		// 허가서 삭제
		workPermitMapper.deleteWorkPermit(sopWorkPermitId);
		return 1;
	}

	@Transactional
	public String approvalWorkPermit(WorkPermitModel workPermit) throws Exception {
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}

	@Transactional
	public int updateWorkPermitApproval(WorkPermitModel workPermit) throws Exception {
		workPermit.setSwpStepCd(StepVal.SWP_2);
		return workPermitMapper.updateWorkPermitApproval(workPermit);
	}

	@Transactional
	public String overWorkPermit(WorkPermitModel workPermit) throws Exception {
		workPermit.setSwpStepCd(StepVal.SWP_3);
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}

	@Transactional
	public String cancelWorkPermit(WorkPermitModel workPermit) throws Exception {
		workPermit.setSwpStepCd(StepVal.SWP_4);
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}

	@Transactional
	public String completeWorkPermit(WorkPermitModel workPermit) throws Exception {
		workPermit.setSwpStepCd(StepVal.SWP_5);
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}
	
	@Transactional
	public String requestWorkPermit(WorkPermitModel workPermit) throws Exception {
		switch (workPermit.getSwpWorkRequestType()) {
			case "appr":
				workPermit.setSwpWorkRequestCd(CodeVal.SWP_REQEUST_1);
				break;
			case "over":
				workPermit.setSwpWorkRequestCd(CodeVal.SWP_REQEUST_2);
				break;
			case "cancel":
				workPermit.setSwpWorkRequestCd(CodeVal.SWP_REQEUST_3);
				break;
			case "complete":
				workPermit.setSwpWorkRequestCd(CodeVal.SWP_REQEUST_4);
				break;
			default:
				break;
		}
		// 반려사유 초기화
		workPermit.setReturnRemark("");
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}
	
	@Transactional
	public String requestRejectWorkPermit(WorkPermitModel workPermit) throws Exception {
		workPermit.setSwpWorkRequestCd("");
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}
	
	@Transactional
	public String reqApprovalWorkPermit(WorkPermitModel workPermit) throws Exception {
		switch (workPermit.getSwpWorkRequestCd()) {
		case CodeVal.SWP_REQEUST_2:
			workPermit.setSwpStepCd(StepVal.SWP_3);
			break;
		case CodeVal.SWP_REQEUST_3:
			workPermit.setSwpStepCd(StepVal.SWP_4);
			break;
		case CodeVal.SWP_REQEUST_4:
			workPermit.setSwpStepCd(StepVal.SWP_5);
			break;
		default:
			break;
		}
		// 반려사유 초기화
		workPermit.setReturnRemark("");
		// 작업허가요청 초기화
		workPermit.setSwpWorkRequestCd("");
		this.updateWorkPermit(workPermit);
		return workPermit.getSopWorkPermitId();
	}

	public File printWorkPermit(WorkPermitCriteria defaultParam, String sopWorkPermitId) throws Exception {
		defaultParam.setSopWorkPermitId(sopWorkPermitId);
		// 허가서 데이터 조회
		WorkPermitPrintModel data = workPermitMapper.getWorkPermitPrint(defaultParam);
    	CodeCriteria cc = new CodeCriteria();
    	cc.setSrchUseFlag("Y");
    	List<CodeMstModel> suppleTypes = codeService.selectCodeMstList(cc, "SOP_SUPPLEMENT_WORK_TYPE_CD");

		List<JasperPrint> sheets = new ArrayList<JasperPrint>();
        String[] sheetNames = new String[data.getSupworkCnt()+1];
        sheetNames[0] = ("SPT0000001".equals(data.getPermitTypeCd()) ? "일반" : "화기") + " 작업허가서";
		sheets.add(this.permitPrint(defaultParam, data, suppleTypes));

		if (CollectionUtils.isNotEmpty(suppleTypes)) {
			int index = 1;
			for (CodeMstModel code : suppleTypes) {
				// 보충작업 상세 조회
				defaultParam.setSupplementWorkTypeCd(code.getCode());
				defaultParam.setSopWorkTypeCd(code.getAttrVal1());
				SupplementWorkPrintModel supplementWorkPrintModel = workPermitMapper.getSupWorkPrint(defaultParam);
				if (supplementWorkPrintModel != null) {
					sheets.add(this.supWorkPrint(defaultParam, supplementWorkPrintModel, code));
					sheetNames[index] = supplementWorkPrintModel.getSupplementWorkTypeName() + " 작업";
					index++;
				}
			}
		}

		JRXlsxExporter exporter = new JRXlsxExporter();
		exporter.setExporterInput(SimpleExporterInput.getInstance(sheets));
		exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(outputFileName)));
		SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
		configuration.setSheetNames(sheetNames); //sheets names is an array of the different names.
		configuration.setOnePagePerSheet(false); //remove that it break on new page
		configuration.setDetectCellType(true);
    	configuration.setAutoFitPageHeight(true);
    	configuration.setRemoveEmptySpaceBetweenRows(true);
		exporter.setConfiguration(configuration);
		exporter.exportReport();

		return new File(outputFileName);
	}
    
    public JasperPrint permitPrint(WorkPermitCriteria defaultParam, WorkPermitPrintModel data, List<CodeMstModel> suppleTypes) throws Exception {
		List<WorkPermitPrintModel> datasourceWorkPermit = new ArrayList<WorkPermitPrintModel>();

		String qrImgPath = "";
		try {
			QRCodeWriter writer = new QRCodeWriter();

			String param = "";
			param = frontEndMobileUrl + "/sop/swp/safeWorkPermit?sopWorkPermitId=" + String.valueOf(data.getSopWorkPermitId())
					+ "&permitTypeCd=" + String.valueOf(data.getPermitTypeCd());

			param = new String(param.getBytes(StandardCharsets.UTF_8), "ISO-8859-1");
			BitMatrix matrix = writer.encode(param, BarcodeFormat.QR_CODE, 500, 500);

			int qrColor = 0xff020202;

			String filePath = globalSettings.getFileStorePath() + "/workQrImg/";
			String imgFileName = "workQrImg_" + String.valueOf(data.getSopWorkPermitId()) + ".jpg";

			File folder = new File(filePath);

			if(!folder.exists()) {
				folder.mkdirs();
			}

			MatrixToImageConfig config = new MatrixToImageConfig(qrColor, 0xFFFFFFFF);

			BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix, config);

			ImageIO.write(qrImage, "jpg", new File(filePath + imgFileName));

			qrImgPath = filePath + imgFileName;
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}

		datasourceWorkPermit.add(data);
		JRDataSource datasource = new JRBeanCollectionDataSource(datasourceWorkPermit);

		// 일반, 화기 구분
		if (data.getPermitTypeCd().equals("SPT0000001")) {
			defaultParam.setSopWorkTypeCd("SWT0000001");
		} else if (data.getPermitTypeCd().equals("SPT0000005")){
			defaultParam.setSopWorkTypeCd("SWT0000005");
		}
		List<WorkCheckResultPrintModel> workCheckResultPrintModelList = workPermitMapper.getWorkCheckResultPrints(defaultParam);

		// 가스항목
		defaultParam.setPlantCd(data.getPlantCd());
		List<GasPrintModel> gasPrintModelList = workPermitMapper.getGasPrints(defaultParam);

		// 최대 7개까지만
		if (CollectionUtils.isNotEmpty(gasPrintModelList)) {
			for (int i=0; i<7; i++) {
				if (gasPrintModelList.size() > i) {
					gasPrintModelList.get(i).setSeparator(String.valueOf("seq" + i));
				} else {
					GasPrintModel gasPrintModel = new GasPrintModel();
					gasPrintModel.setSeparator(String.valueOf("seq" + i));
					gasPrintModelList.add(gasPrintModel);
				}
			}
		} else {
			for (int i=0; i<7; i++) {
				GasPrintModel gasPrintModel = new GasPrintModel();
				gasPrintModel.setSeparator(String.valueOf("seq" + i));
				gasPrintModelList.add(gasPrintModel);
			}
		}
		JRDataSource gasDataSource = new JRBeanCollectionDataSource(gasPrintModelList);

		// 가스 농도 측정
		defaultParam.setGasPrints(gasPrintModelList);
		List<GasCheckPrintModel> gasCheckPrintModelList = workPermitMapper.getGasCheckPrints(defaultParam);
		JRDataSource gasCheckDataSource = new JRBeanCollectionDataSource(gasCheckPrintModelList);

		// 안전조치 요구사항
		if (workCheckResultPrintModelList.size() % 3 == 1) {
			workCheckResultPrintModelList.add(new WorkCheckResultPrintModel());
			workCheckResultPrintModelList.add(new WorkCheckResultPrintModel());
		} else if (workCheckResultPrintModelList.size() % 3 == 2) {
			workCheckResultPrintModelList.add(new WorkCheckResultPrintModel());
		}
		int index = workCheckResultPrintModelList.size() / 3;
		List<WorkCheckResultPrintModel> firstCheckResultList = workCheckResultPrintModelList.subList(0, index);
		List<WorkCheckResultPrintModel> secondCheckResultList = workCheckResultPrintModelList.subList(index, index * 2);
		List<WorkCheckResultPrintModel> thirdCheckResultList = workCheckResultPrintModelList.subList(index * 2, workCheckResultPrintModelList.size());

		JRDataSource checkResultDatasource1 = new JRBeanCollectionDataSource(firstCheckResultList);
		JRDataSource checkResultDatasource2 = new JRBeanCollectionDataSource(secondCheckResultList);
		JRDataSource checkResultDatasource3 = new JRBeanCollectionDataSource(thirdCheckResultList);
		
		// 보충작업 체크
		defaultParam.setSuppleTypes(suppleTypes);
		HashMap<String, String> kindMap = workPermitMapper.getSupplementTypePrint(defaultParam);
		
		// 파일경로 setting
		String reportPath = jasperSettings.getWorkPermitNormal();
		String subReportDir = jasperSettings.getWorkPermitSub();

		String fileName = FilenameUtils.getBaseName(reportPath);
		String fileExt = "." + FilenameUtils.getExtension(reportPath);

		File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
		String reportFileName = file.getAbsolutePath();
		outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_"
				+ new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
		
		// Compile the Jasper report from .jrxml to .japser
		JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);
		// 파라미터값
		Map<String, Object> parameters = new HashMap<String, Object>();
		parameters.put("subreport_dir", subReportDir);
		parameters.put("checkResultJasper1", "work_permit_check_result1.jasper");
		parameters.put("checkResultJasper2", "work_permit_check_result2.jasper");
		parameters.put("checkResultJasper3", "work_permit_check_result3.jasper");
		parameters.put("gasCheckJasper", "work_permit_gas_check.jasper");
		parameters.put("gasJasper", "work_permit_gas.jasper");
		parameters.put("checkResultDatasource1", checkResultDatasource1);
		parameters.put("checkResultDatasource2", checkResultDatasource2);
		parameters.put("checkResultDatasource3", checkResultDatasource3);
		parameters.put("gasCheckDataSource", gasCheckDataSource);
		parameters.put("gasDataSource", gasDataSource);
		parameters.put("qrPath", qrImgPath);

		parameters.put("kinds", kindMap);

    	// Fill the report
    	return JasperFillManager.fillReport(jasperReport, parameters, datasource);
    }
    
    public JasperPrint supWorkPrint(WorkPermitCriteria defaultParam, SupplementWorkPrintModel supplementWorkPrintModel, CodeMstModel suppleType) throws Exception {
    	List<SupplementWorkPrintModel> supWork = new ArrayList<SupplementWorkPrintModel>();
    	supWork.add(supplementWorkPrintModel);
    	JRDataSource datasource = new JRBeanCollectionDataSource(supWork);

		InputStream stream = null;
		if (StringUtils.isNotBlank(supplementWorkPrintModel.getSketchSrc())) {
			Decoder decoder = Base64.getDecoder();
			byte[] decodedBytes = decoder.decode(supplementWorkPrintModel.getSketchSrc().split(",")[1]);
			stream = new ByteArrayInputStream(decodedBytes);
			supplementWorkPrintModel.setSketchStream(stream);
		}
		// 보충작업 안전조치 요구사항 조회
		List<WorkCheckResultPrintModel> workCheckResultPrintModels = workPermitMapper.getWorkCheckResultPrints(defaultParam);
		if (workCheckResultPrintModels.size() % 2 == 1) {
			workCheckResultPrintModels.add(new WorkCheckResultPrintModel());
		}
		JRDataSource checkResultDatasource1 = new JRBeanCollectionDataSource(workCheckResultPrintModels.subList(0, workCheckResultPrintModels.size() / 2));
		JRDataSource checkResultDatasource2 = new JRBeanCollectionDataSource(workCheckResultPrintModels.subList(workCheckResultPrintModels.size() / 2
				, workCheckResultPrintModels.size()));
		
		defaultParam.setPlantCd(supplementWorkPrintModel.getPlantCd());
		List<GasPrintModel> gasSubPrintModelList = workPermitMapper.getGasPrints(defaultParam);


		if (CollectionUtils.isNotEmpty(gasSubPrintModelList)) {
			for (int i = 0; i < 7; i++) {
				if (gasSubPrintModelList.size() > i) {
					gasSubPrintModelList.get(i).setSeparator(String.valueOf("seq" + i));
				} else {
					GasPrintModel gasPrintModel = new GasPrintModel();
					gasPrintModel.setSeparator(String.valueOf("seq" + i));
					gasSubPrintModelList.add(gasPrintModel);
				}
			}
		} else {
			for (int i = 0; i < 7; i++) {
				GasPrintModel gasPrintModel = new GasPrintModel();
				gasPrintModel.setSeparator(String.valueOf("seq" + i));
				gasSubPrintModelList.add(gasPrintModel);
			}
		}
		JRDataSource gasDataSource = new JRBeanCollectionDataSource(gasSubPrintModelList);
	
		// 가스 농도 측정
		defaultParam.setGasPrints(gasSubPrintModelList);
		JRDataSource gasCheckDataSource = new JRBeanCollectionDataSource(workPermitMapper.getGasCheckPrints(defaultParam));
		
		// 파일경로 setting
		String reportPath = "";
		String subReportDir = "";

		switch (suppleType.getCode()) {
			case "SSWT000001":
				// 밀폐공간
				reportPath = jasperSettings.getSupWorkConfinedSpace();
				subReportDir = jasperSettings.getSupWorkConfinedSpaceSub();
    			break;
			case "SSWT000005":
				// 정전
				reportPath = jasperSettings.getSupWorkBlackout();
				subReportDir = jasperSettings.getSupWorkBlackoutSub();
    			break;
			case "SSWT000010":
				// 방사선
				reportPath = jasperSettings.getSupWorkRadiation();
				subReportDir = jasperSettings.getSupWorkRadiationSub();
    			break;
			case "SSWT000015":
				// 굴착
				reportPath = jasperSettings.getSupWorkExcavation();
				subReportDir = jasperSettings.getSupWorkExcavationSub();
    			break;
			case "SSWT000020":
				// 고소
				reportPath = jasperSettings.getSupWorkHighPlace();
				subReportDir = jasperSettings.getSupWorkHighPlaceSub();
    			break;
			case "SSWT000025":
				// 중장비
				reportPath = jasperSettings.getSupWorkHeavyEquipment();
				subReportDir = jasperSettings.getSupWorkHeavyEquipmentSub();
    			break;
		}

		String fileName = FilenameUtils.getBaseName(reportPath);
		String fileExt = "." + FilenameUtils.getExtension(reportPath);

		File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
		String reportFileName = file.getAbsolutePath();
		outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_"
				+ new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
    	
    	// Compile the Jasper report from .jrxml to .japser
    	JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);
    	// 파라미터값
    	Map<String, Object> parameters = new HashMap<String, Object>();
    	parameters.put("subreport_dir", subReportDir);
    	parameters.put("checkResultJasper1", "work_permit_check_result1.jasper");
    	parameters.put("checkResultJasper2", "work_permit_check_result2.jasper");
    	parameters.put("gasCheckJasper", "work_permit_gas_check.jasper");
    	parameters.put("gasJasper", "work_permit_gas.jasper");
    	parameters.put("checkResultDatasource1", checkResultDatasource1);
    	parameters.put("checkResultDatasource2", checkResultDatasource2);
    	parameters.put("gasCheckDataSource", gasCheckDataSource);
    	parameters.put("gasDataSource", gasDataSource);
    	
    	// Fill the report
    	return JasperFillManager.fillReport(jasperReport, parameters, datasource);
    }

	public List<WorkPermitStateModel> getWorkPermitState(WorkPermitCriteria defaultParam) throws Exception {
		return workPermitMapper.getWorkPermitState(defaultParam);
    }
}
