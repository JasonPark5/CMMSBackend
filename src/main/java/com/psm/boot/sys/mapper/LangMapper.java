package com.psm.boot.sys.mapper;

import java.util.HashMap;
import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.LangCriteria;

@DefaultConnMapper
public interface LangMapper {

    /**
     * 언어별 라벨 값을 반환
     * 
     * @param langParam
     *            언어 param
     * @return 언어별 라벨 값
     * @throws Exception
     */
    public List<HashMap<String, Object>> getLangInfoLabel(LangCriteria langCriteria) throws Exception;

    /**
     * 언어별 메시지 값을 반환
     * 
     * @param langParam
     *            언어 param
     * @return 언어별 메시지 값
     * @throws Exception
     */
    public List<HashMap<String, Object>> getLangInfoMessage(LangCriteria langCriteria) throws Exception;

}
