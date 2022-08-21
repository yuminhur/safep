package com.dksys.shem.web.cmon.service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.web.cmon.vo.ErpVO;
import com.dksys.shem.web.cmon.vo.HrVO;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoParameterList;
import com.sap.conn.jco.JCoStructure;

import me.saro.sap.jco.SapFunction;
import me.saro.sap.jco.SapFunctionResult;
import me.saro.sap.jco.SapManager;
import me.saro.sap.jco.SapManagerBuilderOption;

@Service("rfcService")
public class RFCServiceImpl implements RFCService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private ErpVO erpVO;
	
	private SapManager getSapManager() throws JCoException, IOException
	{
		log.debug("host/sysnr/lang/client/user/passwd={}/{}/{}/{}/{}/{}", erpVO.getHost(), erpVO.getSysnr(), erpVO.getLang(), erpVO.getClient(), erpVO.getUser(), erpVO.getPasswd());
		
        return SapManager.builder()
                .set(SapManagerBuilderOption.ASHOST         , erpVO.getHost())		// AS host
                .set(SapManagerBuilderOption.SYSNR          , erpVO.getSysnr())		// system number
                .set(SapManagerBuilderOption.LANG           , erpVO.getLang())		// language code
                .set(SapManagerBuilderOption.CLIENT         , erpVO.getClient())	// client number
                .set(SapManagerBuilderOption.USER           , erpVO.getUser())		// user
                .set(SapManagerBuilderOption.PASSWD         , erpVO.getPasswd())	// password
                .set(SapManagerBuilderOption.POOL_CAPACITY  , "0") 					// Maximum number of idle connections kept open by the destination. A value of 0 has the effect that there is no connection pooling
                .set(SapManagerBuilderOption.PEAK_LIMIT     , "1000") 				// Maximum number of active connections that can be created for a destination simultaneously
                .set(SapManagerBuilderOption.EXPIRATION_TIME, "10000")
                .build();
    }

	
	// E_MTYPE
//	// E_MTEXT
//	// ES_INFO : {PERNR=41190039, GESCH=, SDATE=, BIRDAT=00000000(양), CRJOB=l}
//	// 
//	/**
//	 * PERNR	사원번호	NUMC	8		11110000
//	 * GESCH	성별		CHAR	1		1-남성 2 -여성
//	 * SDATE	입사일 	DATS	8		1988.01.01
//	 * BIRDAT	생년월일	DATS	8		1988.01.01
//	 * CRJOB	직무구분	CHAR	20		관리직 / 기능직 
//	 * */
	
	
	/**
	 * @Param String empNo
	 * @Return HrVO hrVO
	 * @see
	 * 
	 * 
	 * 
	 * */
	@Override
	public HrVO getHrInfo(String empNo)
	{
		HrVO hrVO = new HrVO(); 
		hrVO.setEmpNo(empNo);
		log.debug("empNo:{}", hrVO.getEmpNo());
		try {
			
			// RFC 연결
			SapManager sap = getSapManager();
			
			// RFC Function 호출
			SapFunction function = sap.getFunction("ZHR_1842");
			
			// SAP 사번 파라미터
			function.getImportParameterList().setValue("I_PERNR", empNo);
			
			SapFunctionResult result = function.execute();
			
			JCoParameterList exportList = result.getExportParameterList();
			log.info("field count : " + exportList.getFieldCount());
			
			String eMtype = exportList.getString("E_MTYPE");
			String eMtext = exportList.getString("E_MTEXT");
			JCoStructure esInfo = exportList.getStructure("ES_INFO");
			
			String pernr  = esInfo.getString("PERNR");
			String gesch  = esInfo.getString("GESCH");
			String sdate  = esInfo.getString("SDATE");
			String birdat = esInfo.getString("BIRDAT");
			String crjob  = esInfo.getString("CRJOB");
			
			
			log.info("{}/{}/{}/{}/{}/{}/{}/{}/{}", empNo, eMtype, eMtext, esInfo, pernr, gesch, sdate, birdat, crjob);
			// 12112101/E/사원정보가 없습니다./
			// 12110051/S//|
			
		} catch (JCoException e) {
			e.printStackTrace();
			return hrVO;
		} catch (IOException e) {
			e.printStackTrace();
			return hrVO;
		} catch (Exception e) {
			e.printStackTrace();
			return hrVO;
		}
		
		return hrVO;
	}

}
