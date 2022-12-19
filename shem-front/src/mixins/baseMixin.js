// import * as types from '@/store/mutation-types'
import { SessionUtil } from '@/utils/sessionUtil.js';
import { WebUtil } from '@/utils/webUtil.js';
import { DateUtil, YEAR_FORMAT } from '@/utils/dateUtil.js';
import axios from '@/utils/axiosUtil.js';
import moment from 'moment';

// mixin 객체 생성
const baseMixin = {
	computed: {
		isDev() {
			return location.hostname !== 'she.dongkuk.com';
		},
		isShowSafetyProposal() {
			const userInfo = SessionUtil.getUserInfo();
			return (
				this.isDev ||
				userInfo?.isSafetyEnvTeam ||
				userInfo?.userId === 'houngyeol.byeon' ||
				userInfo?.orgId === 'UNC50008229' || // IRIS팀
				userInfo?.orgId === 'UNCP50008229' // IRIS팀(협)
			);
		},
		PRPS_STEPS() {
			return [
				{ name: '신고', code: '10' },
				{ name: '접수', code: '20' },
				{ name: '조치', code: '30' },
				{ name: '완료', code: '40' },
			];
		},
		PRPS_TYPES() {
			return [
				{ name: '안전', code: '10' },
				{ name: '보건', code: '20' },
				{ name: '소방', code: '30' },
				{ name: '환경', code: '40' },
			];
		},
		PLACES_1() {
			return [
				{ name: '본사', code: '0001' },
				{ name: '인천공장', code: '1300' },
				{ name: '부산공장', code: '1600' },
				{ name: '당진공장', code: '1500' },
				{ name: '포항공장', code: '1200' },
				{ name: '신평공장', code: '1400' },
				{ name: '도성센터', code: '1800' },
			];
		},
	},
	data() {
		return {
			IMAGE_URL:
				'https://band.dongkuk.com/service/getProfileImage.action?socialPerId=',
			paging: {
				paging: 'Y',
				rowCount: 20,
				currentPageNo: 0,
				rowsPerPageOptions: [20, 50, 100],
				noData: '조회된 데이터가 없습니다',
			},
		};
	},
	methods: {
		getDateFormat(date) {
			return moment(date).format('YYYY-MM-DD');
		},
		getDateFormat2(date) {
			return moment(date).format('YYYYMMDD');
		},
		/* 년수 리스트 구하기
		 *  curYr : 구하는 년도 수
		 */
		getCurYrList: function (curYr, arrayObject) {
			if (
				curYr > 0 &&
				curYr != '' &&
				arrayObject != null &&
				Array.isArray(arrayObject)
			) {
				arrayObject.push({ cdVal: '', cdNm: '최근 5년' });
				curYr = curYr * -1;
				for (let i = 0; i > curYr; i--) {
					arrayObject.push({
						cdVal: moment().add(i, 'years').format(YEAR_FORMAT),
						cdNm: moment().add(i, 'years').format(YEAR_FORMAT) + '년',
					});
				}
			} else return arrayObject;
		},
		/* 설문명 리스트 구하기
		 *  srvyDivCd   : 설문구분코드
		 *  arrayObject : 코드 리스트 넣을 리스트
		 */
		getSrvyNmList: function (srvyEnfcYy, srvyDivCd, callback) {
			let params = {
				srvyEnfcYy: srvyEnfcYy,
				srvyDivCd: srvyDivCd,
			};

			this.doPost('/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						callback(response.data.rtnData.srvyNmList);
					}
				},
			);
		},
		/* 공통 코드 리스트 구하기
		 *  cdGrp       : 코드 그룹
		 *  arrayObject : 코드 리스트 넣을 리스트
		 */
		async getCmonCdList(cdGrp, arrayObject, callback, allAddYn) {
			let params = {
				cdGrp: cdGrp,
			};
			await this.doPost('/cmon/code/searchCmonCdList.sm', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						const dataList = response.data.rtnData.result;
						if (Array.isArray(arrayObject)) {
							dataList.forEach((o) => {
								arrayObject.push({
									cdVal: o.cdVal,
									cdNm: o.cdNm,
									sortOrd: o.sortOrd,
									filtVal1: o.filtVal1,
								});
							});
						}
						if (typeof callback === 'function') {
							callback(dataList);
						}
						if (allAddYn === 'Y') {
							arrayObject.unshift({ cdVal: '', cdNm: '전체' });
						} else if (allAddYn === 'ALL') {
							arrayObject.unshift({ cdVal: 'ALL', cdNm: '전체' });
						}
					} else {
						return arrayObject;
					}
				},
			);
		},
		doPost: function (url, data) {
			return axios.post(url, data);
		},
		doGet: function (url, data) {
			return axios.get(url, { params: data });
		},
		doPostForm: function (url, data) {
			return axios.postForm(url, data, {
				headers: {
					'Content-Type': 'multipart/form-data',
				},
			});
		},
		doDownExcel: function (url, data, fileNm) {
			if (WebUtil.isNull(fileNm)) {
				alert('파일명이 없습니다.');
				return;
			} else {
				if (fileNm.endsWith('xlsx')) {
					const temp = fileNm.split('.');
					fileNm = temp[0] + '.' + 'xls';
				}
			}
			axios
				.post(url, data, {
					responseType: 'blob',
				})
				.then((response) => {
					let blob;
					window.BlobBuilder =
						window.BlobBuilder ||
						window.WebKitBlobBuilder ||
						window.MozBlobBuilder ||
						window.MSBlobBuilder;
					if (window.BlobBuilder) {
						let bb = new BlobBuilder();
						bb.append(response.data);
						blob = bb.getBlob('application/octet-stream');
						window.navigator.msSaveBlob(blob, fileNm);
					} else {
						blob = new Blob([response.data], {
							type: 'application/octet-stream',
						});
						let link = document.createElement('a');
						link.href = window.URL.createObjectURL(blob);
						link.download = fileNm;
						link.click();
					}
				});
		},
		alert: function (opt) {
			let title = '알림';
			let content = '';

			if (WebUtil.isNotNull(opt)) {
				if (typeof opt === 'object') {
					if (WebUtil.isNotNull(opt.title)) {
						title = opt.title;
					}

					if (WebUtil.isNotNull(opt.content)) {
						content = opt.content;
					}
				} else {
					content = opt;
				}
			}

			if (WebUtil.isNotNull(content)) {
				WebUtil.alert(content, title);
			} else {
				console.log('내용을 넣어주세요.');
			}
		},
		confirm: function (opt) {
			let title = '확인창';
			let content = '';
			let yesText = '확인';
			let noText = '취소';
			let yesVisible = true;
			let noVisible = true;
			let yesCallback = null;
			let noCallback = null;

			if (WebUtil.isNotNull(opt)) {
				if (typeof opt === 'object') {
					if (WebUtil.isNotNull(opt.title)) {
						title = opt.title;
					}

					if (WebUtil.isNotNull(opt.content)) {
						content = opt.content;
					}
				} else {
					content = opt;
				}

				if (opt.btn) {
					if (WebUtil.isNotNull(opt.btn.yes)) {
						yesText = WebUtil.nvl(opt.btn.yes, yesText);
					}
					if (WebUtil.isNotNull(opt.btn.no)) {
						noText = WebUtil.nvl(opt.btn.no, noText);
					}
				}

				if (opt.visible) {
					if (WebUtil.isNotNull(opt.visible.yes)) {
						yesVisible = WebUtil.nvl(opt.visible.yes, yesVisible);
					}
					if (WebUtil.isNotNull(opt.visible.no)) {
						noVisible = WebUtil.nvl(opt.visible.no, noVisible);
					}
				}

				if (opt.callback) {
					if (WebUtil.isNotNull(opt.callback.yes)) {
						yesCallback = opt.callback.yes;
					}

					if (WebUtil.isNotNull(opt.callback.no)) {
						noCallback = opt.callback.no;
					}
				}
			}

			if (confirm(content)) {
				if (yesCallback) {
					yesCallback();
				}
				return true;
			} else {
				if (noCallback) {
					noCallback();
				}
				return false;
			}

			// let res;
			// if ( WebUtil.isNotNull(content) ) {
			//     $this.$store.commit(types.CONFIRM_TITLE        , title);
			//     $this.$store.commit(types.CONFIRM_CONTENT      , content);
			//     $this.$store.commit(types.CONFIRM_YES_TEXT     , yesText);
			//     $this.$store.commit(types.CONFIRM_NO_TEXT      , noText);
			//     $this.$store.commit(types.CONFIRM_YES_VISIBLE  , yesVisible);
			//     $this.$store.commit(types.CONFIRM_NO_VISIBLE   , noVisible);
			//     $this.$store.commit(types.CONFIRM_YES_CALLBACK , yesCallback);
			//     $this.$store.commit(types.CONFIRM_NO_CALLBACK  , noCallback);
			//     $this.$store.commit(types.CONFIRM_DIALOG       , true);

			// } else {
			//     console.log('내용을 넣어주세요.');
			// }
		},
		openWindowPopup: function (url) {
			if (WebUtil.isNull(url)) {
				this.alert('경로가 없습니다.');
			} else {
				window.open(url);
			}
		},
		formatDate: function (val) {
			return DateUtil.getFormatDate(val);
		},
		formatTime: function (val) {
			return DateUtil.getFormatTime(val);
		},
		formatDateTime: function (val) {
			return DateUtil.getFormatDateTime(val);
		},
		getSessionOrgId: function () {
			return SessionUtil.getUserInfo().orgId;
		},
	},
	beforeCreate: function () {
		// console.log(":::::::: mixin beforeCreate ::::::::");
		// 로그인 사용자 정보 쿠키로부터 얻기
	},
	created: function () {
		//console.log(":::::::: mixin created ::::::::");
	},
	beforeMount: function () {
		// console.log(":::::::: mixin beforeMount ::::::::");
		// this.setMainMenu();
		// this.hideChildren();
	},
	mounted: function () {
		//console.log(":::::::: mixin mounted ::::::::");
	},
	beforeUpdate: function () {
		//console.log(":::::::: mixin beforeUpdate ::::::::");
	},
	updated: function () {
		//console.log(":::::::: mixin updated ::::::::");
	},
	beforeDestroy: function () {
		// console.log(":::::::: mixin beforeDestroy ::::::::");
		// this.setMainMenu();
		// this.hideChildren();
	},
	destroyed: function () {
		//console.log(":::::::: mixin destroyed ::::::::");
	},
};

export default baseMixin;
