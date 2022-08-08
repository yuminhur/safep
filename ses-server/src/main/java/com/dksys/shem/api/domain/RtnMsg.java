package com.dksys.shem.api.domain;

import java.util.Map;

import com.dksys.shem.web.cmon.vo.BaseVO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RtnMsg<T> {
	
	private String rtnCd = "00";
	private String rtnMsg = "";
	private T rtnData;
	
	private String paging         = "N";
	private Integer pageCount     = 10;
	private Integer currentPageNo = 0;

	public void setRtnData(T rtnData, Object params)
	{
		this.rtnData = rtnData;
		if ( params != null )
		{
			if ( params instanceof Map )
			{
				Map paramMap = (Map) params;
				if ( paramMap.get("paging") != null )
				{
					pageCount     = paramMap.get("pageCount")     == null ? pageCount     : Integer.parseInt(String.valueOf(paramMap.get("pageCount")));
					currentPageNo = paramMap.get("currentPageNo") == null ? currentPageNo : Integer.parseInt(String.valueOf(paramMap.get("currentPageNo")));
				}
			}
			else if ( params instanceof BaseVO )
			{
				BaseVO vo = (BaseVO) params;
				if ( "Y".equals(vo.getPaging()) )
				{
					pageCount     = vo.getPageCount()     == null ? pageCount     : vo.getPageCount();
					currentPageNo = vo.getCurrentPageNo() == null ? currentPageNo : vo.getCurrentPageNo();
				}
			}
		}
	}
}
