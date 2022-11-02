package com.dksys.shem.web.cmon.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.collections4.map.HashedMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.XUtil;

@Service("fileService")
public class FileServiceImpl implements FileService
{
   private final Logger log = LogManager.getLogger(this.getClass());
   
   @Resource(name="sqlSessionTemplate")
   private SqlSessionTemplate dao;

   @Value("${upload.path.absolute}")
   private String ABSOLUTE_PATH ;
   
   @Value("${upload.path.temp}")
   private String TEMP_PATH ;

   private String IMG_TYPE_CD = "";
   private String SYS_DIV_CD  = "";
   private String SUB_DIV     = "";     
   
   public List<Map<String, Object>> searchFile(List<String> filesNo) throws BizException{
	  
	  List<Map<String, Object>> fileInfo = new ArrayList(); 
	  Map<String, Object> result = new HashMap<>();
	  
	  for(String fileNo : filesNo) {
		  result = this.fileInfo(fileNo);
		  if(result != null) {
			  fileInfo.add(result);
		  }
	  }
	  return fileInfo;
   }
   
   public Map<String, Object> searchFile(String fileNo) throws BizException{
	   
	   Map<String, Object> fileInfo = this.fileInfo(fileNo);
       return fileInfo;
   }
   
   public void deleteFile(List<String> files) throws BizException{
      
      for(String fileNo : files) {
         this.deleteFile(fileNo);
      }
   }
    public void deleteFile(String fileNo) throws BizException
    {
       Map<String ,Object> result = this.fileInfo(fileNo);
       this.delFilePath(result);
       this.deleteFileData(result); 
    }
    private Map<String, Object> fileInfo(String fileNo) throws BizException{
       
       Map<String, Object> fileInfo = dao.selectOne("file.searchFileInfo", fileNo);
       return fileInfo;
    }
    private void delFilePath(Map<String, Object> result) throws BizException{
       
       String fileRout  = String.valueOf(result.get("fileRout"));
       String filePhyNm = String.valueOf(result.get("phgiFileNm"));
       String filePath  = fileRout+filePhyNm;
       Path path = Paths.get(filePath);
       
       try {
          Files.deleteIfExists(path);
       }catch(IOException e) {
          throw new BizException("ECOM999", new String[] {"파일 삭제에 실패하였습니다"});
       }
    }
    
    private void deleteFileData(Map<String, Object> result) throws BizException
    {
      int saveCnt = 0;
      saveCnt += dao.delete("file.deleteTbShemFile", result);
      
      if ( saveCnt == 0 )
      {
         throw new BizException("ECOM999", new String[] {"파일 삭제에 실패하였습니다"});
       }
    }

   
   public void uploadFile(MultipartFile file, Map<String, Object> params) throws BizException
   {
//      Map<String, Object> fileInfoMap = this.upload(file, params);
//      this.saveTbShemFile(fileInfoMap);
   }
   
   
   public List<String> uploadFile( MultipartFile[] files, String sysDivCd, String subDiv) throws BizException
   {
      List<String> list = new ArrayList<>() ;
      log.info("jcw uploadFile 시작 sysDivCd :: {} ", sysDivCd);
      SYS_DIV_CD = sysDivCd;
      SUB_DIV    = subDiv;
      
      for ( MultipartFile file : files )
      {
         Map<String, Object> fileInfoMap = this.upload(file);
         Map<String, Object> insertParams = fileInfoMap;
         String fileNo = this.saveTbShemFile(fileInfoMap);
         this.moveFile(insertParams);
         
         list.add(fileNo);
      }

      log.debug("uploadFile완료 후 return list얌:"+list);
      return list;
   }
   
   private Map<String, Object> upload(MultipartFile multipartFile) throws BizException
   {
      String fileName = multipartFile.getOriginalFilename();
      String ext = fileName.substring(fileName.lastIndexOf(".") + 1);
      
      // 물리파일명 생성(년월일시분초밀리세컨)
      String physFileNm = XUtil.getCurrMisc()+"."+ext;
      
      // 세부경로(시스템구분/업무분류/년도/월/일
      LocalDate now = LocalDate.now();
      
      String year  = String.valueOf(now.getYear());
      String month = String.valueOf(now.getMonthValue());
      String day   = String.valueOf(now.getDayOfMonth());
      String filePath = SYS_DIV_CD + File.separator + SUB_DIV + File.separator + year + File.separator + month + File.separator + day + File.separator;
               
      // 임시 저장 경로 디렉토리가 존재하는지 체크하고 없으면 생성한다.
      // C:\temp\20291928182188219.jpg 
      File file = new File(ABSOLUTE_PATH + TEMP_PATH, physFileNm);
      if ( !file.getParentFile().exists() ) {
         file.getParentFile().mkdirs();
      }

      Map<String, Object> map = new HashedMap<>();
      
        map.put("logiFileNm", multipartFile.getOriginalFilename()); //논리파일명
        map.put("phgiFileNm", physFileNm);                          //물리_파일_명
        map.put("extNm", ext);                                      //확장자
        map.put("size", multipartFile.getSize());                   //크기
        map.put("fileRout", filePath);                              //파일_경로
        map.put("sysDivCd", SYS_DIV_CD);                            //시스템_구분_코드
      
      try {
         multipartFile.transferTo(file);
         
      } catch ( IOException e ) {
         e.printStackTrace();
         map.put(ABSOLUTE_PATH + TEMP_PATH,filePath);
         throw new BizException("ECOM999", new String[] {"파일저장에 실패하였습니다."});
      }
      
      return map;
   }
   
