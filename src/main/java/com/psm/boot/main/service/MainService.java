package com.psm.boot.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psm.boot.main.mapper.MainMapper;

@Service
public class MainService {
	@Autowired
	private MainMapper mainMapper;
}
