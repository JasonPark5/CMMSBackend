package com.psm.boot.openApi.service;

import com.google.gson.Gson;
import com.psm.boot.openApi.controller.OpenApiCriteria;
import com.psm.boot.openApi.model.KaKaoMapResponse;
import com.psm.boot.openApi.model.OpenWeather;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URLEncoder;

@Service
public class OpenApiService {
	
	public OpenWeather getOpenApiWeathers(OpenApiCriteria defaultParam) {
    	String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    	String apiKey = "0550ab099d7e703a30c9ad68022542ec";
    	OpenWeather response = null;
    	StringBuilder urlBuilder = new StringBuilder(BASE_URL);
    	try {
    	    urlBuilder.append("?" + URLEncoder.encode("lat", "UTF-8") + "=" + defaultParam.getLat());
    	    urlBuilder.append("&" + URLEncoder.encode("lon", "UTF-8") + "=" + defaultParam.getLon());
    	    urlBuilder.append("&" + URLEncoder.encode("appid", "UTF-8") + "=" + apiKey);
    	    urlBuilder.append("&" + URLEncoder.encode("lang", "UTF-8") + "=kr");;

    	    RestTemplate restTemplate = new RestTemplate();
    	    response = restTemplate.getForObject(urlBuilder.toString(), OpenWeather.class);
    	    response.setLocs(loadLocation(defaultParam));
    	} catch (Exception e) {
    	    e.printStackTrace();
    	}

        return response;
    }
	
	public String loadLocation(OpenApiCriteria defaultParam) {
	    String REST_KEY = "baea66798cb6a28272b093dda3d9f402";
	    Double lat = defaultParam.getLat();
	    Double lon = defaultParam.getLon();
	    String addr = "";
        try {
		    RestTemplate restTemplate = new RestTemplate(); 
		    HttpHeaders headers = new HttpHeaders(); 
		    headers.setContentType(MediaType.APPLICATION_JSON);//JSON 변환 
		    headers.set("Authorization", "KakaoAK " + REST_KEY); //appKey 설정
		    HttpEntity entity = new HttpEntity("parameters", headers); 
		    URI url = URI.create("https://dapi.kakao.com/v2/local/geo/coord2regioncode.json?y="+ lat +"&x=" + lon); 
	
		    ResponseEntity response= restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
		    
		    Gson gson = new Gson();
	        KaKaoMapResponse mapped_data = gson.fromJson(response.getBody().toString(), KaKaoMapResponse.class);
	        addr = mapped_data.documents.get(0).address_name;
        } catch (Exception e) {
        	e.printStackTrace();
        } 
	    return addr;
	}
}
