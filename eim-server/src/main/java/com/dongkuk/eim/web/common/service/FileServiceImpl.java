package com.dongkuk.eim.web.common.service;

import com.dongkuk.eim.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Log4j2
@Service
public class FileServiceImpl implements FileService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Value("${upload.path.absolute}")
    private String ABSOLUTE_PATH;

    @Override
    public List<Map<String, Object>> getFiles(Map<String, Object> params) throws BizException {
        return dao.selectList("common.file.getFiles", params);
    }

    @Override
    public List<Map<String, Object>> uploadFiles(MultipartFile[] files, Map<String, Object> param) throws BizException {
        List<Map<String, Object>> list = new ArrayList<>();

        // parent directory를 찾는다.
        Path directory = Paths.get(ABSOLUTE_PATH).toAbsolutePath().normalize();
        try {
            // directory 해당 경로까지 디렉토리를 모두 만든다.
            Files.createDirectories(directory);
        } catch (IOException e) {
            log.error("파일 저장 중 오류가 발생하였습니다.", e);
            throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
        }

        for (MultipartFile file : files) {
            // 원파일명
            String orgName = StringUtils.cleanPath(file.getOriginalFilename());
            // 파일명에 '..' 문자가 들어 있다면 오류를 발생하고 아니라면 진행(해킹및 오류방지)
            Assert.state(!orgName.contains(".."), "Name of file cannot contain '..'");
            // 저장 파일명
            String uuid = UUID.randomUUID().toString();
            // 파일을 저장할 경로를 Path 객체로 받는다.
            Path targetPath = directory.resolve(uuid).normalize();
            // 파일이 이미 존재하는지 확인하여 존재한다면 오류를 발생하고 없다면 저장한다.
            Assert.state(!Files.exists(targetPath), uuid + " File alerdy exists.");
            try {
                file.transferTo(targetPath);
            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            // 확장자
            String ext = null;
            if (orgName.indexOf(".") != -1) {
                ext = orgName.substring(orgName.lastIndexOf(".") + 1);
            }
            // uuid와 확장자 결합
            String fileNm = uuid;

            Map<String, Object> p = new HashMap<>();
            p.put("fileGroupCodeCd", param.get("fileGroupCodeCd"));
            p.put("fileGroupKey", param.get("fileGroupKey"));
            p.put("originalFileNm", orgName);
            p.put("serverFileNm", uuid);
            p.put("serverFilePath", ABSOLUTE_PATH);
            p.put("extNm", ext);
            p.put("userId", param.get("userId"));
            int seq = dao.insert("common.file.insertFile", p);

            p.put("seq", seq);
            list.add(p);
        }
        return list;
    }
}