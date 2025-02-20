package com.psm.boot.sys.mapper;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import com.psm.boot.base.database.annotation.DefaultConnMapper;
import com.psm.boot.sys.controller.LangCriteria;
import com.psm.boot.sys.model.LanguageModel;
import org.apache.ibatis.annotations.Param;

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


    /**
     * 언어값을 국가에 맞게 반환
     *
     * @param LangCriteria
     * @return 국가별 언어 값
     * @throws Exception
     */
    public List<HashMap<String, Object>> getLanguage(LangCriteria langCriteria) throws Exception;

    List<LanguageModel> getLanguages(LangCriteria langCriteria) throws Exception;
    int insertLanguage(LanguageModel model) throws Exception;
    int updateLanguage(LanguageModel model) throws Exception;
    int deleteLanguage(LanguageModel model) throws Exception;
    int getLanguageExist(@Param("languageKey") String languageKey) throws Exception;
    List<LinkedHashMap<String, Object>> getDownLanguage(LangCriteria defaultParam) throws Exception;
    List<LinkedHashMap<String, Object>> getDownLanguageCommCd(LangCriteria defaultParam) throws Exception;


}
