package com.dongkuk.eim.web.common.service;

import java.util.List;
import java.util.Map;

public interface CommonService {

	public List<Map<String, String>> getOrgTree(Map<String, String> params);

	public List<Map<String, String>> searchOrgPersonTree(Map<String, String> params);

	public List<Map<String, String>> searchCmonCdList(Map<String, String> params);

}
