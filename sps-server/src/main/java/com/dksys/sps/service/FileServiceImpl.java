package com.dksys.sps.service;

import com.dksys.sps.exception.BizException;
import lombok.extern.log4j.Log4j2;
import org.imgscalr.Scalr;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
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
public class FileServiceImpl implements FileService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Value("${upload.path.images}")
    private String IMAGES_PATH;

    private final int IMAGE_MAX_WITDH = 1600;

    // 이미지 업로드
    public List<Map<String, Object>> uploadImages(MultipartFile[] images) throws BizException {
        List<Map<String, Object>> returnList = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Seoul"));
        DateTimeFormatter ymdFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String ymd = now.format(ymdFormatter);
        String dir = IMAGES_PATH + File.separator + ymd;

        // parent directory를 찾는다.
        Path directory = Paths.get(dir).toAbsolutePath().normalize();

        try {
            // directory 해당 경로까지 디렉토리를 모두 만든다.
            Files.createDirectories(directory);
        } catch (IOException e) {
            log.error("파일 저장 중 오류가 발생하였습니다.", e);
            throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
        }

        int i = 1;
        for (MultipartFile file : images) {
            BufferedImage bufferedImage = null;
            try {
                bufferedImage = ImageIO.read(file.getInputStream());
            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            int width = bufferedImage.getWidth();
            int height = bufferedImage.getHeight();

            if (width > IMAGE_MAX_WITDH) {
                bufferedImage = Scalr.resize(bufferedImage, IMAGE_MAX_WITDH);
            }

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMdd_HHmm");
            String nowText = now.format(dtf);
            // 저장 파일명
            String uuid = UUID.randomUUID().toString().substring(0, 8);
            String fileNm = nowText + "_" + uuid + ".jpg";

            // 파일을 저장할 경로를 Path 객체로 받는다.
            Path targetPath = directory.resolve(fileNm).normalize();
            // 파일이 이미 존재하는지 확인하여 존재한다면 오류를 발생하고 없다면 저장한다.
            Assert.state(!Files.exists(targetPath), fileNm + " File already exists.");

            try {
                File img = new File(dir + File.separator + fileNm);
                ImageIO.write(bufferedImage, "jpg", img);

            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            Map<String, Object> map = new HashMap<>();
            map.put("orderNo", i);
            map.put("serverFilePath", IMAGES_PATH);
            map.put("serverFileNm", ymd + File.separator + fileNm);
            returnList.add(map);
            i++;
        }

        return returnList;
    }
}