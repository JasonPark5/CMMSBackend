package com.psm.boot.sys.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.sys.controller.SequenceCriteria;
import com.psm.boot.sys.mapper.SequenceMapper;
import com.psm.boot.sys.model.SequenceModel;

@Service
@Transactional
public class SequenceService {
	@Autowired
	private SequenceMapper sequenceMapper;

    public List<SequenceModel> getSequences(SequenceCriteria defaultParam) throws Exception {
		return sequenceMapper.getSequences(defaultParam);
    }
    
    public SequenceModel getSequence(SequenceCriteria defaultParam, String sequenceId) throws Exception {
    	defaultParam.setSequenceId(sequenceId);
        return sequenceMapper.getSequence(defaultParam);
    }

    public int checkSequence(SequenceCriteria defaultParam, String sequenceId) throws Exception {
    	defaultParam.setSequenceId(sequenceId);
        return sequenceMapper.checkSequence(defaultParam);
    }
	public void insertSequence(SequenceModel model) throws Exception {
		sequenceMapper.insertSequence(model);
	}
	
	public void updateSequence(SequenceModel model) throws Exception {
		sequenceMapper.updateSequence(model);
	}
	
	public int deleteSequence(String sequenceId) throws Exception {
		SequenceCriteria defaultParam = new SequenceCriteria();
    	defaultParam.setSequenceId(sequenceId);
		return sequenceMapper.deleteSequence(defaultParam);
	}
}