package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.MsgCriteria;
import com.psm.boot.sys.mapper.MsgMapper;
import com.psm.boot.sys.model.MsgDtlModel;
import com.psm.boot.sys.model.MsgMstModel;

@Service
@Transactional
public class MsgService {
	@Autowired
	private MsgMapper msgMapper;
	@Autowired
	private LangService langService;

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