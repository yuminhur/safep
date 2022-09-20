import { useCookies } from 'vue3-cookies'
import * as types from '@/store/mutation-types'

export const SessionUtil = {

    // Cookies
    clearCookies : function(key) {
        useCookies().cookies.remove(key);
    },

    setCookies: function(key, val) {
        useCookies().cookies.set(key, val, '1y', '/', '', true, 'None');
    },

    getCookies: function(key) {
        return useCookies().cookies.get(key);
    },

    // SessionStorage
    setStorageData: function(key, obj, useCache){
        var expireTime = new Date();

        if (useCache === undefined || useCache != false) {
            expireTime.setMinutes(expireTime.getMinutes() + 240);

            obj['expireTime'] = expireTime.getTime();
        }

        window.sessionStorage.setItem(key, JSON.stringify(obj));
    },

    getStorageData: function(key, useCache) {
        var nowTime = new Date().getTime();
        var dataObj = JSON.parse(window.sessionStorage.getItem(key));

        if (dataObj == null) {
            return null;
        }

        if (useCache !== undefined && useCache == false) {
            return dataObj;
        } else {
            if (dataObj['expireTime'] != null && nowTime < dataObj['expireTime']) {
                return dataObj;
            } else {
                return null;
            }
        }
    },

    removeStorageData: function(key) {
        window.sessionStorage.removeItem(key);
    },
    
    clearStorageData: function() {
        window.sessionStorage.clear();
    },

    // LocalStorage
    setLocalStorageData: function(key, obj, useCache){
        var expireTime = new Date();

        if (useCache === undefined || useCache != false) {
            expireTime.setMinutes(expireTime.getMinutes() + 240);

            obj['expireTime'] = expireTime.getTime();
        }

        window.localStorage.setItem(key, JSON.stringify(obj));
    },

    getLocalStorageData: function(key, useCache) {
        var nowTime = new Date().getTime();
        var dataObj = JSON.parse(window.localStorage.getItem(key));

        if (dataObj == null) {
            return null;
        }

        if (useCache !== undefined && useCache == false) {
            return dataObj;
        } else {
            if (dataObj['expireTime'] != null && nowTime < dataObj['expireTime']) {
                return dataObj;
            } else {
                return null;
            }
        }
    },

    removeLocalStorageData: function(key) {
        window.localStorage.removeItem(key);
    },
    
    clearLocalStorageData: function() {
        window.localStorage.clear();
    },


    setToken: function(token) {
        this.setStorageData(types.TOKN, {'TOKN': token});
    },

    getToken: function() {
        const data = this.getStorageData(types.TOKN);
        if ( !!data ) {
            return data['TOKN']
        } else {
            return '';
        }
    },

    clearToken: function() {
        this.removeStorageData(types.TOKN);
    },

    setUserInfo: function(userInfo) {
        this.setToken(userInfo.tokn);
        this.setStorageData(types.USER_INFO, userInfo);
    },

    getUserInfo: function() {
        return this.getStorageData(types.USER_INFO);
    },

    clearUserInfo: function() {
        this.removeStorageData(types.USER_INFO);
    },
    
    getUserId: function() {
        if ( !!this.getUserInfo() ) {
            return this.getUserInfo().userId;
        } else {
            return '';
        }
        
    },

    setMenuAuthList: function(menuAuthList) {
        this.setLocalStorageData('MENU_AUTH_LIST', {'MENU_AUTH_LIST': menuAuthList})
    },

    getMenuAuthList: function() {
        const data = this.getLocalStorageData('MENU_AUTH_LIST');
        if ( !!data ) {
            return data['MENU_AUTH_LIST']
        } else {
            return '';
        }
    },

    clearMenuAuthList: function() {
        this.removeLocalStorageData('MENU_AUTH_LIST');
    },

    setSrvyTrgtList: function(srvyTrgtList) {
        this.setLocalStorageData('SRVY_TRGT_LIST', {'SRVY_TRGT_LIST': srvyTrgtList})
    },

    getSrvyTrgtList: function() {
        const data = this.getLocalStorageData('SRVY_TRGT_LIST');
        if ( !!data ) {
            return data['SRVY_TRGT_LIST']
        } else {
            return '';
        }
    },

    clearSrvyTrgtList: function() {
        this.removeLocalStorageData('SRVY_TRGT_LIST');
    },
    changeSrvyPrcsStat: function(srvyDivCd) {
        let list = this.getSrvyTrgtList();
        // let srvyItem = _.find(list = (item) => item.srvyDivCd === srvyDivCd);
        let srvyItem = _.find(list, function(item) {
            return item.srvyDivCd === srvyDivCd;
        });
        // console.log(srvyItem);
        srvyItem.srvyPrcsStatCd = 'CPL';

        this.setSrvyTrgtList(list);
        // console.log(this.getSrvyTrgtList());
    }
}