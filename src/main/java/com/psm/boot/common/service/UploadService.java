package com.psm.boot.common.service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.psm.boot.base.utils.AES256Util;
import com.psm.boot.common.model.UploadEncryptModel;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.psm.boot.base.config.GlobalSettings;
import com.psm.boot.base.security.util.DateUtil;
import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.base.utils.Methods;
import com.psm.boot.base.utils.aws.AwsS3Downloader;
import com.psm.boot.base.utils.aws.AwsS3Uploader;
import com.psm.boot.common.controller.UploadCriteria;
import com.psm.boot.common.mapper.UploadMapper;
import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.model.UploadProperties;

@Service
public class UploadService {
	@Autowired
	private UploadMapper uploadMapper;

	@Autowired
	private GlobalSettings globalSettings;

	@Autowired
	private AwsS3Uploader awsS3Uploader;
	@Autowired
	private AwsS3Downloader awsS3Downloader;

	@Value("${fileupload.target}")
	private String uploadTarget;

	private final Path fileStorageLocation;

	private final Path zipStorageLocation;

	public Path getFileStorageLocation() {
		return fileStorageLocation;
	}

	public Path getZipStorageLocation() {
		return zipStorageLocation;
	}

	@Autowired
	public UploadService(UploadProperties uploadProperties, GlobalSettings globalSettings) throws Exception {
		this.fileStorageLocation = Paths.get(globalSettings.getFileStorePath()).toAbsolutePath().normalize();

		this.zipStorageLocation = Paths.get(uploadProperties.getZipDir()).toAbsolutePath().normalize();

		// TODO: 업로드용 폴더 생성
		Files.createDirectories(this.fileStorageLocation);
		// TODO: Zip 파일 업로드용 폴더 생성
		Files.createDirectories(this.zipStorageLocation);
	}

	public List<UploadModel> getUploadedFiles(UploadCriteria defaultParam) throws Exception {
		List<UploadModel> files = uploadMapper.getUploadedFiles(defaultParam);
		if (uploadTarget.equals("AWS")) { // AWS 저장
			List<UploadModel> rtnlist = new ArrayList<UploadModel>();
			for (UploadModel file : files) {
				file.setPreviewImage(awsS3Downloader.setPreviewImage(file));
				rtnlist.add(file);
			}
			return rtnlist;
		} else { // DISK 저장
			if (CollectionUtils.isNotEmpty(files)) {
				for (UploadModel file : files) {
					Methods.setPreviewImage(file, globalSettings.getFileStorePath());
				}
			}
			return files;
		}
	}

	public UploadModel getUploadedFile(UploadCriteria defaultParam) throws Exception {
		return uploadMapper.getUploadedFile(defaultParam);
	}

	public UploadModel getUploadedFileTop(UploadCriteria defaultParam) throws Exception {
		return uploadMapper.getUploadedFileTop(defaultParam);
	}

	public String uploadFile(MultipartFile uploadfile, String taskClassCd, String taskKey) throws Exception {
		UploadModel upload = new UploadModel(taskClassCd, taskKey);
		UploadModel uploadFile = new UploadModel();
		if (uploadTarget.equals("AWS")) { // AWS 저장
			uploadFile = this.storeFileAws(uploadfile, upload);
		} else { // DISK 저장
			uploadFile = this.storeFile(uploadfile, upload);
		}

		if (uploadFile != null) {
			uploadMapper.insertUploadFile(uploadFile);
			return uploadFile.getSysAttachFileId();
		} else {
			throw new Exception("파일 저장에 실패하였습니다.");
		}
	}

	public int updateUploadFile(UploadModel upload) throws Exception {
		uploadMapper.updateUploadFile(upload);
		return 1;
	}

	public String uploadFileCopy(UploadModel upload) throws Exception {
		UploadCriteria defaultParam = new UploadCriteria();
		defaultParam.setSysAttachFileId(upload.getSysAttachFileId());
		UploadModel uploadFile = uploadMapper.getUploadedFile(defaultParam);
		uploadFile.setTaskKey(upload.getTaskKey());
		if (StringUtil.isNotEmpty(upload.getTaskClassCd())) {
			uploadFile.setTaskClassCd(upload.getTaskClassCd());
		}
		uploadMapper.insertUploadFile(uploadFile);
		return uploadFile.getSysAttachFileId();
	}

