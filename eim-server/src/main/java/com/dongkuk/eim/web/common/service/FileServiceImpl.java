package com.dongkuk.eim.web.common.service;

import com.dongkuk.eim.api.domain.FileVO;

import com.dongkuk.eim.exception.BizException;
import lombok.extern.log4j.Log4j2;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

import java.io.File;
import java.io.FileInputStream;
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
    public Map<String, Object> deleteFormFileInfo(Map<String, Object> params) throws BizException{
        
		
		int success = 0;
		
        Map<String, Object> result = new HashMap<>();

		Map<String, Object> p = new HashMap<>();
		p.put("fileSeq", params.get("fileSeq"));
		p.put("useYn", "N");
		p.put("delYn", "Y");
		p.put("userId", params.get("userId"));

		success =dao.update("common.file.updateFile", p);
		
		
		if(success > 0) {
			
			if(params.get("indexSeqs") != null) {
				success = dao.delete("common.file.deleteFormFileInfo", params);
			}else {
				result.put("result", "실패- 삭제할 인덱스 값이 없습니다.");
				return result;
			}
			 
			if(success > 0 ) {
				result.put("result", "성공");
			}else {
				result.put("result", "실패");
			}
			
		}else {
			result.put("result", "실패- 삭제할 파일을 확인하길 바랍니다.");
		}
		
		return result;
		
    }
	 
	
	
	
    @Override
    public 	List<Map<String, Object>> uploadFormFile(MultipartFile[] files, Map<String, Object> param) throws BizException {
    	
    	int resultCnt = 0;
    	
    	int cnt = 0; 
    
     	
     	
    	
        List<Map<String, Object>> list = new ArrayList<>();
        
    	
        Map<String, Object> result = new HashMap<>();
         
        
        // 시퀀스 리스트 
       List<Map<String, Object>> seqsList =  new ArrayList<Map<String, Object>>();
       
       //데이터 타입 리스트 
       List<Map<String, Object>> dataTypeList =  new ArrayList<Map<String, Object>>();
       
        // parent directory를 찾는다.
        Path directory = Paths.get(ABSOLUTE_PATH).toAbsolutePath().normalize();
        try {
            // directory 해당 경로까지 디렉토리를 모두 만든다.
            Files.createDirectories(directory);
            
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
                 
                 
    			
                int success = dao.insert("common.file.insertFile", p);

    			int newIndexSeq = (int) p.get("fileSeq");
    		    
                result.put("fileSeq", newIndexSeq);
                
                result.put("originalFileNm", orgName);
                
                
             
                
                if(success > 0 ) {
           		 
                	FileInputStream is = null;
            		File excel = new File(ABSOLUTE_PATH +"/"+ uuid);
            		is = new FileInputStream(excel);

             		 
        			Workbook workbook = null;
        			if (orgName.endsWith(".xls")) {
        				workbook = new HSSFWorkbook(is);
        			} else if (orgName.endsWith(".xlsx")) {
        				workbook = new XSSFWorkbook(is);
        			}
                	
                	 
		            //List<Map<String, Object>> ret = new ArrayList<>();

		            int sheetNum = workbook.getNumberOfSheets();
		            
 		            
		            //시트 개수 확인
		            if(sheetNum > 0 ) {
		            
		            	for(int i = 0; i < sheetNum; i++) {
		            		 
		            		List<Map<String, Object>> insertList = new ArrayList<Map<String, Object>>();
		            		
		            		Sheet  sheet = workbook.getSheetAt(i);
			            	//행 개수
			            	int rows = sheet.getPhysicalNumberOfRows();
			            	 
			            		//년도별 
				            	for(int j=1; j<rows; j++) {
				            		 
			            			Row row = sheet.getRow(j);
				            		
				            		int cells = row.getPhysicalNumberOfCells();
				            		
				            		Map<String, Object> paramMap = new HashMap<String, Object>();
				            		
				            		for(int k=0; k<cells; k++) {
				            			Cell cell = row.getCell(k);
				            			String value = "";
				            			 
			            				if(cell == null) {
				            				continue;
				            				
				            			}else {
				            				
				            				switch (cell.getCellType()) {
				            					case FORMULA:
				            						value = cell.getCellFormula();
				            						break;
				            					case NUMERIC:
				            						value = cell.getNumericCellValue()+"";
				            						break;
				            					case STRING:
				            						value = cell.getStringCellValue()+"";
				            						break;
				            					case BLANK:
				            						value = cell.getBooleanCellValue()+"";
				            						break;
				            					case ERROR:
				            						value = cell.getErrorCellValue()+"";
				            						break;
				            									
				            				}
				            			}
			             				
			            				//첫행 + 연도부분 저장
			            				if(j == 1 && k ==6 ) {
			            					  result.put("year", value);
			            				}
				            		
				            			log.info("value=== "+value+", j : "+j +", k : "+k);
				            			
				            			switch (k) {
					            			case 2 :
					            				paramMap.put("indexSeq", value);
					            				break;
					            			case 4 :
					            				if(value.equals("숫자")) {
					            					paramMap.put("dataType", "NUM");
					            				}else if(value.equals("텍스트")) {
					            					paramMap.put("dataType", "TXT");
					            				}else if(value.equals("체크박스")) {
					            					paramMap.put("dataType", "CHK");
					            				}else{
					            					paramMap.put("dataType", "NON");
					            				}  
					            				break;
					            			case 6 :	 
					            				paramMap.put("year", value);
					            				break;
					            			case 7 : 
					            				if(value == null || value.equals("")) {
					            				    result.put("result", "실패");
					            					result.put("message", "빈값이 들어있어 등록에 실패하였습니다"); 
					            		        	list.add(result);
					            		            return list;
					            				}else {
					            					paramMap.put("dataText", value);
					            				}
 					            		
					            				break;
				            			}
				            			
				            			paramMap.put("registerType", "Y");
				            			 
				            			if(k== 2 || k== 4) {
				            				
				            				if(k == 2) {
				            					//인덱스
				            					Map<String, Object> infoMap = new HashMap<String, Object>();
				            					infoMap.put("indexSeq", paramMap.get("indexSeq"));
				            					seqsList.add(infoMap);
				            				}
				            				
				            				if(k == 4) {
				            					//인덱스
				            					Map<String, Object> infoMap = new HashMap<String, Object>();
				            					infoMap.put("dataType", paramMap.get("dataType"));
				            					dataTypeList.add(infoMap);
				            				}
    				 
				            			}	
				            			
				            			paramMap.put("registerType", 'Y'); 
				            
				            		}
				            	 
			            			paramMap.put("userId", param.get("userId"));
			            			
			            			System.out.print("paramMap.get(\"dataText\") == null=="+paramMap.get("dataText"));
			             
			            			
			            			
			            			if(paramMap.get("indexSeq") != null && paramMap.get("dataText") == null ) {
			            			    log.error("파일 업로드 중 오류가 발생하였습니다.", "데이터 빈값");
			            	            result.put("result", "실패");
			            				result.put("message", "null");
			            				list.add(result);

			            	            return list;
			            			}else {
			            				insertList.add(paramMap);
			            			}
 			        			 
			            			 
  
				            	 
				            	}
				            	 

			            		Map<String, Object> params = new HashMap<String, Object>();
		            			   
			            	    params.put("seqsList", seqsList);
			            	    params.put("list", insertList);
			            	    
				            	//이전 데이터 있는지 확인 있는경우 삭제 처리  seqsList
				            	dao.delete("common.file.deleteFileData", params);
			 
				          		resultCnt = dao.insert("common.file.insertFileData", params);
				 
				          			
			            }	
		            	
		            	
		            }else {
		            	result.put("error", "월별 데이터 저장 중 오류가 발생하였습니다");
          				            			

		            }
		            
		           
		             
                }
 
            }
            
      
            result.put("result", "성공");
			result.put("message",  cnt+"번 성공");
 			result.put("seqsList", seqsList);
			result.put("dataTypeList", dataTypeList);
        	list.add(result);
        	
 
			
            return list;

    	} catch (IOException e) {
            log.error("파일 저장 중 오류가 발생하였습니다.", e);
            throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
        }
 	
    }
   
    

    @Override
    public List<Map<String, Object>> uploadFiles(MultipartFile[] files, Map<String, Object> param) throws BizException {
        List<Map<String, Object>> list = new ArrayList<>();


        String uploadType = (String) param.get("uploadType");
        
        if(uploadType.equals("indexData")) {
        	
        	
            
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
            
            
            
        }else {
        	
        	
        	int resultCnt = 0;
        	
        	int cnt = 0;
        
         	
         	 
        	
            Map<String, Object> result = new HashMap<>();
             
            
            // 시퀀스 리스트 
           List<Map<String, Object>> seqsList =  new ArrayList<Map<String, Object>>();
           
           //데이터 타입 리스트 
           List<Map<String, Object>> dataTypeList =  new ArrayList<Map<String, Object>>();
           
            // parent directory를 찾는다.
            Path directory = Paths.get(ABSOLUTE_PATH).toAbsolutePath().normalize();
            try {
                // directory 해당 경로까지 디렉토리를 모두 만든다.
                Files.createDirectories(directory);
                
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
                     
                     
        			
                    int success = dao.insert("common.file.insertFile", p);

        			int newIndexSeq = (int) p.get("fileSeq");
        		    
                    result.put("fileSeq", newIndexSeq);
                    
                    result.put("originalFileNm", orgName);
                    
                    
                 
                    
                    if(success > 0 ) {
               		 
                    	FileInputStream is = null;
                		File excel = new File(ABSOLUTE_PATH +"/"+ uuid);
                		is = new FileInputStream(excel);

                		 Workbook workbook =null;
                				 
            			//Workbook workbook = null;
            			if (orgName.endsWith(".xls")) {            				
            				workbook = new HSSFWorkbook(is);
            			} else if (orgName.endsWith(".xlsx")) {
            				workbook = new XSSFWorkbook(is);
            			}
                    	
                    	 
    		            int sheetNum = workbook.getNumberOfSheets();
    		            
     		            
    		            //시트 개수 확인
    		            if(sheetNum > 0 ) {
    		            
    		            	for(int i = 0; i < sheetNum; i++) {
    		            		 
    		            		List<Map<String, Object>> insertList = new ArrayList<Map<String, Object>>();
    		            		
    		            		Sheet  sheet = workbook.getSheetAt(i);
    			            	//행 개수
    			            	int rows = sheet.getPhysicalNumberOfRows();
    			            	 
    			            		//년도별 
    				            	for(int j=1; j<rows; j++) {
    				            		 
    			            			Row row = sheet.getRow(j);
    				            		
    				            		int cells = row.getPhysicalNumberOfCells();
    				            		
    				            		Map<String, Object> paramMap = new HashMap<String, Object>();
    				            		
    				            		for(int k=0; k<cells; k++) {
    				            			Cell cell = row.getCell(k);
    				            			String value = "";
    				            			 
    			            				if(cell == null) {
    				            				continue;
    				            				
    				            			}else {
    				            				
    				            				switch (cell.getCellType()) {
    				            					case FORMULA:
    				            						value = cell.getCellFormula();
    				            						break;
    				            					case NUMERIC:
    				            						value = cell.getNumericCellValue()+"";
    				            						break;
    				            					case STRING:
    				            						value = cell.getStringCellValue()+"";
    				            						break;
    				            					case BLANK:
    				            						value = cell.getBooleanCellValue()+"";
    				            						break;
    				            					case ERROR:
    				            						value = cell.getErrorCellValue()+"";
    				            						break;
    				            									
    				            				}
    				            			}
    			             				
    			            				//첫행 + 연도부분 저장
    			            				if(j == 1 && k ==6 ) {
    			            					  result.put("year", value);
    			            				}
    				            		
    				            			log.info("value=== "+value+", j : "+j +", k : "+k);
    				            			
    				            			switch (k) {
    					            			case 2 :
    					            				paramMap.put("indexSeq", value);
    					            				break;
    					            			case 4 :
    					            				if(value.equals("숫자")) {
    					            					paramMap.put("dataType", "NUM");
    					            				}else if(value.equals("텍스트")) {
    					            					paramMap.put("dataType", "TXT");
    					            				}else if(value.equals("체크박스")) {
    					            					paramMap.put("dataType", "CHK");
    					            				}else{
    					            					paramMap.put("dataType", "NON");
    					            				}  
    					            				break;
    					            			case 6 :	 
    					            				paramMap.put("year", value);
    					            				break;
    					            			case 7 : 
    					            				if(value == null || value.equals("")) {
    					            				    log.error("파일 업로드 중 오류가 발생하였습니다.", "데이터 빈값");
    					            				    result.put("result", "failure");
    					            					result.put("message", "빈값이 들어있어 등록에 실패하였습니다"); 
    					            		        	list.add(result);
    					            		            return list;
    					            				}else {
    					            					paramMap.put("dataText", value);
    					            				}
     					            		
    					            				break;
    				            			}
    				            			
    				            			paramMap.put("registerType", "Y");
    				            			 
    				            			if(k== 2 || k== 4) {
    				            				
    				            				if(k == 2) {
    				            					//인덱스
    				            					Map<String, Object> infoMap = new HashMap<String, Object>();
    				            					infoMap.put("indexSeq", paramMap.get("indexSeq"));
    				            					seqsList.add(infoMap);
    				            				}
    				            				
    				            				if(k == 4) {
    				            					//인덱스
    				            					Map<String, Object> infoMap = new HashMap<String, Object>();
    				            					infoMap.put("dataType", paramMap.get("dataType"));
    				            					dataTypeList.add(infoMap);
    				            				}
        				 
    				            			}	
    				            			
    				            			paramMap.put("registerType", 'Y'); 
    				            
    				            		}
    				            	 
    			            			paramMap.put("userId", param.get("userId"));
    			      
    			            			if(paramMap.get("indexSeq") != null && paramMap.get("dataText") == null ) {
    			            			    log.error("파일 업로드 중 오류가 발생하였습니다.", "데이터 빈값");
    			            	            result.put("result", "failure");
    			            	            result.put("message", "빈값이 들어있어 등록에 실패하였습니다"); 
    			            				list.add(result);

    			            	            return list;
    			            			}else {
    			            				insertList.add(paramMap);
    			            			}
     			        			 
    			            			 
      
    				            	 
    				            	}
    				            	 

    			            		Map<String, Object> params = new HashMap<String, Object>();
    		            			   
    			            	    params.put("seqsList", seqsList);
    			            	    params.put("list", insertList);
    			            	    
    				            	//이전 데이터 있는지 확인 있는경우 삭제 처리  seqsList
    				            	dao.delete("common.file.deleteFileData", params);
    			 
    				          		resultCnt = dao.insert("common.file.insertFileData", params);
    				 
    				          			
    			            }	
    		            	
    		            	
    		            }else {
    		            	result.put("error", "월별 데이터 저장 중 오류가 발생하였습니다");
              				            			

    		            }
    		            
    		           
    		             
                    }
     
                }
                
          
                result.put("result", "성공");
    			result.put("message",  cnt+"번 성공");
     			result.put("seqsList", seqsList);
    			result.put("dataTypeList", dataTypeList);
            	list.add(result);
            	
     
    			
                return list;

        	} catch (IOException e) {
                log.error("파일 저장 중 오류가 발생하였습니다.", e);
                throw new BizException("ECOM999", new String[]{"파일 저장 중 오류가 발생하였습니다."});
            }
     	
            
        	
        }
        
        
        
        
        
     
    }
}