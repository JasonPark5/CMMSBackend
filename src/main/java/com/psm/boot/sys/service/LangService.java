package com.psm.boot.sys.service;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.apache.ibatis.annotations.Param;
import org.json.simple.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.psm.boot.base.utils.JsonUtil;
import com.psm.boot.base.utils.MakeExcel;
import com.psm.boot.sys.controller.LangCriteria;
import com.psm.boot.sys.mapper.LangMapper;
import com.psm.boot.sys.model.LangModel;
import com.psm.boot.sys.model.LanguageModel;
@Service
public class LangService {

    @Autowired
    private LangMapper langMapper;

    @Value("${lang.jsonFilePath}")
    private String path;
    @Value("${excel.filepath}")
    private String excelTempPath;
    @Value("${excel.orifilepath}")
    private String orifilepath;
    @Value("${spring.profiles.active}")
    private String springProfiles;

    /**
     * 언어별 메시지/라벨 값을 반환
     *
     * @param lang
     *            언어
     * @return 언어별 메시지/라벨 값
     * @throws Exception
     */
    public LangModel getLangInfo(LangCriteria langCriteria) throws Exception {
        LangModel langObject = new LangModel();

        langObject.setLang(langMapper.getLanguage(langCriteria));
//        langObject.setLabel(langMapper.getLangInfoLabel(langCriteria));
//        langObject.setMessage(langMapper.getLangInfoMessage(langCriteria));

        return langObject;
    }

    /**
     * 언어별 메시지/라벨 값을 반환
     *
     * @param lang
     *            언어
     * @return 언어별 메시지/라벨 값
     * @throws Exception
     */
    public void genLangJson() throws Exception {
        // 라벨
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoLabel(new LangCriteria("kr"))), "kr", "label");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoLabel(new LangCriteria("en"))), "en", "label");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoLabel(new LangCriteria("ja"))), "ja", "label");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoLabel(new LangCriteria("zh_cn"))), "zh_cn", "label");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoLabel(new LangCriteria("zh_tw"))), "zh_tw", "label");
        // 메시지
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoMessage(new LangCriteria("kr"))), "kr", "message");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoMessage(new LangCriteria("en"))), "en", "message");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoMessage(new LangCriteria("ja"))), "ja", "message");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoMessage(new LangCriteria("zh_cn"))), "zh_cn", "message");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLangInfoMessage(new LangCriteria("zh_tw"))), "zh_tw", "message");
    }

    /**
     * 국가별 언어값을 반환
     *
     * @return 국가별 언어값
     * @throws Exception
     */
    public void generatorLanguageJson() throws Exception {
        // 리뉴얼
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLanguage(new LangCriteria("kr"))), "kr", "language");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLanguage(new LangCriteria("en"))), "en", "language");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLanguage(new LangCriteria("ja"))), "ja", "language");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLanguage(new LangCriteria("zh_cn"))), "zh_cn", "language");
        this.updateLangJson(JsonUtil.getJsonStringFromList(langMapper.getLanguage(new LangCriteria("zh_tw"))), "zh_tw", "language");
    }

    public void updateLangJson(JSONArray jsonArray, String lang, String gubun) throws Exception {
        File dirCheck = new File(path);
        dirCheck.setExecutable(false, true);
        dirCheck.setReadable(true);
        dirCheck.setWritable(false, true);
        if (!dirCheck.isDirectory()) {
            dirCheck.mkdirs();
        }

        File file = new File(path + lang + "_" + gubun + ".json");
        System.out.println("### 절대경로 : " + file.getAbsolutePath());
        FileWriter fileWrite = new FileWriter(file.getAbsolutePath());
        try {
            fileWrite.write(jsonArray.toJSONString());
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            fileWrite.flush();
            fileWrite.close();
        }

    }


    public List<LanguageModel> getLanguages(LangCriteria defaultParam) throws Exception {
        return langMapper.getLanguages(defaultParam);
    }
    public int getLanguageExist(LangCriteria defaultParam) throws Exception {
        return langMapper.getLanguageExist(defaultParam.getLanguageKey());
    }
    @Transactional
    public int saveLanguage(List<LanguageModel> model) throws Exception {
        int result = 0;
        for (LanguageModel dom : model) {
            if (dom.getEditFlag().equals("C")) {
                result += langMapper.insertLanguage(dom);
            } else if (dom.getEditFlag().equals("U")) {
                result += langMapper.updateLanguage(dom);
            }
        }
        return result;
    }
    @Transactional
    public int deleteLanguage(List<LanguageModel> model) throws Exception {
        int result = 0;
        for (LanguageModel dom : model) {
            result += langMapper.deleteLanguage(dom);
        }
        return result;
    }
    public byte[] downLanguage(LangCriteria defaultParam) throws Exception {
        File resultFile = null;
        List<LinkedHashMap<String, Object>> getData = langMapper.getDownLanguage(defaultParam);

        MakeExcel _excel = new MakeExcel();
        resultFile = _excel.getExcelFile("LANG.xlsx", getData, new String[] { "sys_language_id", "language_key", "language_kr", "language_en", "language_ja", "language_zh_cn", "language_zh_tw" }, excelTempPath, springProfiles, orifilepath);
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
    public byte[] downLanguageCommCd(LangCriteria defaultParam) throws Exception {
        File resultFile = null;
        List<LinkedHashMap<String, Object>> getData = langMapper.getDownLanguageCommCd(defaultParam);

        MakeExcel _excel = new MakeExcel();
        resultFile = _excel.getExcelFile("LANGCODE.xlsx", getData, new String[] { "code_grp_cd", "code_grp_nm", "code", "code_name_kr", "code_name_en", "code_name_ja", "code_name_zh_cn", "code_name_zh_tw" }, excelTempPath, springProfiles, orifilepath);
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
}
