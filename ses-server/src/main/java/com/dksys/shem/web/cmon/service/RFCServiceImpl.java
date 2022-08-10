package com.dksys.shem.web.cmon.service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dksys.shem.web.cmon.vo.HrVO;
import com.sap.conn.jco.JCoException;

import me.saro.sap.jco.SapFunction;
import me.saro.sap.jco.SapFunctionResult;
import me.saro.sap.jco.SapManager;
import me.saro.sap.jco.SapManagerBuilderOption;

@Service("rfcService")
public class RFCServiceImpl implements RFCService
{
	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private HrVO hrVO;
	
	private SapManager getSapManager() throws JCoException, IOException
	{
        return SapManager.builder()
                .set(SapManagerBuilderOption.ASHOST         , hrVO.getHost())		// AS host
                .set(SapManagerBuilderOption.SYSNR          , hrVO.getSysnr())		// system number
                .set(SapManagerBuilderOption.LANG           , hrVO.getLang())		// language code
                .set(SapManagerBuilderOption.CLIENT         , hrVO.getClient())		// client number
                .set(SapManagerBuilderOption.USER           , hrVO.getUser())		// user
                .set(SapManagerBuilderOption.PASSWD         , hrVO.getPasswd())		// password
                .set(SapManagerBuilderOption.POOL_CAPACITY  , "0") 					// Maximum number of idle connections kept open by the destination. A value of 0 has the effect that there is no connection pooling
                .set(SapManagerBuilderOption.PEAK_LIMIT     , "1000") 				// Maximum number of active connections that can be created for a destination simultaneously
                .set(SapManagerBuilderOption.EXPIRATION_TIME, "10000")
                .build();
    }
	
	@Override
	// sapType : dksHr , sabun : 12112101
//	public Map<String, Object> getHrInfo(String sapType, String sabun)
	public Map<String, Object> getHrInfo(String empNo)
	{
		Map<String, Object> tableObj = new HashMap<>(); 
		
		try {
			
			// RFC 연결
			SapManager sap = getSapManager();
			
			// RFC Function 호출
			SapFunction function = sap.getFunction("ZHR_GET_KB_CAREER");
			
			// SAP 사번 파라미터
			function.getImportParameterList().setValue("I_PERNR", empNo);
			
			SapFunctionResult result = function.execute();
			
			log.info("table Count : {}", result.getTableCount());
			List<Map<String, Object>> table = null;
			for (int i = 0 ; i < result.getTableCount() ; i++ )
			{
				table = result.getTable(i);
				if ( table != null && !table.isEmpty() && table.size() > 0 )
				{
					tableObj.put("result" + (i+1), table);
				}
				
				log.info("table info : {}", table.toString());
				
				
//				table info : []
//				table info : [{PERNR=41190039, ENAME=, HCTXT=, BIRDA=00000000(양), ADDRE=, EMREL=, EMTEL=, EMPHN=, AEDTM=null}]
//				table info : []
//				table info : []
			}
			
		} catch (JCoException e) {
			e.printStackTrace();
			return tableObj;
		} catch (IOException e) {
			e.printStackTrace();
			return tableObj;
		} catch (Exception e) {
			e.printStackTrace();
			return tableObj;
		}
		
		return tableObj;
	}

}
