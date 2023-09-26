package com.dksys.shem.api.constants;

public enum TeamInfo {

	ORG_ID_HEAD("DKS50143379"),
	ORG_NAME_HEAD("안전환경기획팀"),
	
	ORG_ID_PO("DKS10005050"),
	ORG_NAME_PO("안전환경팀(포항)"),
	
	ORG_ID_IN("DKS10005113"),
	ORG_NAME_IN("안전환경팀(인천)"),
	
	ORG_ID_SIN("DKS10005135"),
	ORG_NAME_SIN("신평형강생산팀"),
	
	ORG_ID_DANG("DKS50095884"),
	ORG_NAME_DANG("안전환경팀(당진)"),
	
	ORG_ID_BU("DKW50106510"),
	ORG_NAME_BU("안전환경팀(부산)"),
	
	ORG_ID_BU_SUB("DKW50106535"),
 
	
	ORG_ID_DO("DKW50149789"),
	ORG_NAME_DO("Luxteel솔루션팀"),;

	
	public final String value;
 
	TeamInfo(String i){
		this.value = i;
	}
	public String getValue() {
		return value;
	}
	
	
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

	 
	
}
