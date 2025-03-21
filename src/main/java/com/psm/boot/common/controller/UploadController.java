package com.psm.boot.common.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.psm.boot.common.model.UploadModel;
import com.psm.boot.common.service.UploadService;

@RestController
@RequestMapping("/api/com")
public class UploadController {
	@Autowired
	private UploadService uploadService;
	
	/**
	 * 첨부파일 목록
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/uploadedFiles")
	public ResponseEntity<List<UploadModel>> getUploadedFiles(@ModelAttribute UploadCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(uploadService.getUploadedFiles(defaultParam));
	}
    
    /**
     * 첨부파일 
     * @param 
     * @return
     */
    @GetMapping(value = "/uploadedFile")
    public ResponseEntity<UploadModel> getUploadedFile(@ModelAttribute UploadCriteria defaultParam) throws Exception {
    	return ResponseEntity.ok().body(uploadService.getUploadedFile(defaultParam));
    }
    
    /**
     * 첨부파일 저장 및 업로드
     * @param 
     * @return
     */
    @PostMapping(value = "/upload")
    public ResponseEntity<String> uploadFile(@RequestPart(value = "file") final MultipartFile uploadfile
    		, @RequestPart(value = "taskClassCd") final String taskClassCd
    		, @RequestPart(value = "taskKey") final String taskKey) throws Exception {
    	return ResponseEntity.ok().body(uploadService.uploadFile(uploadfile, taskClassCd, taskKey));
    }
    
    /**
     * task key 변환 OR 첨부 설명 업데이트
     * @param 
     * @return
     */
    @PutMapping(value = "/upload")
    public ResponseEntity<Integer> updateUploadFile(@RequestBody UploadModel upload) throws Exception {
    	return ResponseEntity.ok().body(uploadService.updateUploadFile(upload));
    }
    
    /**
     * 첨부파일 복사
     * @param 
     * @return
     */
    @PostMapping(value = "/upload/copy")
    public ResponseEntity<String> uploadFileCopy(@RequestBody UploadModel upload) throws Exception {
    	return ResponseEntity.ok().body(uploadService.uploadFileCopy(upload));
    }
    
    /**
     * task key 변환 OR 첨부 설명 업데이트
     * @param 
     * @return
     */
    @PutMapping(value = "/update/taskKey")
    public ResponseEntity<Integer> updateTaskKey(@RequestBody List<UploadModel> uploads) throws Exception {
    	return ResponseEntity.ok().body(uploadService.updateTaskKey(uploads));
    }
	
	/**
	 * 파일 삭제
	 * @param sysAttachFileId
	 * @return
	 */
	@DeleteMapping(value="/upload/{sysAttachFileId}")
	public ResponseEntity<Integer> deleteFile(@PathVariable String sysAttachFileId) throws Exception {
		return ResponseEntity.ok(uploadService.deleteFile(sysAttachFileId));
	}
	
	/**
	 * 파일 전체 삭제
	 * @param UploadModel
	 * @return
	 */
	@DeleteMapping(value="/upload/all/{taskKey}/{taskClassCd}")
	public ResponseEntity<Integer> deleteFiles(@PathVariable String taskKey, @PathVariable String taskClassCd) throws Exception {
		return ResponseEntity.ok(uploadService.deleteFiles(taskKey, taskClassCd));
	}
	
	/**
	 * 이미지 byte로 변환하여 전달
	 * @param 
	 * @return
	 */
    @GetMapping(value = "/imageToByte")
	public @ResponseBody byte[] getImageToByte(@ModelAttribute UploadCriteria defaultParam) throws Exception {
    	return uploadService.getImageToByte(defaultParam);
	}
    
    /**
     * 이미지 byte로 변환하여 전달
     * @param 
     * @return
     */
    @GetMapping(value = "/imageToByte/task")
    public @ResponseBody String getImageToByteParamTask(@ModelAttribute UploadCriteria defaultParam) throws Exception {
    	return uploadService.getImageToByteParamTask(defaultParam);
    }
    
    /**
     * file byte로 변환하여 전달
     * @param 
     * @return
     */
    @GetMapping(value = "/fileToByte")
    public @ResponseBody byte[] getFileToByte(@ModelAttribute UploadCriteria defaultParam) throws Exception {
    	return uploadService.getFileToByte(defaultParam);
    }

}
