package com.psm.boot.sys.service;

import com.psm.boot.base.utils.MakeExcel;
import com.psm.boot.sys.controller.MsgCriteria;
import com.psm.boot.sys.mapper.MsgMapper;
import com.psm.boot.sys.model.MsgDtlModel;
import com.psm.boot.sys.model.MsgMstModel;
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
public class MsgService {
	@Autowired
	private MsgMapper msgMapper;
	@Autowired
	private LangService langService;
	@Value("${excel.filepath}")
	private String excelTempPath;
	@Value("${excel.orifilepath}")
	private String orifilepath;
    @Value("${spring.profiles.active}")
    private String springProfiles;

    public List<MsgMstModel> selectMsgMstList(MsgCriteria defaultParam) throws Exception {
		return msgMapper.selectMsgMstList(defaultParam);
    }
	public int saveMsgMst(List<MsgMstModel> model) throws Exception {
		int result = 0;
		for (MsgMstModel grp : model) {
			if (grp.getEditFlag().equals("C")) {
				result += msgMapper.insertMsgMst(grp);
			} else if (grp.getEditFlag().equals("U")) {
				result += msgMapper.updateMsgMst(grp);
			}
		}
		return result;
	}
	public int deleteMsgMst(List<MsgMstModel> model) throws Exception {
		int result = 0;
		for (MsgMstModel mst : model) {
			result += msgMapper.deleteMsgMst(mst);
		}
		return result;
	}
    public byte[] excelDownMsgs(MsgCriteria defaultParam) throws Exception {
    	File resultFile = null;
        List<LinkedHashMap<String, Object>> getData = msgMapper.selectMsgDtlDownloads(defaultParam);

        MakeExcel _excel = new MakeExcel();
    	resultFile = _excel.getExcelFile("다국어일괄업로드양식.xlsx", getData, new String[] { "mst_cd", "msg_cd", "msg_val", "msg_val_en", "msg_val_ja", "msg_val_zh_cn", "msg_val_zh_tw" }, excelTempPath, springProfiles, orifilepath);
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
	public int excelUpdateMsgDtl(List<MsgDtlModel> model) throws Exception {
		int result = 0;
		for (MsgDtlModel grp : model) {
			result += msgMapper.updateMsgDtl(grp);
		}
		return result;
	}

    public List<MsgDtlModel> selectMsgDtlList(MsgCriteria defaultParam, String mstCd) throws Exception {
    	defaultParam.setMstCd(mstCd);
		return msgMapper.selectMsgDtlList(defaultParam);
    }
    
    public MsgDtlModel selectMsgDtl(MsgCriteria defaultParam, String msgCd) throws Exception {
    	defaultParam.setMsgCd(msgCd);
        return msgMapper.selectMsgDtl(defaultParam);
    }
    
	public void insertMsgDtl(MsgDtlModel model) throws Exception {
		msgMapper.insertMsgDtl(model);
		langService.genLangJson();
	}
	
	public void updateMsgDtl(MsgDtlModel model) throws Exception {
		msgMapper.updateMsgDtl(model);
		langService.genLangJson();
	}
	
	public int deleteMsgDtl(String msgCd) throws Exception {
		MsgCriteria defaultParam = new MsgCriteria();
    	defaultParam.setMsgCd(msgCd);
		msgMapper.deleteMsgDtl(defaultParam);
		langService.genLangJson();
		return 1;
	}
}