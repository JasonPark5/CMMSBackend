package com.psm.boot.openApi.controller;

import com.psm.boot.openApi.model.OpenWeather;
import com.psm.boot.openApi.service.OpenApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/openapi")
public class OpenApiController {
	@Autowired
	private OpenApiService openApiService;

	/**
	 * 날씨 오픈 API
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/weathers")
	public ResponseEntity<OpenWeather> getOpenApiWeathers(@ModelAttribute OpenApiCriteria defaultParam) {
		return ResponseEntity.ok().body(openApiService.getOpenApiWeathers(defaultParam));
	}
}
