package com.dksys.sps.web.prps.service;

import com.dksys.sps.exception.BizException;
import com.dksys.sps.web.prps.vo.TbSpsAltnHistVO;
import com.dksys.sps.web.prps.vo.TbSpsAprvHistVO;
import com.dksys.sps.web.prps.vo.TbSpsGradChngHistVO;
import com.dksys.sps.web.prps.vo.TbSpsPrcsStatHistVO;

import java.util.List;
import java.util.Map;

public interface PrpsHistService
{
	List<Map<String, String>> selectTbSpsPrcsStatHistList(TbSpsPrcsStatHistVO params);
	
	List<Map<String, String>> selectTbSpsGradChngHistList(TbSpsGradChngHistVO params);
	
	List<Map<String, String>> selectTbSpsAltnHistList(TbSpsAltnHistVO params);
	
	List<Map<String, String>> selectTbSpsAprvHistList(TbSpsAprvHistVO params);
	
	Map<String, String> selectTbSpsPrcsStatHist(TbSpsPrcsStatHistVO params);
	
	Map<String, String> selectTbSpsGradChngHist(TbSpsGradChngHistVO params);
	
	Map<String, String> selectTbSpsAltnHist(TbSpsAltnHistVO params);
	
	Map<String, String> selectTbSpsAprvHist(TbSpsAprvHistVO params);
	
	void saveTbSpsPrcsStatHist(TbSpsPrcsStatHistVO params) throws BizException;
	
	void saveTbSpsGradChngHist(TbSpsGradChngHistVO params) throws BizException;
	
	void saveTbSpsAltnHist(TbSpsAltnHistVO params) throws BizException;
	
	void saveTbSpsAprvHist(TbSpsAprvHistVO params) throws BizException;
	
}
