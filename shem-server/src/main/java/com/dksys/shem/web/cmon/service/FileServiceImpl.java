package com.dksys.shem.web.cmon.service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.collections4.map.HashedMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.XUtil;
import com.dksys.shem.web.cmon.vo.FileVO;

@Service("fileService")
public class FileServiceImpl implements FileService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Resource(name="sqlSessionTemplate")
	private SqlSessionTemplate dao;

	public void uploadFile(FileVO fileVO) throws BizException
	{
		MultipartFile [] files = fileVO.getFiles();
		
		Map<String, Object> params = new HashMap<>();
		params.put("imgTypeCd", fileVO.getImgTypeCd());
		params.put("sysDivCd", fileVO.getSysDivCd());
		params.put("subDiv", fileVO.getSubDiv());
		
		for ( MultipartFile file : files )
		{
			Map<String, Object> fileInfoMap = this.upload(file, params);
			this.saveTbShemFile(fileInfoMap);
		}
		
		
		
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
	
	public void uploadFile(MultipartFile file, Map<String, Object> params) throws BizException
	{
		Map<String, Object> fileInfoMap = this.upload(file, params);
		this.saveTbShemFile(fileInfoMap);
	}
	
	private Map<String, Object> upload(MultipartFile multipartFile, Map<String, Object> params) throws BizException {
				
//		application.yml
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

	private void saveTbShemFile(Map<String,Object> fileInfoMap) throws BizException
	{
		dao.insert("file.insertTbShemFile", fileInfoMap);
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
