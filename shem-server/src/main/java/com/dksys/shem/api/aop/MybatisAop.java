package com.dksys.shem.api.aop;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.mapping.ParameterMapping;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.dksys.shem.api.domain.SessionVO;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@Aspect
public class MybatisAop
{
	private final Logger logger = LogManager.getLogger(this.getClass());
	
	@Pointcut("execution(public * org.mybatis.spring.SqlSessionTemplate.*(String,..))")
	public void pointCut() {}

	@Before(value = "pointCut()")
	public void checkSessionValid(JoinPoint joinPoint)
	{
		logger.info("MybatisAOP");
		
		Object[] args = joinPoint.getArgs();

		// mybatis의 경우 0번째는 sqlId
		String sqlId = args[0] + "";

		log.debug("### SQL ID : {}", sqlId);
		logger.debug("### SQL ID : {}", sqlId);

		SqlSessionTemplate sqlSessionTemplate = (SqlSessionTemplate) joinPoint.getTarget();

		MappedStatement stmt = sqlSessionTemplate.getConfiguration().getMappedStatement(sqlId);

		String rSql = "";
		String dSql = "";

		// parameter가 있는 경우
		if ( args.length > 1 )
		{
			String regUserId = "";
			String uptUserId = "";

			boolean isLogined = false;

			if (null != SecurityContextHolder.getContext().getAuthentication())
			{

				Object details = SecurityContextHolder.getContext().getAuthentication().getDetails();

				if (details instanceof SessionVO)
				{
					isLogined = true;

					SessionVO vo = (SessionVO) details;

					regUserId = vo.getUserId();
					uptUserId = vo.getUserId();

				}
			}
			
			// map인 경우에만 지원
			if (args[1] instanceof Map)
			{
				Map param = (Map) args[1];

				param.put("CREAT_USER_ID" , regUserId);
				param.put("UPDATE_USER_ID", uptUserId);

				BoundSql bSql = stmt.getBoundSql(param);
				List<ParameterMapping> params = bSql.getParameterMappings();

				log.debug("params {} ", params);

				rSql = bSql.getSql();

				String[] rSqls = rSql.split("\\?");

				for (int idx = 0, _max = rSqls.length ; idx < _max ; idx++ ) {

					if (idx != 0) {

						Object oParam = param.get(params.get(idx-1).getProperty());

						String strParam = oParam + "";

						if (null != oParam) {
							strParam = "'" + oParam + "'";
						}

						dSql += strParam;
					} else {

					}

					dSql += rSqls[idx];
				}

				if (rSqls.length == 1 && params.size() == 1)
				{
					Object oParam = param.get(params.get(0).getProperty());

					String strParam = oParam + "";

					if (null != oParam) {
						strParam = "'" + oParam + "'";
					}

					dSql += strParam;
				}

			}
			else if ( args[1] instanceof String )
			{
				String param = (String) args[1];

				BoundSql bSql = stmt.getBoundSql(param);
				List<ParameterMapping> params = bSql.getParameterMappings();

				log.debug("params {} ", params);
				logger.debug("params {} ", params);

				rSql = bSql.getSql();

				String[] rSqls = rSql.split("\\?");

				dSql = rSqls[0];
				if ( rSqls.length == 2 )
				{
					dSql = dSql + "'" + param + "'";
					dSql = dSql + rSqls[1];
				}
			}
			else
			{
				dSql = stmt.getBoundSql(null).getSql();
			}

			log.debug("### SQL Parameter : {}", args[1]);
			logger.debug("### SQL Parameter : {}", args[1]);
		}
		else
		{
			dSql = stmt.getBoundSql(null).getSql();
		}

		log.debug("### SQL : {}", dSql);
		logger.debug("### SQL : {}", dSql);
	}

}
