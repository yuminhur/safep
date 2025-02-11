package com.dksys.shem.modules.mail;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.util.EncryptUtil;
import com.dksys.shem.util.XUtil;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.mail.*;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Properties;

@Log4j2
@Service("mailService")
public class MailServiceImpl implements MailService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Value("${mail.smtp.host}")
    private String HOST;

    @Value("${mail.smtp.port}")
    private String PORT;

    @Value("${mail.smtp.auth}")
    private String AUTH;

    @Value("${mail.smtp.ssl.enable}")
    private String SSL_ENABLE;

    @Value("${mail.smtp.ssl.trust}")
    private String SSL_TRUST;

    @Value("${mail.smtp.starttls}")
    private String STARTTLS;

    @Value("${mail.smtp.sender.id}")
    private String SENDER_ID;

    @Value("${mail.smtp.sender.addr}")
    private String SENDER_ADDR;

    @Value("${mail.smtp.sender.pswd}")
    private String SENDER_PSWD;

    private String AUTH_TYPE = "TLS";
    private String DEBUG = "true";

    public void sendMail(TransVO vo) {
        Message msg = null;

        this.valid(vo);

        if ("00".equals(vo.getRsltCd())) {
            Session session = this.getSession(this.setEnviromentValue());

            msg = this.setMessage(session, vo);
        }

        if ("00".equals(vo.getRsltCd())) {
            this.send(msg, vo);
        }
    }

    public void sendMultiMail(List<TransVO> voList) {
        InternetAddress[] addArray = new InternetAddress[voList.size()];
        for (int i = 0; i < voList.size(); i++) {
            TransVO vo = voList.get(i);

            this.valid(vo);

            try {

                if ("00".equals(vo.getRsltCd())) {
                    addArray[i] = new InternetAddress(vo.getRecvCntc());
                }

            } catch (AddressException e) {
                e.printStackTrace();
            }
        }

        Session session = this.getSession(this.setEnviromentValue());

        try {

            Transport trns = session.getTransport("smtps");

            trns.connect();

            Message msg = this.setMessage(session, voList.get(0));
            msg.addRecipients(Message.RecipientType.TO, addArray);

            trns.sendMessage(msg, addArray);

            trns.close();

        } catch (NoSuchProviderException e) {
            e.printStackTrace();
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

    private void valid(TransVO vo) {
        log.info("mailInfo: {} ", vo.toString());

        if ("00".equals(vo.getRsltCd()) && (vo.getNotiNo() == null || "".equals(vo.getNotiNo()))) {
            vo.setRsltCd("99");
            vo.setRsltMsg("알림번호가 없습니다.");
        }

        if ("00".equals(vo.getRsltCd()) && (vo.getRecvUserId() == null || "".equals(vo.getRecvUserId()))) {
            vo.setRsltCd("99");
            vo.setRsltMsg("수신자 없습니다.");
        }

        if ("00".equals(vo.getRsltCd()) && (vo.getRecvCntc() == null || "".equals(vo.getRecvCntc()))) {
            vo.setRsltCd("99");
            vo.setRsltMsg("수신자연락처가 없습니다.");
        }

        if ("00".equals(vo.getRsltCd()) && (vo.getTitle() == null || "".equals(vo.getTitle()))) {
            vo.setRsltCd("99");
            vo.setRsltMsg("타이틀이 없습니다.");
        }

        if ("00".equals(vo.getRsltCd()) && (vo.getContent() == null || "".equals(vo.getContent()))) {
            vo.setRsltCd("99");
            vo.setRsltMsg("알림내용이 없습니다.");
        }
    }

    private Properties setEnviromentValue() {
    	Properties props = new Properties();
        try {
			log.error("{}/{}/{}/{}/{}/{}/{}/{}/{}", SSL_TRUST, SSL_ENABLE, EncryptUtil.get3DESEncryptOldKey(SENDER_PSWD), SENDER_ID, SENDER_ADDR, PORT, HOST, DEBUG, AUTH);

		        
		        props.put("mail.smtp.host", HOST);
		        props.put("mail.smtp.port", PORT);
		        props.put("mail.smtp.auth", AUTH);
		//      props.put("mail.smtp.debug"          , DEBUG); //디버깅용
		
		        if ("TLS".equals(AUTH_TYPE)) {
		            props.put("mail.smtp.port", PORT);
		            props.put("mail.smtp.starttls.enable", STARTTLS);
		        } else {
		            props.put("mail.smtp.port", "465");
		            props.put("mail.smtp.ssl.enable", SSL_ENABLE);
		            props.put("mail.smtp.ssl.trust", SSL_TRUST);
		        }

        } catch (Exception e) {
        	log.error("{}/{}/{}/{}/{}/{}/{}/{}/{}/{}","setEnviromentValue ERROR- ",SSL_TRUST, SSL_ENABLE, SENDER_ID, SENDER_ADDR, PORT, HOST, DEBUG, AUTH);
		}
        return props;
    }

    private Message setMessage(Session session, TransVO vo) {
        final String SYS_DIV = System.getProperty("spring.profiles.active");
        int stndDt = XUtil.getInteger(XUtil.getCurrDate());

        String rsltCd = "00";
        String rsltMsg = "SUCCESS";

        Message msg = new MimeMessage(session);

        try {

            if ("TLS".equals(AUTH_TYPE)) {
                msg.setFrom(new InternetAddress(SENDER_ADDR, "안전환경기획팀 관리자", "utf-8")); // 발신자 임의 text 셋팅
            } else {
                msg.setFrom(new InternetAddress(SENDER_ADDR));
            }

            log.info("SYSTEM/STND_DT:{}", SYS_DIV, stndDt);
            /*if (XUtil.isEmpty(SYS_DIV) || "local".equals(SYS_DIV) || "dev".equals(SYS_DIV)) {
                vo.setRecvCntc("jaehyun.kim.ptn@dongkuk.com");
            }*/

            msg.setRecipient(Message.RecipientType.TO, new InternetAddress(vo.getRecvCntc()));
            msg.setSentDate(new Date());
            msg.setSubject(vo.getTitle());
            msg.setContent(vo.getContent(), "text/html;charset=utf-8");

        } catch (AddressException e) {
            log.error("AddressException e : {}", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "AddressException";
        } catch (MessagingException e) {
            log.error("MessagingException e : {}", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "수신자가 없음";
        } catch (UnsupportedEncodingException e) {
            log.error("UnsupportedEncodingException e : {}", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "지원되지 않는 인코딩 오류";
        } catch (Exception e) {
            log.error("Exception", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "알 수 없는 오류";
        } finally {
            vo.setRsltCd(rsltCd);
            vo.setRsltMsg(rsltMsg);
        }

        return msg;
    }

    private void send(Message msg, TransVO vo) {
        String rsltCd = "00";
        String rsltMsg = "SUCCESS";

        try {

            Transport.send(msg);

        } catch (AddressException e) {
            log.error("AddressException e : {}", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "AddressException";
        } catch (MessagingException e) {
            log.error("MessagingException e : {}", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "MessagingException";
        } catch (Exception e) {
            log.error("Exception", e);
            e.printStackTrace();
            rsltCd = "99";
            rsltMsg = "알 수 없는 오류";
        } finally {
            vo.setRsltCd(rsltCd);
            vo.setRsltMsg(rsltMsg);
        }
    }

    //네이버웍스 SMTP 인증
    private Session getSession(Properties props) {
        Session session = null;
        try {
            session = Session.getDefaultInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    try {
                        return new PasswordAuthentication(SENDER_ADDR, SENDER_PSWD);
                    } catch (Exception e) {
                        log.error("getDefaultInstance PasswordAuthentication ERROR");
                        e.printStackTrace();
                        return null;
                    }
                }
            });
        } catch (SecurityException e) {

            e.printStackTrace();

            session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    try {
                        return new PasswordAuthentication(SENDER_ADDR, SENDER_PSWD);
                    } catch (Exception e) {
                        log.error("getInstance PasswordAuthentication ERROR");
                        return null;
                    }
                }
            });

        }

        if (session == null) {
            log.error("session nothing");
        }

        return session;
    }

    @Override
    public void insertMail(Map<String, Object> param) throws BizException {
        param.put("notiTypeCd", "MAIL");
        param.put("title", "안전신문고 신고건에 대한 조치가 완료되었습니다.");

        String content = "";
        content += "<html>";
        content += "   <body>";
        content += "      <div style=\"padding-left:20px;\">";
        content += "         <span>안전신문고를 통한 신고에 감사드립니다.</span>";
        content += "         <br>";
        content += "         <br>";
        content += "         <span>해당 신고에 대한 조치가 완료되었습니다.</span>";
        content += "         <br>";
        content += "         <br>";
        content += "		 <span>조치내용은 안전신문고 시스템을 통해 확인이 가능합니다.</span>";
        content += "         <br>";
        content += "         <br>";
        content += "         <span>접속방법 : Iris ▶ My 시스템 ▶ 안전환경플랫폼 ▶ 안전신문고</span>";
        content += "         <br>";
        content += "         <br>";
        content += "         <span>문의사항 : 안전환경팀 및 안전환경기획팀</span>";
        content += "         <br>";
        content += "         <br>";
        content += "         <span><a href=\"PRPS_LINK\" target=\"_blank\">(안전신문고 바로가기)</a></span>";
        content += "         <br>";
        content += "      </div>";
        content += "   </body>";
        content += "</html>";

        try {
            content = content.replace("PRPS_LINK", "https://she.dongkuk.com/home/" + EncryptUtil.get3DESEncrypt((String) param.get("userId")));
        } catch (Exception e) {
            e.printStackTrace();
        }

        param.put("content", content);

        this.dao.insert("mail.insertNoti", param);
    }


//	private void multiMail()
//	{
//		Transport trns = session.getTransport("smtp");  //smtp 접속정보를 가져와서
//		trns.connect();  //커넥션을 1번 연다.
//		try {
//			trns.sendMessage(msg, InternetAddress.parse(to_client));  //해당 커넥션에 대상자와 내용을 한번에 전달한다.
//		} catch (Exception e) {
//			e.printStackTrace();
//		} finally{
//			trns.close();
//		}
//	}
}
