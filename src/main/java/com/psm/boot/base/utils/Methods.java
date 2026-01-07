package com.psm.boot.base.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.common.model.UploadModel;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;

/**
 * 공용으로 사용될만한 함수모음
 *
 */
@Component
public class Methods {
    private static final Logger logger = LoggerFactory.getLogger(Methods.class);

    
    @Value("${globals.fileTempPath}")
    private String fileTempPath;
    private static String FILE_TEMP_PATH;
    @Value("${globals.fileTempPath}")
    public void setFileTempPath(String fileTempPath){
    	Methods.FILE_TEMP_PATH = fileTempPath;
    }
    
    /**
     * 문자열 날짜형 변환
     * 
     * @param s
     *            문자
     * @return 변환된 날짜(error->null)
     */
    public static Date convertStringToDate(String s) {
        try {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            return format.parse(s);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 날짜형 문자 변환(yyyy-MM-dd)
     * 
     * @param d
     *            날짜
     * @return 변환된 문자(error->null)
     */
    public static String convertDateToString(Date d) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            return sdf.format(d);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 지정된 포멧으로 날짜형 문자 변환
     * 
     * @param d
     *            날짜
     * @param format
     *            지정포멧
     * @return 변환된 문자(error->null)
     */
    public static String convertDateToString(Date d, String format) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            return sdf.format(d);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * padChar로 size길이 만큼 좌측 문자열 채우는 함수
     * 
     * @param str
     *            : 원본 문자열
     * @param size
     *            : 채울 크기
     * @param padChar
     *            : 채울 문자
     * @return left padding 된 문자열 ex) leftPad('code', 3', '0') → 000code
     */
    public static String leftPad(String str, int size, char padChar) {
        return StringUtils.leftPad(str, size, padChar);
    }

    /**
     * padChar로 size길이 만큼 우측 문자열 채우는 함수
     * 
     * @param str
     *            : 원본 문자열
     * @param size
     *            : 채울 크기
     * @param padChar
     *            : 채울 문자
     * @return ex) rightPad('code', 3', '0') → code000
     */

    public static String rightPad(String str, int size, char padChar) {
        return StringUtils.rightPad(str, size, padChar);

    }

    /**
     * int형 배열 arr에 value가 있는 인덱를 리턴하는 함수
     * 
     * @param arr
     *            : 배열
     * @param value
     *            : 찾을 값
     * @return ex) getArrayIndex([1,3,4], 3) → 1 getArrayIndex([1,3,4], 5) → -1
     */
    public static int getArrayIndex(int[] arr, int value) {
        int returnVal = -1;
        if (arr.length == 0) {
            return returnVal;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                returnVal = i;
                break;
            }
        }
        return returnVal;
    }

    /**
     * is number?
     * 
     * @param string
     * @return ex) isInteger("2014") → true isInteger("dd") → -false
     */
    public static boolean isInteger(String value) {
        try {
            Integer.parseInt(value);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * Json String 변환
     * 
     * @param value
     * @return
     */
    public static String convertToJsonString(Object value) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.writeValueAsString(value);
        } catch (Exception e) {
            return "";
        }
    }
    
    public static String snakeToCamel(String str) {
        // 첫 문자 대문자로 변경
        str = str.substring(0, 1).toUpperCase() + str.substring(1);
  
        // Convert to StringBuilder
        StringBuilder builder = new StringBuilder(str);
  
        // snake_case >> camel_case
        for (int i = 0; i < builder.length(); i++) {
  
            // Check char is underscore
            if (builder.charAt(i) == '_') {
  
                builder.deleteCharAt(i);
                builder.replace(
                    i, i + 1,
                    String.valueOf(
                        Character.toUpperCase(
                            builder.charAt(i))));
            }
        }
  
        // Return in String type
        return builder.toString();
    }
    
    public static File getFile(String filePhysicalPath, String FileOrgNm) throws FileNotFoundException {
        if (StringUtil.isEmpty(FileOrgNm)) {
            throw new FileNotFoundException("File information not found.");
        }

        return new File(filePhysicalPath);
    }
    

    /**
     * 미리보기 이미지 조회
     * 
     * @throws Exception
     */
    public static void setPreviewImage(UploadModel upload, String fileStorePath) throws IOException {
        InputStream inputStream = null;
        InputStream bufferInputStream = null;
        ByteArrayOutputStream stream = null;
        
        if (upload.getContentType() != null && upload.getContentType().indexOf("image") >= 0) {
            File file = getFile(upload.getFilePhysicalPath(), upload.getOriFileNm());
            try {
                inputStream = new BufferedInputStream(new FileInputStream(file));

                byte[] buffer = IOUtils.toByteArray(inputStream);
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
                String encodedString = new String(encoded);

                upload.setPreviewImage(encodedString);
            } catch (Exception e) {
            	logger.error("error");
            } finally {
            	if (inputStream != null) {
            		inputStream.close();
            	}
            	if (bufferInputStream != null) {
            		bufferInputStream.close();
            	}
            	if (stream != null) {
            		stream.close();
            	}
            }
        }
    }
    public static void setBigPreviewImage(UploadModel upload, String fileStorePath) throws IOException {
        InputStream inputStream = null;
        InputStream bufferInputStream = null;
        ByteArrayOutputStream stream = null;
        
        if (upload.getContentType() != null && upload.getContentType().indexOf("image") >= 0) {
            File file = getFile(upload.getFilePhysicalPath(), upload.getOriFileNm());
            try {
                inputStream = new BufferedInputStream(new FileInputStream(file));

                byte[] buffer = IOUtils.toByteArray(inputStream);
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
                String encodedString = new String(encoded);

                upload.setPreviewImage(encodedString);
            } catch (Exception e) {
            	logger.error("error");
            } finally {
            	if (inputStream != null) {
            		inputStream.close();
            	}
            	if (bufferInputStream != null) {
            		bufferInputStream.close();
            	}
            	if (stream != null) {
            		stream.close();
            	}
            }
        }
    }

    /**
     * 파일 삭제
     * 
     * @param path
     *            : 파일 경로
     * @return 파일 삭제 여부
     */
    public static boolean deleteFile(String path) {
        boolean isDelete = false;
        File file = new File(path);
        if (file.exists()) {
            isDelete = file.delete();
        }
        return isDelete;
    }

    /**
     * 목적 : 임시 파일 저장 path 반환
     */
    @SuppressWarnings({ "finally", "resource" })
    public static String getStoreFilePath() throws Exception {
        String fileStorePath = FILE_TEMP_PATH;

//      File folder = new File(fileStorePath);
//      folder.setExecutable(false, true);
//      folder.setReadable(true);
//      folder.setWritable(false, true);
//      if (!folder.exists()) {
//          folder.mkdir(); // 폴더 생성
//      }

      return fileStorePath;
    }
    
    @SuppressWarnings({ "finally", "resource" })
    public static InputStream getStreamFixedBase64(String filePath, String prefix, String suffix) throws Exception {
        InputStream inputStream = null;
        InputStream inputStream2 = null;
        try {

            ClassPathResource classPathResource = new ClassPathResource(filePath);
            inputStream = classPathResource.getInputStream();
            File somethingFile = File.createTempFile(prefix, suffix);

            FileUtils.copyInputStreamToFile(inputStream, somethingFile);
            inputStream2 = new FileInputStream(somethingFile);
            IOUtils.closeQuietly(inputStream);
            return inputStream2;
        } catch (Exception e) {
            throw e;
        } finally {
            inputStream.close();
            inputStream2.close();
        }
    }
    
    @SuppressWarnings({ "finally", "resource" })
    public static byte[] getFileToBytes(File file) throws Exception {
        InputStream inputStream = null;
        try {
            inputStream = new BufferedInputStream(new FileInputStream(file));
            byte[] encoded = Base64.encodeBase64(IOUtils.toByteArray(inputStream));
            String encodedString = new String(encoded);
            return encodedString.getBytes("UTF-8");
        } catch (Exception e) {
            throw e;
        } finally {
        	if (inputStream != null) {
        		inputStream.close();
        	}
        }
    }

    @SuppressWarnings({ "finally" })
    public static File getFileFixedBase64(String filePath, String prefix, String suffix) {
        InputStream inputStream = null;
        File somethingFile = null;
        try {
            ClassPathResource classPathResource = new ClassPathResource(filePath);
            inputStream = classPathResource.getInputStream();
            somethingFile = File.createTempFile(prefix, suffix);

            FileUtils.copyInputStreamToFile(inputStream, somethingFile);
        } finally {
            return somethingFile;
        }
    }

    public static List<String> getBetweenDates(String startDt, String endDt) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(startDt, formatter);
        LocalDate end   = LocalDate.parse(endDt, formatter);
        List<String> dates = new ArrayList<>();
        while (!start.isAfter(end)) {
            dates.add(start.format(formatter));
            start = start.plusDays(1);
        }
        return dates;
    }
}
