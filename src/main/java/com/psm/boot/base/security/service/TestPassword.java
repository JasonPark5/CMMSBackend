package com.psm.boot.base.security.service;

import org.apache.commons.codec.digest.DigestUtils;

public class TestPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String sha256hex = DigestUtils.sha256Hex("psm2022");
        System.out.println(sha256hex);

	}

}
