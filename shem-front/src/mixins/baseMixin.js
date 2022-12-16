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
			return (
				location.hostname === 'localhost' ||
				location.hostname === 'dev_she.dongkuk.com'
			);
		},
		isShowSafetyProposal() {
			const userInfo = SessionUtil.getUserInfo();
			return (
				this.isDev ||
				userInfo?.isSafetyEnvTeam ||
				userInfo?.userId === 'houngyeol.byeon'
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
		PLACES_2() {
			return [
				{
					parentCode: '0001',
					list: [{ name: '공통(직접기입)', code: '1' }],
				},
				{
					parentCode: '1300',
					list: [
						{ name: '120톤 제강_용해/LF', code: '2' },
						{ name: '120톤 제강_연주', code: '3' },
						{ name: '120톤제강_기계', code: '4' },
						{ name: '120톤제강_전기', code: '5' },
						{ name: '120톤제강_고철장', code: '6' },
						{ name: '100톤 제강_용해/LF', code: '7' },
						{ name: '100톤 제강_연주', code: '8' },
						{ name: '100톤 제강_기계', code: '9' },
						{ name: '100톤 제강_전기', code: '10' },
						{ name: '100톤 제강_고철장', code: '11' },
						{ name: '1호압연_중앙', code: '12' },
						{ name: '1호압연_정정', code: '13' },
						{ name: '1호압연_기계', code: '14' },
						{ name: '1호압연_전기', code: '15' },
						{ name: '2호압연_중앙', code: '16' },
						{ name: '2호압연_정정', code: '17' },
						{ name: '2호압연_기계', code: '18' },
						{ name: '2호압연_전기', code: '19' },
						{ name: 'R/S', code: '20' },
						{ name: '수처리/집진기', code: '21' },
						{ name: '산소공장', code: '22' },
						{ name: '시험실', code: '23' },
						{ name: '자재창고,야적/출하', code: '24' },
						{ name: '생산동,협력동,복지관', code: '25' },
						{ name: '슬라그덤핑장/처리장', code: '26' },
						{ name: '북항,배후부지', code: '27' },
					],
				},
				{
					parentCode: '1600',
					list: [
						{ name: 'S1CCL', code: '28' },
						{ name: '1EGL', code: '29' },
						{ name: '2CCL', code: '30' },
						{ name: '2CGL', code: '31' },
						{ name: '2EGL', code: '32' },
						{ name: '3CCL', code: '33' },
						{ name: '3CGL', code: '34' },
						{ name: '3ECL', code: '35' },
						{ name: '3EGL', code: '36' },
						{ name: '4CCL', code: '37' },
						{ name: '4CGL', code: '38' },
						{ name: '5CCL', code: '39' },
						{ name: '5CGL', code: '40' },
						{ name: '6CCL', code: '41' },
						{ name: '7CCL', code: '42' },
						{ name: '7CGL', code: '43' },
						{ name: '8CCL', code: '44' },
						{ name: '9CCL', code: '45' },
						{ name: 'CPL', code: '46' },
						{ name: 'PLTCM', code: '47' },
						{ name: 'S1 CCL', code: '48' },
						{ name: 'S1CCL', code: '49' },
						{ name: 'TM', code: '50' },
						{ name: '관리지원', code: '51' },
						{ name: '기계점검조', code: '52' },
						{ name: '냉연기계', code: '53' },
						{ name: '냉연전기', code: '54' },
						{ name: '동력조', code: '55' },
						{ name: '사무실', code: '56' },
						{ name: '시험조', code: '57' },
						{ name: '안전조', code: '58' },
						{ name: '영선조', code: '59' },
						{ name: '용융도금기계', code: '60' },
						{ name: '용융도금전기', code: '61' },
						{ name: '전기도금기계', code: '62' },
						{ name: '전기도금전기', code: '63' },
						{ name: '전기점검조', code: '64' },
						{ name: '칼라기계', code: '65' },
						{ name: '환경클린센터', code: '66' },
						{ name: '후공정', code: '67' },
						{ name: '더케이씨앤에스', code: '68' },
						{ name: '도경이에스', code: '69' },
						{ name: '동방아이앤디', code: '70' },
						{ name: '동주이엔지', code: '71' },
						{ name: '명성에프이', code: '72' },
						{ name: '부강로직스', code: '73' },
						{ name: '서훈', code: '74' },
						{ name: '성화에스씨', code: '75' },
						{ name: '시젝스', code: '76' },
						{ name: '에스엘이엠씨', code: '77' },
						{ name: '제이와이티', code: '78' },
						{ name: '청룡아이엔디', code: '79' },
						{ name: 'BSCC', code: '80' },
						{ name: '기타장소(직접기입)', code: '81' },
					],
				},
				{
					parentCode: '1500',
					list: [{ name: '공통(직접기입)', code: '82' }],
				},
				{
					parentCode: '1200',
					list: [
						{ name: '제강공장', code: '83' },
						{ name: '형강공장', code: '84' },
						{ name: '봉강공장', code: '85' },
						{ name: '1후판공장 (제품창고)', code: '86' },
						{ name: '2후판공장 (제품창고)', code: '87' },
						{ name: '사무동 (생산동, 협력동, 본관 등)', code: '88' },
						{ name: '154kV 변전소', code: '89' },
						{ name: '공장 외부', code: '90' },
						{ name: '기타장소(직접기입)', code: '91' },
					],
				},
				{
					parentCode: '1400',
					list: [
						{ name: '복지동', code: '92' },
						{ name: '기타장소(직접기입)', code: '93' },
					],
				},
				{
					parentCode: '1800',
					list: [
						{ name: '건축동', code: '94' },
						{ name: '방화문동', code: '95' },
						{ name: '기타장소(직접기입)', code: '96' },
					],
				},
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
			return axios.get(url, data);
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
