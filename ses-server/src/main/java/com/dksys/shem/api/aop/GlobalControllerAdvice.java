package com.dksys.shem.api.aop;

import com.dksys.shem.api.domain.RtnMsg;
import com.dksys.shem.exception.BaseException;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.exception.SysException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Log4j2
@Controller
@ControllerAdvice
public class GlobalControllerAdvice {

    public final String NORMAL = "00";
    public final String SYS_ERROR = "99";
    public final String PARAM_ERROR = "91";
    public final String JSON_ERROR = "92";
    public final String METHOD_ERROR = "93";

    private ObjectMapper om = new ObjectMapper();

    @Autowired
    private MessageSource message;

    @ExceptionHandler
    public ResponseEntity<String> handleBaseException(Exception ex) {
        RtnMsg<Map<String, String>> vo = new RtnMsg<>();

        HttpStatus status = HttpStatus.OK;

        ResponseEntity<String> entity = null;

        Exception oEx = null;

        if (ex instanceof BizException) {
            BaseException be = (BizException) ex;

            String errCd = be.getErrCd();
            String[] params = be.getCdParams();

            String errMsg = message.getMessage(errCd, params, LocaleContextHolder.getLocale());

            vo.setRtnCd(errCd);
            vo.setRtnMsg("[" + errCd + "] " + errMsg);
        } else if (ex instanceof MethodArgumentNotValidException) {
            MethodArgumentNotValidException me = (MethodArgumentNotValidException) ex;

            String field = me.getBindingResult().getAllErrors().get(0).getCodes()[0];
            String message = me.getBindingResult().getAllErrors().get(0).getDefaultMessage();

            String errMsg = message + " : " + field;

            vo.setRtnCd(PARAM_ERROR);
            vo.setRtnMsg(errMsg);

            status = HttpStatus.BAD_REQUEST;
            oEx = ex;
        } else if (ex instanceof org.springframework.web.bind.MissingServletRequestParameterException) {
            MissingServletRequestParameterException me = (MissingServletRequestParameterException) ex;

            String field = me.getParameterName();
            String errMsg = message.getMessage("VALID.001", new String[]{field}, LocaleContextHolder.getLocale());

            vo.setRtnCd(PARAM_ERROR);
            vo.setRtnMsg("[VALID.001] " + errMsg);

            status = HttpStatus.BAD_REQUEST;
            oEx = ex;
        } else if (ex instanceof BindException) {
            BindException be = (BindException) ex;

            String errMsg = message.getMessage("VALID.001", new String[]{be.getFieldError().getField()}, LocaleContextHolder.getLocale());

            vo.setRtnCd(PARAM_ERROR);
            vo.setRtnMsg("[VALID.001] " + errMsg);

            status = HttpStatus.BAD_REQUEST;
            oEx = ex;
        } else if (ex instanceof HttpMessageNotReadableException) {
            String errMsg = message.getMessage("ESYS002", null, LocaleContextHolder.getLocale());
            vo.setRtnCd(JSON_ERROR);
            vo.setRtnMsg(errMsg);

            status = HttpStatus.BAD_REQUEST;
            oEx = ex;
        } else if (ex instanceof org.springframework.web.HttpRequestMethodNotSupportedException) {
            String errMsg = message.getMessage("ESYS003", null, LocaleContextHolder.getLocale());
            vo.setRtnCd(METHOD_ERROR);
            vo.setRtnMsg(errMsg);

            status = HttpStatus.METHOD_NOT_ALLOWED;
            oEx = ex;
        } else {
            vo.setRtnCd(SYS_ERROR);
            vo.setRtnMsg(message.getMessage("SYSTEM.default", null, LocaleContextHolder.getLocale()));

            if (ex instanceof SysException) {
                SysException be = (SysException) ex;
                oEx = (Exception) be.getThrowable();
            } else {
                oEx = ex;
            }

            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }

        if (oEx != null) {
            Map<String, String> data = new HashMap<>();

            if (oEx instanceof SQLException) {
                data.put("errorMsg", "SQL Exception");
            } else {
                data.put("errorMsg", oEx.getLocalizedMessage());
            }

            vo.setRtnData(data);
        }

        log.error("", oEx);

        String restJson = "";

        try {
            restJson = om.writeValueAsString(vo);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        log.debug("ERROR Response : restvo {}", restJson);

        entity = new ResponseEntity<String>(restJson, status);

        return entity;

    }
}
