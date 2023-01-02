package com.psm.boot.base.utils.aws;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.amazonaws.services.s3.AmazonS3Client;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class AwsS3Util {
    private final AmazonS3Client amazonS3Client;

    @Value("${cloud.aws.s3.bucket}")
    private String bucket;

    public String getUrl(String _fileName, String dirName) {
        String fileName = dirName + _fileName;
        return amazonS3Client.getUrl(bucket, fileName).toString();
    }
    
}
