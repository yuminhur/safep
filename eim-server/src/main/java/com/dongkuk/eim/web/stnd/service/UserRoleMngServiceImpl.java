package com.dongkuk.eim.web.stnd.service;

import com.dongkuk.eim.exception.BizException;
import com.dongkuk.eim.util.EncryptUtil;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Log4j2
@Service("userRoleMngService")
public class UserRoleMngServiceImpl implements UserRoleMngService {

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Resource(name = "userSqlSessionTemplate")
    private SqlSessionTemplate userDao;


    //사용자기본목록 조회
    public List<Map<String, Object>> searchUserBaseList(Map<String, Object> params) throws BizException {
        return userDao.selectList("user.searchUserBaseList", params);
    }

    //사용자기본목록 cnt
    public int searchUserBaseTotalCount(Map<String, Object> params) throws BizException {
        return userDao.selectOne("user.searchUserBaseTotalCount", params);
    }

    //사용자역할목록 조회
    public List<Map<String, Object>> searchUserRoleList(Map<String, Object> params) throws BizException {
        List<Map<String, Object>> userRoles = dao.selectList("role.selectUserRoleInfo", params);
        List<String> userIds = new ArrayList<>();
        for (Map<String, Object> u : userRoles) {
            userIds.add((String) u.get("userId"));
        }
        params.put("userIds", userIds);

        log.error("테스트 : {} ", userIds);
        List<Map<String, Object>> users = userDao.selectList("user.searchUserBaseList", params);

        users.stream().forEach(u -> {
            Optional<Map<String, Object>> op = userRoles.stream().filter(r -> r.get("userID") == u.get("userID")).findAny();
            if (op.isPresent()) {
                Map<String, Object> ur = op.get();
                u.put("roleCd", ur.get("roleCd"));
                u.put("roleNm", ur.get("roleNm"));
            }
        });
        return users;
    }

    //사용자역할목록 cnt
    public int searchUserRoleTotalCount(Map<String, Object> params) throws BizException {
        List<Map<String, Object>> userRoles = dao.selectList("role.selectUserRoleInfo", params);
        List<String> userIds = userRoles.stream().map(r -> (String) r.get("userId")).collect(Collectors.toList());
        params.put("userIds", userIds);
        return userDao.selectOne("user.searchUserBaseTotalCount", params);
    }

    //역할코드목록 조회
    public List<Map<String, Object>> searchRoleCdList(Map<String, Object> params) throws BizException {
        return dao.selectList("role.searchRoleCdList", params);
    }

    //사용자역할 저장
    public void saveUserRoleList(Map<String, Object> params) throws BizException {
        int saveCnt = 0;
        List<Map<String, Object>> insertList = (List<Map<String, Object>>) params.get("insertList");
        for (Map<String, Object> info : insertList) {
            String userId = (String) info.get("userId");
            info.put("roleCd", params.get("roleCd"));
            if (info.get("crud").equals("C")) {
                Map<String, Object> user = userDao.selectOne("user.selectUserInfo", userId);
                if (user == null) {
                    throw new BizException("ECOM999", new String[]{"권한 저장에 실패하였습니다"});
                }
                Map<String, Object> p = new HashMap<>();
                p.put("userId", userId);
                Map<String, Object> role = dao.selectOne("role.selectUserRoleInfo", p);

                if (role == null) {
                    saveCnt += dao.insert("userRole.insertUserRoleList", info);
                } else {
                    throw new BizException("ECOM999", new String[]{"저장에 실패하였습니다\n" + user.get("userNm") + "(" + user.get("userId") + ")" + "님은 [" + role.get("roleNm") + "]권한이 등록되어 있습니다"});
                }
            } else if (info.get("crud").equals("D")) {
                saveCnt += dao.delete("userRole.deleteUserRoleList", info);
            }
        }
        if (saveCnt == 0) {
            throw new BizException("ECOM999", new String[]{"권한 저장에 실패하였습니다"});
        }
    }


    // 관리자 여부 판별
    public boolean getIsAdmin(String encUserId) throws BizException {
        String decUserId = "";

        try {
            decUserId = EncryptUtil.get3DESDecrypt(encUserId);
        } catch (Exception e) {
            log.error("userId 복호화 중 오류 발생", e);
            throw new BizException("ECOM999", new String[]{"자동 로그인에 실패하였습니다."});
        }

        return (int) dao.selectOne("user.countAdminUserByUserId", decUserId) > 0;
    }
    
    
    
    // EIM Guide 화면 > sujeong.지주사.회사 코드 조회
    public String getIsComOrgId(String encUserId) throws BizException{
    	 return dao.selectOne("user.getIsComOrgId", encUserId);
    };
    
  //사용자/부서 소지 권한 조회
    public List<Map<String, Object>> getAuthList(Map<String, Object> params) throws BizException {
    	 return dao.selectList("userRole.getAuthList", params);
    }

}
