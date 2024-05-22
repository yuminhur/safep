package com.dksys.shem.api.domain;

import lombok.Data;

import java.util.List;

@Data
public class AccountVO {

    private String tokn;        // TOKN
    private String userId;        // 사용자ID
    private String userPw;        // 입력비밀번호
    private String linkYn;      // 링크여부
    private String encUserPw;    // 인코딩비밀번호
    private String empNo;        // 사원번호
    private String empNm;        // 사원명
    private String comOrgId;    // 회사아이디
    private String orgId;        // 부서아이디
    private String orgNm;        // 부서명
    private String pstnCd;        // 직위코드
    private String levelCd;        // 직급코드
    private String titleCd;        // 직책코드
    private String empType;        // 관리직/사무직 구분
    private String pstnNm;        // 직위명
    private String levelNm;        // 직급명
    private String titleNm;        // 직책명
    private String blngOrg;        // 소속부서
    private String joinDt;        // 입사일
    private String prmtDt;        // 승진일
    private String pstnDt;        // 보직일
    private String email;       // 이메일
    private String mobileTel;   // 휴대전화번호
    private String withTerm;    // 근속기간
    private String age;            // 나이
    private String sexCd;       // 성별
    private String sexNm;       // 성별
    private String cheifYn;     // 팀장여부
    private String jobDivCd;    // 업무구분코드
    private String jobDivNm;    // 업무구분명
    private String roleCd;      // 역할코드
    private String blngOrgNm1;    // 소속부서1
    private String blngOrgNm2;    // 소속부서2
    private String blngOrgNm3;    // 소속부서3
    private String unitFullId;    // 전체부서고유키값

    private String memTypeCd;
    private String workArea;

    // 안전신문고
    private String prpsPlace1Cd; // 등록 시 기본 장소 셋팅
    private Boolean isSafetyEnvTeam = false; // 안전환경팀 여부
    private Boolean isSafetyEnvHeadTeam = false; // 본사 안전환경기획팀 여부
    private List<String> safetyEnvTeamPlace1Cds; // 안전환경팀 권한을 가지고 있는 장소
    
    //지주사전환.sujeong
    private String comOrgNm;    // 회사이름
    

}
