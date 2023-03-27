package com.dksys.shem.web.cmon.service;

import java.util.List;
import java.util.Map;

public interface CmonService {

    List<Map<String, String>> searchOrgTree(Map<String, String> params);

    List<Map<String, String>> searchOrgPersonTree(Map<String, String> params);

    List<Map<String, String>> searchCmonCdList(Map<String, String> params);

    List<Map<String, String>> searchCheckCodeList(Map<String, String> params);
    
    
}
