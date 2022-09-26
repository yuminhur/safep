package com.dksys.shem.web.cmon.service;

import java.util.Map;

import com.dksys.shem.web.cmon.vo.NotiVO;

public interface NotiService
{
	public static final String EVL_INCPL = "EVL_INCPL";
	
	NotiVO makeMailContent(String tmplCd, Map<String, String> param);
	
}
