import * as types from '@/store/mutation-types'

const state = {
    tokn     : '',
    userInfo : '',
    userNo   : '',
    userNm   : '',
    children : '',
    selectedChild: '',
}

const getters = {
    tokn: state => state.tokn,
    userInfo: state => state.userInfo,
    userNo: state => state.userNo,
    userNm: state => state.userNm,
    children: state => state.children,
    selectedChild: state => state.selectedChild,
}

const mutations = {
    [types.TOKN](state, value) {
        state.tokn = value;
    },
    [types.USER_INFO](state, value) {
        state.userInfo = value;
    },
    [types.USER_NO](state, value) {
        state.userNo = value;
    },
    [types.USER_NM](state, value) {
        state.userNm = value;
    },
    [types.CHILDREN](state, value) {
        state.children = value;
    },
    [types.SELECTED_CHILD](state, value) {
        state.selectedChild = value;
    }
}

export default {
    state,
    getters,
    mutations
}