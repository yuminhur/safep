package com.dksys.shem.web.stnd.service;

import java.util.List;
import java.util.Map;

public interface QustMngService
{
	public String searchQustChngAvailYn(Map<String, String> params);
	
	public List<Map<String, String>> searchQustTypeGrp(Map<String, String> params);
	
	public List<Map<String, String>> searchQustType(Map<String, String> params);
	
	public List<Map<String, String>> searchQust(Map<String, String> params);
	
	public List<Map<String, String>> searchExam(Map<String, String> params);
	
	public void insertQustBase(Map<String, Object> params);
}
