package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import com.dksys.sps.model.ProposalImage;
import lombok.extern.log4j.Log4j2;
import org.imgscalr.Scalr;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Log4j2
@Service
public class FileService {

    @Value("${upload.path.images}")
    private String IMAGES_PATH;

    public List<Map<String, Object>> getFiles(Map<String, Object> params) throws BizException {
        // return dao.selectList("common.file.getFiles", params);
        return null;
    }

    public void uploadImages(MultipartFile[] files, List<ProposalImage> images, String userId) throws BizException {
        List<Map<String, Object>> list = new ArrayList<>();

        // parent directory를 찾는다.
        Path directory = Paths.get(IMAGES_PATH).toAbsolutePath().normalize();

        try {
            // directory 해당 경로까지 디렉토리를 모두 만든다.
            Files.createDirectories(directory);
        } catch (IOException e) {
            log.error("파일 저장 중 오류가 발생하였습니다.", e);
            throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
        }

        int i = 0;
        for (MultipartFile file : files) {
            BufferedImage bufferedImage = null;
            try {
                bufferedImage = ImageIO.read(file.getInputStream());
            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            int width = bufferedImage.getWidth();
            int height = bufferedImage.getHeight();

            log.debug("테스트: {}, {}", width, height);

            if (width > 1024) {
                bufferedImage = Scalr.resize(bufferedImage, 1200);
            }

            LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Seoul"));
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            String nowText = now.format(dtf);
            // 저장 파일명
            String uuid = UUID.randomUUID().toString().substring(0, 8);
            String fileNm = nowText + "_" + uuid + ".jpg";

            // 파일을 저장할 경로를 Path 객체로 받는다.
            Path targetPath = directory.resolve(fileNm).normalize();
            // 파일이 이미 존재하는지 확인하여 존재한다면 오류를 발생하고 없다면 저장한다.
            Assert.state(!Files.exists(targetPath), fileNm + " File already exists.");

            try {
                File img = new File(IMAGES_PATH + File.separator + fileNm);
                ImageIO.write(bufferedImage, "jpg", img);
                log.debug("테스트: {}", img);

            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            ProposalImage image = images.get(i);
            image.setServerFilePath(IMAGES_PATH);
            image.setServerFileNm(fileNm);
            image.setCreateDt(new Date());
            image.setCreateId(userId);
            i++;
        }
    }
}