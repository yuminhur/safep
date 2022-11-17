package com.dksys.shem.web.cmon.service;

import com.dksys.shem.exception.BizException;
import com.dksys.shem.web.cmon.vo.NotiVO;

public interface NotiService {

    public final String EVL_INCPL = "EVL_INCPL";

    void sendMail(NotiVO notiVO) throws BizException;

}
