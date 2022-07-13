import { useCookies } from 'vue3-cookies'
import * as types from '@/store/mutation-types'

export const SessionUtil = {

    clearCookies : function(key) {
        useCookies().cookies.remove(key);
        // console.log('key : ' + useCookies().cookies.isKey(key));
    },

    setCookies: function(key, val) {
        useCookies().cookies.set(key, val, '1y', '/', '', true, 'None');

        // expireTimes: "30d",
        // path: "/",
        // domain: '',
        // secure: true,
        // sameSite: "None"
    },

    getCookies: function(key) {
        return useCookies().cookies.get(key);
    },

    setToken: function(jwtToken) {
        this.setCookies(types.TOKN, jwtToken);
    },

    clearToken: function() {
        this.clearCookies(types.TOKN);
    },

    getToken: function() {
        // console.log(this.getCookies(this.TOKN));
        // console.log(store.getters.tokn);
        return this.getCookies(types.TOKN);
    },

    clearUserInfo : function() {
        this.clearCookies(types.USER_NO);
        this.clearCookies(types.USER_NM);
        this.clearCookies(types.USER_INFO);
    },

    setUserInfo: function(userInfo) {
        this.setCookies(types.USER_INFO, userInfo);
        if ( !!userInfo ) {
            this.setUserNo(userInfo.guarNo);
            this.setUserNm(userInfo.guarNm);
        } else {
            this.setUserNo('');
            this.setUserNm('');
        }
    },

    setUserNo: function(userNo) {
        this.setCookies(types.USER_NO, userNo);
    },

    setUserNm: function(userNm) {
        this.setCookies(types.USER_NM, userNm);
    },

    getUserInfo: function() {
        // console.log(this.getCookies(this.USER_INFO));
        // return this.getCookies(this.USER_INFO);
        // return JSON.parse(this.getCookies(this.USER_INFO));
        let userInfo = this.getCookies(types.USER_INFO);
        // if ( !!userInfo ) {
        //     return JSON.parse(userInfo);
        // } else {
            return userInfo;
        // }        
    },

    getUserNo: function() {
        return this.getCookies(types.USER_NO);
    },

    getUserNm: function() {
        return this.getCookies(types.USER_NM);
    },

    setChildren: function(children) {
        // console.log(typeof children + '/' + children);
        // if ( typeof children === 'array' ) {
        //     console.log('array');
        // } else if ( typeof children === 'object' ) {
        //     console.log('object');
        // }


        if ( !!children && children.length > 0 ) {
            if ( typeof children === 'object' ) {
                this.setCookies(types.CHILDREN, JSON.stringify(children));
            } else {
                this.setCookies(types.CHILDREN, children);
            }
        } else {
            this.setCookies(types.CHILDREN, '');
        }
    },

    getChildren: function() {
        // console.log(this.getCookies(types.CHILDREN));
        
        let children = this.getCookies(types.CHILDREN);
        // console.log(typeof children + '/' + children);
        if ( !!children ) {
            if ( typeof children === 'object' ) {
                return children;
            } else {
                return JSON.parse(children);
            }
        } else {
            return children;
        }
    },

    clearChildren: function() {
        this.clearCookies(types.CHILDREN);
    },

    setAutoLoginYn: function(yn) { 
        this.setCookies('AUTO_LOGIN_YN', yn);
    },

    getAutoLoginYn: function() {
        return this.getCookies('AUTO_LOGIN_YN');
    }
}