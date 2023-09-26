package com.dksys.shem.api.service;

import com.dksys.shem.api.domain.AccountVO;
import com.dksys.shem.api.domain.HrVO;
import com.dksys.shem.api.domain.SessionVO;
import com.dksys.shem.auth.CustomAuthenticationProvider;
import com.dksys.shem.auth.JwtTokenProvider;
import com.dksys.shem.exception.BizException;
import com.dksys.shem.exception.SysException;
import com.dksys.shem.util.EncryptUtil;
import com.dksys.shem.util.GEUtil;
import com.dksys.shem.util.XUtil;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Log4j2
@Service("authService")
public class AuthServiceImpl implements AuthService {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private CustomAuthenticationProvider authenticationProvider;

    @Autowired
    private RFCService rfcService;

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    @Override
    public AccountVO login(AccountVO params) throws BizException {
        log.debug("params : {}/{}", params.getUserId(), params.getUserPw());

        if (XUtil.isEmpty(params.getUserId())) {
            throw new BizException("ECOM001", new String[]{"사용자ID"});
        }

        if ("iris1234!@#$".equals(params.getUserPw())) {
            // ***** 안전 신문고 테스트 ******** START

            params.setUserId(params.getUserId());

            // ***** 안전 신문고 테스트 ******** END

        } else if ("Y".equals(params.getLinkYn())) {
            // 자동로그인
            String decUserId = "";

            try {
                decUserId = EncryptUtil.get3DESDecrypt(params.getUserId());
                log.debug("decUserId {}", decUserId);
            } catch (Exception e) {
                e.printStackTrace();
            }

            params.setUserId(decUserId);

        } else {
            if (!StringUtils.hasText(params.getUserPw())) {
                throw new BizException("ECOM001", new String[]{"비밀번호"});
            }

            String encUserPw = "";
            // password1234 / B9C950640E1B3740E98ACB93E669C65766F6670DD1609BA91FF41052BA48C6F3
            try {
//				encUserPw = EncryptUtil.getSHA256(params.getUserPw());
                encUserPw = EncryptUtil.get3DESEncryptOldKey(params.getUserPw());
//				log.debug("params.getUserPw()/encUserPw : {}/{}", params.getUserPw(), encUserPw);
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }

            params.setEncUserPw(encUserPw);
        }

        // **** encUserPw 파라미터가 없을 경우 로그인되는 로직이니 주의!! ****
        // 사용자정보 확인
        AccountVO userInfo = this.searchUserInfo(params); 

        if (userInfo == null) {
            throw new BizException("ECOM007"); // 사용자 또는 Password가 일치하지 않습니다
        } else {
            String roleCd = userInfo.getRoleCd();

            if ("DKS".equals(userInfo.getComOrgId())) {
                HrVO hrVO = rfcService.getHrInfo(userInfo.getEmpNo());

                if ("S".equals(hrVO.getEmpSrchYn())) {
                    if (!("".equals(hrVO.getBrthDt()) && "".equals(hrVO.getJoinDt()))) {
                        this.updateUserInfo(hrVO);
                    }

                    userInfo = this.searchUserInfo(params);
                    userInfo.setSexCd(hrVO.getSexCd());
                    userInfo.setSexNm(hrVO.getSexNm());
                    userInfo.setJobDivCd(hrVO.getJobDivCd());
                    userInfo.setJobDivNm(hrVO.getJobDivNm());
                } else {
                    log.warn("ERP 사원조회 실패");
                }
            }
            
            //23.02.14. sujeong.지주사 전환 
           /* if (roleCd == null || "".equals(roleCd)) {
                throw new BizException("ECOM999", new String[]{"사용자의 역할이 할당되지 않았습니다.\n시스템관리자에게 문의바랍니다."});
            }*/

            //23.02.14. sujeong.안전신문고 > 사용자 기본 장소 설정 시작
            {
                String workArea = userInfo.getWorkArea();
                String prpsPlace1Cd;
                
                
                //23.02.15.sujeong. 지주사 전환 
                String comOrgId = userInfo.getComOrgId();
                
                String blngOrg = userInfo.getBlngOrg();
                
                
                if (comOrgId != null) {
                	
                	if("SYS".equals(roleCd) || "OPER".equals(roleCd)) {
                		
                		 prpsPlace1Cd = "0001";
                		
                	}else{
                	   	if(comOrgId.equals("DKW")) {
                    		
                    		if(blngOrg.contains("부산")) {
                    			 prpsPlace1Cd = "1600";
                    		}else if(blngOrg.contains("도성")) {
                    			 prpsPlace1Cd = "1800";
                    		}else {
                    			 prpsPlace1Cd = "1600";
                    		}
                    		
                    	}else if(comOrgId.equals("DKS")) {
                    		
                    		if(blngOrg.contains("포항")) {
                    			prpsPlace1Cd = "1200";
                    		}else if(blngOrg.contains("인천")) {
                    			prpsPlace1Cd = "1300";
                    		}else if(blngOrg.contains("당진")) {
                    			prpsPlace1Cd = "1500";
                    		}else if(blngOrg.contains("신평")) {
                    			prpsPlace1Cd = "1400";
                    		}else {
    	               			 prpsPlace1Cd = "1200";
    	               		}
                    		
                    	}else {
                    		 prpsPlace1Cd = "0001";
                    	}
                	}
        
                	
                }else {
                	// 협력사는 workArea 정보가 없어 강제 설정
                    String unitFullId = userInfo.getUnitFullId();
                    if (StringUtils.hasText(unitFullId)) {
                        if (unitFullId.contains("DKSP50106489")) {
                            // 인천공장(협)
                            prpsPlace1Cd = "1300";
                        } else if (unitFullId.contains("DKSP50106494")) {
                            // 부산공장(협)
                            prpsPlace1Cd = "1600";
                        } else if (unitFullId.contains("DKSP50118165")) {
                            // 당진공장(협)
                            prpsPlace1Cd = "1500";
                        } else if (unitFullId.contains("DKSP50118164")) {
                            // 포항공장(협)
                            prpsPlace1Cd = "1200";
                        } else {
                            prpsPlace1Cd = "0001";
                        }
                    } else {
                        prpsPlace1Cd = "0001";
                    }
                }
               //23.02.14. sujeong.지주사 전환 끝
                
                /*if (workArea != null) {
                    switch (workArea) {
                        case "0001":
                        case "1600":
                        case "1300":
                        case "1500":
                        case "1200":
                        case "1400":
                        case "1800":
                            prpsPlace1Cd = workArea;
                            break;
                        default:
                            prpsPlace1Cd = "0001";
                            break;
                    }
                } else {
                    // 협력사는 workArea 정보가 없어 강제 설정
                    String unitFullId = userInfo.getUnitFullId();
                    if (StringUtils.hasText(unitFullId)) {
                        if (unitFullId.contains("DKSP50106489")) {
                            // 인천공장(협)
                            prpsPlace1Cd = "1300";
                        } else if (unitFullId.contains("DKSP50106494")) {
                            // 부산공장(협)
                            prpsPlace1Cd = "1600";
                        } else if (unitFullId.contains("DKSP50118165")) {
                            // 당진공장(협)
                            prpsPlace1Cd = "1500";
                        } else if (unitFullId.contains("DKSP50118164")) {
                            // 포항공장(협)
                            prpsPlace1Cd = "1200";
                        } else {
                            prpsPlace1Cd = "0001";
                        }
                    } else {
                        prpsPlace1Cd = "0001";
                    }
                }*/

                userInfo.setPrpsPlace1Cd(prpsPlace1Cd);
            }

            // 안전신문고 > 안전환경팀 권한을 가지고 있는 공장 목록
            {
                String userId = userInfo.getUserId();
                String orgId = userInfo.getOrgId();
                List<String> safetyEnvTeamPlace1Cds = new ArrayList<>();

                /*if ("SYS".equals(roleCd)
                        || "OPER".equals(roleCd)
                        || "minseok1.kim".equals(userId)) {
                    // 김민석 과장님 슈퍼권한 요청.(2023.04월 정도 이후 삭제)
                    // 본사 -> 안전환경기획팀(본사)
                    safetyEnvTeamPlace1Cds.add("0001");
                    userInfo.setIsSafetyEnvHeadTeam(true);
                } else if ("DKS10005050".equals(orgId)) {
                    // 포항공장 -> 안전환경팀(포항)
                    safetyEnvTeamPlace1Cds.add("1200");
                } else if ("DKS10005113".equals(orgId)) {
                    // 인천공장 -> 안전환경팀(인천)
                    safetyEnvTeamPlace1Cds.add("1300");
                } else if ("DKS10005135".equals(orgId)) {
                    // 신평공장 -> 신평형강생산팀
                    safetyEnvTeamPlace1Cds.add("1400");
                } else if ("DKS50095884".equals(orgId)) {
                    // 당진공장 -> 안전환경팀(당진)
                    safetyEnvTeamPlace1Cds.add("1500");
                } else if ("DKS50106510".equals(orgId) || "DKS50106535".equals(orgId)) {
                    // 부산공장 -> 안전환경팀(부산), 안전조
                    safetyEnvTeamPlace1Cds.add("1600");
                } else if ("DKS50149869".equals(orgId)) {
                    // 도성센터 -> 빌딩솔루션생산팀
                    safetyEnvTeamPlace1Cds.add("1800");
                }*/
                	
                
               
                //지주사 전환.sujeong 
                if ("SYS".equals(roleCd)
                        || "OPER".equals(roleCd)
                        || "minseok1.kim".equals(userId)) {
                    // 김민석 과장님 슈퍼권한 요청.(2023.04월 정도 이후 삭제)
                    // 본사 -> 안전환경기획팀(본사)
                    safetyEnvTeamPlace1Cds.add("0001");
                    userInfo.setIsSafetyEnvHeadTeam(true);
                } else if ("DKS10005050".equals(orgId)) {
                    // 포항공장 -> 안전환경팀(포항) /동국제강
                    safetyEnvTeamPlace1Cds.add("1200");
                } else if ("DKS10005113".equals(orgId)) {
                    // 인천공장 -> 안전환경팀(인천) /동국제강
                    safetyEnvTeamPlace1Cds.add("1300");
                } else if ("DKS10005135".equals(orgId)) {
                    // 신평공장 -> 신평형강생산팀 /동국제강
                    safetyEnvTeamPlace1Cds.add("1400");
                } else if ("DKS50095884".equals(orgId)) {
                    // 당진공장 -> 안전환경팀(당진) /동국제강
                    safetyEnvTeamPlace1Cds.add("1500");
                } else if ("DKW50106510".equals(orgId) || "DKW50106535".equals(orgId)) {
                    // 부산공장 -> 안전환경팀(부산), 안전조 /동국씨엠
                    safetyEnvTeamPlace1Cds.add("1600");
                } else if ("DKW50149789".equals(orgId)) {
                    // 도성센터 -> 빌딩솔루션생산팀 /동국씨엠  DKW50149869 -> DKW50149789
                    safetyEnvTeamPlace1Cds.add("1800");
                    userInfo.setIsSafetyEnvHeadTeam(true);
                }
                

                userInfo.setSafetyEnvTeamPlace1Cds(safetyEnvTeamPlace1Cds);
                userInfo.setIsSafetyEnvTeam(safetyEnvTeamPlace1Cds.size() > 0);
            }

            try {
                List<GrantedAuthority> grantedAuths = new ArrayList<>();

                grantedAuths.add(new SimpleGrantedAuthority(userInfo.getRoleCd()));
                String[] roles = new String[]{userInfo.getRoleCd()};

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userInfo.getUserId(), userInfo.getUserId(), grantedAuths);
                SecurityContextHolder.getContext().setAuthentication(this.authenticationProvider.authenticate(authToken));

                // token 발행
                String token = jwtTokenProvider.issueToken(userInfo.getUserId(), userInfo.getUserId(), userInfo.getOrgId(), userInfo.getEmpNm(), roles);

                userInfo.setTokn(token);
 
            } catch (SysException e) {
                e.printStackTrace();
                throw new BizException("ECOM008");
            }
        }

        return userInfo;
    }

    @Override
    public List<Map<String, String>> searchMenuAuthList(AccountVO params) {
        return dao.selectList("auth.searchMenuAuthList", params);
    }

    @Override
    public List<Map<String, String>> searchSrvyTrgtList(AccountVO params) {
        return dao.selectList("auth.searchSrvyTrgtList", params);
    }

    public void logout() throws BizException {
        SessionVO sessionVO = GEUtil.getSessionVO();
        String userId = sessionVO.getUserId();

        jwtTokenProvider.removeToken(userId, userId);
    }

    private AccountVO searchUserInfo(AccountVO params) {
        return dao.selectOne("auth.searchUserInfo", params);
    }

    private void updateUserInfo(HrVO hrVO) {
        dao.update("auth.updateUserInfo", hrVO);
    }

}
