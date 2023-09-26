package com.dksys.sps.constants;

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
	
	
	
	
	//지주사 전환전

	/*switch (place1Cd) {
	case "0001":
		safetyTeamOrgId = "DKS50143379";
		safetyTeamOrgNm = "안전환경기획팀";
		break;
	case "1200":
		safetyTeamOrgId = "DKS10005050";
		safetyTeamOrgNm = "안전환경팀(포항)";
		break;
	case "1300":
		safetyTeamOrgId = "DKS10005113";
		safetyTeamOrgNm = "안전환경팀(인천)";
		break;
	case "1400":
		safetyTeamOrgId = "DKS10005135";
		safetyTeamOrgNm = "신평형강생산팀";
		break;
	case "1500":
		safetyTeamOrgId = "DKS50095884";
		safetyTeamOrgNm = "안전환경팀(당진)";
		break;
	case "1600":
		safetyTeamOrgId = "DKS50106510";
		safetyTeamOrgNm = "안전환경팀(부산)";
		break;
	case "1800":
		safetyTeamOrgId = "DKS50149869";
		safetyTeamOrgNm = "빌딩솔루션생산팀";
		break;
	}*/
	
	
}