   private void moveFile(Map<String,Object> fileInfoMap) throws BizException
   {
	   log.info("jcw moveFile 시작 fileRout :: {} ", fileInfoMap.get("fileRout"));
      try {
         Path tempPath = Paths.get(ABSOLUTE_PATH + TEMP_PATH + fileInfoMap.get("phgiFileNm"));
         Path realPath = Paths.get(ABSOLUTE_PATH + fileInfoMap.get("fileRout")+String.valueOf(fileInfoMap.get("phgiFileNm")));
         File _realPath = new File(ABSOLUTE_PATH + String.valueOf(fileInfoMap.get("fileRout")));
         
         if ( !_realPath.exists() ) {
            _realPath.mkdirs();
         }
         Files.move(tempPath, realPath);
      } catch ( IOException e ) {
         e.printStackTrace();
         throw new BizException("ECOM999", new String[] {"파일저장에 실패하였습니다."});
      }
      
      //tempFile -> realFile 이동(구글링) 화이팅!!!!!!!!!!!!!!!!
   }
   
//   public void uploadFile(FileVO fileVO) throws BizException
//   {
//      MultipartFile [] files = fileVO.getFiles();
//      
//      Map<String, Object> params = new HashMap<>();
//      params.put("imgTypeCd", fileVO.getImgTypeCd());
//      params.put("sysDivCd", fileVO.getSysDivCd());
//      params.put("subDiv", fileVO.getSubDiv());
//      
//      for ( MultipartFile file : files )
//      {
//         Map<String, Object> fileInfoMap = this.upload(file, params);
//         this.saveTbShemFile(fileInfoMap);
//      }
//   }
   private Map<String, Object> upload(MultipartFile multipartFile, Map<String, Object> params) throws BizException {
      
//      application.yml
      String absolutePath = "C:\\temp\\";
   
      String date = XUtil.getCurrMisc();
      
      // 파일명 생성(년월일시분초밀리세컨)
      String physFileNm = date;
      
      // 세부경로(시스템구분/업무분류/년도/월/일
      LocalDate now = LocalDate.now();
      
      String year  = String.valueOf(now.getYear());
      String month = String.valueOf(now.getMonthValue());
      String day   = String.valueOf(now.getDayOfMonth());
      String filePath   = params.get("sysDivCd") + File.separator + params.get("subDiv") + File.separator + year + File.separator + month + File.separator + day + File.separator;
               
      // 실제 저장 경로 디렉토리가 존재하는지 체크하고 없으면 생성한다.
      // C:\temp\SPS\REG\2022\09\30 
      File file = new File(absolutePath + filePath, physFileNm);
      if ( !file.exists() ) {
         file.mkdirs();
      }
       
      String ext = multipartFile.getName().substring(multipartFile.getName().lastIndexOf(".") + 1);
      Map<String, Object> map = new HashedMap<>();
      
        map.put("logiFileNm", multipartFile.getOriginalFilename()); //논리파일명
        map.put("phgiFileNm", physFileNm);                          //물리_파일_명
        map.put("extNm", ext);                                      //확장자
        map.put("size", multipartFile.getSize());                   //크기
        map.put("filePath", absolutePath + filePath);               //파일_경로
        map.put("sysDivCd", "SPS");                                 //시스템_구분_코드
      try {
         multipartFile.transferTo(file);
         
      } catch ( IOException e ) {
         e.printStackTrace();
         throw new BizException("ECOM999", new String[] {"파일저장에 실패하였습니다."});
      }
      
      return map;
   }
   public void uploadFile(MultipartFile[] files, Map<String, Object> params) throws BizException
   {
      if(files.length == 0){
          throw new BizException("ECOM999", new String[]{"저장 이미지가 존재하지 않습니다."});
      }
      
      for ( MultipartFile file : files )
      {
         this.uploadFile(file, params);
      }
   }

   private String saveTbShemFile(Map<String, Object> fileInfoMap) throws BizException
   {
      dao.insert("file.insertTbShemFile", fileInfoMap);
   
      return String.valueOf(fileInfoMap.get("fileNo"));      
   }
   
   private void saveTbShemFile(List<Map<String,Object>> fileInfoList) throws BizException
   {
      if(fileInfoList.size()>0) {
         for(Map<String, Object> map : fileInfoList) {
            this.saveTbShemFile(map);
         }
      }else {
         throw new BizException("ECOM999", new String[] {"파일저장에 실패하였습니다."});
      }
   }
}