package com.psm.boot.sys.mapper;

import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.SequenceCriteria;
import com.psm.boot.sys.model.SequenceModel;

@DefaultConnMapper
public interface SequenceMapper {
	List<SequenceModel> getSequences(SequenceCriteria defaultParam) throws Exception;
	SequenceModel getSequence(SequenceCriteria defaultParam) throws Exception;
    int checkSequence(SequenceCriteria defaultParam) throws Exception;
	int insertSequence(SequenceModel model) throws Exception;
	int updateSequence(SequenceModel model) throws Exception;
	int deleteSequence(SequenceCriteria defaultParam) throws Exception;
}