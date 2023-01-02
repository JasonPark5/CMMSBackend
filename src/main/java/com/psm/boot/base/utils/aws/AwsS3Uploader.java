package com.psm.boot.base.utils.aws;

import java.io.InputStream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class AwsS3Uploader {
    private final AmazonS3Client amazonS3Client;

    @Value("${cloud.aws.s3.bucket}")
    private String bucket;

    public String upload(String _fileName, InputStream uploadFile, String dirName, long contentLength, String contentType) {
        String fileName = dirName + _fileName;
        String uploadUrl = putS3(uploadFile, fileName, contentLength, contentType);
        return uploadUrl;
    }

    private String putS3(InputStream uploadFile, String fileName, long contentLength, String contentType) {
    	ObjectMetadata objectMetadata = new ObjectMetadata();
    	objectMetadata.setContentLength(contentLength);
    	objectMetadata.setContentType(contentType);
        amazonS3Client.putObject(new PutObjectRequest(bucket, fileName, uploadFile, objectMetadata).withCannedAcl(CannedAccessControlList.PublicRead));
        return amazonS3Client.getUrl(bucket, fileName).toString();
    }
}
