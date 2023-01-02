package com.psm.boot.base.utils;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.base.utils.model.ChemApiItemResultModel;
import com.psm.boot.base.utils.model.ChemApiTokenModel;

public class chemapitest {
	public static void main(String[] args) {
		// GET API TOKEN 
//    	String apiUrl = "https://api.neurochem.io/oauth/token";
//    	String secretKey = "ZGzs01DcSIXhMxbXKN4aUyI1Y6SUIrmk6qvd82PX";
//    	String clienId = "13";
//    	String grantType = "client_credentials";
//    	
//        RestTemplate rt = new RestTemplate();
//        
//        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
//        params.add("grant_type", grantType);
//        params.add("client_id", clienId);
//        params.add("client_secret", secretKey);
//        
//        HttpHeaders headers = new HttpHeaders();
//        headers.add("Content-Type","application/x-www-form-urlencoded");
//        
//        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(params, headers);
//        ResponseEntity<ChemApiTokenModel> response = rt.exchange(apiUrl, HttpMethod.POST, entity, ChemApiTokenModel.class);
//        ChemApiTokenModel obj = response.getBody();
//        System.out.println(obj.getAccess_token());
//        
//        // casno로 규제항목 GET
//        if (!StringUtil.isEmpty(obj.getAccess_token())) {
//        	String apiDataUrl = "https://api.neurochem.io/api/andami/test";
//        	String tokenKey = obj.getAccess_token();
//        	String casNo = "123-91-1";
//            RestTemplate rt2 = new RestTemplate();
//            
//            MultiValueMap<String, String> params2 = new LinkedMultiValueMap<>();
//            params2.add("casno", casNo);
//            params2.add("p", "1");
//            params2.add("mttrid", "");
//            params2.add("mttrnm2kor", "가나다라");
//            params2.add("nuerochemid", "");
//            params2.add("limitRepval", "");
//            
//            HttpHeaders headers2 = new HttpHeaders();
//            headers2.add("Content-Type","application/x-www-form-urlencoded");
//            headers2.add("Authorization",tokenKey);
//            
//            HttpEntity<MultiValueMap<String, String>> entity2 = new HttpEntity<>(params2, headers2);
//            ResponseEntity<ChemApiItemResultModel> response2 = rt2.exchange(apiDataUrl, HttpMethod.POST, entity2, ChemApiItemResultModel.class);
//            ChemApiItemResultModel obj2 = response2.getBody();
//            System.out.println(obj2);
//        }

    	String apiMaturl = "http://apis.data.go.kr/1613000/ConAdminInfoSvc/GongsiReg";
    	String serviceKey = "Iys%2F9daoGM3G6ZwRbbouY1%2FgDt8VEXZ1bMdzCL3ekjvXVHGfn1pvJRjPWyrZXZkjFkqrp%2BssnmQqmMbArR%2F6Jw%3D%3D";
        StringBuffer result = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            String apiUrl = apiMaturl +
                    "?serviceKey=" + serviceKey
                    + "&numOfRows=500"
                    + "&pageNo=1"
                    + "&_type=json"
                    + "&sDate=" + "20210101"
                    + "&eDate=" + "20220301";
            URL url = new URL(apiUrl);
            HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.connect();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(urlConnection.getInputStream());
            bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream, "UTF-8"));
            String returnLine;
            while((returnLine = bufferedReader.readLine()) != null) {
                result.append(returnLine);
            }
        } catch (Exception e) {
        	System.out.println("error");
        } finally {
            try {
    			bufferedReader.close();
			} catch (IOException e1) {
	        	System.out.println("error");
			}
        }
    	System.out.println(result.toString());
	}
}
