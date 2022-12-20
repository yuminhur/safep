package com.dksys.shem.modules.mail;

import com.dksys.shem.exception.BizException;

import java.util.Map;

public interface MailService {

    void sendMail(TransVO vo);

    void insertMail(Map<String, Object> param) throws BizException;

}
