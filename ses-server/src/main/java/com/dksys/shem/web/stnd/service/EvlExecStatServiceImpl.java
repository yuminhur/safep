package com.dksys.shem.web.stnd.service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.web.cmon.service.NotiService;
import com.dksys.shem.web.cmon.vo.NotiVO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("evlExecStatService")
public class EvlExecStatServiceImpl implements EvlExecStatService {
    private final Logger log = LogManager.getLogger(this.getClass());
    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Autowired
    private NotiService notiService;

    //평가실시현황 조회
    public List<Map<String, Object>> searchEvlExecStat(Map<String, Object> params) {
        List<Map<String, Object>> evlExecStatList = dao.selectList("stnd.evlExecStat.searchEvlExecStat", params);

        return evlExecStatList;
    }

    //평가실시현황 cnt
    public int searchEvlExecStatTotalCount(Map<String, Object> params) throws BizException {
        return dao.selectOne("stnd.evlExecStat.searchEvlExecStatTotalCount", params);
    }

    //평가실시현황상세 조회
    public List<Map<String, Object>> searchEvlExecDetl(Map<String, Object> params) {
        List<Map<String, Object>> evlExecDetlList = dao.selectList("stnd.evlExecStat.searchEvlExecDetl", params);

        return evlExecDetlList;
    }

    //펼가실시이력 알림 보내기
    public void saveNoti(Map<String, Object> params) throws BizException {

        int saveCnt = 0;

        //TB_SES_알림_이력 INSERT
        saveCnt += dao.insert("stnd.evlExecStat.insertNotiHist", params);

        List<Map<String, String>> trgtInfoList = dao.selectList("stnd.evlExecStat.searchTrgtInfo", params);

        for (Map<String, String> map : trgtInfoList) {
            //서비스 호출
            Map<String, String> trgtInfo = new HashMap<>();
            trgtInfo.put("USER_NM", map.get("displayName"));
            trgtInfo.put("SRVY_PER_FR", this.dtFormat(map.get("srvyPerFr")));
            trgtInfo.put("SRVY_NM", map.get("srvyNm"));
            trgtInfo.put("SRVY_DIV_CD_NM", map.get("srvyDivCdNm"));
            trgtInfo.put("SRVY_PER_TO", this.dtFormat(map.get("srvyPerTo")));

//            if ("0".equals(map.get("empType")) || "1".equals(map.get("empType"))) {
//                trgtInfo.put("SRVY_PER_TO", "22년 11월 04일");
//            }
            if ("2".equals(map.get("empType"))) {
                trgtInfo.put("SRVY_PER_FR", this.dtFormat(map.get("srvyPerFr")));
            }
 
            trgtInfo.put("SRVY_ENFC_YY", this.dtFormat(map.get("srvyEnfcYy")));

            NotiVO notiVO = new NotiVO();
            notiVO.setNotiDivCd(NotiService.EVL_INCPL);
            notiVO.setNotiTypeCd("MAIL");
            notiVO.setTrgtUserId(map.get("trgtUserId"));
            notiVO.setJobDivCd(map.get("empType"));
            notiVO.setCreatUserId(GEUtil.getSessionUserId());
            notiVO.setUpdateUserId(GEUtil.getSessionUserId());
            notiVO.setParams(trgtInfo);

//            //관리직
//            if (NotiService.EVL_INCPL.equals(notiVO.getNotiDivCd()) && "MAIL".equals(notiVO.getNotiTypeCd()) && ("0".equals(notiVO.getJobDivCd()) || "1".equals(notiVO.getJobDivCd()))) {
//                notiVO.setTmplTitl("[필수] " + map.get("srvyDivCdNm") + " 평가 설문참여" + " (기한 : 11월 04일 限)");
//            } else if (NotiService.EVL_INCPL.equals(notiVO.getNotiDivCd()) && "MAIL".equals(notiVO.getNotiTypeCd()) && ("2".equals(notiVO.getJobDivCd()))) {
//                notiVO.setTmplTitl("[필수] " + map.get("srvyDivCdNm") + " 평가 설문참여");
//            } else {
//                notiVO.setTmplTitl("[필수] " + map.get("srvyDivCdNm") + " 평가 설문참여");
//            }

            // 2022-11-18. 김민석 과장님 요청으로 아래와 같이 수정.
            String endDt = (String) map.get("srvyPerTo");
            String endDtTxt = "(" + endDt.substring(4, 6) + "/" + endDt.substring(6, 8) + " 限)";
            notiVO.setTmplTitl(map.get("srvyDivCdNm") + " 평가 설문참여 " + endDtTxt);
            //notiVO.setTmplTitl("(링크 수정 완료) " + map.get("srvyDivCdNm") + " 평가 설문참여 " + endDtTxt);
            
            notiService.sendMail(notiVO);

            params.put("notiNo", notiVO.getNotiNo());

            //TB_SES_알림_대상 INSERT
            saveCnt += dao.insert("stnd.evlExecStat.insertNotiTrgt", params);

        }
    }

    private String dtFormat(String sDate) throws BizException {
        String sOutput = "";
        if (sDate.length() == 8) {
            sOutput = sDate.substring(2, 4) + "년 " + sDate.substring(4, 6) + "월 " + sDate.substring(6, 8) + "일";
        } else if (sDate.length() == 4) {
            sOutput = sDate.substring(2, 4) + "년 ";
        } else {
            return sDate;
        }
        return sOutput;
    }
}
