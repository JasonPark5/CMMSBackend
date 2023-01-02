package com.psm.boot.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psm.boot.main.service.MainService;

@RestController
@RequestMapping("/api/main")
public class MainController {
	@Autowired
	private MainService mainService;
}
