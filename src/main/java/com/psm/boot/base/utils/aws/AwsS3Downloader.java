package com.psm.boot.base.utils.aws;

import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.GeneratePresignedUrlRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;
import com.amazonaws.util.IOUtils;
import com.psm.boot.common.model.UploadModel;
import lombok.RequiredArgsConstructor;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

@RequiredArgsConstructor
@Component
public class AwsS3Downloader {
    private static final Logger logger = LoggerFactory.getLogger(AwsS3Downloader.class);
    private final AmazonS3Client amazonS3Client;

    @Value("${cloud.aws.s3.bucket}")
    private String bucket;

    public byte[] download(String fileDownPath) {
    	byte[] content = null;
        S3Object s3Object = amazonS3Client.getObject(bucket, fileDownPath);
        S3ObjectInputStream stream = s3Object.getObjectContent();
        try {
            content = IOUtils.toByteArray(stream);
            s3Object.close();
        } catch(final IOException ex) {
        	logger.error("error");
        }
        
        return content;
    }
    
    public InputStream downloadInputStream(String fileDownPath) {
    	S3Object s3Object = amazonS3Client.getObject(bucket, fileDownPath);
    	return s3Object.getObjectContent();
    }

    public String downloadVod(String fileDownPath) {
    	GeneratePresignedUrlRequest urlRequest = new GeneratePresignedUrlRequest(bucket, fileDownPath);
        URL url = amazonS3Client.generatePresignedUrl(urlRequest);
        
        return url.toString();
    }
    
    public String setPreviewImage(UploadModel upload) throws IOException {
    	String encodedString = "";
        InputStream bufferInputStream = null;
        ByteArrayOutputStream stream = null;
        if (upload.getContentType() != null && upload.getContentType().indexOf("image") >= 0) {
            try {
                byte[] buffer = download(upload.getFileDownPath());
                bufferInputStream = new ByteArrayInputStream(buffer);
                BufferedImage inputImage = ImageIO.read(bufferInputStream);

                // 뷰단의 프리뷰가 150*150 으로 됨
                BufferedImage outputImage = new BufferedImage(150, 150, inputImage.getType());

                Graphics2D graphics2D = outputImage.createGraphics();
                graphics2D.drawImage(inputImage, 0, 0, 150, 150, null);
                graphics2D.dispose();

                stream = new ByteArrayOutputStream();
                ImageIO.write(outputImage, upload.getFileExt(), stream);

                stream.flush();
                byte[] previewData = stream.toByteArray();

                byte[] encoded = Base64.encodeBase64(previewData);
                encodedString = new String(encoded);
            } catch (Exception e) {
            	logger.error("error");
            } finally {
            	if (bufferInputStream != null) {
            		bufferInputStream.close();
            	}
            	if (stream != null) {
            		stream.close();
            	}
            }
        }
        return encodedString;
    }
    
    public String setBigPreviewImage(UploadModel upload) throws IOException {
    	String encodedString = "";
        InputStream bufferInputStream = null;
        ByteArrayOutputStream stream = null;
        if (upload.getContentType() != null && upload.getContentType().indexOf("image") >= 0) {
            try {
                byte[] buffer = download(upload.getFileDownPath());
                bufferInputStream = new ByteArrayInputStream(buffer);
                BufferedImage inputImage = ImageIO.read(bufferInputStream);

                // 뷰단의 프리뷰가 150*150 으로 됨
                BufferedImage outputImage = new BufferedImage(800, 800, inputImage.getType());

                Graphics2D graphics2D = outputImage.createGraphics();
                graphics2D.drawImage(inputImage, 0, 0, 800, 800, null);
                graphics2D.dispose();

                stream = new ByteArrayOutputStream();
                ImageIO.write(outputImage, upload.getFileExt(), stream);

                stream.flush();
                byte[] previewData = stream.toByteArray();

                byte[] encoded = Base64.encodeBase64(previewData);
                encodedString = new String(encoded);
            } catch (Exception e) {
            	logger.error("error");
            } finally {
            	if (bufferInputStream != null) {
            		bufferInputStream.close();
            	}
            	if (stream != null) {
            		stream.close();
            	}
            }
        }
        return encodedString;
    }
}
