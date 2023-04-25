package com.dongkuk.eim.api.service;

import com.dongkuk.eim.api.domain.ErpDkwVO;
import com.dongkuk.eim.api.domain.ErpVO;
import com.dongkuk.eim.api.domain.HrVO;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoParameterList;
import com.sap.conn.jco.JCoStructure;
import com.sap.conn.jco.JCoTable;

import me.saro.sap.jco.SapFunction;
import me.saro.sap.jco.SapFunctionResult;
import me.saro.sap.jco.SapManager;
import me.saro.sap.jco.SapManagerBuilderOption;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service("rfcService")
public class RFCServiceImpl implements RFCService {

    private final Logger log = LogManager.getLogger(this.getClass());

    @Autowired
    private ErpVO erpVO;
    
    @Autowired
    private ErpDkwVO erpDkwVO;

    
    
    private SapManager getSapDkwManager() throws JCoException, IOException {
        log.debug("host/sysnr/lang/client/user/passwd={}/{}/{}/{}/{}/{}", erpDkwVO.getHost(), erpDkwVO.getSysnr(), erpDkwVO.getLang(), erpDkwVO.getClient(), erpDkwVO.getUser(), erpDkwVO.getPasswd());

        return SapManager.builder()
                .set(SapManagerBuilderOption.ASHOST, erpDkwVO.getHost())        // AS host
                .set(SapManagerBuilderOption.SYSNR, erpDkwVO.getSysnr())        // system number
                .set(SapManagerBuilderOption.LANG, erpDkwVO.getLang())        // language code
                .set(SapManagerBuilderOption.CLIENT, erpDkwVO.getClient())    // client number
                .set(SapManagerBuilderOption.USER, erpDkwVO.getUser())        // user
                .set(SapManagerBuilderOption.PASSWD, erpDkwVO.getPasswd())    // password
                .set(SapManagerBuilderOption.POOL_CAPACITY, "0")                    // Maximum number of idle connections kept open by the destination. A value of 0 has the effect that there is no connection pooling
                .set(SapManagerBuilderOption.PEAK_LIMIT, "1000")                // Maximum number of active connections that can be created for a destination simultaneously
                .set(SapManagerBuilderOption.EXPIRATION_TIME, "10000")
                .build();
    }

    
    

    private SapManager getSapManager() throws JCoException, IOException {
        System.out.println("========================getSapManager시작=====================");
        log.debug("host/sysnr/lang/client/user/passwd={}/{}/{}/{}/{}/{}", erpVO.getHost(), erpVO.getSysnr(), erpVO.getLang(), erpVO.getClient(), erpVO.getUser(), erpVO.getPasswd());
        System.out.println("========================getSapManager끝=====================");

        return SapManager.builder()
                .set(SapManagerBuilderOption.ASHOST, erpVO.getHost())        // AS host
                .set(SapManagerBuilderOption.SYSNR, erpVO.getSysnr())        // system number
                .set(SapManagerBuilderOption.LANG, erpVO.getLang())        // language code
                .set(SapManagerBuilderOption.CLIENT, erpVO.getClient())    // client number
                .set(SapManagerBuilderOption.USER, erpVO.getUser())        // user
                .set(SapManagerBuilderOption.PASSWD, erpVO.getPasswd())    // password
                .set(SapManagerBuilderOption.POOL_CAPACITY, "0")                    // Maximum number of idle connections kept open by the destination. A value of 0 has the effect that there is no connection pooling
                .set(SapManagerBuilderOption.PEAK_LIMIT, "1000")                // Maximum number of active connections that can be created for a destination simultaneously
                .set(SapManagerBuilderOption.EXPIRATION_TIME, "10000")
                .build();
    }

    
    @Override
    public List<Map<String, Object>> getSapinfoData(Map<String, Object> param) {
    	List<Map<String, Object>> resultTable = null; 
    	log.debug("years:{}", (String) param.get("years"));
    	
    	  try {
    		  // RFC 연결
              SapManager sap = null;
              
              System.out.println("============================================="+param.get("comOrgId"));
              
              
              
    		  if(param.get("comOrgId").equals("DKS")) {
    			   // RFC 연결
                   sap = getSapManager();
    		  }else{
    			  sap = getSapDkwManager();
    		  }
            

              // RFC Function 호출
              SapFunction function = sap.getFunction("ZHR_1843");

              // SAP 사번 파라미터
              function.getImportParameterList().setValue("I_DATE", (String) param.get("years"));

             
              SapFunctionResult result = function.execute();
             
              resultTable = result.getTable("ET_TAB");
 	 
              // print result table
              System.out.println("print SAP_RESULT_TABLE_NAME");
              
             
               System.out.println("resultTable=="+resultTable.size());
               System.out.println("resultTable.toString=="+resultTable.toString());
              
              resultTable.forEach(row -> {
                  System.out.println("=============================================");
                  row.forEach( (key, value) -> System.out.println(key + " : " + value) );
              });
   
          } catch (JCoException e) {
              e.printStackTrace();
          } catch (IOException e) {
              e.printStackTrace();
          } catch (Exception e) {
              e.printStackTrace();
          }

    	 
    	 
        return resultTable;
    	
    }
    /**
     * @param empNo
     * @return  HrVO hrVO
     * E_MTYPE S/E[성공/실패]
     * E_MTEXT [성공인 경우 없고/실패인 경우 메시지]
     * ES_INFO {PERNR=41190039, GESCH=1, SDATE=2020-12-12, BIRDAT=2020-12-12, CRJOB=관리직}
     * PERNR	사원번호	NUMC	8		11110000
     * GESCH	성별		CHAR	1		1-남성 / 2 -여성
     * SDATE	입사일 	DATS	8		1988-01-01
     * BIRDAT	생년월일	DATS	8		1988-01-01
     * CRJOB	직무구분	CHAR	20		관리직 / 기능직
     */
    @Override
    public HrVO getHrInfo(String empNo) {
        HrVO hrVO = new HrVO();
        hrVO.setEmpNo(empNo);
        hrVO.setEmpSrchYn("E");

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

            hrVO.setEmpSrchYn(eMtype);
            hrVO.setResMsg(eMtext);

            JCoStructure esInfo = exportList.getStructure("ES_INFO");
            String pernr = esInfo.getString("PERNR");
            String gesch = esInfo.getString("GESCH");
            String sdate = esInfo.getString("SDATE").replaceAll("-", "");
            String birdat = esInfo.getString("BIRDAT").replaceAll("-", "");
            String crjob = esInfo.getString("CRJOB");

            String sexCd = "";
            String sexNm = "";
            if ("1".equals(gesch)) {
                sexCd = "M";
                sexNm = "남성";
            } else if ("2".equals(gesch)) {
                sexCd = "F";
                sexNm = "여성";
            }

            String jobDivCd = "";
            if ("기능직".equals(crjob)) {
                jobDivCd = "DKSC";
            } else if ("관리직".equals(crjob)) {
                jobDivCd = "DKSM";
            }

            if ("00000000".equals(birdat)) {
                birdat = "";
            }

            if ("00000000".equals(sdate)) {
                sdate = "";
            }

            hrVO.setSexCd(sexCd);
            hrVO.setSexNm(sexNm);
            hrVO.setJoinDt(sdate);
            hrVO.setBrthDt(birdat);
            hrVO.setJobDivCd(jobDivCd);
            hrVO.setJobDivNm(crjob);

            log.info("{}/{}/{}/{}/{}/{}/{}/{}/{}", empNo, eMtype, eMtext, esInfo, pernr, gesch, sdate, birdat, crjob);

        } catch (JCoException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return hrVO;
    }
 

}
