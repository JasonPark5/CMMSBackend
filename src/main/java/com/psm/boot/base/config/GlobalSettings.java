package com.psm.boot.base.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "globals")
public class GlobalSettings {
    // 이미지 없는 경우 표시할 기본 이미지 경로 (소스의 resources/public/아래 )
    private String noImageFilePath;
    // 로고 이미지
    private String logoImageFilePath;
    // 안다미 로고 이미지
    private String andamiLogoFilePath;
    // 루트 파일저장 경로
    private String fileStorePath;
    // 파일명 정규식
    private String fileIllegalExp;
    
	public String getNoImageFilePath() {
		return noImageFilePath;
	}
	public void setNoImageFilePath(String noImageFilePath) {
		this.noImageFilePath = noImageFilePath;
	}
	public String getLogoImageFilePath() {
		return logoImageFilePath;
	}
	public void setLogoImageFilePath(String logoImageFilePath) {
		this.logoImageFilePath = logoImageFilePath;
	}
	public String getFileStorePath() {
		return fileStorePath;
	}
	public void setFileStorePath(String fileStorePath) {
		this.fileStorePath = fileStorePath;
	}
	public String getFileIllegalExp() {
		return fileIllegalExp;
	}
	public void setFileIllegalExp(String fileIllegalExp) {
		this.fileIllegalExp = fileIllegalExp;
	}
	public String getAndamiLogoFilePath() { return andamiLogoFilePath; }
	public void setAndamiLogoFilePath(String andamiLogoFilePath) { this.andamiLogoFilePath = andamiLogoFilePath;}
}
