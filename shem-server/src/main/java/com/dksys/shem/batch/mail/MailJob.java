package com.dksys.shem.batch.mail;

import com.dksys.shem.modules.mail.MailService;
import com.dksys.shem.modules.mail.TransVO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@Component
public class MailJob {

    private final Logger log = LogManager.getLogger(this.getClass());

    @Resource(name = "batchSqlSessionTemplate")
    private SqlSessionTemplate shemDao;

    @Autowired
    private MailService mailService;

    public void process(String stndDt) throws Exception {
        log.info("process start [{}]", this.getClass().getName(), stndDt);

        try {
	        List<Map<String, String>> sendMailList = shemDao.selectList("mail.selectNotiSendTrgt", "MAIL");
	
	        for (Map<String, String> recv : sendMailList) {
	            TransVO vo = new TransVO(recv);
	
	            mailService.sendMail(vo);
	
	            recv.put("RSLT_STAT_CD", vo.getRsltCd());
	            recv.put("RSLT_MSG", vo.getRsltMsg());
	
	            shemDao.update("mail.updateNotiSendTrgt", recv);
	        }

        }catch(Exception e) {
        	log.error("MailJob 중 오류 발생- ",e);
        }
        log.info("prcess end");
    }

}
