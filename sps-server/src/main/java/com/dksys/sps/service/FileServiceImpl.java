package com.dksys.sps.service;

import com.dksys.sps.util.XUtil;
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
import java.io.FileWriter;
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

    
    @Value("${upload.path.files}")
    private String FILES_PATH;
    
    public List<Map<String, Object>> uploadFiles_old(MultipartFile[] files) throws BizException {
    	
    	 List<Map<String, Object>> returnList = new ArrayList<>();

    	 LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Seoul"));
         DateTimeFormatter ymdFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
         String ymd = now.format(ymdFormatter);
         String dir = FILES_PATH + File.separator + ymd;
         
         // parent directory를 찾는다.
         Path directory = Paths.get(dir).toAbsolutePath().normalize();
          
         try {
             // directory 해당 경로까지 디렉토리를 모두 만든다.
             Files.createDirectories(directory);
         } catch (IOException e) {
             log.error("파일 저장 중 오류가 발생하였습니다.", e);
             throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
         }

      
	     for(var i = 0; i <files.length; i++) {
   	 
	    	String originalFilename = files[i].getOriginalFilename(); //파일명을 얻어낼 수 있는 메서드!
	 		long size =  files[i].getSize(); //파일 사이즈
	 		
	 		System.out.println("파일명 : "  + originalFilename);
	 		System.out.println("용량크기(byte) : " + size);
	 		//서버에 저장할 파일이름 fileextension으로 .jsp이런식의  확장자 명을 구함
	 		String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."),originalFilename.length());
	 		String uploadFolder = dir;
	 		
	 		
	 		/*
	 		  파일 업로드시 파일명이 동일한 파일이 이미 존재할 수도 있고 사용자가 
	 		  업로드 하는 파일명이 언어 이외의 언어로 되어있을 수 있습니다. 
	 		  타인어를 지원하지 않는 환경에서는 정산 동작이 되지 않습니다.(리눅스가 대표적인 예시)
	 		  고유한 랜던 문자를 통해 db와 서버에 저장할 파일명을 새롭게 만들어 준다.
	 		 */
	 		
	 		UUID uuid = UUID.randomUUID();
	 		System.out.println(uuid.toString());
	 		String[] uuids = uuid.toString().split("-");
	 		
	 		String uniqueName = uuids[0];
	 		System.out.println("생성된 고유문자열" + uniqueName);
	 		System.out.println("확장자명" + fileExtension);

	 		File saveFile = new File(uploadFolder+ File.separator +uniqueName + fileExtension);  // 적용 후
	 		try {
	 			FileWriter fis = new FileWriter(saveFile);
 	 			//files[i].transferTo(saveFile); // 실제 파일 저장메서드(filewriter 작업을 손쉽게 한방에 처리해준다.)
		 
	 		} catch (IllegalStateException e) {
	 			e.printStackTrace();
	 		} catch (IOException e) {
	 			e.printStackTrace();
	 		} 
	    	 
			Map<String, Object> map = new HashMap<>();
			map.put("orderNo", i);
			map.put("serverFilePath", FILES_PATH);
			map.put("serverFileNm", ymd + File.separator + uniqueName + fileExtension);
			
			map.put("originalFilename", originalFilename);
			 
			
			returnList.add(map);

	     }
	      
	     return returnList;
    }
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

            
       	 	String originalFilename = file.getOriginalFilename(); 
       	 
       	 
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
                //File img = new File(dir + File.separator + fileNm);
                File img = new File(dir + '/' + fileNm);
                log.error("파일 저장 경로--->"+ dir + '/' + fileNm);
                ImageIO.write(bufferedImage, "jpg", img);
             
                

            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            Map<String, Object> map = new HashMap<>();
            map.put("orderNo", i);
            map.put("serverFilePath", IMAGES_PATH);
            //map.put("serverFileNm", ymd + File.separator + fileNm);
            map.put("serverFileNm", ymd + '/' + fileNm);
            map.put("originalFilename", originalFilename);  
            
            returnList.add(map);
            i++;
        }

        return returnList;
    }
    
    // 파일 업로드
    public List<Map<String, Object>> uploadFiles(MultipartFile[] attechFiles) throws BizException {
        List<Map<String, Object>> returnList = new ArrayList<>();
        final String SYS_DIV = System.getProperty("spring.profiles.active");
        System.out.println(SYS_DIV);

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
            log.error("파일 저장 중 오류가 발생하였습니다1.", e);
            throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
        }

        int i = 1;
        for (MultipartFile file : attechFiles) {
           
       	 	String originalFilename = file.getOriginalFilename(); 

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyyMMdd_HHmm");
            String nowText = now.format(dtf);
            // 저장 파일명
            String uuid = UUID.randomUUID().toString().substring(0, 8);
            String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
            String fileNm = nowText + "_" + uuid + "." + extension;

            Path targetPath = directory.resolve(fileNm).normalize();
            Assert.state(!Files.exists(targetPath), fileNm + " File already exists.");

   	 		try {
   	 			///WAS/JEUS/jeus8/domains/SHEM_domain/servers/DEV_SHEM_SAFETY/.workspace/deployed/dev_shem_safety.war/dev_shem_safety_war___/tempdir
	   	 		log.error("파일 저장 경로--->"+ targetPath.toString());
	   	 				//file.transferTo(new File(targetPath.toString()));
	   	 		//Path path = Paths.get(targetPath.toString()).toAbsolutePath();
	   	 		//file.transferTo(path.toFile());
	   	 		File saveFile = new File(targetPath.toFile().getAbsolutePath(), fileNm);
	   	 		file.transferTo(targetPath);
	   	 	//FileWriter fis = new FileWriter(saveFile);

            } catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다2.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }

            Map<String, Object> map = new HashMap<>();
            map.put("orderNo", i);
            map.put("serverFilePath", IMAGES_PATH);
            map.put("serverFileNm", ymd + '/' + fileNm);
            map.put("originFileNm", originalFilename);
            
            returnList.add(map);
            i++;
        }

        return returnList;
    }
}