package com.dksys.shem.web.cmon.service;

import java.util.Map;

public interface NotiService
{
	public static final String EVL_INCPL = "EVL_INCPL";
	
	void makeMailContent(String tmplCd, Map<String, String> param);
	
}
