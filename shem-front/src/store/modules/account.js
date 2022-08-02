import * as types from '@/store/mutation-types'

const state = {
    tokn     : '',
    userId   : '',  // 아이디ID
    userNm   : '',  // 아이디명
    empNo    : '',  // 사원번호
    empNm    : '',  // 사원명
    orgId    : '',  // 부서아이디
    orgNm    : '',  // 부서명
    pstnCd   : '',  // 직위코드
    levelCd  : '',  // 직급코드
    titleCd  : '',  // 직책코드
    pstnNm   : '',  // 직위명
    levelNm  : '',  // 직급명
    titleNm  : '',  // 직책명
    blngOrg  : '',  // 소속부서 
    joinDt   : '',  // 입사일
    prmtDt   : '',  // 승진일
    pstnDt   : '',  // 보직일
    withTerm : '',  // 근속기간
    age      : '',  // 나이
    sex      : '',  // 성별
    juminNo  : '',  // 주민번호
    cheifYn  : '',  // 팀장여부
    roleCd   : '',  // 역할코드
}

const getters = {
    tokn     : state => state.tokn    ,
    userId   : state => state.userId  ,  // 아이디ID
    userNm   : state => state.userNm  ,  // 아이디명
    empNo    : state => state.empNo   ,  // 사원번호
    empNm    : state => state.empNm   ,  // 사원명
    orgId    : state => state.orgId   ,  // 부서아이디
    orgNm    : state => state.orgNm   ,  // 부서명
    pstnCd   : state => state.pstnCd  ,  // 직위코드
    levelCd  : state => state.levelCd ,  // 직급코드
    titleCd  : state => state.titleCd ,  // 직책코드
    pstnNm   : state => state.pstnNm  ,  // 직위명
    levelNm  : state => state.levelNm ,  // 직급명
    titleNm  : state => state.titleNm ,  // 직책명
    joinDt   : state => state.joinDt  ,  // 입사일
    prmtDt   : state => state.prmtDt  ,  // 승진일
    pstnDt   : state => state.pstnDt  ,  // 보직일
    withTerm : state => state.withTerm,  // 근속기간
    age      : state => state.age     ,  // 나이
    sex      : state => state.sex     ,  // 성별
    juminNo  : state => state.juminNo ,  // 주민번호
    cheifYn  : state => state.cheifYn ,  // 팀장여부
    roleCd   : state => state.roleCd  ,  // 역할코드
}

const mutations = {
    [types.TOKN     ](state, value) {	state.tokn     = value;    },
    [types.USER_ID  ](state, value) {	state.userId   = value;    },
    [types.USER_NM  ](state, value) {	state.userNm   = value;    },
    [types.EMP_NO   ](state, value) {	state.empNo    = value;    },
    [types.EMP_NM   ](state, value) {	state.empNm    = value;    },
    [types.ORG_ID   ](state, value) {	state.orgId    = value;    },
    [types.ORG_NM   ](state, value) {	state.orgNm    = value;    },
    [types.PSTN_CD  ](state, value) {	state.pstnCd   = value;    },
    [types.LEVEL_CD ](state, value) {	state.levelCd  = value;    },
    [types.TITLE_CD ](state, value) {	state.titleCd  = value;    },
    [types.PSTN_NM  ](state, value) {	state.pstnNm   = value;    },
    [types.LEVEL_NM ](state, value) {	state.levelNm  = value;    },
    [types.TITLE_NM ](state, value) {	state.titleNm  = value;    },
    [types.JOIN_DT  ](state, value) {	state.joinDt   = value;    },
    [types.PRMT_DT  ](state, value) {	state.prmtDt   = value;    },
    [types.PSTN_DT  ](state, value) {	state.pstnDt   = value;    },
    [types.WITH_TERM](state, value) {	state.withTerm = value;    },
    [types.AGE      ](state, value) {	state.age      = value;    },
    [types.SEX      ](state, value) {	state.sex      = value;    },
    [types.JUMIN_NO ](state, value) {	state.juminNo  = value;    },
    [types.ROLE_CD  ](state, value) {	state.roleCd   = value;    },
}

export default {
    state,
    getters,
    mutations
}