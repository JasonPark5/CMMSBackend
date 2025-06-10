package com.psm.boot.sys.service;

import com.psm.boot.base.utils.MakeExcel;
import com.psm.boot.sys.controller.LblCriteria;
import com.psm.boot.sys.mapper.LblMapper;
import com.psm.boot.sys.model.LblDtlModel;
import com.psm.boot.sys.model.LblMstModel;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.*;
import java.util.LinkedHashMap;
import java.util.List;

@Service
@Transactional
public class LblService {
	@Autowired
	private LblMapper lblMapper;
	@Autowired
	private LangService langService;
	@Value("${excel.filepath}")
	private String excelTempPath;
	@Value("${excel.orifilepath}")
	private String orifilepath;
    @Value("${spring.profiles.active}")
    private String springProfiles;

    public List<LblMstModel> selectLblMstList(LblCriteria defaultParam) throws Exception {
		return lblMapper.selectLblMstList(defaultParam);
    }
	public int saveLblMst(List<LblMstModel> model) throws Exception {
		int result = 0;
		for (LblMstModel grp : model) {
			if (grp.getEditFlag().equals("C")) {
				result += lblMapper.insertLblMst(grp);
			} else if (grp.getEditFlag().equals("U")) {
				result += lblMapper.updateLblMst(grp);
			}
		}
		return result;
	}
	public int deleteLblMst(List<LblMstModel> model) throws Exception {
		int result = 0;
		for (LblMstModel mst : model) {
			result += lblMapper.deleteLblMst(mst);
		}
		return result;
	}
    public byte[] excelDownLbls(LblCriteria defaultParam) throws Exception {
    	File resultFile = null;
        List<LinkedHashMap<String, Object>> getData = lblMapper.selectLblDtlDownloads(defaultParam);
        MakeExcel _excel = new MakeExcel();
        
    	resultFile = _excel.getExcelFile("다국어일괄업로드양식.xlsx", getData, new String[] { "mst_cd", "lbl_cd", "lbl_val", "lbl_val_en", "lbl_val_ja", "lbl_val_zh_cn", "lbl_val_zh_tw" }, excelTempPath, springProfiles, orifilepath);
        InputStream inputStream = null;
        try {
            inputStream = new BufferedInputStream(new FileInputStream(resultFile));
            byte[] encoded = Base64.encodeBase64(IOUtils.toByteArray(inputStream));
            String encodedString = new String(encoded);
            return encodedString.getBytes("UTF-8");
        } catch (FileNotFoundException e) {
            return null;
        } finally {
            inputStream.close();
            resultFile.delete();
        }
    }
    
	public int excelUpdateLblDtl(List<LblDtlModel> model) throws Exception {
		int result = 0;
		for (LblDtlModel grp : model) {
			result += lblMapper.updateLblDtl(grp);
		}
		return result;
	}
	
    public List<LblDtlModel> selectLblDtlList(LblCriteria defaultParam, String mstCd) throws Exception {
    	defaultParam.setMstCd(mstCd);
		return lblMapper.selectLblDtlList(defaultParam);
    }
    public LblDtlModel selectLblDtl(LblCriteria defaultParam, String lblCd) throws Exception {
    	defaultParam.setLblCd(lblCd);
        return lblMapper.selectLblDtl(defaultParam);
    }
	public void insertLblDtl(LblDtlModel model) throws Exception {
		lblMapper.insertLblDtl(model);
		langService.genLangJson();
	}
	public void updateLblDtl(LblDtlModel model) throws Exception {
		lblMapper.updateLblDtl(model);
		langService.genLangJson();
	}
	public int deleteLblDtl(String lblCd) throws Exception {
		LblCriteria defaultParam = new LblCriteria();
    	defaultParam.setLblCd(lblCd);
		lblMapper.deleteLblDtl(defaultParam);
		langService.genLangJson();
		return 1;
	}
}