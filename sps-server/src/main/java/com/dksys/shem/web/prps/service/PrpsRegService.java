package com.dksys.shem.web.prps.service;

import java.util.Map;
import com.dksys.shem.exception.BizException;

public interface PrpsRegService {
	
	public Map<String, Object> searchPrpsInfo(Map<String, Object> params) throws BizException;

}
