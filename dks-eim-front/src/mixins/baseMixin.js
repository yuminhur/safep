import { SessionUtil } from '@/utils/sessionUtil.js';
import { WebUtil } from '@/utils/webUtil.js';
import { DateUtil } from '@/utils/dateUtil.js';
import axios from '@/utils/axiosUtil.js';

// mixin 객체 생성
const baseMixin = {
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

			//지주사전환.sujeong
			companysCd: [
 				{ 'cdVal': "DKS", 'cdNm': "동국제강", 'sortOrd': "1"},
				{ 'cdVal': "DKW", 'cdNm': "동국씨엠", 'sortOrd': "2" },
				 
 			], 



		};
	},
	computed: {
		isDev() {
			return location.hostname !== 'she.dongkuk.com';
		},
		userId() {
			return this.$store.getters.userId;
		},
		userNm() {
			return this.$store.getters.userNm;
		},
		contextPath() {
			const base = process.env.BASE_URL;
			return base.substring(0, base.length - 1);
		},
		$layout() {
			return this.$route?.['meta']?.layout;
		},
		SELECT_OPTION() {
			return {
				DEFAULT_SELECT: {
					text: '-- 선택하세요 --',
					value: '',
				},
				DEFAULT_ALL: {
					text: '전체',
					value: 'ALL',
				},
				YN: [
					{
						codeCd: 'Y',
						codeNm: '예',
					},
					{
						codeCd: 'N',
						codeNm: '아니오',
					},
				],
				INDEX_DATA_TYPES: [
					{
						text: '텍스트',
						value: 'TXT',
					},
					{
						text: '숫자',
						value: 'NUM',
					},
					{
						text: '체크박스',
						value: 'CHK',
					},
					{
						text: '값 없음',
						value: 'NON',
					},
				],
			};
		},

		// isOpen() {
		//     if ( this.$store.getters.alertDialog ) {
		//         this.$refs.baseModal.open();
		//     }
		// },
	},
	mount() {},
	methods: {

		 
		getCompanysCdUserList(arrayObject) {
			if (Array.isArray(arrayObject)) {
				
				this.companysCd.forEach((o) => {
					arrayObject.push({
						cdVal: o.cdVal,
						cdNm: o.cdNm,
						sortOrd: o.sortOrd,
 					});
				});

			 
				 arrayObject.unshift({ cdVal: 'DKH', cdNm: '동국홀딩스' });								
			}
		},


		//지주사전환.sujeong
		getCompanysCdList(arrayObject) {
			if (Array.isArray(arrayObject)) {
				
				this.companysCd.forEach((o) => {
					arrayObject.push({
						cdVal: o.cdVal,
						cdNm: o.cdNm,
						sortOrd: o.sortOrd,
 					});
				});
				//arrayObject.unshift({ cdVal: 'ALL', cdNm: '전체' });								
			}
		},

		// 공통코드 조회
		async getCommonCodes(parentCodeId) {
			// let o = {};
			// if (typeof opts === 'object') {
			// 	o = opts;
			// } else {
			// 	o.parentCodeId = opts;
			// }
			// const options = {
			// 	defaultText: '-- 선택 --',
			// 	useDefault
			// 	...o,
			// };

			const p = {
				parentCodeId,
			};
			return this.doPostJson('/sys/code/getCodeList.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
						//
						// list.unshift({
						// 	codeCd: '',
						// 	codeNm: '-- 선택하세요 --',
						// });

						return list;
					} else {
						this.alert(response.data.rtnMsg);
						return null;
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
					return null;
				},
			);
		},
		// 공통코드 조회(public)
		async getPublicCommonCodes(parentCodeId) {
			const p = {
				parentCodeId,
			};
			return this.doPostJson('/sys/api/public/getCodeList.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
						return list;
					} else {
						this.alert(response.data.rtnMsg);
						return null;
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
					return null;
				},
			);
		},
		/* 공통 코드 리스트 구하기
		 *  parentCodeId       : 코드 그룹
		 *  arrayObject : 코드 리스트 넣을 리스트
		 */
		async getCmonCdList(parentCodeId, arrayObject, callback, allAddYn) {
			let params = {
				parentCodeId: parentCodeId,
			};
			await this.doPostJson('/cmon/code/searchCmonCdList.ss', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						var dataList = response.data.rtnData.result;
						if (Array.isArray(arrayObject)) {
							const dataCnt = dataList.length;
							let m = 0;

							for (m = 0; m < dataCnt; m++) {
								arrayObject.push({
									codeCd: dataList[m].codeCd,
									codeNm: dataList[m].codeNm,
									sortOrd: dataList[m].sortOrd,
								});
							}
						}
						if (typeof callback === 'function') {
							callback(dataList);
						}
						if (allAddYn === 'Y') {
							arrayObject.unshift({
								codeCd: '',
								codeNm: '전체',
							});
						}
					} else {
						return arrayObject;
					}
				},
			);
		},
		doPost(url, data) {
			return axios.post(this.contextPath + url, data);
		},
		doPostJson(url, data) {
			return axios.post(this.contextPath + url, JSON.stringify(data));
		},
		doGet(url, data) {
			return axios.get(this.contextPath + url, { params: data });
		},
		doPostForm(url, data) {
			return axios.post(url, data, {
				headers: {
					'Content-Type': 'multipart/form-data',
				},
			});
		},
		doDownExcel(url, data, fileNm) {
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
		alert(opt) {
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
				// console.log('내용을 넣어주세요.');
			}
		},
		confirm(opt) {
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
			//     this.$store.commit(types.CONFIRM_TITLE        , title);
			//     this.$store.commit(types.CONFIRM_CONTENT      , content);
			//     this.$store.commit(types.CONFIRM_YES_TEXT     , yesText);
			//     this.$store.commit(types.CONFIRM_NO_TEXT      , noText);
			//     this.$store.commit(types.CONFIRM_YES_VISIBLE  , yesVisible);
			//     this.$store.commit(types.CONFIRM_NO_VISIBLE   , noVisible);
			//     this.$store.commit(types.CONFIRM_YES_CALLBACK , yesCallback);
			//     this.$store.commit(types.CONFIRM_NO_CALLBACK  , noCallback);
			//     this.$store.commit(types.CONFIRM_DIALOG       , true);

			// } else {
			//     console.log('내용을 넣어주세요.');
			// }
		},
		openWindowPopup(url) {
			if (WebUtil.isNull(url)) {
				this.alert('경로가 없습니다.');
			} else {
				window.open(url);
			}
		},
		formatDate(val) {
			return DateUtil.getFormatDate(val);
		},
		formatTime(val) {
			return DateUtil.getFormatTime(val);
		},
		formatDateTime(val) {
			return DateUtil.getFormatDateTime(val);
		},
		getSessionOrgId() {
			return SessionUtil.getUserInfo().orgId;
		},

		getComOrgId() {
			let url = window.location.href;
			this.alert(url)
			let comOrgId = '';
			if (url.includes("dksEsgDataSheet") || url.includes("steel") || url.includes("localhost")) {
				comOrgId = 'DKS'
			} else if (url.includes("dkwEsgDataSheet") || url.includes("cm")){
				comOrgId = 'DKW'
			} else {
				comOrgId = 'DKH'
			}
			return comOrgId;
		},

		goEISDashboard() {

 			let url = "";
			let comOrgId = this.getComOrgId()
			//? id = mommoo
		
 			if (comOrgId != '' || comOrgId != null) {
				url = '?comOrgId=' + comOrgId
			} else {
				this.alert(1)
			}	
		 
			if (this.isDev) {
				location.href = 'http://172.31.5.148/DirectESG'+url;
			} else {
				location.href = 'http://eis.dongkuk.com/DirectESG'+url;
			}
		},
	},
};

export default baseMixin;
