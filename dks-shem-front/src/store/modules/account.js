import * as types from '@/store/mutation-types';

const state = { 
	tokn: '',
	userId: '', // 아이디ID
	userNm: '', // 아이디명
	roleCd: '', // 역할코드
	comOrgId: '',
	
	titleCd: '',
	orgId: '',
};

const getters = {
	tokn: (state) => state.tokn,
	userId: (state) => state.userId, // 아이디ID
	userNm: (state) => state.userNm, // 아이디명
	roleCd: (state) => state.roleCd, // 역할코드
	comOrgId: (state) => state.comOrgId, //지주사명

	titleCd: (state) => state.titleCd,
	orgId: (state) => state.orgId,
	

};

const mutations = {
	[types.TOKN](state, value) {
		state.tokn = value;
	},
	[types.USER_ID](state, value) {
		state.userId = value;
	},
	[types.USER_NM](state, value) {
		state.userNm = value;
	},
	[types.ROLE_CD](state, value) {
		state.roleCd = value;
	},

	[types.COMORG_ID](state, value) {
		state.comOrgId = value;
	},

	[types.TITLE_CD](state, value) {
		state.titleCd = value;
	},

	[types.ORG_ID](state, value) {
		state.orgId = value;
	},

};

export default {
	state,
	getters,
	mutations,
};