	public UploadModel storeFileAws(MultipartFile uploadfile, UploadModel upload) throws Exception {
		UploadModel data = new UploadModel();
		// 원본 파일명
		String fileName = StringUtils.cleanPath(uploadfile.getOriginalFilename());
		// 확장자
		String extension = FilenameUtils.getExtension(fileName);
		if (fileName == null || fileName.trim().length() == 0 || Pattern.compile(globalSettings.getFileIllegalExp()).matcher(fileName).find()) {
			throw new Exception("파일명이 유효하지 않습니다. 파일명 : " + fileName);
		}

		// 파일명 변환
		String tranFileName = UUID.randomUUID().toString();
		// 저장되는 파일명 + 확장자
		String target = tranFileName + '.' + extension;


		String taskClassCd = Methods.snakeToCamel(upload.getTaskClassCd());
		String addFilePath = taskClassCd + "/";
		// 날짜폴더 구분 추가 yyyymmdd\\
		addFilePath += DateUtil.currentDateYYYYMMDD() + "/";

		// S3 업로드
		awsS3Uploader.upload(target, uploadfile.getInputStream(), addFilePath, uploadfile.getSize(), uploadfile.getContentType());

		data = new UploadModel(upload.getTaskClassCd()
				, upload.getTaskKey()
				, fileName
				, target
				, extension
				, uploadfile.getSize()
				, addFilePath
				, addFilePath + target
				, uploadfile.getContentType()
				, upload.getDescription());
		return data;
	}

