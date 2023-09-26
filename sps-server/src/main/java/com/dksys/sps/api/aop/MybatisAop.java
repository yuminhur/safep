package com.dksys.sps.api.aop;

import com.dksys.sps.api.domain.SessionVO;
import com.dksys.sps.model.BaseVO;
 import com.dksys.sps.util.GEUtil;
import lombok.extern.log4j.Log4j2;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.ParameterMapping;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.dksys.sps.constants.TeamInfo;


@Log4j2
@Component
@Aspect
public class MybatisAop {

    @Pointcut("execution(public * org.mybatis.spring.SqlSessionTemplate.*(String,..))")
    public void pointCut() {
    }

    @Before(value = "pointCut()")
    public void checkSessionValid(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();

        // mybatis의 경우 0번째는 sqlId
        String sqlId = args[0] + "";

        log.debug("### SQL ID : {}", sqlId);

        SqlSessionTemplate sqlSessionTemplate = (SqlSessionTemplate) joinPoint.getTarget();

        MappedStatement stmt = sqlSessionTemplate.getConfiguration().getMappedStatement(sqlId);

        String rSql = "";
        String dSql = "";

        // parameter가 있는 경우
        if (args.length > 1) {
            String sessionUserId = "";
            String sessionUserNm = "";
            String sessionOrgId = "";

            boolean isLogined = false;

            if (null != SecurityContextHolder.getContext().getAuthentication()) {
                Object details = SecurityContextHolder.getContext().getAuthentication().getDetails();
                if (details instanceof SessionVO) {
                    isLogined = true;

                    SessionVO vo = (SessionVO) details;
                    sessionUserId = vo.getUserId();
                    sessionUserNm = vo.getEmpNm();
                    sessionOrgId = vo.getOrgId();
                }
            }

            // map인 경우에만 지원
            if (args[1] instanceof Map) {
                Map param = (Map) args[1]; 

                param.put("sessionUserId", sessionUserId);
                param.put("sessionUserNm", sessionUserNm);
                param.put("sessionOrgId", sessionOrgId);
                param.put("creatUserId", sessionUserId);
                param.put("updateUserId", sessionUserId);

                /* 안전 신문고 권한 */  
                String orgIdHead = TeamInfo.ORG_ID_HEAD.getValue();
                String orgIdPo = TeamInfo.ORG_ID_PO.getValue();
                String orgIdIn = TeamInfo.ORG_ID_IN.getValue();
                String orgIdSin = TeamInfo.ORG_ID_SIN.getValue(); 
                 
                String orgIdDang = TeamInfo.ORG_ID_DANG.getValue(); 
                
                String orgIdBu = TeamInfo.ORG_ID_BU.getValue();
                String orgIdBuSub = TeamInfo.ORG_ID_BU_SUB.getValue(); 
                
                String orgIdDo = TeamInfo.ORG_ID_DO.getValue(); 
                 
                
                // 안전환경기획팀
                boolean isSafetyEnvHeadTeam = GEUtil.isAdmin() || GEUtil.isOper() || "minseok1.kim".equals(sessionUserId) || orgIdHead.equals(sessionOrgId);
                param.put("sessionIsSafetyEnvHeadTeam", isSafetyEnvHeadTeam ? 1 : 0);

                // 사업장 안전환경팀
                /*List<String> safetyTeamList = Arrays.asList("DKS10005050", "DKS10005113", "DKS10005135", "DKS50095884"
                        , "DKS50106510", "DKS50149869", "DKS50106535");*/
                
                //지주사 전환.sujeong
                List<String> safetyTeamList = Arrays.asList(orgIdPo, orgIdIn, orgIdSin, orgIdDang
                        , orgIdBu, orgIdDo , orgIdBuSub);
                //DKW50149869 -> DKW50149789
                
                
                boolean isSafetyEnvTeam = isSafetyEnvHeadTeam || safetyTeamList.contains(sessionOrgId);
                param.put("sessionIsSafetyEnvTeam", isSafetyEnvTeam ? 1 : 0);

                // 사업장 안전환경팀과 동일한 조회권한(협력사용)
                boolean isObserver = GEUtil.hasRole("PRPS_OBSERVER");
                param.put("sessionIsObserver", isObserver ? 1 : 0);
                /* end 안전 신문고 권한 */

                BoundSql bSql = stmt.getBoundSql(param);
                List<ParameterMapping> params = bSql.getParameterMappings();

                log.debug("params {} ", params);

                rSql = bSql.getSql();

                String[] rSqls = rSql.split("\\?");

                for (int idx = 0, _max = rSqls.length; idx < _max; idx++) {
                    if (idx != 0) {
                        Object oParam = param.get(params.get(idx - 1).getProperty());
                        String strParam = oParam + "";
                        if (null != oParam) {
                            strParam = "'" + oParam + "'";
                        }
                        dSql += strParam;
                    } else {

                    }

                    dSql += rSqls[idx];
                }

                if (rSqls.length == 1 && params.size() == 1) {
                    Object oParam = param.get(params.get(0).getProperty());
                    String strParam = oParam + "";
                    if (null != oParam) {
                        strParam = "'" + oParam + "'";
                    }
                    dSql += strParam;
                }

            } else if (args[1] instanceof BaseVO) {
                Object oParam = args[1];

                Class cls = oParam.getClass();
                List<Method> methods = Arrays.asList(cls.getMethods());
                if (null != cls) {
                    try {

                        Class superCls = oParam.getClass().getSuperclass();
                        Method getRegUserId = superCls.getMethod("getRegUserId");
                        Method getUptUserId = superCls.getMethod("getUptUserId");
                        Method setRegUserId = superCls.getMethod("setRegUserId", String.class);
                        Method setUptUserId = superCls.getMethod("setUptUserId", String.class);

                        Object strGetRegUserId = getRegUserId.invoke(oParam);
                        Object strGetUptUserId = getUptUserId.invoke(oParam);

                        if (strGetRegUserId == null) {
                            if (null != setRegUserId) {
                                setRegUserId.invoke(oParam, sessionUserId);
                            }
                        }
                        if (strGetUptUserId == null) {
                            if (null != setUptUserId) {
                                setUptUserId.invoke(oParam, sessionUserId);
                            }
                        }

                    } catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                        e.printStackTrace();
                    }

                    BoundSql bSql = stmt.getBoundSql(oParam);
                    List<ParameterMapping> sqlParamList = bSql.getParameterMappings();

                    log.debug("params {} ", sqlParamList);

                    rSql = bSql.getSql();

                    String[] rSqls = rSql.split("\\?");

                    for (int idx = 0, _max = rSqls.length; idx < _max; idx++) {
                        if (idx != 0) {
                            String fieldName = "get" + (sqlParamList.get(idx - 1).getProperty()).toLowerCase();
                            List<Method> getMethods = methods.stream().filter(x -> x.getName().toLowerCase().endsWith(fieldName)).collect(Collectors.toList());

                            try {
                                Object params = getMethods.get(0).invoke(oParam);
                                String strParam = params + "";

                                if (null != params) {
                                    strParam = "'" + params + "'";
                                }

                                dSql += strParam;
                            } catch (IllegalAccessException | InvocationTargetException e) {
                                e.printStackTrace();
                            }
                        }

                        dSql += rSqls[idx];
                    }

                    if (rSqls.length == 1 && sqlParamList.size() == 1) {
                        String fieldName = "get" + (sqlParamList.get(0).getProperty()).toLowerCase();
                        List<Method> getMethods = methods.stream().filter(x -> x.getName().toLowerCase().endsWith(fieldName)).collect(Collectors.toList());

                        try {
                            Object params = getMethods.get(0).invoke(oParam);
                            String strParam = params + "";

                            if (null != params) {
                                strParam = "'" + params + "'";
                            }

                            dSql += strParam;
                        } catch (IllegalAccessException | InvocationTargetException e) {
                            e.printStackTrace();
                        }
                    }
                }
            } else if (args[1] instanceof String) {
                String param = (String) args[1];

                BoundSql bSql = stmt.getBoundSql(param);
                List<ParameterMapping> params = bSql.getParameterMappings();

                log.debug("params {} ", params);

                rSql = bSql.getSql();

                String[] rSqls = rSql.split("\\?");

                dSql = rSqls[0];
                if (rSqls.length == 2) {
                    dSql = dSql + "'" + param + "'";
                    dSql = dSql + rSqls[1];
                }
            } else {
                Object param = (Object) args[1];
                dSql = stmt.getBoundSql(param).getSql();
            }

            log.debug("### SQL Parameter : {}", args[1]);
        } else {
            dSql = stmt.getBoundSql(null).getSql();
        }

        log.debug("### SQL : {}", dSql);
    }

}
