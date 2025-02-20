package com.psm.boot.sys.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.sys.model.CodeMstModel;
import com.psm.boot.sys.model.LangModel;
import com.psm.boot.sys.model.LanguageModel;
import com.psm.boot.sys.service.CodeService;
import com.psm.boot.sys.service.LangService;

@RestController
@RequestMapping("/api/system")
public class LangController {

    @Autowired
    private LangService langService;
    @Autowired
    private CodeService codeService;



    // 로그인에서만 사용중임
    @PostMapping("/langs")
    public ResponseEntity<LangModel> langs(@RequestBody LangCriteria langCriteria) throws Exception {
        if (langCriteria == null || langCriteria.getLang() == null) {
            langCriteria.setLang("kr");
        }

        return ResponseEntity.ok().body(langService.getLangInfo(langCriteria));
    }

    // 현재 사용 안하고 있음으로 리뉴얼한 json을 만들어주는 api로 사용
    @GetMapping("/lang/json")
    public void genLangJson() throws Exception {
        langService.generatorLanguageJson();
    }

    /**
     * 다국어 목록
     * @param
     * @return
     */
    @GetMapping(value = "/lang/languages")
    public ResponseEntity<List<LanguageModel>> getLanguages(@ModelAttribute LangCriteria defaultParam) throws Exception {
        return ResponseEntity.ok().body(langService.getLanguages(defaultParam));
    }

    /**
     * 다국어 키 중복체크
     * @param defaultParam
     * @return
     */
    @GetMapping(value="/lang/language/check")
    public ResponseEntity<Integer> getLanguageExist(@ModelAttribute LangCriteria defaultParam) throws Exception {
        return ResponseEntity.ok(langService.getLanguageExist(defaultParam));
    }

    /**
     * 다국어 저장
     * @param
     * @return
     */
    @PostMapping(value="/lang/language")
    public ResponseEntity<Integer> saveLanguage(@RequestBody List<LanguageModel> model) throws Exception {
        return ResponseEntity.ok(langService.saveLanguage(model));
    }

    /**
     * 다국어 삭제
     * @param
     * @return
     */
    @DeleteMapping(value="/lang/language")
    public ResponseEntity<Integer> deleteLanguage(@RequestBody List<LanguageModel> model) throws Exception {
        return ResponseEntity.ok(langService.deleteLanguage(model));
    }

    /**
     * 다국어 양식 다운로드
     * @param
     * @return
     */
    @GetMapping(value = "/lang/language/down")
    public byte[] downLanguage(@ModelAttribute LangCriteria defaultParam) throws Exception {
        return langService.downLanguage(defaultParam);
    }

    /**
     * 다국어 양식(공통코드용) 다운로드
     * @param
     * @return
     */
    @GetMapping(value = "/lang/language/commcd")
    public byte[] downLanguageCommCd(@ModelAttribute LangCriteria defaultParam) throws Exception {
        return langService.downLanguageCommCd(defaultParam);
    }

    /**
     * 다국어(공통코드용) 일괄저장
     * @param
     * @return
     */
    @PostMapping(value="/lang/language/commcd")
    public ResponseEntity<Integer> saveLanguageCommCd(@RequestBody List<CodeMstModel> model) throws Exception {
        return ResponseEntity.ok(codeService.updateCodeMstLanguage(model));
    }
}
