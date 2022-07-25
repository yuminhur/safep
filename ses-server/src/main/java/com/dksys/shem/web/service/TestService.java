package com.dksys.shem.web.service;

import java.util.List;
import java.util.Map;

public interface TestService
{
	List<Map<String, String>> search();
	
	List<Map<String, String>> downloadExcel();
}
