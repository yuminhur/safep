import * as types from '@/store/mutation-types';
import { useCookies } from 'vue3-cookies';

export const SessionUtil = {
	// Cookies
	clearCookies(key) {
		useCookies().cookies.remove(key);
	},

	setCookies(key, val) {
		useCookies().cookies.set(key, val, '1y', '/', '', true, 'None');
	},

	getCookies(key) {
		return useCookies().cookies.get(key);
	},

	// SessionStorage
	setStorageData(key, obj, useCache) {
		var expireTime = new Date();

		if (useCache === undefined || useCache != false) {
			expireTime.setMinutes(expireTime.getMinutes() + 240);

			obj['expireTime'] = expireTime.getTime();
		}

		window.sessionStorage.setItem(key, JSON.stringify(obj));
	},

	getStorageData(key, useCache) {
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

	removeStorageData(key) {
		window.sessionStorage.removeItem(key);
	},

	clearStorageData() {
		window.sessionStorage.clear();
	},

	// LocalStorage
	setLocalStorageData(key, obj, useCache) {
		var expireTime = new Date();

		if (useCache === undefined || useCache != false) {
			expireTime.setMinutes(expireTime.getMinutes() + 240);

			obj['expireTime'] = expireTime.getTime();
		}

		window.localStorage.setItem(key, JSON.stringify(obj));
	},

	getLocalStorageData(key, useCache) {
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

	removeLocalStorageData(key) {
		window.localStorage.removeItem(key);
	},

	clearLocalStorageData() {
		window.localStorage.clear();
	},

	setToken(token) {
		this.setStorageData(types.TOKN, { TOKN: token });
	},

	getToken() {
		const data = this.getStorageData(types.TOKN);
		if (data) {
			return data['TOKN'];
		} else {
			return '';
		}
	},

	clearToken() {
		this.removeStorageData(types.TOKN);
	},

	setUserInfo(userInfo) {
		this.setToken(userInfo.tokn);
		this.setStorageData(types.USER_INFO, userInfo);
	},

	getUserInfo() {
		return this.getStorageData(types.USER_INFO);
	},

	clearUserInfo() {
		this.removeStorageData(types.USER_INFO);
	},

	getUserId() {
		if (this.getUserInfo()) {
			return this.getUserInfo().userId;
		} else {
			return '';
		}
	},

	setMenuAuthList(menuAuthList) {
		this.setLocalStorageData('MENU_AUTH_LIST', {
			MENU_AUTH_LIST: menuAuthList,
		});
	},

	getMenuAuthList() {
		const data = this.getLocalStorageData('MENU_AUTH_LIST');
		if (data) {
			return data['MENU_AUTH_LIST'];
		} else {
			return '';
		}
	},

	clearMenuAuthList() {
		this.removeLocalStorageData('MENU_AUTH_LIST');
	},

	setSrvyTrgtList(srvyTrgtList) {
		this.setLocalStorageData('SRVY_TRGT_LIST', {
			SRVY_TRGT_LIST: srvyTrgtList,
		});
	},

	getSrvyTrgtList() {
		const data = this.getLocalStorageData('SRVY_TRGT_LIST');
		if (data) {
			return data['SRVY_TRGT_LIST'];
		} else {
			return '';
		}
	},

	clearSrvyTrgtList() {
		this.removeLocalStorageData('SRVY_TRGT_LIST');
	},
	changeSrvyPrcsStat(srvyDivCd) {
		let list = this.getSrvyTrgtList();
		// let srvyItem = _.find(list = (item) => item.srvyDivCd === srvyDivCd);
		let srvyItem = _.find(list, function (item) {
			return item.srvyDivCd === srvyDivCd;
		});
		// console.log(srvyItem);
		srvyItem.srvyPrcsStatCd = 'CPL';

		this.setSrvyTrgtList(list);
		// console.log(this.getSrvyTrgtList());
	},
};
