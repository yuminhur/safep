package com.dongkuk.eim.web.common.controller;

import com.dongkuk.eim.api.domain.RtnMsg;
import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.web.common.service.FileService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileUrlResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriUtils;

import java.io.File;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@RestController
@RequestMapping("/common")
public class FileController {

    @Autowired
    private FileService service;

    @RequestMapping("/getFiles.eim")
    public RtnMsg<Map<String, Object>> getFiles(@RequestBody Map<String, Object> param) throws BizException {
        List<Map<String, Object>> list = service.getFiles(param);
        Map<String, Object> rtnMap = new HashMap<>();
        rtnMap.put("list", list);
        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    @RequestMapping("/uploadFiles.eim")
    public RtnMsg<Map<String, Object>> uploadFiles(@RequestParam MultipartFile[] files, @RequestParam Map<String, Object> param) throws BizException {
        log.info("파일 업로드: {}", files);

        RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
        List<Map<String, Object>> list = null;

        try {
            list = service.uploadFiles(files, param);
        } catch (BizException e) {
            log.error("파일 업로드 중 오류가 발생하였습니다.", e);
            rtnMsg.setRtnCd("ECOM999");
            rtnMsg.setRtnMsg("파일 업로드 중 오류가 발생하였습니다.");
        }

        Map<String, Object> rtnMap = new HashMap<>();
        rtnMap.put("list", list);

        rtnMsg.setRtnData(rtnMap);
        return rtnMsg;
    }

    // 첨부 파일 다운로드
    @RequestMapping("/api/public/downloadFile.eim")
    public ResponseEntity<Resource> downloadFile(@RequestParam Map<String, Object> param) throws BizException {
        param.put("fileSeq", param.get("fileSeq"));
        param.put("useYn", "Y");
        param.put("delYn", "N");

        List<Map<String, Object>> list = service.getFiles(param);
        if (list.size() > 0) {
            Map<String, Object> file = list.get(0);
            UrlResource resource = null;
            try {
                resource = new FileUrlResource(file.get("serverFilePath") + File.separator + file.get("serverFileNm"));
            } catch (MalformedURLException e) {
                e.printStackTrace();
                log.error("파일 다운로드 중 오류가 발생하였습니다.", e);
                return ResponseEntity.notFound().build();
            }

            String encodedFileName = UriUtils.encode((String) file.get("originalFileNm"), StandardCharsets.UTF_8);
            String contentDisposition = "attachment; filename=\"" + encodedFileName + "\"";
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, contentDisposition).body(resource);
        } else {
            return ResponseEntity.badRequest().body(null);
        }
    }

	/*
	@RequestMapping("/V1/searchFile.sm")
	public RtnMsg<Map<String, Object>> searchFile(@RequestParam List<String> filesNo) {
		log.info("shem-server searchFile filesNo ::  " + filesNo);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		List<Map<String, Object>> result = new ArrayList<>();

		try {
			result = service.searchFile(filesNo);
		} catch (BizException e) {
			rtnMsg.setRtnCd("ECOM999");
			rtnMsg.setRtnMsg("오류임");
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("filesList", result);

		log.info("jcw shem-server result :: {} ", result);

		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	@RequestMapping("/V1/searchFileTest.sm")
	public RtnMsg<Map<String, Object>> searchFileTest(@RequestParam String filesNo) {

		log.info("shem-server searchFileTest filesNo ::  " + filesNo);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		List<Map<String, Object>> result = new ArrayList<>();
//			
//			try {
//				
//				result = service.searchFile(filesNo);
//				
//			} catch ( BizException e ) {
//				rtnMsg.setRtnCd("ECOM999");
//				rtnMsg.setRtnMsg("오류임");
//			}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("filesList", result);

		log.info("jcw shem-server result :: {} ", result);

		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}

	@RequestMapping("/V1/deleteFiles.sm")
	public RtnMsg<Map<String, Object>> deleteFiles(@RequestParam List<String> filesNo) {

		log.info("shem-server deleteFile filesNo ::  " + filesNo);

		RtnMsg<Map<String, Object>> rtnMsg = new RtnMsg<>();
		List<Map<String, Object>> result = new ArrayList<>();

		try {

			service.deleteFile(filesNo);

		} catch (BizException e) {
			rtnMsg.setRtnCd("ECOM999");
			rtnMsg.setRtnMsg("오류임");
		}

		Map<String, Object> rtnMap = new HashMap<>();
		rtnMap.put("filesList", result);

		log.info("jcw shem-server result :: {} ", result);

		rtnMsg.setRtnData(rtnMap);

		return rtnMsg;
	}
	*/

}