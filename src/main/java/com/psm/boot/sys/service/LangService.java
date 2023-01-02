package com.psm.boot.sys.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.json.simple.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.psm.boot.base.utils.JsonUtil;
import com.psm.boot.sys.controller.LangCriteria;
import com.psm.boot.sys.mapper.LangMapper;
import com.psm.boot.sys.model.LangModel;
@Service
public class LangService {

    @Autowired
    private LangMapper langMapper;

    @Value("${lang.jsonFilePath}")
    private String path;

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
        langObject.setLabel(langMapper.getLangInfoLabel(langCriteria));
        langObject.setMessage(langMapper.getLangInfoMessage(langCriteria));
        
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

}