	public UploadModel storeFile(MultipartFile uploadfile, UploadModel upload) throws Exception {
		UploadModel data = new UploadModel();
		// 원본 파일명
		String fileName = StringUtils.cleanPath(uploadfile.getOriginalFilename());
		// 확장자
		String extension = FilenameUtils.getExtension(fileName);
		if (fileName == null || fileName.trim().length() == 0 || Pattern.compile(globalSettings.getFileIllegalExp()).matcher(fileName).find()) {
			throw new Exception("파일명이 유효하지 않습니다. 파일명 : " + fileName);
		}

		// 파일명 변환
		String tranFileName = UUID.randomUUID().toString();
		// 저장되는 파일명 + 확장자
		String target = tranFileName + '.' + extension;


		String taskClassCd = Methods.snakeToCamel(upload.getTaskClassCd());
		String addFilePath = taskClassCd + File.separator;
		// 날짜폴더 구분 추가 yyyymmdd\\
		addFilePath += DateUtil.currentDateYYYYMMDD() + File.separator;
		addFilePath = addFilePath.replaceAll("\\\\", Matcher.quoteReplacement(File.separator));

		Path targetLocation = this.fileStorageLocation.resolve(addFilePath + target);
		Path checkUploadDir = this.fileStorageLocation.resolve(addFilePath);

		File dirCheck = new File(checkUploadDir.toString());
		dirCheck.setExecutable(false, true);
		dirCheck.setReadable(true);
		dirCheck.setWritable(false, true);
		if (!dirCheck.isDirectory()) {
			dirCheck.mkdirs();
		}
		Files.copy(uploadfile.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

		data = new UploadModel(upload.getTaskClassCd()
				, upload.getTaskKey()
				, fileName
				, target
				, extension
				, uploadfile.getSize()
				, targetLocation.toString()
				, addFilePath + target
				, uploadfile.getContentType()
				, upload.getDescription());

//		final byte[] bytes = uploadfile.getBytes();
//		final Path path = Paths.get("YOUR_ABSOLUTE_PATH" + uploadfile.getOriginalFilename());
//		Files.write(path, bytes);
		return data;
	}

	@Transactional
	public int updateTaskKey(List<UploadModel> uploads) throws Exception {
		if (CollectionUtils.isNotEmpty(uploads)) {
			for(UploadModel upload : uploads) {
				uploadMapper.updateUploadFile(upload);
			}
		}
		return 1;
	}

	public int updateTaskKeyForTable(UploadModel upload) throws Exception {
		uploadMapper.updateTaskKeyForTable(upload);
		return 1;
	}

	public int deleteFile(String sysAttachFileId) throws Exception {
//    	UploadModel file = uploadMapper.getUploadedFile(new UploadCriteria(sysAttachFileId));
//    	Methods.deleteFile(file.getFilePhysicalPath());
		return uploadMapper.deleteFile(sysAttachFileId);
	}

	public int deleteFiles(String taskKey, String taskClassCd) throws Exception {
//    	List<UploadModel> files = uploadMapper.getUploadedFiles(new UploadCriteria(taskClassCd, taskKey));
//    	if (CollectionUtils.isNotEmpty(files)) {
//    		for (UploadModel file : files) {
//    			Methods.deleteFile(file.getFilePhysicalPath());
//    		}
//    	}
		return uploadMapper.deleteFiles(taskKey, taskClassCd);
	}

	public byte[] getImageToByte(UploadCriteria defaultParam) throws Exception {
		byte[] bytes = new byte[0];
		InputStream inputStream = null;
		String encodedString = "";
		try {
			UploadModel uploadFileInfo = uploadMapper.getUploadedFile(defaultParam);
			if (uploadFileInfo == null) {
				throw new FileNotFoundException("파일 없음");
			}
			if (uploadTarget.equals("AWS")) { // AWS
				byte[] buffer = awsS3Downloader.download(uploadFileInfo.getFileDownPath());
				byte[] encoded = Base64.encodeBase64(buffer);
				encodedString = new String(encoded);
				bytes = encodedString.getBytes("UTF-8");
			} else { // DISK
				String fileDownPath = Methods.getStoreFilePath() + File.separator + uploadFileInfo.getFileDownPath().replaceAll("\\\\+", "\\\\");
				File file = new File(fileDownPath);

				inputStream = new BufferedInputStream(new FileInputStream(file));
				byte[] buffer = IOUtils.toByteArray(inputStream);
				byte[] encoded = Base64.encodeBase64(buffer);
				encodedString = new String(encoded);
				bytes = encodedString.getBytes("UTF-8");
			}
		} catch (FileNotFoundException e) {
			// Blank이미지로 처리함.
			if (encodedString.isEmpty()) {
				try {
					inputStream = new ClassPathResource(globalSettings.getNoImageFilePath()).getInputStream();
					byte[] encoded = Base64.encodeBase64(IOUtils.toByteArray(inputStream));
					encodedString = new String(encoded);
					bytes = encodedString.getBytes("UTF-8");
				} catch (Exception ex) {
					throw ex;
				} finally {
					inputStream.close();
				}
			}
		} finally {
			if (!encodedString.isEmpty()) {
				if (uploadTarget.equals("DISK")) {
					inputStream.close();
				}
			}
		}
		return bytes;
	}
	public String getImageToByteParamTask(String sysAttachFileId) throws Exception {
		UploadCriteria defaultParam = new UploadCriteria();
		defaultParam.setSysAttachFileId(sysAttachFileId);
		return getImageToByteParamTask(defaultParam);
	}

	public String getImageToByteParamTask(UploadCriteria defaultParam) throws Exception {
		byte[] bytes = new byte[0];
		UploadModel uploadFileInfo = new UploadModel();
		InputStream inputStream = null;
		String encodedString = "";
		try {
			uploadFileInfo = uploadMapper.getUploadedFile(defaultParam);
			if (uploadFileInfo == null) {
				throw new FileNotFoundException("파일 없음");
			}
			if (uploadTarget.equals("AWS")) { // AWS
				byte[] buffer = awsS3Downloader.download(uploadFileInfo.getFileDownPath());
				byte[] encoded = Base64.encodeBase64(buffer);
				encodedString = new String(encoded);
				bytes = encodedString.getBytes("UTF-8");
			} else { // DISK
				String fileDownPath = Methods.getStoreFilePath() + File.separator + uploadFileInfo.getFileDownPath().replaceAll("\\\\+", "\\\\");
				File file = new File(fileDownPath);

				inputStream = new BufferedInputStream(new FileInputStream(file));
				byte[] buffer = IOUtils.toByteArray(inputStream);
				byte[] encoded = Base64.encodeBase64(buffer);
				encodedString = new String(encoded);
				bytes = encodedString.getBytes("UTF-8");
			}
		} catch (FileNotFoundException e) {
			// Blank이미지로 처리함.
			if (encodedString.isEmpty()) {
				try {
					inputStream = new ClassPathResource(globalSettings.getNoImageFilePath()).getInputStream();
					byte[] encoded = Base64.encodeBase64(IOUtils.toByteArray(inputStream));
					encodedString = new String(encoded);
					bytes = encodedString.getBytes("UTF-8");
				} catch (Exception ex) {
					throw ex;
				} finally {
					inputStream.close();
				}
			}
		} finally {
			if (!encodedString.isEmpty()) {
				if (uploadTarget.equals("DISK")) {
					inputStream.close();
				}
			}
		}
		return "data:" + uploadFileInfo.getContentType() + ";base64, " + new String(bytes);
	}

	public UploadEncryptModel getFileByteToEncoding(byte[] fileBytes, String id) throws Exception {
		/** id : sysAttachFileId or taskKey */
		UploadEncryptModel ue = new UploadEncryptModel();
		if (fileBytes != null && fileBytes.length > 0) {
			AES256Util aes256Util = new AES256Util();
			ue.setId(aes256Util.fullEncode(id));
			ue.setBytes(fileBytes);
		}
		return ue;
	}

	public byte[] getFileToByte(UploadCriteria defaultParam) throws Exception {
		byte[] bytes = new byte[0];
		InputStream inputStream = null;
		try {
			UploadModel uploadFileInfo = uploadMapper.getUploadedFile(defaultParam);
			if (uploadFileInfo == null || StringUtil.isEmpty(uploadFileInfo.getOriFileNm())) {
				throw new FileNotFoundException("파일정보를 찾을 수 없습니다.");
			}
			if (uploadTarget.equals("AWS")) { // AWS
				byte[] buffer = awsS3Downloader.download(uploadFileInfo.getFileDownPath());
				byte[] encoded = Base64.encodeBase64(buffer);
				String encodedString = new String(encoded);
				bytes = encodedString.getBytes("UTF-8");
			} else { // DISK
				File file = new File(globalSettings.getFileStorePath() + File.separator + uploadFileInfo.getFileDownPath());

				inputStream = new BufferedInputStream(new FileInputStream(file));
				byte[] buffer = IOUtils.toByteArray(inputStream);
				byte[] encoded = Base64.encodeBase64(buffer);
				String encodedString = new String(encoded);
				bytes = encodedString.getBytes("UTF-8");
			}
		} catch (Exception e) {
			throw new Exception("다운로드 도중 에러가 발생하였습니다.");
		} finally {
			if (inputStream != null) {
				if (uploadTarget.equals("DISK")) {
					inputStream.close();
				}
			}
		}
		return bytes;
	}

	public InputStream getFileToInputStream(UploadCriteria defaultParam) throws Exception {
		InputStream inputStream = null;
		boolean checkId = StringUtil.isNotEmpty(defaultParam.getSysAttachFileId());
		try {
			AES256Util aes256Util = new AES256Util();
			if (checkId) {
				// 파일 id로 조회하는 경우
				defaultParam.setSysAttachFileId(aes256Util.fullDecode(defaultParam.getSysAttachFileId()));
			} else {
				// taskClassCd, taskKey로 조회하는 경우 (excel upload)
				// ** 암복호화 처리되어져 넘어옴
			}
			UploadModel uploadFileInfo = uploadMapper.getUploadedFile(defaultParam);
			if (uploadFileInfo == null || StringUtil.isEmpty(uploadFileInfo.getOriFileNm())) {
				throw new FileNotFoundException("파일정보를 찾을 수 없습니다.");
			}
			if (uploadTarget.equals("AWS")) { // AWS
				inputStream = awsS3Downloader.downloadInputStream(uploadFileInfo.getFileDownPath());
			} else { // DISK
				File file = new File(uploadFileInfo.getFilePhysicalPath());
				inputStream = new BufferedInputStream(new FileInputStream(file));
			}
		} catch (Exception e) {
			throw new IOException("다운로드 도중 에러가 발생하였습니다.");
		} finally {
			if (inputStream != null) {
				if (uploadTarget.equals("DISK")) {
					inputStream.close();
				}
			}
		}
		return inputStream;
	}

	public ByteArrayOutputStream getWorkbookToOutputStream(Workbook workbook) throws Exception {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		try {
			workbook.write(outputStream);
			workbook.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return outputStream;
	}
}
