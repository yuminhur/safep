package com.dongkuk.eim.common;

import lombok.extern.log4j.Log4j2;
import org.springframework.web.util.ContentCachingResponseWrapper;

import javax.servlet.http.HttpServletResponse;

@Log4j2
public class ResponseWrapper extends ContentCachingResponseWrapper {

	public ResponseWrapper(HttpServletResponse response) {
		super(response);
	}

}