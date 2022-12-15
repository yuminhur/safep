package com.dksys.shem.auth;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.dksys.shem.exception.SysException;
import com.dksys.shem.util.Seed256EncUtil;
import lombok.extern.log4j.Log4j2;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.*;

@Log4j2
@Component
public class JwtTokenProvider {

    @Value("${jwt.token.issuer}")
    private String issuer;

    @Value("${jwt.token.expirySeconds}")
    private int expirySeconds;

    @Resource(name = "sqlSessionTemplate")
    private SqlSessionTemplate dao;

    private int maxBlacklistTokenSize = 1000;

    @Autowired
    private LinkedHashSet<String> blackListToken;

    public Algorithm getAlgorithm(String secret) {
        return Algorithm.HMAC256(secret);
    }

    public String issueToken(String userId, String clientId, String orgId, String userNm, String... roles) throws SysException {
        String token = "";
        String encKey = Seed256EncUtil.getRandomKey();

        Date expires = Date.from(Instant.now().plusSeconds(this.expirySeconds));

        try {
            Algorithm algorithm = getAlgorithm(encKey);
            token = JWT.create()
                    .withIssuer(this.issuer)
                    .withExpiresAt(expires)
                    .withClaim("userId", userId)
                    .withClaim("clientId", clientId)
                    .withArrayClaim("roles", roles)
                    .withClaim("orgId", orgId)
                    .withClaim("userNm", userNm)
                    .sign(algorithm);
        } catch (JWTCreationException e) {
            e.printStackTrace();
            throw new SysException(e, "ESYS001", null);
        }

        this.saveToken(userId, clientId, encKey);

        return token;
    }

    public String getRequestToken(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");

        if (authorization == null) {
            return null;
        } else {
            if (authorization.startsWith("Bearer") == false) {
                return null;
            } else {
                if (authorization.length() > 7) {
                    String token = authorization.substring("Bearer".length() + 1);

                    if (token == null || token.length() < 20) {
                        return null;
                    }

                    return token;
                } else {
                    return null;
                }
            }
        }
    }

    public boolean validateToken(String token) {
        // blacklist 확인
        if (this.blackListToken.contains(token)) {
            log.debug("blacklist token 요청 : {}", token);
            log.debug("blicklist size : {}", this.blackListToken.size());
            return false;
        }

        DecodedJWT jwt = decodeToken(token);

        Map<String, Claim> claims = jwt.getClaims();

        if (claims.containsKey("userId") == false || claims.containsKey("clientId") == false) {
            log.debug("token 정보가 잘못됨");
            addBlackListToken(token);
            return false;
        }

        String userId = jwt.getClaim("userId").asString();
        String clientId = jwt.getClaim("clientId").asString();
        String secret = this.selectToken(userId, clientId);

        if (secret == null) {
            addBlackListToken(token);
            return false;
        }

        try {
            Algorithm algorithm = getAlgorithm(secret);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer(this.issuer)
                    .build(); //Reusable verifier instance
            verifier.verify(token);
        } catch (TokenExpiredException e) {

            log.debug("만료된 토큰 key 삭제 ::: token : [{}] / userId : [{}] / clientId : [{}]", jwt.getToken(), userId, clientId);
            this.removeToken(userId, clientId);
            this.addBlackListToken(token);
            return false;

        } catch (SignatureVerificationException e) {

            log.debug("유효한 토큰 아님 잘못된 접근 ::: token : [{}] / userId : [{}] / clientId : [{}]", jwt.getToken(), userId, clientId);
            this.addBlackListToken(token);
            return false;

        } catch (JWTVerificationException e) {

            log.debug("유효한 토큰 아님 ::: token : [{}] / userId : [{}] / clientId : [{}]", e.getMessage(), userId, clientId);
            this.addBlackListToken(token);
            return false;

        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

    public DecodedJWT decodeToken(String token) {
        return JWT.decode(token);
    }

    private String selectToken(String userId, String clientId) {
        Map<String, String> param = new HashMap<String, String>();
        param.put("userId", userId);
        param.put("clntId", clientId);

        Map<String, String> toknKeyData = this.dao.selectOne("tokn.select", param);

        if (toknKeyData == null || toknKeyData.containsKey("keyVal") == false) {
            log.debug("DB에 토큰 정보 없음");
            return null;
        } else {
            return toknKeyData.get("keyVal");
        }
    }

    private void saveToken(String userId, String clientId, String encKey) {
        Map<String, String> param = new HashMap<>();
        param.put("userId", userId);
        param.put("keyVal", encKey);

        this.dao.update("tokn.merge", param);
    }

    public void removeToken(String userId, String clientId) {
        Map<String, String> dbParam = new HashMap<String, String>();

        dbParam.put("userId", userId);
        dbParam.put("clntId", userId);

        this.dao.delete("tokn.delete", dbParam);
    }

    private void addBlackListToken(String token) {
        // max가 넘어가면 처음 블랙리스트 삭제
        if (maxBlacklistTokenSize < blackListToken.size()) {
            Iterator<String> iter = blackListToken.iterator();
            iter.next();
            iter.remove();
        }

        blackListToken.add(token);
    }
}
