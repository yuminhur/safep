<script>
/**
 * 관리자 > ESG 지표관리 > 인덱스별 데이터 관리
 */

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';
import InputNumber from 'primevue/inputnumber';
import PButton from 'primevue/button';
import FileUpload from 'primevue/fileupload';
import PDialog from 'primevue/dialog';
import Badge from 'primevue/badge';

import ExcelJS from 'exceljs';
import { SessionUtil } from '@/utils/sessionUtil';

export default {
	components: {
		InputText,
		InputNumber,
		Dropdown,
		DataTable,
		Column,
		Checkbox,
		PButton,
		FileUpload,
		PDialog,
		Badge,
	},
	data() {
		return {
			monthBasicDataList: [],
			yearList: [],
			categories: [],
			categorySeq: null,
			keyIssues: [],
			filteredKeyIssues: [],
			keyIssueSeq: null,

			indexList: [],
			noDataBase: '',

			// 결재 예정 목록
			approvalList: [],
			approvalIndexSeqs: null,
			approvalNewIndexSeqs: null,

			//sap 연동리스트
			sapList: [],
			sapListIndexId: [],
			sapListIndexValue: [],

			checkSapList: [],

			matchSapList: [],

			ui: {
				isOpenApprovalPopup: false,
				isOpenSapInfoPopup: false,
				isOpenMonthDataPopup: false,
				isOpenApprovalMonthPopup: false,

				isOpenUploadPopup: false,
				isOpenCalculatePopup: false,

				isOpenExportFormFilePopup: false,

				isOpenDataCheckPopup: false,

				isOpenChkIndexListPopup: false
			},

			//지주사전환.sujeong
			codes: {
				companysCdList: [], //지주사
			},
			params: {
				comOrgId: '',
				registType: '',
			},

			//지주사전환.sujeong
			companysCd: [
 				{ 'cdVal': "DKS", 'cdNm': "동국제강", 'sortOrd': "1"},
				{ 'cdVal': "DKW", 'cdNm': "동국씨엠", 'sortOrd': "2" }
				
			], 

			monthDataPopupRow: null,
			monthDataList: [],

			//sujeong.등록방식
			registerTypeList: [
				{ 'cdVal': "Y", 'cdNm': "연도별", 'sortOrd': "1" },
				{ 'cdVal': "M", 'cdNm': "월별", 'sortOrd': "2" }
			],

			// 월별 결재 예정 목록.sujeong
			approvalMonthList: [],
			approvalMonthIndexSeqs: null,
			approvalMonthNewIndexSeqs: null,

			approval: false,

 			agencyNameList: [
				{'cdVal': "K", 'cdNm': "KCGS"},
				{'cdVal': "S", 'cdNm': "서스틴베스트"},
				 
			], 

			factoryList: [
				{ 'cdVal': "0", 'cdNm': "전체" },
				{ 'cdVal': "1", 'cdNm': "본사" },
				{ 'cdVal': "2", 'cdNm': "인천" },
				{ 'cdVal': "3", 'cdNm': "포항" },
				{ 'cdVal': "4", 'cdNm': "당진" },
			],

 			factorySeq : null,
			//agencyNameList : [],
			factoryFormSeq: null,
			keyIssueFormSeq: null,
			categoryFormSeq: null,
			registerFormSeq : null,
			registerList: [
				{ 'cdVal': "Y", 'cdNm': "연도별"},
				{ 'cdVal': "M", 'cdNm': "월별"}
			],
 


			exportFormCheck: null,

			formFileSeq: null,
			formFileNm: null,


			calculateList: [],
			singleDataList: [],

			calculationYear: null,

			divideList: null,
			yearForm: null,



			beforeDataList: [],
			afterDataList: [],
			saveUploadYear: null,
			saveSeqList: [],
 			uploadChkYn: 'N',

			dataTypeFormValue: null,

			//20%차이 리스트 
			chkIndexList : [],


		};
	},
	computed: {
		years() {
			return this.yearList.map((o) => o.year);
		},
		modifiedIndexList() {
 			return this.indexList.filter((o) => 'CUD'.includes(o.crud));
		},
		roleCd() {
			return this.$store.getters.roleCd;
		},
		isSysRole() {
			return this.roleCd === 'SYS';
		},

		isOperRole() {
			return this.roleCd === 'OPER';
		},
		isTeamRole() {
			return this.roleCd === 'TEAM'|| this.roleCd === 'OPER';
		},

		//지주사전환.sujeong
		userInfo() {
			return SessionUtil.getUserInfo();
		},

		isMoniter() {
 			return this.roleCd === 'MONITOR';
		},

		//월별데이터저장.sujeong
		modifiedMonthDataList() {
			return this.monthBasicDataList.filter((o) => 'CUD'.includes(o.crud));
		},

		keyIssueNm() {
			return this.keyIssues.find((o) => o.keyIssueSeq === this.keyIssueSeq)
				.keyIssueNm;
		},

		categoryNm() {
			return this.categories.find((o) => o.categorySeq === this.categorySeq)
				.categoryNm;
		},
	},
	watch: {
		/*categorySeq(seq) {
			this.filteredKeyIssues = this.keyIssues.filter(
				(o) => o.categorySeq === seq,
			);
			this.keyIssueSeq = this.filteredKeyIssues[0].value;
		},*/
		keyIssueSeq() {
 			this.getList();
 
		},

	 


	},
	mounted() {
		//지주사전환.sujeong
		 this.initCodesList();
		this.init();
		this.saveMonthBasicDataList(); 
	},
	methods: {

		//업로드 데이터 저장 여부
		changeUploadChkYn() {
 			this.uploadChkYn = 'Y';
		},

		//sujeong.등록방식
		selectRegistType(row) {
			let registerType = row.registerType;
 			if (registerType == 'M') {
				row.dataType = 'NON'
 				document.getElementById('monthDataRegistBtn').disabled = false;
				document.getElementById('dataTypeDropdown').disabled = false;
				 
			} else {
				row.dataType = 'NUM'
				document.getElementById('monthDataRegistBtn').disabled = true;
				document.getElementById('dataTypeDropdown').disabled = true;
			}
			 
		},

		//월별 데이터 넣기.sujeong
		saveMonthBasicDataList() {
			for (var i = 0; i < 12; i++){
				this.monthBasicDataList.push({
					yer: i+1,
					header: (i+1) +'월',
					field: 'data_' + (i + 1),
					index: i,
					  
				});
			}
 		},

		//지주사전환.sujeong
		initCodesList() {
			let $this = this;
			$this.getCompanysCdList($this.codes.companysCdList);
		},

		//지주사전환.sujeong
		selectComOrgId() {
			let $this = this;
 			//카테고리 가져오기
			this.getCategories();			 
			//키이슈 가져오기
			this.getKeyIssues(); 
		},

		// 키 이슈 목록 조회
		async getKeyIssues() {
  
			//지주사관리.sujeong
			let comOrgId = '';

			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else if (this.params.comOrgId == 'DKS' && this.userInfo.comOrgId == 'DKW') {
				comOrgId = this.userInfo.comOrgId;

			} else {
				comOrgId = this.params.comOrgId;
			}


			let categorySeq = null;

 			if (this.ui.isOpenExportFormFilePopup) {
				categorySeq = this.categoryFormSeq
			} else {
				categorySeq = this.categorySeq
			}

			const p = {
				categorySeq: categorySeq,
				useYn: 'Y',
				delYn: 'N',
				//지주사분리.sujeong
				comOrgId: comOrgId,
			};
			await this.doPostJson('/esg/getKeyIssues.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
						//this.keyIssues = list;
						//this.keyIssueSeq = list[0].keyIssueSeq;

						if (list.length > 0) {
							const tempArr = [],
							keyIssues = [];

							let chkCategorySeq = '';

							 
							list.forEach((o, index) => {
							 
								if (index == 0) {
									keyIssues.push({
										categorySeq: 0,
										keyIssueSeq: 0,
										keyIssueNm: "전체 보기",
									});
								}
								if (!tempArr.includes(o.keyIssueSeq)) {
									keyIssues.push({
										categorySeq: o.categorySeq,
										keyIssueSeq: o.keyIssueSeq,
										keyIssueNm: o.keyIssueNm,
									});
								}

							})
							this.keyIssues = keyIssues;
							this.keyIssueSeq = keyIssues[0].keyIssueSeq;

 						} else {
							alert("등록된 키 이슈가 존재하지 않습니다. 키 이슈를 등록해주세요.");

							this.categorySeq = this.categories[0].categorySeq;
							this.getKeyIssues();
						}
				 
	 
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 카테고리 목록 조회
		async getCategories() {

			//지주사관리.sujeong
			let comOrgId = '';

			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else if (this.params.comOrgId == 'DKS' && this.userInfo.comOrgId == 'DKW') {  
				comOrgId = this.userInfo.comOrgId;

			} else{
				comOrgId = this.params.comOrgId;
			}

			const p = {
				useYn: 'Y',
				delYn: 'N',
				//지주사분리.sujeong
				comOrgId: comOrgId,
			};

  			await this.doPostJson('/esg/getCategories.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
						//this.categories = list;
						this.categories = [];
						if (this.params.comOrgId == "ALL") {
							this.categories.push({ categorySeq: 0, categoryNm: '전체' });

							list.forEach((o) => {
								this.categories.push({
									categorySeq: o.categorySeq,
									categoryNm: o.categoryNm,
								});
							});

							this.categorySeq = this.categories[0].categorySeq;
						 
						} else {
							this.categories = list;
							this.categorySeq = list[0].categorySeq;
							
						}

 
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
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
			}

			this.params.comOrgId= this.codes.companysCdList[0].cdVal;
  
		},

		async saveSapData() {
			if (this.sapList == '') {
				this.alert('데이터를 조회해주세요.');
				return false;
			}
		 
			if (
				!this.confirm(
					'* 기존데이터는 삭제됨으로 참고드립니다.\n* 결재 상신된 건이 있을시 결재 완료후 해당 결재 상신된 데이터로 변경됩니다.',
				)
			) {
				return false;
			}
			//console.log('sapList=' + JSON.stringify(this.sapList));
 			await this.doPostJson(
				'/esg/api/public/saveSapDataList.eim',
				this.sapList,
			).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.matchSapList = [];

						for (var i = 0; i < this.sapList.length; i++) {
							this.matchSapList.push(this.sapList[i]);
						}
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},

		// 카테고리 목록 조회
		async getIndexandHrinfo(indexId) {
			let indexList;

			//지주사관리.sujeong
 			const params = {
				comOrgId: this.userInfo.comOrgId,
			};

			await this.doPostJson('/esg/api/public/getHrdIndexList.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						indexList = response.data.rtnData.indexList; 
 						indexList.forEach((row) => {
							if (row.indexSeq == indexId) {
								console.log('row=' + JSON.stringify(row));
								console.log('indexSeq=' + row.indexSeq);
								console.log('categoryNm=' + row.categoryNm);
							}
						});
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
			return indexList;
		},

		getSaphrinfo() {
			this.getSapInfo($('[name=saphryear]').val());
		},

		//연도별 sap 지표
		async getSapInfo(year) {
			this.sapList = [];
			this.matchSapList = [];

			var checkYear = year;

			const list = await this.getDataSheetInfo();

			var years = year + '1231';
			var comOrgId = this.userInfo.comOrgId;

			const data = {
				years: years,
				comOrgId: comOrgId,
			};


			await this.doPostJson('/esg/getSapinfoData.eim', data).then(
				(response) => {
					const list = response.data;
					this.sapList = list;

					for (var i = 0; i < this.checkSapList.length; i++) {
						var indexCheckId = this.checkSapList[i].indexId;

						for (var j = 0; j < this.sapList.length; j++) {
							var indexId = this.sapList[j].INDEX_ID;

							if (indexCheckId == indexId) {
								var data_year = 'data_' + checkYear;

								this.checkSapList[i].indexValue =
								this.checkSapList[i][data_year];

								this.checkSapList[i].indexValue = this.checkSapList[i][data_year];


								this.sapList[j].categoryNm = this.checkSapList[i].categoryNm;
								this.sapList[j].keyIssueNm = this.checkSapList[i].keyIssueNm;
								this.sapList[j].indexNm = this.checkSapList[i].indexNm;

								this.sapList[j].num = j + 1;
								this.sapList[j].indexSeq = this.checkSapList[i].indexSeq;

								this.sapList[j].indexValue = this.sapList[j].INDEX_VALUE;
								this.sapList[j].year = checkYear;

								this.sapList[j].userId = this.userId;
								this.checkSapList[i].num = j + 1;
								this.matchSapList.push(this.checkSapList[i]);
							}
						}

						this.matchSapList.sort(function (a, b) {
							return a.num < b.num ? -1 : a.num > b.num ? 1 : 0;
						});
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},

		async init() { 

  			//await Promise.all([this.getYears(), this.getInitData()]);
			await Promise.all([this.getYears()]);
			
			//카테고리 가져오기
			this.getCategories();
			// 키 이슈 목록 조회
			this.getKeyIssues();

			///초기 공장셋팅 본사
			this.factorySeq = this.factoryList[0].cdVal
			///초기 등록방식 셋팅 년도별
			/*this.factoryFormSeq = this.factoryList[0].cdVal
			this.registerFormSeq = this.registerList[0].cdVal
 			this.yearForm = this.yearList[0].year*/


		},
		// 목록 조회
		async getList() {
			await this.getIndexList();
			await Promise.all([this.getFiles(), this.getIndexYears()]);
		},
		// 카테고리 변경 시
		onChangeCategory(event) {
		 
 			const val = event.value;
			const isModified = this.indexList.some((o) => o.crud !== 'R');
			if (isModified) {
				const b = this.confirm(
					'다른 카테고리를 선택하면 수정 사항이 사라집니다.\n진행하시겠습니까?',
				);
				if (!b) {
					return;
				}
			}
			this.categorySeq = val;
			this.getKeyIssues();
			this.getList();

			
		},

		onChangeFactory(event) {
			this.factorySeq = event.value;
			this.getList();
		},

		// 키 이슈 변경 시
		onChangeKeyIssue(event) {
			const val = event.value;
			const isModified = this.indexList.some((o) => o.crud !== 'R');
			if (isModified) {
				const b = this.confirm(
					'다른 키 이슈를 선택하면 수정 사항이 사라집니다.\n진행하시겠습니까?',
				);
				if (!b) {
					return;
				}
			}
			this.keyIssueSeq = val;
 
		},
		// 연도 정보 조회
		async getYears() {

			const userInfo = SessionUtil.getUserInfo();

			let comOrgId = '';


			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else if (this.params.comOrgId == 'DKS' && this.userInfo.comOrgId == 'DKW') {
				comOrgId = this.userInfo.comOrgId;
			} else {
				comOrgId = this.params.comOrgId;
			}
 
			const params = {
				useYn: 'Y',
				//지주사분리.sujeong
				comOrgId: comOrgId,

			}
 			let approvalYearList = [];
			await this.doPostJson('/esg/getYears.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							if (this.approval) {

 								this.approvalYearList = list.map((o) => ({
									year: o.year,
									header: o.year,
									field: 'data_' + o.year,
									crud: 'R'
								}));
							} else {
								this.yearList = list.map((o) => ({
									year: o.year,
									header: o.year,
									field: 'data_' + o.year,
									crud: 'R'
								}));
								
							}
							 
						}					 
						if (this.approval) {
							return this.approvalYearList;
						} 
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
	 
		async checkCategories() {

			 const params = {
				useYn: 'Y',
				delYn: 'N',
 				orgId: this.userInfo.orgId,
			 };

 
 			await this.doPostJson('/esg/checkCategories.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						let list = response.data.rtnData.list;
 						  
						const tempArr = [],
						tempArr2 = [],
						categories = [],
						keyIssues = [];

						let chkCategorySeq = '';
						list.forEach((o) => {
							if (!tempArr.includes(o.categorySeq)) {
								if (chkCategorySeq == '') {
									categories.push({
										categoryNm: o.categoryNm,
										categorySeq: o.categorySeq,

										keyIssueSeq: o.keyIssueSeq,
									});
								} else {
									if (chkCategorySeq != o.categorySeq) {
										categories.push({
											categoryNm: o.categoryNm,
											categorySeq: o.categorySeq,
											keyIssueSeq: o.keyIssueSeq,
										});
									}
								}
								chkCategorySeq = o.categorySeq
							}

						});

						this.categories = categories;

						if (this.categorySeq == '') {
							this.categorySeq = categories[0].categorySeq;
						}
						 		 
 					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);		 
 		},
		async checkKeyIssues() {
 			const params = {
				useYn: 'Y',
				delYn: 'N',
				orgId: this.userInfo.orgId,
				categorySeq: this.categorySeq,
			};
   			await this.doPostJson('/esg/checkKeyIssues.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						let list = response.data.rtnData.list;
						//this.checkCategoriesForTeam = list;
						let keyIssues = [];
						list.forEach((o) => {
							keyIssues.push({
								categorySeq: o.categorySeq,
								keyIssueSeq: o.keyIssueSeq,
								keyIssueNm: o.keyIssueNm,
							});			 
 						}); 
						this.keyIssues = keyIssues

						if (this.keyIssueSeq == '') {
								this.keyIssueSeq = keyIssues[0].keyIssueSeq;
						} 
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},

		// 인덱스 목록 조회
		async getIndexList() {
 
			if (this.userInfo.roleCd == 'TEAM') {
				await this.checkCategories();   
				await this.checkKeyIssues();
			}
 
			const userInfo = SessionUtil.getUserInfo();

			//지주사관리.sujeong
			let comOrgId = '';

 			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else if (this.params.comOrgId == 'DKS' && this.userInfo.comOrgId == 'DKW') {
				comOrgId = this.userInfo.comOrgId;
			} else {
				comOrgId = this.params.comOrgId;
			}
			
			if (userInfo.roleCd =='OPER') {
				userInfo.orgId = '';
			}

			if (this.factorySeq == null) {
				this.factorySeq = 0;
			}
 		 
 			const p = {
				categorySeq: this.categorySeq,
				keyIssueSeq: this.keyIssueSeq,
				useYn: 'Y',
				delYn: 'N',
				roleCd: userInfo.roleCd,
				orgId: userInfo.orgId,
				//지주사분리.sujeong
				comOrgId: comOrgId,
				factorySeq: this.factorySeq,
			};
 			 
			await this.doPostJson('/esg/getIndexList.eim', p).then(
				(response) => {
					this.noDataBase = '';
 					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							let list = response.data.rtnData.list;
 						 

							list.forEach((item) => {
								item.crud = 'R';
								item.userId = this.userId;

								//등록 방식.sujeong
								//item.registType = 'Y';
								if (item.registerType == 'M') {
									item.dataType = 'NON'
								}

								 
								if (item.agencyList != null) {
									const arr = item.agencyList.split(',');
									item.agencyList = arr;
								} 
  							});
							this.indexList = list;
 						 
						} else {
 							this.indexList = [];
							this.noDataBase = '조회된 데이터가 없습니다.';
						}
					} else {
						this.alert(response.data.rtnMsg);
					}

 				},
				(error) => { 
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 첨부파일 조회
		async getFiles() {
			const p = {
				fileGroupCodeCd: 'ESG_INDEX',
				fileGroupKeys: this.indexList.map((o) => o.indexSeq),
				useYn: 'Y',
				delYn: 'N',
			};
			await this.doPostJson('/common/getFiles.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const files = response.data.rtnData.list;
						this.indexList.forEach((item) => {
							item.fileCrud = 'R';
							const file = files.find(
								(o) => Number(o.fileGroupKey) === item.indexSeq,
							);
							item.fileSeq = file?.fileSeq ?? null;
							item.fileNm = file?.originalFileNm ?? null;
						});
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 연도별 데이터 조회
		async getIndexYears() {
			const p = {
				indexSeqs: this.indexList.map((o) => o.indexSeq),
				years: this.years,
			};
 
			await this.doPostJson('/esg/getIndexYears.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
 
						this.indexList.forEach((o) => {
							this.yearList.forEach((year) => {
								const data = list.find(
									(iy) => iy.indexSeq === o.indexSeq && iy.year === year.year,
								);
								let val = null;
								switch (o.dataType) {
									case 'TXT':
										val = data?.dataText ?? '';
										break;
									case 'NUM':
										val = data?.dataText != null ? Number(data.dataText) : null;
										break;
									case 'CHK':
										val = data?.dataText ?? 'N';
										break;
									case 'NON':
										val = null;
										break;
								}
								o[year.field] = val;
							});
						});
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 저장
		async saveIndexData() {
 

 			if (!this.modifiedIndexList.length) {
				this.alert('수정된 항목이 없습니다.');
				return;
			}

			//평가기관 배열을 문자형으로 변환
			for (var i = 0; i < this.modifiedIndexList.length; i++){
				const str1 = this.modifiedIndexList[i].agencyList.join();
				this.modifiedIndexList[i].agencyList = str1;
			}
		
			const param = {
				list: this.modifiedIndexList,
				years: this.years,
			};
 

			await this.doPostJson('/esg/saveIndexData.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getList();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},

		//월별 데이터 저장.sujeong
		async saveMonthData() {
 
			let modifiedMonthDataList = [];

 			for (var i = 0; i < this.yearList.length; i++){

					if (i == 0) {
						let modifiedDataText = this.yearList[i].monthDataList[0].dataText;
						this.years.dataText = this.yearList[i].monthDataList[0].dataText;
					}
		 
				if (this.yearList[i].crud == 'U') {

					modifiedMonthDataList.push({
						userId: this.userId,
						registerType: this.monthDataPopupRow.registerType,
						categorySeq: this.monthDataPopupRow.categorySeq,
						keyIssueSeq: this.monthDataPopupRow.keyIssueSeq,
						indexSeq: this.monthDataPopupRow.indexSeq,
						year: this.yearList[i].year,
						field: this.yearList[i].field,
						dataType: this.yearList[i].dataType, 
						crud: this.yearList[i].crud,
						monthDataList: [this.yearList[i].monthDataList[0].dataText, this.yearList[i].monthDataList[1].dataText,
							this.yearList[i].monthDataList[2].dataText, this.yearList[i].monthDataList[3].dataText, this.yearList[i].monthDataList[4].dataText,
							this.yearList[i].monthDataList[5].dataText, this.yearList[i].monthDataList[6].dataText, this.yearList[i].monthDataList[7].dataText,
							this.yearList[i].monthDataList[8].dataText, this.yearList[i].monthDataList[9].dataText,this.yearList[i].monthDataList[10].dataText, this.yearList[i].monthDataList[11].dataText
						],

					});
				}
			}
	 
			if (!modifiedMonthDataList.length) {
				this.alert('수정된 항목이 없습니다.');
				return;
			}

			const param = {
				list: modifiedMonthDataList,
			};
 
			await this.doPostJson('/esg/saveIndexMonthData.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');

						//저장후 인덱스 값에 상태값을 수정 
						let changeIndex = this.monthDataPopupRow.indexSeq

						for (var i = 0; i < this.indexList.length; i++){

							if (changeIndex == this.indexList[i].indexSeq) {
								this.indexList[i].crud = 'U';
								this.ui.isOpenMonthDataPopup = false;
							}
						}

						//this.getList();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
	
 		},

 
		//sujeong.월별 데이터 가져오기
		async getMonthDataList(row) {

 			const param = {
				indexSeq: row.indexSeq,
			};
 			await this.doPostJson('/esg/getMonthDataList.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {	 
						//let list = response.data.rtnData.list;
 						this.monthDataList = response.data.rtnData.list;
   						if (this.monthDataList.length > 0) {

							for (var i = 0; i < this.yearList.length; i++) {

								if (this.yearList[i].monthDataList != undefined) {
									this.yearList[i].monthDataList = undefined
 								}
							 
								for (var j = 0; j < this.monthDataList.length; j++) {

									if (this.yearList[i].year == this.monthDataList[j].year) {

										if ((this.yearList[i].monthDataList == undefined || this.yearList[i].monthDataList.length == 12) && this.monthDataList[j].month != "12" && this.monthDataList[j].month == 1) {

											this.yearList[i].monthDataList = [];
											this.yearList[i].monthDataList.push(this.monthDataList[j]);

											this.yearList[i].dataType = this.monthDataList[j].dataType;
											this.yearList[i].indexSeq = row.indexSeq;

										} else {
											if (this.yearList[i].monthDataList.length < 12) {
												this.yearList[i].monthDataList.push(this.monthDataList[j]);
												this.yearList[i].dataType = this.monthDataList[j].dataType;
												this.yearList[i].indexSeq = row.indexSeq;
											}

										}
										if (this.monthDataList[j].dataType == "NUM") {
											this.monthDataList[j].dataText = parseInt(this.monthDataList[j].dataText);
										}
 
									} else {
										if (this.yearList[i].monthDataList == undefined) {
											this.yearList[i].monthDataList = [];
											this.yearList[i].monthDataList.push({
												indexSeq: '',
												year: '',
												month: '',
												dataText: '',
												dataType: '',
 											});

											this.yearList[i].dataType ='';
											this.yearList[i].indexSeq = row.indexSeq;
											

 
										} else {
											if (this.yearList[i].monthDataList.length < 12) {
												this.yearList[i].monthDataList.push({
													indexSeq: '',
													year: '',
													month: '',
													dataText: '',
													dataType: '',
 												});

												this.yearList[i].dataType = '';
												this.yearList[i].indexSeq = row.indexSeq;
 											}

										}
									}

									this.yearList[i].crud = 'R';
								}
							}

						} else {

							for (var i = 0; i < this.yearList.length; i++) {
								let monthSize = 12;
 								if (this.yearList[i].monthDataList != undefined) {
									this.yearList[i].monthDataList = undefined
								}

								for (var j = 0; j < monthSize; j++){

									if (this.yearList[i].monthDataList == undefined) {
										this.yearList[i].monthDataList = [];
										this.yearList[i].monthDataList.push({
											indexSeq: '',
											year: '',
											month: '',
											dataText: '',
											dataType: '',
											crud: 'R',
										});

										 
									} else {
										if (this.yearList[i].monthDataList.length < 12) {
											this.yearList[i].monthDataList.push({
												indexSeq: '',
												year: '',
												month: '',
												dataText: '',
												dataType: '',
												crud: 'R',
											});
											
										}
 									}
								}

								this.yearList[i].dataType = '';
							}
							
						}	
 					} else {
						this.alert(response.data.rtnMsg);
					}

				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);



		},

		// 상태 텍스트
		getStateText(item) {
 
			let t = '';
			switch (item.crud) {
				case 'C':
					t = '신규';
					break;
				case 'R':
					break;
				case 'U':
					t = '수정';
					break;
				case 'D':
					t = '삭제';
					break;
			}
			return t;
		},
		// 데이터 변경 시 행 상태 변경
		changeRowState(row) {
	 
 			if (row.crud === 'R') row.crud = 'U';
		}, 

		// 데이터 타입 변경
		onChangeMonthDataType(item) {
 
  			this.monthBasicDataList.forEach((yearData) => {
  				let val = null;
				switch (item.dataType) {
					case 'TXT':
						val = '';
						break;
					case 'NUM':
						val = null;
						break;
					case 'CHK':
						val = 'N';
						break;
					case 'NON':
						val = null;
						break;
				}
				item.monthDataList[yearData.index].dataType = item.dataType;
				item.monthDataList[yearData.index].dataText = val;
 
			});

 		},
		// 데이터 타입 변경
		onChangeDataType(item) {
			
			this.yearList.forEach((year) => {
				let val = null;
				switch (item.dataType) {
					case 'TXT':
						val = '';
						break;
					case 'NUM':
						val = null;
						break;
					case 'CHK':
						val = 'N';
						break;
					case 'NON':
						val = null;
						break;
				}
				item[year.field] = val;
			});
		},
		getClock() {
			const now = new Date();	// 현재 날짜 및 시간
			const year = now.getFullYear();
			const month = now.getMonth();
			const date = now.getDate();
			const hour = now.getHours();
			const minutes = now.getMinutes();
			const seconds = now.getSeconds();
			let str = year.toString() + month.toString() + date.toString() + hour.toString() + minutes.toString() + seconds.toString();
			return str
		},

	 
        //데이터 최종저장
		async saveUploadIndexData() {

			this.ui.isOpenChkIndexListPopup = false;
				
			const param = {
				list: this.afterDataList,
				year: this.saveUploadYear,
				registerFormSeq: this.registerFormSeq,
				userId: this.userId,
				fileSeq: this.formFileSeq,
			};

			

			await this.doPostJson('/esg/saveUploadIndexData.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {

						this.alert('저장되었습니다.');

						this.ui.isOpenDataCheckPopup = false;

					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);




		},

		checkUploadIndexData() {
  
			 
			if (this.formFileNm  == null  || this.formFileNm == "") {
				alert("파일을 등록해주세요.");
				return false;
			}

			
			if (this.beforeDataList  == []  || this.afterDataList == [] ) {
				alert("데이터 확인을 해주세요.");
				return false;
			}
 
			if (this.uploadChkYn != 'Y') {
				alert("데이터 등록 확인여부를 체크해주세요.");
				return false;
			}


			if (this.chkIndexList != "") {
				this.ui.isOpenChkIndexListPopup = true;
			} else {
				this.saveUploadIndexData();
			}
			
	 
			 
 
		},
		
		//전월or전년도 데이터와 파일 업로드한 데이터 가져오기
		async getCheckUploadData() {
 
			const indexSeqs = this.saveSeqList.map((o) => o.indexSeq);
			const seqs = [];

 			//this.registerFormSeq = 'Y'
			//this.saveUploadYear = '2020'

			indexSeqs.forEach(function (indexSeq) {
				indexSeq = Math.floor(indexSeq);  
				seqs.push(indexSeq);
 			}); 


 			const param = {
				indexSeqs: seqs,
 				year: this.saveUploadYear,
				registerFormSeq: this.registerFormSeq,
			};
   
			await this.doPostJson('/esg/getCheckUploadData.eim', param).then((response) => {
				if (response.data.rtnCd === '00') {

					this.beforeDataList = response.data.rtnData.originalDataList;
					//console.log(this.beforeDataList)
					this.afterDataList = response.data.rtnData.uploadDataList;
				 
					var before = -20;
					var after = 20
					//전월달 비교 +-20 계산
				
 
					this.afterDataList.forEach((row) => {

						row['year'] = this.yearForm;

						if (row['dataType'] == "NUM") {

							for (var i = 1; i < 13; i++) {
								var originNum = row['month' +i];
								
								row['beforeMonth'+i] = this.getDataNum(originNum * (1 + (before / 100)));
								row['afterMonth' +i]= this.getDataNum(originNum * (1 + (after / 100)));					
							}

						}
						 
					});
 


 
					  
				} else {
					this.alert(response.data.rtnMsg);
				}
			});


			 



		},

		//데이터 리셋
		formDataReset() {
			this.saveUploadYear = "";
			this.formFileSeq = "";
			this.formFileNm = "";
			this.beforeDataList = [];
			this.afterDataList = [];
			this.chkIndexList = [];
		    this.registerFormSeq = "M"
			
		},

		// 엑셀 파일 삭제
		async deleteFormFileInfo() {

			const indexSeqs = this.saveSeqList.map((o) => o.indexSeq);
			const seqs = [];

			//this.registerFormSeq = 'Y'
			//this.saveUploadYear = '2020'

			indexSeqs.forEach(function (indexSeq) {
				indexSeq = Math.floor(indexSeq);
				seqs.push(indexSeq);
			});
 
			const param = {
				indexSeqs: seqs,
				year: this.saveUploadYear,
				registerFormSeq: this.registerFormSeq,
				fileSeq: this.formFileSeq,
				userId: this.userId
 			};


			await this.doPostJson('/common/deleteFormFileInfo.eim', param).then(
				async (response) => {

					if (response.data.rtnCd === '00') { 
 
						//데이터 리셋
						this.formDataReset();
						 

						this.alert('삭제되었습니다.');


					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);







			

			
		},
		// 엑셀 파일 업로드 
		uploadFormFile(event) {

			const fileGroupKey = this.getClock()
		 
			const formData = new FormData();
			event.files.forEach((f) => {
				formData.append('files', f);
			});


			const userInfo = SessionUtil.getUserInfo();
			 
			formData.append('userId', userInfo.userId);
			formData.append('registerFormSeq', this.registerFormSeq);
			formData.append('fileGroupCodeCd', 'ESG_UPLOAD');
			formData.append('fileGroupKey', fileGroupKey);
			formData.append('userId', this.userId);
			 
			this.doPostForm('/common/uploadFormFile.eim', formData).then((response) => {
				if (response.data.rtnCd === '00') {

					 
 					const result = response.data.rtnData.result[0].result;
					if (result == "실패") {
						alert(response.data.rtnData.result[0].message);
					} else {

						 const seqsLength = response.data.rtnData.result[0].seqsList.length;

						for (var i = 0; i < seqsLength; i++) {
							this.saveSeqList.push(response.data.rtnData.result[0].seqsList[i]);
						}
 
 						this.saveUploadYear = response.data.rtnData.result[0].year;
						this.formFileSeq = response.data.rtnData.result[0].fileSeq;
						this.formFileNm = response.data.rtnData.result[0].originalFileNm;
					 
						
					}
 				 

				} else {
					this.alert(response.data.rtnMsg);
				}
			}); 
 
		}, 

		// 파일 업로드(파일 선택 시 바로 업로드)
		uploadFile(event, row) {
			const formData = new FormData();

			event.files.forEach((f) => {
				formData.append('files', f);
			});
			formData.append('fileGroupCodeCd', 'ESG_INDEX');
			formData.append('fileGroupKey', row.indexSeq);
			formData.append('userId', this.userId);

			this.doPostForm('/common/uploadFiles.eim', formData).then((response) => {
				if (response.data.rtnCd === '00') {

 					row.crud = 'U';
					row.fileCrud = row.fileSeq ? 'U' : 'C';
					row.fileSeq = response.data.rtnData.list[0].fileSeq;
					row.fileNm = response.data.rtnData.list[0].originalFileNm;
				} else {
					this.alert(response.data.rtnMsg);
				}
			});
		},
		// 파일 삭제
		deleteFile(row) {
			row.crud = 'U';
			row.fileCrud = 'D';
			// row.fileSeq = null;
			row.fileNm = null;
		},
 
		// 결재 예정 목록에 추가
		async addApprovalRows() {
			let newList = this.indexList.filter((o) => o.crud === 'U');

			if (!newList.length) {
				this.alert('수정된 데이터가 없습니다.');
				return;
			}

			newList = newList.map((o) => ({ ...o }));
 
			const newListSeqs = newList.map((o) => o.indexSeq);
 
			const list = this.approvalList
				.filter((o) => !newListSeqs.includes(o.indexSeq))
				.concat(newList);

			// eslint-disable-next-line no-undef
			const approvalList = _.sortBy(list, [
				'categoryOrderNo',
				'keyIssueOrderNo',
				'orderNo',
			]);


 			this.approvalList = approvalList;

			this.alert(
				'결재 예정 목록에 추가되었습니다.\n우측 상단 [결재 예정 목록] 버튼을 눌러서 확인하세요.',
			);

			await this.getList();

		},

		// 월별 결재 예정 목록에 추가
		async addApprovalMonthRows() {
			let netMonthList = this.yearList.filter((o) => o.crud === 'U');


			if (!netMonthList.length) {
				this.alert('수정된 데이터가 없습니다.');
				return;
			}

			netMonthList = netMonthList.map((o) => ({ ...o }));

 
			const newListSeqs = netMonthList.map((o) => o.indexSeq);
 
			
			const list = this.approvalMonthList
				.filter((o) => !newListSeqs.includes(o.indexSeq))
				.concat(netMonthList);

 

			// eslint-disable-next-line no-undef
			const approvalMonthList = _.sortBy(list, [
				'categoryOrderNo',
				'keyIssueOrderNo',
				'orderNo',
			]);

			this.approvalMonthList = approvalMonthList;

			this.alert(
				'결재 예정 목록에 추가되었습니다.\n우측 상단 [결재 예정 목록] 버튼을 눌러서 확인하세요.',
			);

			await this.getList();
		},


		 
		/**
		 * 팝업
		 */


		//sujeong.월별 데이터 팝업 > 열기
		openMonthDataPopup(row) {

			//환경 키 이슈 가져오기
			this.monthDataPopupRow = row;

			this.getMonthDataList(row);
			this.ui.isOpenMonthDataPopup = true;
			
		},

		getMonthData(row) {

 			this.getMonthDataList(row);
		},

		//total 계산 팝업 
		openCalculatePopup() {
			this.ui.isOpenCalculatePopup = true;


			this.calculationYear = this.yearList[this.yearList.length - 1].year;
			this.categorySeq = 2
			this.getKeyIssues();
			this.getCalculationDataList();
			this.getSingleDataList();

 
			 
		},

		//total 수식 계산
		calculateTotal() {	

			//합계 계산
			for (var i = 0; i < this.calculateList.length; i++) {

				let total = 0;

				if (this.calculateList[i].calType == 'S'
				) {

					if (this.calculateList[i].fomula != undefined) {
						for (var j = 0; j < this.calculateList[i].fomula.length; j++) {
							total += Number(this.calculateList[i].fomula[j].dataText)
							 
						}
					}
 
					this.calculateList[i].calculateTotal = total;		
 				}
			}


			//나누기 
			for (var i = 0; i < this.calculateList.length; i++) {

 				this.calculateList[i].indexNm = this.calculateList[i].indexNm.replace(/(\s*)/g, "")
				//console.log("indexNm==" + str)
 				 
				//재생원부자재비율 : Total  = '재생 원부자재 사용량 : Total' / '원부자재 사용량 : Total' * 100(%)

				let result = 0;
				let first = 0;
				let second = 0;

				if (this.calculateList[i].indexNm == "재생원부자재사용량:Total") {
					first = Number(this.calculateList[i].calculateTotal);
				}

				if (this.calculateList[i].indexNm == "원부자재사용량:Total") {
					second = Number(this.calculateList[i].calculateTotal);
 
				}

				if (first == 0 || second == 0) {
					result = 0
				} else {
					result = (first / second) * 100 
				}


				this.calculateList[i].calculateDivide = result;
 
				/*if (this.calculateList[i].calType == 'D'
				) {

					let str = this.calculateList[i].indexNm.replace(/(\s*)/g, "")
					console.log("indexNm=="+str)
					
				}*/

			}
		},


		///엑셀 폼 다운로드 팝업
		openExportFormFilePopup() {

			//엑셀 폼 다운로드 기본 셋팅
			this.dataTypeFormValue = 'NUM';
			this.ui.isOpenExportFormFilePopup = true;

			//기본 세팅   keyIssues factoryList registerList yearList

			this.categoryFormSeq = this.categories[0].categorySeq
			this.keyIssueFormSeq  = this.keyIssues[0].keyIssueSeq
			this.factoryFormSeq = this.factoryList[0].cdVal

			this.registerFormSeq = this.registerList[0].cdVal
			this.yearForm = this.yearList[0].year

 		},

		//비교 팝업 열기
		openDataCheckPopup() {
			this.formDataReset();
			this.ui.isOpenDataCheckPopup = true;
			this.uploadChkYn = 'N';
		},
		closeDataCheckPopup() {

			if (this.formFileNm != '' || this.formFileSeq != '') {
				if (confirm("등록된 파일첨부는 삭제됩니다 그래도 취소하시겠습니까?")) {
					this.deleteFormFileInfo();
					this.ui.isOpenDataCheckPopup = false;
				} else {
					return false;
				}
			} else {
				this.ui.isOpenDataCheckPopup = false;
			}
		  
		},	

		 
		
		//sap연동 목록 팝업 > 열기
		openSapinfoPopup() {
			this.sapList = [];
			this.matchSapList = [];

			this.ui.isOpenSapInfoPopup = true;
		},

		//sap연동 목록 팝업 > 닫기
		closeSapinfoPopup() {
			this.ui.isOpenSapInfoPopup = false;
		},

		// 결재 예정 목록 팝업 > 열기
		openApprovalPopup() {
			this.ui.isOpenApprovalPopup = true;
		},

		// 월별 결재 예정 목록 팝업 > 열기.sujeong
		openApprovalMonthPopup() {
			this.ui.isOpenApprovalMonthPopup = true;
		},

		// 월별 결재 예정 목록 팝업 > 닫기.sujeong
		closeApprovalMonthPopup() {
			this.ui.isOpenApprovalMonthPopup = false;
		},


		// 결재 예정 목록 팝업 > 닫기
		closeApprovalPopup() {
			this.ui.isOpenApprovalPopup = false;
		},
		// 결재 예정 목록 팝업 > 데이터 타입명
		getDataTypeNm(cd) {
			return this.SELECT_OPTION.INDEX_DATA_TYPES.find((o) => o.value === cd)
				?.text;
		},
		// 결재 예정 목록 팝업 > 행 삭제
		deleteApprovalRow(row) {
			this.approvalList.splice(row.index, 1);
		},

		// 월별 결재 예정 목록 팝업 > 행 삭제.sujeong
		deleteApprovalMonthRow(row) {
 			this.approvalList.splice(row.index, 1);
		},

		onChangeCalculationYear(event) {

			this.calculationYear = $('[name=calculationYear]').val();
 			this.getCalculationDataList();
			this.getSingleDataList();
			 
			 
	 	},

		getDataNum(data) {
   			//return data = Math.ceil(data * 100) / 100;
			//var num = Number(data);
 			if (Number.isInteger(data)) {
				return data
			} else {

				if (data == undefined) {
					return 	data
				} else {

					data = data.toString();

					var chk = data.split('.');

					if (chk[1].length > 3) {
						data = Number(data);
						return data.toFixed(3);
					} else {
						return Number(data);
					}
				}
				 
			}
 			 
 		},
 

		insertIndexInfo(month, data) {
 
			this.chkIndexList.push(month+': '+data);
 		},


		
		async getSingleDataList() {
 			const param = {
				calYn: "N",
				comOrgId: this.userInfo.comOrgId,
				calculationYear: this.calculationYear,
			};

			await this.doPostJson('/esg/getSingleDataList.eim', param).then(
				(response) => {
					this.singleDataList = response.data.rtnData.list;
			 
					for (var i = 0; i < this.calculateList.length; i++){

						for (var j = 0; j < this.singleDataList.length; j++){

							if (this.calculateList[i].upperNm == this.singleDataList[j].upperNm) {

								if (this.calculateList[i].dataType == 'NUM') {
									this.singleDataList[j].dataText = Number(this.singleDataList[j].dataText)
								}
								if (this.calculateList[i].fomula == undefined) {
									this.calculateList[i].fomula = [];
								}
								this.calculateList[i].fomula.push(this.singleDataList[j])
							}
						}
					}

 
					//total 수식 계산
					 
 
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);

			//total 계산
			this.calculateTotal();
 

		},
		//환경 데이터 총합 계산
		async getCalculationDataList() {

			//CAL_YN
			const param = {
				calYn: "Y",
				comOrgId: this.userInfo.comOrgId,
 			};
		 
			await this.doPostJson('/esg/getCalculationDataList.eim', param).then(
				(response) => {
					this.calculateList = response.data.rtnData.list;
 				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 결재 예정 목록 팝업 > 결재하기 버튼
		async doApproval() {
			await this.saveApprovalData();
		},

		async getAprrovalYear() {
			await Promise.all([this.getYears()]);
		},
	 

		async getMonthDataForApproval(row) {

 			const param = {
				indexSeq: row.indexSeq,
			};

			 
			await this.doPostJson('/esg/getMonthDataList.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.monthDataList = response.data.rtnData.list;

						let newRowList = [];
  

						for (var i = 0; i < row.length; i++) {
							 for (var j = 0; j < row[i].monthDataList.length; j++) {
								newRowList.push(row[i].monthDataList[j]);
							}
						}
					 
						for (var i = 0; i < this.monthDataList.length; i++) {
							for (var j = 0; j < newRowList.length; j++) {
								if (this.monthDataList[i].year == newRowList[j].year && this.monthDataList[i].month == newRowList[j].month) {
									newRowList[j].dataType = this.monthDataList[i].dataType;
									newRowList[j].dataText = this.monthDataList[i].dataText;
								}
							}
						}
						for (var i = 0; i < row.length; i++) {
							for (var j = 0; j < row[i].monthDataList.length; j++) {	
								for (var k = 0; k < newRowList.length; k++) {
									if (row[i].monthDataList[j].year == newRowList[k].year && row[i].monthDataList[j].month == newRowList[k].month) {
										row[i].dataType = newRowList[k].dataType; 
										row[i].monthDataList[j] = newRowList[k];
 									}
								}
							}
						}
  						return row;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);


		},




		// 결재 예정 목록 팝업 > 목록 저장
		async saveApprovalData() {

			if (!this.approvalList.length) {
				this.alert('결재할 항목이 없습니다.');
				return;
			}
 
			//월별 체크
			for await (let row of this.approvalList) {
				let approvalYearResultList = [];

				this.approval = true;
				await this.getYears();
 

				for (var i = 0; i < this.approvalYearList.length; i++) {
					this.approvalYearList[i].monthDataList = [];

					for (var j = 0; j < 12; j++){
						this.approvalYearList[i].monthDataList.push({
							indexSeq: row.indexSeq,
							year: this.approvalYearList[i].year,
							month: j +1,
							dataText: '',
							dataType: '',
							crud: '',
						});
					}			 
				}
			 
				if (row.registerType == "M") {

					this.approvalYearList.indexSeq = row.indexSeq;
					this.approvalYearList.dataType = "";
 					await this.getMonthDataForApproval(this.approvalYearList);

 					row.approvalYearList = this.approvalYearList;
 
  				} else {
					row.yearList = this.yearList;
				}

			}

			
			const param = {
				years: this.years,
				approvalList: this.approvalList,
			};
 
 
			await this.doPostJson('/esg/saveApprovalData.eim', param).then(
				async (response) => {

					if (response.data.rtnCd === '00') {
						this.approvalIndexSeqs = response.data.rtnData.approvalList.map(
							(o) => o.indexSeq,
						);
						this.approvalNewIndexSeqs = response.data.rtnData.approvalList.map(
							(o) => o.newIndexSeq,
						);

						// 그룹웨어 기안 팝업 열기
						await this.openApprovalFormPopup();

						this.approvalList = [];
						this.closeApprovalPopup();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 결재 예정 목록 팝업 > 결재 양식 팝업 열기
		async openApprovalFormPopup() {
			// 팀장 조회
			let managerId = null;
			await this.doPostJson('/esg/getManagerIdByUserId.eim', {
				userId: this.userId,
			}).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						managerId = response.data.rtnData.managerId;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
  
			const approvalForm = document.createElement('form');
			let domain = 'http://localhost:8080/';
			if (this.isDev) {
				domain = 'http://localhost:8080/';
				//domain = 'https://iris.dongkuk.com/';
			} else {
				domain = 'https://iris.dongkuk.com/';
			}
			 
 			const url = `${domain}approval/legacy/goFormLink.do`;
			//const url = 'http://localhost:8080/approval/legacy/goFormLink.do';
			// const url = "https://irisdev.dongkuk.com/approval/legacy/goFormLink.do";
			// const url = 'https://iris.dongkuk.com/approval/legacy/goFormLink.do';
			const legacyKey = document.createElement('input');
			const mode = document.createElement('input');
			const subject = document.createElement('input');
			const empno = document.createElement('input');
			const logonId = document.createElement('input');
			const legacyFormID = document.createElement('input');
			const dataType = document.createElement('input');
			const bodyContext = document.createElement('input');
			const lang = document.createElement('input');

			approvalForm.action = url;
			approvalForm.id = 'popForm';
			approvalForm.name = 'popForm';
			approvalForm.method = 'POST';
			approvalForm.target = 'popForm';
			document.body.appendChild(approvalForm);

			window.open(
				'',
				'popForm',
				'toolbar=no, width=1400, height=972, directories=no, status=no, scrollorbars=no, resizable=no',
			);

			//1. Legacy Key : 필수 X
			legacyKey.value = '';
			legacyKey.type = 'hidden';
			legacyKey.name = 'key';
			//myForm.appendChild(legacyKey);

			//2. mode : 필수
			mode.value = 'DRAFT';
			mode.type = 'hidden';
			mode.name = 'mode';
			approvalForm.appendChild(mode);

			//3. subject : 필수
			subject.value = 'ESG 지표 데이터 변경';
			subject.type = 'hidden';
			subject.name = 'subject';
			approvalForm.appendChild(subject);

			//4. empNo : 필수 X
			empno.value = '000001';
			empno.type = 'hidden';
			empno.name = 'empno';
			//approvalForm.appendChild(empno);

			//5. logonId : 로그인 ID 필수
			logonId.value = this.userId;
			logonId.type = 'hidden';
			logonId.name = 'logonId';
			approvalForm.appendChild(logonId);

			//6. legacyFormID 통합결재 양식 키 : 필수
			if (this.userInfo.comOrgId == 'DKS') {
				legacyFormID.value = 'DKS_ESG_EIM_INDEX_CHANGE_DATA';
			}else{
				legacyFormID.value = 'DKW_ESG_EIM_INDEX_CHANGE_DATA';
			}

			 
			legacyFormID.type = 'hidden';
			legacyFormID.name = 'legacyFormID';
			approvalForm.appendChild(legacyFormID);

			//7. dataType(JSON/HTML) : 필수
			dataType.value = 'JSON';
			dataType.type = 'hidden';
			dataType.name = 'dataType';
			approvalForm.appendChild(dataType);

			 
			//8. BodyContext : 필수
 
			//registerType -> "Y"는 연
			const bodyJson = {
				years: this.years,
				approvalList: this.approvalList,
				approvalIndexSeqs: this.approvalIndexSeqs,
				approvalNewIndexSeqs: this.approvalNewIndexSeqs,
				managerId,
				drafterId: this.userId,
			};

			bodyContext.value = JSON.stringify(bodyJson);
			bodyContext.type = 'hidden';
			bodyContext.name = 'bodyContext';
 			approvalForm.appendChild(bodyContext);
 

			//9. 언어 코드(ko) : 필수
			lang.value = 'ko';
			lang.type = 'hidden';
			lang.name = 'lang';
			approvalForm.appendChild(lang);

			// console.log(bodyContext);

			approvalForm.submit();
			approvalForm.remove();
		},

		async exportFile2() {
			// const ws = utils.json_to_sheet(this.indexList);
			// const wb = utils.book_new();
			// utils.book_append_sheet(wb, ws, 'Data');
			// writeFileXLSX(wb, 'SheetJSVueAoO.xlsx');

			const workbook = new ExcelJS.Workbook();

			workbook.creator = 'ESG 지표관리 시스템';
			// workbook.lastModifiedBy = 'Her';
			// workbook.created = new Date(1985, 8, 30);
			// workbook.modified = new Date();
			// workbook.lastPrinted = new Date(2016, 9, 27);

			// workbook.views = [
			// 	{
			// 		x: 0,
			// 		y: 0,
			// 		width: 20,
			// 		height: 1000,
			// 		firstSheet: 0,
			// 		activeTab: 1,
			// 		visibility: 'visible',
			// 	},
			// ];

			// create a sheet with the first row and column frozen
			const worksheet = workbook.addWorksheet('My Sheet', {
				views: [
					{
						state: 'frozen',
						xSplit: 1,
					},
				],
				headerFooter: {
					firstHeader: 'Hello Exceljs',
					firstFooter: 'Hello World',
				},
			});

			const rawData = [
				{
					header: 'order_id',
					data: ['12345678', '12345679', '12345680'],
				},
				{
					header: 'store_id',
					data: ['storeA', 'storeB', 'storeC'],
				},
				{
					header: 'country_id',
					data: ['KR', 'KR', 'KR'],
				},
				{
					header: 'price',
					data: ['15000', '10000', '20000'],
				},
			];

			rawData.forEach((data, index) => {
				worksheet.getColumn(index + 1).values = [data.header, ...data.data];
			});

			await workbook.xlsx.writeFile(`./테스트.xlsx`);
		},


		onChangeFormFactory(event) {
			this.factoryFormSeq = event.value;
			 
 		},

		onChangeFormKeyIssue(event) {
			this.keyIssueFormSeq = event.value;
		},

		onChangeFormCategory(event) {
			this.categoryFormSeq = event.value;
			this.getKeyIssues();

		},

		onChangeFormRegister(event) {
			this.registerFormSeq = event.value;
 		},
		onChangeYearForm(event) {
			this.yearForm = event.value;
		},
		onChangeFormDataType(event) {
			this.dataTypeFormValue = event.value
 		},




		// 카테고리 목록 조회
		async getFormSheetInfo() {

			let indexList;

			if (this.userInfo.roleCd == 'TEAM') {
				await this.checkCategories();
				await this.checkKeyIssues();
			}

			const userInfo = SessionUtil.getUserInfo();

			//지주사관리.sujeong
			let comOrgId = '';

			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else if (this.params.comOrgId == 'DKS' && this.userInfo.comOrgId == 'DKW') {
				comOrgId = this.userInfo.comOrgId;
			} else {
				comOrgId = this.params.comOrgId;
			}

			if (userInfo.roleCd == 'OPER') {
				userInfo.orgId = '';
			}
 
			const params = {
				categorySeq: this.categoryFormSeq,
				keyIssueSeq: this.keyIssueFormSeq,
				useYn: 'Y',
				delYn: 'N',
				roleCd: userInfo.roleCd,
				//orgId: userInfo.orgId,
				comOrgId: comOrgId,
				factoryFormSeq: this.factoryFormSeq,
				registerFormSeq: this.registerFormSeq,
				year: this.yearForm, 
			};

 			await this.doPostJson('/esg/api/public/getFormSheetInfo.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const years = response.data.rtnData.years;
						// const categories = response.data.rtnData.categories;
						const indexYears = response.data.rtnData.indexYear;
						const indexMonths = response.data.rtnData.indexMonths;
						indexList = response.data.rtnData.indexList;

 						indexList.forEach((row) => {

							row['year'] = this.yearForm;

							if (this.registerFormSeq == "M") {
								row['registerType'] = "월별";
							} else {
								row['registerType'] = "연도별";
							}
							row['dataType'] = this.dataTypeFormValue;
							/*if (row['dataType'] == null || row['dataType'] == '') {
								row['dataType'] = this.dataTypeFormValue;
							}*/

 							/*if (this.registerFormSeq == "Y") {
								years.forEach((y) => {
									for (var i = 0; i < indexYears.length; i++) {
										if (indexYears[i].indexSeq === row.indexSeq && indexYears[i].year === y.year) {
											if (indexYears[i].dataType == "NUM" || indexYears[i].dataType == "TXT") {
												row['dataText'] = indexYears[i].dataText
											} else if (indexYears[i].dataType == "CHK") {
												row['dataText'] = "o"
											} else {
												row['dataText'] = ""
											}
										}
									}
								});

							}*/

						});
 
 
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);

 			return indexList;
		},
 
		//엑셀 폼 다운로드
		async exportFormFile() {
			try {
				/*
				 * ExcelJS
				 * https://github.com/exceljs/exceljs
				 */


				if (this.categoryFormSeq == null) {
					alert("카테고리를 체크해주세요.");
					return false;
				}else if (this.keyIssueFormSeq == null) {
					alert("키 이슈를 체크해주세요.");
					return false;
				} else if (this.factoryFormSeq == null) {
					alert("공장을 체크해주세요.");
					return false;
				}else if (this.registerFormSeq == null) {
					alert("등록방식을 체크해주세요.");
					return false;
				}else if (this.yearForm == null) {
					alert("등록할 연도를 체크해주세요.");
					return false;
				}

 
				 
				const list = await this.getFormSheetInfo();

 				if (list.length <= 0) {
					alert("등록된 인덱스명이 없습니다");
					return false;

				}
				const workbook = new ExcelJS.Workbook();
				workbook.creator = 'ESG 지표관리 시스템';
				workbook.lastModifiedBy = 'ESG 지표관리 시스템';
				const d = new Date();
				workbook.created = d;
				workbook.modified = d;

				workbook.addWorksheet('ESG Data', {
					views: [
						{
							state: 'frozen',
							xSplit: 0,
							ySplit: 1,
						},
					],
					properties: {
						// outlineLevelCol: 2,
						// outlineLevelRow: 2,
					},
				});

				const sheetOne = workbook.getWorksheet('ESG Data');

 


				// 컬럼 설정
				// header: 엑셀에 표기되는 이름
 				if (this.registerFormSeq == 'Y') {
					sheetOne.columns = [
						{
							header: '카테고리',
							key: 'categoryNm',
							width: 16,
						},
						{
							header: 'Key Issue',
							key: 'keyIssueNm',
							width: 20,
						},
						{
							header: 'IndexSeq',
							key: 'indexSeq',
							width: 5,
						},
						{
							header: 'IndexNm',
							key: 'indexNm',
							width: 40,
						},
						{
							header: '데이터 형식',
							key: 'dataType',
							width: 10,
						},
						{
							header: '등록구분',
							key: 'registerType',
							width: 10,
						},
						{
							header: '등록연도',
							key: 'year',
							width: 10,
						},
						{
							header: this.yearForm,
							key: 'dataText',
							width: 10,
						},
					];
				}else{

					//월별인 경우 
					sheetOne.columns = [
						{
							header: '카테고리',
							key: 'categoryNm',
							width: 16,
						},
						{
							header: 'Key Issue',
							key: 'keyIssueNm',
							width: 20,
						},
						{
							header: 'IndexSeq',
							key: 'indexSeq',
							width: 5,
						},
						{
							header: 'IndexNm',
							key: 'indexNm',
							width: 40,
						},
						{
							header: '데이터 형식',
							key: 'dataType',
							width: 10,
						},
						{
							header: '등록구분',
							key: 'registerType',
							width: 10,
						},
						{
							header: '등록연도',
							key: 'year',
							width: 10,
						},

						 {
							header: '1월',
							key: 'month1',
							width: 10,
						},
						{
							header: '2월',
							key: 'month2',
							width: 10,
						},
						{
							header: '3월',
							key: 'month3',
							width: 10,
						},
						{
							header: '4월',
							key: 'month4',
							width: 10,
						},
						{
							header: '5월',
							key: 'month5',
							width: 10,
						},
						{
							header: '6월',
							key: 'month6',
							width: 10,
						},
						{
							header: '7월',
							key: 'month7',
							width: 10,
						},
						{
							header: '8월',
							key: 'month8',
							width: 10,
						},
						{
							header: '9월',
							key: 'month9',
							width: 10,
						},
						{
							header: '10월',
							key: 'month10',
							width: 10,
						},
						{
							header: '11월',
							key: 'month11',
							width: 10,
						},
						{
							header: '12월',
							key: 'month12',
							width: 10,
						}, 
 
						
					 
					];
				}
  
 			 

			 	list.forEach((item) => {
					sheetOne.addRow(item);
				});

				workbook.xlsx.writeBuffer().then((data) => {
					const blob = new Blob([data], {
						type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
					});
					const url = window.URL.createObjectURL(blob);
					const anchor = document.createElement('a');
					anchor.href = url;
					anchor.download = `ESG_Data_Form.xlsx`;
					anchor.click();
					window.URL.revokeObjectURL(url);
				});
			} catch (error) {
				console.error(error);
				this.alert('엑셀 파일 생성 중 오류가 발생하였습니다.');
			}
		},




		// ESG Data Sheet 엑셀 다운로드
		async exportFile() {
			try {
				const list = await this.getDataSheetInfo();

				/*
				 * ExcelJS
				 * https://github.com/exceljs/exceljs
				 */

				const workbook = new ExcelJS.Workbook();
				workbook.creator = 'ESG 지표관리 시스템';
				workbook.lastModifiedBy = 'ESG 지표관리 시스템';
				const d = new Date();
				workbook.created = d;
				workbook.modified = d;

				workbook.addWorksheet('ESG Data', {
					views: [
						{
							state: 'frozen',
							xSplit: 0,
							ySplit: 1,
						},
					],
					properties: {
						// outlineLevelCol: 2,
						// outlineLevelRow: 2,
					},
				});

				const sheetOne = workbook.getWorksheet('ESG Data');

				// 컬럼 설정
				// header: 엑셀에 표기되는 이름
				sheetOne.columns = [
					{
						header: '카테고리',
						key: 'categoryNm',
						width: 16,
					},
					{
						header: 'Key Issue',
						key: 'keyIssueNm',
						width: 20,
					},
					{
						header: 'Index',
						key: 'indexNm',
						width: 30,
					},
					{
						header: 'Index 정의 및 참고사항',
						key: 'indexDesc',
						width: 60,
					},
					{
						header: '단위',
						key: 'unitCodeNm',
						width: 10,
					},
					...this.yearList.map((y) => ({
						header: y.header,
						key: y.field,
						width: 14,
					})),
					{
						header: 'File',
						key: 'fileNm',
						width: 20,
					},
					{
						header: 'Link',
						key: 'linkUrl',
						width: 40,
					},
				];

				list.forEach((item) => {
					sheetOne.addRow(item);
				});

				workbook.xlsx.writeBuffer().then((data) => {
					const blob = new Blob([data], {
						type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
					});
					const url = window.URL.createObjectURL(blob);
					const anchor = document.createElement('a');
					anchor.href = url;
					anchor.download = `ESG_Data_Sheet.xlsx`;
					anchor.click();
					window.URL.revokeObjectURL(url);
				});
			} catch (error) {
				console.error(error);
				this.alert('엑셀 파일 생성 중 오류가 발생하였습니다.');
			}
		},
		// 카테고리 목록 조회
		async getDataSheetInfo() {

			let indexList;
 
 
			//지주사분리.sujeong
			const params = {
				comOrgId: this.userInfo.comOrgId,
			}

			await this.doPostJson('/esg/api/public/getDataSheetInfo.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const years = response.data.rtnData.years;
						// const categories = response.data.rtnData.categories;
						indexList = response.data.rtnData.indexList;
						const indexYears = response.data.rtnData.indexYears;
						const files = response.data.rtnData.files;
 
						const indexMonths = response.data.rtnData.indexMonths;
 
						//비교할 리스트
						//this.checkSapList = indexList;

						indexList.forEach((row) => {

							if (row['registerType'] === "M") {
 
								years.forEach((y) => {

									for (var i = 0; i < indexMonths.length; i++){

										if (indexMonths[i].indexSeq === row.indexSeq && indexMonths[i].year === y.year) {
 
											row['월_' + (i+1)] = indexMonths[i].dataText

										 } 

										
									}	
								});
							} else {
								years.forEach((y) => {

									const item = indexYears.find(
										(iy) => iy.indexSeq === row.indexSeq && iy.year === y.year,
									);
									// row.unitNm = this.getUnitCodeNm(item);
									row['data_' + y.year] = this.getIndexYearText(
										row.dataType,
										item?.dataText,
									);


								});

							}
 							const file = files.find(
								(o) => Number(o.fileGroupKey) === row.indexSeq,
							);
							row.fileSeq = file?.fileSeq ?? null;
							row.fileNm = file?.originalFileNm ?? null;
						});
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
			return indexList;
		},
		getUnitCodeNm(item) {
			return item.unitCodeCd === 'NONE' ? '' : item.unitCodeNm;
		},
		getIndexYearText(dataType, txt) {
			let r = '';
			switch (dataType) {
				case 'TXT':
					r = txt ?? '';
					break;
				case 'NUM':
					r = txt != null ? this.$numeral(txt).format('0,0[.][000]') : null;
					break;
				case 'CHK':
					r = txt === 'Y' ? '✓' : '';
					break;
				case 'NON':
					r = null;
					break;
			}
			return r;
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="border_box_n">
			<div class="tit_d">인덱스별 데이터 관리</div>
			<div class="input_lg" style="height: 55px;">
				<span v-if="this.userInfo.comOrgId == 'DKH' || this.userInfo.roleCd == 'SYS'" class="dot_text">지주사구분</span>
					<Dropdown v-if="this.userInfo.comOrgId == 'DKH' || this.userInfo.roleCd == 'SYS'"
						type="text"
						class="p-inputtext-sm mr-2"
						v-model="params.comOrgId"
						:options="codes.companysCdList"
						option-value="cdVal"
						option-label="cdNm"
						scroll-height="300px"
						style="width: 14em"
						@change="selectComOrgId"
					/>
				<span class="dot_text">카테고리</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm mr-2"
					:model-value="categorySeq"
 					:options="categories"
					option-value="categorySeq"
					option-label="categoryNm"
					scroll-height="300px"
					style="width: 14em"
					@change="onChangeCategory"
				/>
				<span class="dot_text">키 이슈</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm"
					:model-value="keyIssueSeq"
					:options="keyIssues"
					option-value="keyIssueSeq"
					option-label="keyIssueNm"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeKeyIssue"
				/>
				<span class="dot_text">공장</span>
					<Dropdown
						type="text"
						class="p-inputtext-sm"
						:model-value="factorySeq"
						:options="factoryList"
						option-value="cdVal"
						option-label="cdNm"
						scroll-height="300px"
						style="width: 16em"
						@change="onChangeFactory"
					/>
			</div>

			<div style="text-align: right">
				<!--<PButton
						v-if="isTeamRole"
						type="button"
						class="p-button-sm p-button-outlined"
						:badge="'' + approvalList.length"
						badge-class="p-badge-danger"
						label="결재 예정 목록"
						@click="openApprovalPopup"
					/>-->
				<PButton
					v-if="isTeamRole"
					type="button"
					class="p-button-sm p-button-outlined"
					:badge="'' + approvalList.length"
					badge-class="p-badge-danger"
					label="결재 예정 목록"
					@click="openApprovalPopup"
				/>
 				<!--<span class="dot_text">공장&nbsp;&nbsp;</span>
					<Dropdown
						type="text"
						class="p-inputtext-sm"
						:model-value="factoryFormSeq"
						:options="factoryList"
						option-value="cdVal"
						option-label="cdNm"
						scroll-height="300px"
						style="width: 16em"
						@change="onChangeFormFactory"
 					/>
				&nbsp;&nbsp;
				<span class="dot_text">등록방식&nbsp;&nbsp;</span>
					<Dropdown
						type="text"
						class="p-inputtext-sm"
						:model-value="registerFormSeq"
						:options="registerList"
						option-value="cdVal"
						option-label="cdNm"
						scroll-height="300px"
						style="width: 16em"
						@change="onChangeFormRegister"
 					/>
					&nbsp;&nbsp;
				<span class="dot_text">연도&nbsp;&nbsp;</span>
					<Dropdown
						type="text"
						class="p-inputtext-sm"
						:model-value="yearForm"
						:options="yearList"
						option-value="year"
						option-label="year"
						scroll-height="300px"
						style="width: 16em"
						@change="onChangeYearForm"
 					/>-->

				<!--<PButton
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="비교탭"
					style="margin-left: 0.4rem"
					@click="openDataCheckPopup"
				/>-->
	 
				<PButton  v-if="this.userInfo.userId == 'she.cmn' || this.userInfo.userId == 'suyoung.bang'  || this.userInfo.userId == 'jiyun.ju'" 
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="대량 파일 업로드"
					style="margin-left: 0.4rem"
					@click="openDataCheckPopup"
				/>
				<PButton  v-if="this.userInfo.userId == 'she.cmn' || this.userInfo.userId == 'suyoung.bang' || this.userInfo.userId == 'jiyun.ju'" 
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="엑셀 폼 다운로드"
					style="margin-left: 0.4rem"
					@click="openExportFormFilePopup"
				/>
				<!-- <PButton
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="엑셀 업로드"
					style="margin-left: 0.4rem"
					@click="openUploadFilePopup"
				/>-->
				<PButton
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="ESG Data Sheet 엑셀 다운로드"
					style="margin-left: 0.4rem"
					@click="exportFile"
				/>
				<PButton
					v-if="(isSysRole || isOperRole) && this.userInfo.comOrgId != 'DKH'" 
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="SAP연동"
					style="margin-left: 0.4rem"
					@click="openSapinfoPopup"
				/>
				<PButton  v-if="this.userInfo.userId == 'she.cmn' || this.userInfo.userId == 'suyoung.bang' || this.userInfo.userId == 'jiyun.ju'" 
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="TOTAL 계산(향후 담당자만 보이도록 설정)"
					style="margin-left: 0.4rem"
					@click="openCalculatePopup"
				/>

			</div>
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="list_area">
				<DataTable
					:value="indexList"
					responsive-layout="scroll"
					scroll-height="flex"
					:row-hover="true"
					:resizable-columns="true"
				>
					<Column field="indexSeq" header="번호" header-style="width: 3%" />
					<Column
						field="crud"
						header="상태"
						header-style="width: 3%"
						body-style="color: red"
					>
						<template #body="row">
							{{ getStateText(row.data) }}
						</template>
					</Column>
					<Column
							field="comOrgNm"
							header="지주사"
							header-style="width: 3%"
						/>
					<Column
						field="categoryNm"
						header="카테고리"
						header-style="width: 4%"
					/>
					<Column
						field="keyIssueNm"
						header="키 이슈"
						header-style="width: 5%"
					/>
					<Column
						field="indexNm"
						header="인덱스"
						body-style="text-align:left"
						header-style="width: 6%"
					/>
					<!-- <Column field="indexDesc" header="Index 정의 및 참고사항" />-->
					<Column field="unitCodeNm" header="단위" header-style="width: 4%" />
					<Column field="unitCodeNm" header="평가기관" header-style="width: 6%" style="text-align: left;">
						<template #body="row" >	
						<div v-for="item2 in agencyNameList" :key="item2">
							<Checkbox :value="item2.cdVal" v-model="row.data.agencyList" @change="changeRowState(row.data)"/> {{ item2.cdNm }}  
						</div>
						</template>
 						<!-- <Checkbox true-value="Y" false-value="N" @change="checktest(row.data)"  />KCGS
						<Checkbox true-value="Y" false-value="N" @change="checktest(row.data)"  />서스틴베스트-->
 					</Column>
					<Column
							field="registerType"
							header="등록 방식"
							header-style="width: 3%"
					>
						<template #body="row">
							<Dropdown v-if="row.data.categoryNm != '환경'" disabled
								v-model="row.data.registerType"
								class="p-inputtext-sm"
								:options="registerTypeList"
								option-value="cdVal"
								option-label="cdNm"
								placeholder="선택"
								@change="
									selectRegistType(row.data);
									changeRowState(row.data);"
							/>
							<Dropdown v-if="row.data.categoryNm === '환경'" 
								v-model="row.data.registerType"
								class="p-inputtext-sm"
								:options="registerTypeList"
								option-value="cdVal"
								option-label="cdNm"
								placeholder="선택"
								@change="
									selectRegistType(row.data);
									changeRowState(row.data);"
							/>
						</template>
					</Column>
					<Column
						field="dataType"
						header="데이터 형식"
						header-style="width: 5%"
					>
						<template #body="row">
							<Dropdown v-if="row.data.registerType === 'M' || this.userInfo.comOrgId === 'DKH'" id="dataTypeDropdown" disabled   
								v-model="row.data.dataType"
								class="p-inputtext-sm"
								:options="SELECT_OPTION.INDEX_DATA_TYPES"
								option-value="value"
								option-label="text"
								placeholder="선택"
								@change="
									onChangeDataType(row.data);
									changeRowState(row.data);"
							/>
							<Dropdown v-if="row.data.registerType === 'Y' && this.userInfo.comOrgId != 'DKH'" id="dataTypeDropdown"  
								v-model="row.data.dataType"
								class="p-inputtext-sm"
								:options="SELECT_OPTION.INDEX_DATA_TYPES"
								option-value="value"
								option-label="text"
								placeholder="선택"
								@change="onChangeDataType(row.data);
									changeRowState(row.data);"
							/>
						</template>
					</Column>
					<Column  
						v-for="col in yearList"
						:key="col.field"
						:field="col.field"
						:header="col.header"
						header-style="width: 4%"
					>
						<template #body="row" v-if="this.userInfo.comOrgId == 'DKH'">
							<InputText
								v-if="row.data.dataType === 'TXT'"
								v-model="row.data[col.field]"
								class="p-inputtext-sm"
								type="text"
								@change="changeRowState(row.data)"
								readonly
							/>
							<InputNumber
								v-if="row.data.dataType === 'NUM'"
								v-model="row.data[col.field]"
								mode="decimal"
								:min-fraction-digits="0"
								:max-fraction-digits="3"
								input-class="p-inputtext-sm"
			
								@input="changeRowState(row.data)"
								readonly
							/>
							<Checkbox
								v-else-if="row.data.dataType === 'CHK'"
								v-model="row.data[col.field]"
								:binary="true"
								true-value="Y"
								false-value="N"
								@change="changeRowState(row.data)"
								disabled
							/>
						</template>

						<template #body="row" v-else>
							<InputText
								v-if="row.data.dataType === 'TXT'"
								v-model="row.data[col.field]"
								class="p-inputtext-sm"
								type="text"
								@change="changeRowState(row.data)"
							/>
							<InputNumber
								v-if="row.data.dataType === 'NUM'"
								v-model="row.data[col.field]"
								mode="decimal"
								:min-fraction-digits="0"
								:max-fraction-digits="3"
								input-class="p-inputtext-sm"
			 
								@input="changeRowState(row.data)"
							/>
							<Checkbox
								v-else-if="row.data.dataType === 'CHK'"
								v-model="row.data[col.field]"
								:binary="true"
								true-value="Y"
								false-value="N"
								@change="changeRowState(row.data)"
							/>
						</template>


					</Column>
					<Column field="monthDataPopup" header="월별등록" header-style="width: 4%">
						<template #body="row"    >
							<PButton id="monthDataRegistBtn" v-if="row.data.registerType === 'Y'"  disabled  
								label="월별"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openMonthDataPopup(row.data)"
							/>
							<PButton id="monthDataRegistBtn"  v-else  
								label="월별"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openMonthDataPopup(row.data)"
							/>
						</template>
					</Column>
					<Column field="file" header="파일" header-style="width: 14%">
						<template #body="row">
							<div class="f_upload_btn">
								<div class="f_txt_bx">
									<a
										v-if="row.data.fileSeq && row.data.fileCrud === 'R'"
										class="f_name"
										:href="`/common/api/public/downloadFile.eim?fileSeq=${row.data.fileSeq}`"
										:download="row.data.fileNm"
									>
										{{ row.data.fileNm }}
									</a>
									<span
										v-else-if="
											row.data.fileCrud === 'C' || row.data.fileCrud === 'U'
										"
										class="f_name"
									>
										{{ row.data.fileNm }}
									</span>
									<span v-else class="f_name">선택된 파일 없음</span>
									<!-- 삭제 버튼 -->
									<PButton
										v-if="row.data.fileSeq"
										class="pi pi-times"
										@click="deleteFile(row.data)"
									/>
								</div>
								<div class="f_icon_bx">
									<FileUpload v-if="this.userInfo.comOrgId == 'DKH'" disabled
										mode="basic"
										name="demo[]"
										:multiple="false"
										:auto="true"
										:custom-upload="true"
										:max-file-size="100000000"
										choose-label="파일선택"
										@uploader="uploadFile($event, row.data)"
									/>
									<FileUpload v-else
										mode="basic"
										name="demo[]"
										:multiple="false"
										:auto="true"
										:custom-upload="true"
										:max-file-size="100000000"
										choose-label="파일선택"
										@uploader="uploadFile($event, row.data)"
									/>
								</div>
							</div>
						</template>
					</Column>
					<Column field="linkUrl" header="링크" header-style="width: 20%">
						<template #body="row">
							<InputText v-if="this.userInfo.comOrgId == 'DKH'" readonly
								v-model="row.data.linkUrl"
								class="p-inputtext-sm"
								type="text"
								maxlength="400"
								@change="changeRowState(row.data)"
							/>
							<InputText v-else
								v-model="row.data.linkUrl"
								class="p-inputtext-sm"
								type="text"
								maxlength="400"
								@change="changeRowState(row.data)"
							/>
						</template>
					</Column>
					<!--					<Column field="createId" header="등록자" headerStyle="width: 8rem" />-->
					<Column field="updateId" header="수정자" header-style="width: 8%" />
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a
				v-if="(isSysRole || isOperRole) && this.userInfo.comOrgId != 'DKH'"   
				href="#none"
				class="btn_save"
				@click.prevent="saveIndexData()"
				 
 			>
				저장
			</a>
 
		<!--	<a
					v-if="isTeamRole"
					href="#none"
					class="btn_save"
					@click.prevent="addApprovalRows"
					style="margin-left: 0.4rem"
				>
					결재 예정 목록에 추가
				</a>-->
				<a
					v-if="isTeamRole"
 					href="#none"
					class="btn_save"
					@click.prevent="addApprovalRows"
					style="margin-left: 0.4rem"
				>
					결재 예정 목록에 추가
				</a>
 		</div>
	</div>

	<!--팝업 리스트 -->
	
	<!--체크리스트-->
	<PDialog
		v-model:visible="ui.isOpenChkIndexListPopup"
		header="전월 비교 ±20%"
		:modal="true"
	>
		<div class="input_lg"> 
			 <div v-for="indexNm in chkIndexList"> <h4>{{ indexNm }}</h4>
			</div>
		</div> 
		<template #footer> 
			<PButton
				label="확인"
				icon="pi pi-check"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="saveUploadIndexData"
			/>
		</template>
	</PDialog>



	<!--엑셀 폼 다운로드-->
	<PDialog
		v-model:visible="ui.isOpenExportFormFilePopup"
		header="엑셀 폼 다운로드 "
		:modal="true"
	>
		<div class="input_lg">
 			<span class="dot_text">카테고리</span>
			<Dropdown
				type="text"
				class="p-inputtext-sm mr-2"
				:model-value="categoryFormSeq"
				:options="categories"
				option-value="categorySeq"
				option-label="categoryNm"
				scroll-height="300px"
				style="width: 14em"
				@change="onChangeFormCategory"
			/>
			<span class="dot_text">키 이슈</span>
			<Dropdown
				type="text"
				class="p-inputtext-sm"
				:model-value="keyIssueFormSeq"
				:options="keyIssues"
				option-value="keyIssueSeq"
				option-label="keyIssueNm"
				scroll-height="300px"
				style="width: 16em"
				@change="onChangeFormKeyIssue"
			/>
			<span class="dot_text">공장&nbsp;&nbsp;</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm"
					:model-value="factoryFormSeq"
					:options="factoryList"
					option-value="cdVal"
					option-label="cdNm"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeFormFactory"
				/>
		</div>
		<div class="input_lg">
			<br>
			<span class="dot_text">등록방식&nbsp;&nbsp;</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm"
					:model-value="registerFormSeq"
					:options="registerList"
					option-value="cdVal"
					option-label="cdNm"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeFormRegister"
				/>
				&nbsp;&nbsp;
			<span class="dot_text">데이터 타입&nbsp;&nbsp;</span>
			 

				<Dropdown
				 type="text"
					class="p-inputtext-sm"
					:model-value="dataTypeFormValue"
					:options="SELECT_OPTION.INDEX_DATA_TYPES"
					option-value="value"
					option-label="text"
 					scroll-height="300px"
					style="width: 16em"
					@change="onChangeFormDataType"
					 
				/>


				&nbsp;&nbsp;
			<span class="dot_text">연도&nbsp;&nbsp;</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm"
					:model-value="yearForm"
					:options="yearList"
					option-value="year"
					option-label="year"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeYearForm"
				/>
		</div> 
		<template #footer> 
			<PButton
				label="폼 다운로드"
				icon="pi pi-check"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="exportFormFile"
			/>
		</template>
	</PDialog>


	<!--TOTAL 계산 팝업-->
	<PDialog
		v-model:visible="ui.isOpenCalculatePopup"
		header="TOTAL 계산"
		:modal="true"
	>
		<div class="input_lg">
			<span class="dot_text">연도</span>
			<select
				class="p-dropdown p-component p-inputwrapper p-inputtext-sm"
				scroll-height="300px"
				style="width: 14em"
				name="calculationYear"
				@change="onChangeCalculationYear"
			><option v-for="item in yearList">{{ item.year }}</option>
			</select>
			<span class="dot_text">키 이슈</span>
			<select
				class="p-dropdown p-component p-inputwrapper p-inputtext-sm"
				scroll-height="300px"
				style="width: 14em"
				name="calculationKeyIssueNm"
			><option v-for="item in this.keyIssues">{{ item.keyIssueNm }}</option>
			</select>
			<PButton
				label="검색"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="getSaphrinfo"
				style="height: 33px;"
			/>
		</div>
		<div style="height: 30px"></div>
		<div class="border_box" style="width: 80vw; height: 60vh">
			<div class="list_area"  >
				<div> </div>
				<br />
				<DataTable
					:value="calculateList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
				>
					<Column field="categorySeq" header="번호"  style="width: 3%" />
					<Column field="categoryNm" header="카테고리"  style="width: 3%" />
					<Column field="keyIssueNm" header="키이슈명"  style="width: 3%" />
					<Column field="indexNm" header="인덱스"  style="width: 3%" />
					<Column field="unitCodeNm" header="단위"  style="width: 3%" />
 					<Column header="세부계산"  style="width: 1%;text-align: left;"> 
						<template #body="row">
							<template v-for="(item, index) in row.data.fomula">
								{{ item.factoryNm }} :
								<span v-if ="index ==  row.data.fomula.length -1">
									{{ item.dataText }}    
								</span>
								<span v-else>
	 								{{ item.dataText }} |
								</span>
								   
							</template>
						</template>
 					</Column>
					<Column header="수식"  style="width: 3%">
						<template #body="row">
							<template v-for="(item, index) in row.data.fomula">
								<span v-if ="index ==  row.data.fomula.length -1">
									{{ item.dataText }}  
								</span>
						 		<span v-else>
									{{ item.dataText }} +
								</span>
								   
							</template>
						</template>
					</Column>
					<Column header="값"   style="width: 3%">
					 	<template #body="row"> 
							<span v-if = "row.calType == 'S'">
								{{ row.calculateTotal }} 
							</span>
							<span v-else>
								{{ row.calculateDivide }} 
							</span>
						</template> 
					</Column>
					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
		 
		</div>
		<template #footer> 
			<PButton
				label="적용"
				icon="pi pi-check"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="saveSapData"
			/>
			<PButton
				label="닫기"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="closeSapinfoPopup"
			/>
		</template>
	</PDialog>
 

	<PDialog
		v-model:visible="ui.isOpenMonthDataPopup"
		header="월별 데이터등록"
		:modal="true"> 
		<div class="input_lg">
			<!--{{ monthDataPopupRow }}-->
			<span class="dot_text">카테고리 ></span>
			<span>{{ monthDataPopupRow.categoryNm }}</span>
 			<span class="dot_text">키이슈 ></span>
			<span>{{ monthDataPopupRow.keyIssueNm }}</span>
 			<span class="dot_text">인덱스 ></span>
			<span>{{ monthDataPopupRow.indexNm }}</span>
		</div>
		<div style="height: 30px"></div>
			<div class="border_box" style="width: 70vw; height: 40vh">
				<div class="list_area"  >
 					<br />
					<DataTable
						:value="yearList"
						responsive-layout="scroll"
						scroll-height="flex"
						:resizable-columns="true"
					>
						<Column field="year" header="년도" header-style="width: 5%" />
						<Column
							field="crud"
							header="상태"
							header-style="width: 3%"
							body-style="color: red"
						>
							<template #body="row">
								{{ getStateText(row.data) }}
							</template>
						</Column>						
						<Column
							field="dataType"
							header="데이터 형식"
							header-style="width: 5%"
						>
							<template #body="row">
								<Dropdown
									v-model="row.data.dataType"
									class="p-inputtext-sm"
									:options="SELECT_OPTION.INDEX_DATA_TYPES"
									option-value="value"
									option-label="text"
									placeholder="선택"
									@change="
										onChangeMonthDataType(row.data);
										changeRowState(row.data);"
								/>
							</template>
						</Column>
						<Column
							v-for="col in monthBasicDataList"
							:key="col.field"
							:field="col.field"
							:header="col.header"
							header-style="width: 4%"
						>
							<template #body="row">
								<InputText
									v-if="row.data.monthDataList?.[col.index].dataType === 'TXT'"
									v-model="row.data.monthDataList[col.index].dataText"
									class="p-inputtext-sm"
									type="text"
								 	@change="changeRowState(row.data)"
								/>
								<InputNumber
									v-if="row.data.monthDataList?.[col.index].dataType === 'NUM'"
									v-model="row.data.monthDataList[col.index].dataText"
									mode="decimal"
									:min-fraction-digits="0"
									:max-fraction-digits="3"
									input-class="p-inputtext-sm"
							
									@input="changeRowState(row.data)"
								/>
								<Checkbox
									v-else-if="row.data.monthDataList?.[col.index].dataType === 'CHK'"
									v-model="row.data.monthDataList[col.index].dataText"
									:binary="true"
									true-value="Y"
									false-value="N"
								 	@change="changeRowState(row.data)"
								/>
							</template>
						</Column>
						<template #empty>항목이 없습니다.</template>
					</DataTable>
				</div>
			 
			</div>
			<template #footer>
				<!--<PButton
					type="button"
					class="p-button-sm p-button-outlined"
					:badge="'' + approvalMonthList.length"
					badge-class="p-badge-danger"
					label="결재 예정 목록"
					@click="openApprovalMonthPopup"
				/>
				<a
					href="#none"
					class="btn_save"
					@click.prevent="addApprovalMonthRows"
					style="margin-left: 0.4rem"
				>
					결재 예정 목록에 추가
				</a> &nbsp;&nbsp;-->
				<!-- <PButton label="결재하기" icon="pi pi-check" class="p-button-sm p-btn-color-s" @click="doApproval" /> -->
				<PButton
					label="저장"
					icon="pi pi-check"
					class="p-button-text p-button-sm p-btn-color-c"
					@click="saveMonthData"
				/>

			</template>
 	</PDialog>
 
	<!--전년/전월 비교-->
	<PDialog
		v-model:visible="ui.isOpenDataCheckPopup"
		header="전년/전월 비교"
		:modal="true"
	>

		<div class="input_lg">
			<span class="dot_text">등록방식</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm"
					:model-value="registerFormSeq"
					:options="registerList"
					option-value="cdVal"
					option-label="cdNm"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeFormRegister"
				/>	
			<span class="dot_text">파일첨부</span>
			<div class="f_upload_btn" style="width: 20%;height: 40px;">
				<div>
					<span
						v-if="this.formFileSeq"
						class="f_name"
					>{{ this.formFileNm }}
					</span>
					<span v-else class="f_name">선택된 파일 없음</span>
				
					<div
						v-if="this.formFileSeq"
						class="pi pi-times" style="color: red;margin-right: 10px;"
						@click="deleteFormFileInfo()"
					/>
				</div>	
				<div style="height: 37px;">	
					<FileUpload 
						mode="basic"
						name="demo[]"
						:multiple="false"
						:auto="true"
						:custom-upload="true"
						:max-file-size="100000000"
						choose-label="파일선택"
						style="height: 30px;width:116px"
						@uploader="uploadFormFile($event)"
					/>
				</div>
			</div>
			<PButton
					label="적용"
					icon="pi pi-check"
					class="p-button-text p-button-sm p-btn-color-c"
					@click="getCheckUploadData"
				/>
		</div>
 		<div style="height: 30px"></div>
		<div class="input_lg">
			 {{this.saveUploadYear }} 
		</div>
		<br>
	 	<!--년도별--> 
		<div v-if="this.registerFormSeq == 'Y'" class="border_box" style="width: 95vw; height: 50vh">
			<div class="list_area" style="width: 45%; float: left; overflow-x:auto;">
				<div>이전 데이터</div>	
				<br />
				<DataTable
					:value="beforeDataList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
				>
					<Column field="indexSeq" header="번호" />
					<Column field="indexNm" header="인덱스" />
					<Column
						field="dataType"
						header="데이터 형식"
						header-style="width: 6%"
					>
						<template #body="row">
							{{ getDataTypeNm(row.data.dataType) }}
						</template>
					</Column>
					<Column field="dataText" header="값" />
					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
			<div class="list_area" style="width: 45%; float: right;overflow">
				<div>입력 데이터</div>
				<br />
				<DataTable
					:value="afterDataList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
					id=""
				>
					<Column field="indexSeq" header="번호" />
					<Column field="indexNm" header="인덱스" />
					<Column
						field="dataType"
						header="데이터 형식"
						header-style="width: 6%"
					>
						<template #body="row">
							{{ getDataTypeNm(row.data.dataType) }}
						</template>
					</Column>
					<Column field="dataText" header="값" />
					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
			<br>
	 
		</div>

		<!--월별-->
		<div v-else class="border_box" style="width: 90vw; height: 50vh">
			<div class="list_area" style="width: 49%; float: left; overflow-x:auto;">
				<div>이전 데이터</div>	
				<br />
				<DataTable
					:value="beforeDataList"
				 
 				>
					<Column field="indexSeq" header="번호"   />
 					<Column field="indexNm" header="인덱스"   />
					<Column
						field="dataType"
						header="형식"
						header-style="width: 6%"
					>
						<template #body="row">
							{{ getDataTypeNm(row.data.dataType) }}
						</template>
					</Column>
					<Column field="month1" header="1월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month1) }}
							</div>
							<div v-else>
								{{ row.data.month1 }}
							</div>
						</template>	
					</Column>
					<Column field="month2" header="2월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month2) }}
							</div>
							<div v-else>
								{{ row.data.month2 }}
							</div>
						</template>	
					</Column>
					<Column field="month3" header="3월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month3) }}
							</div>
							<div v-else>
								{{ row.data.month3 }}
							</div>
						</template>	
					</Column>
					<Column field="month4" header="4월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month4) }}
							</div>
							<div v-else>
								{{ row.data.month4 }}
							</div>
						</template>	
					</Column>
					<Column field="month5" header="5월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month5) }}
							</div>
							<div v-else>
								{{ row.data.month5 }}
							</div>
						</template>	
					</Column>
					<Column field="month6" header="6월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month6) }}
							</div>
							<div v-else>
								{{ row.data.month6 }}
							</div>
						</template>	
					</Column>
					<Column field="month7" header="7월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month7) }}
							</div>
							<div v-else>
								{{ row.data.month7 }}
							</div>
						</template>	
					</Column>
					<Column field="month8" header="8월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month8) }}
							</div>
							<div v-else>
								{{ row.data.month8 }}
							</div>
						</template>	
					</Column>
					<Column field="month9" header="9월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month9) }}
							</div>
							<div v-else>
								{{ row.data.month9 }}
							</div>
						</template>	
					</Column>
					<Column field="month10" header="10월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month10) }}
							</div>
							<div v-else>
								{{ row.data.month10 }}
							</div>
						</template>	
					</Column>
					<Column field="month11" header="11월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month11) }}
							</div>
							<div v-else>
								{{ row.data.month11 }}
							</div>
						</template>	
					</Column>
					<Column field="month12" header="12월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								{{ getDataNum(row.data.month12) }}
							</div>
							<div v-else>
								{{ row.data.month12 }}
							</div>
						</template>	
					</Column>
					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
			<div class="list_area" style="width: 50%; float: right">
				<div>입력 데이터</div>
				<br />
				<DataTable
					:value="afterDataList"
					 
				>
					<Column field="indexSeq" header="번호" />
					<Column field="indexNm" header="인덱스" />
					<Column
						field="dataType"
						header="형식"
						header-style="width: 6%"
					>
						<template #body="row">
							{{ getDataTypeNm(row.data.dataType) }}
						</template>
					</Column>
					<Column field="month1" header="1월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
 
								{{ getDataNum(row.data.month1) }}
							</div>
							<div v-else>
								{{ row.data.month1 }}
							</div>
						</template>	
					</Column>
					<Column field="month2" header="2월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth1 > row.data.month2 || row.data.afterMonth1 < row.data.month2">
									<span style="color:red;">{{ getDataNum(row.data.month2) }} {{ insertIndexInfo("2월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month2) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month2 }}
							</div>
						</template>	
					</Column>
					<Column field="month3" header="3월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth2 > row.data.month3 || row.data.afterMonth2 < row.data.month3">
									<span style="color:red;">{{ getDataNum(row.data.month3) }}  {{ insertIndexInfo("3월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month3) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month3 }}
							</div>
						</template>	
					</Column>
					<Column field="month4" header="4월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth3 > row.data.month4 || row.data.afterMonth3 < row.data.month4">
									<span style="color:red;">{{ getDataNum(row.data.month4) }}  {{ insertIndexInfo("4월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month4) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month4 }}
							</div>
						</template>	
					</Column>
					<Column field="month5" header="5월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth4 > row.data.month5 || row.data.afterMonth4 < row.data.month5">
									<span style="color:red;">{{ getDataNum(row.data.month5) }}  {{ insertIndexInfo("5월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month5) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month5 }}
							</div>
						</template>	
					</Column>
					<Column field="month6" header="6월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth5 > row.data.month6 || row.data.afterMonth5 < row.data.month6">
									<span style="color:red;">{{ getDataNum(row.data.month6) }}  {{ insertIndexInfo("6월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month6) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month6 }}
							</div>
						</template>	
					</Column>
					<Column field="month7" header="7월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth6 > row.data.month7 || row.data.afterMonth6 < row.data.month7">
									<span style="color:red;">{{ getDataNum(row.data.month7) }}  {{ insertIndexInfo("7월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month7) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month7 }}
							</div>
						</template>	
					</Column>
					<Column field="month8" header="8월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth7 > row.data.month8 || row.data.afterMonth7 < row.data.month8">
									<span style="color:red;">{{ getDataNum(row.data.month8) }}  {{ insertIndexInfo("8월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month8) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month8 }}
							</div>
						</template>	
					</Column>
					<Column field="month9" header="9월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth8 > row.data.month9 || row.data.afterMonth8 < row.data.month9">
									<span style="color:red;">{{ getDataNum(row.data.month9) }}  {{ insertIndexInfo("9월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month9) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month9 }}
							</div>
						</template>	
					</Column>
					<Column field="month10" header="10월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth9 > row.data.month10 || row.data.afterMonth9 < row.data.month10">
									<span style="color:red;">{{ getDataNum(row.data.month10) }}  {{ insertIndexInfo("10월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month10) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month10 }}
							</div>
						</template>	
					</Column>
					<Column field="month11" header="11월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth10 > row.data.month11 || row.data.afterMonth10 < row.data.month11">
									<span style="color:red;">{{ getDataNum(row.data.month11) }}  {{ insertIndexInfo("11월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month11) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month11 }}
							</div>
						</template>	
					</Column>
					<Column field="month12" header="12월">
						<template #body="row">
							<div v-if="row.data.dataType === 'NUM'">
								<div v-if="row.data.beforeMonth11 > row.data.month12 || row.data.afterMonth11 < row.data.month12">
									<span style="color:red;">{{ getDataNum(row.data.month12) }}  {{ insertIndexInfo("12월", row.data.indexNm) }}</span>
								</div>
								<div v-else>
									{{ getDataNum(row.data.month12) }}
								</div> 										
							</div>
							<div v-else>
								{{ row.data.month12 }}
							</div>
						</template>	
					</Column>
			
					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
		</div>
		<br>
		<div class="input_lg" style="text-align: center;">
			등록한 데이터를 다시 한번 확인하셨습니까?
			<Checkbox  
				v-model="this.uploadChkYn"
				true-value="Y"
				false-value="N"
				:binary="true"
				@change="changeUploadChkYn()"
			/>	 
		</div>
		<template #footer> 
			<PButton
				label="저장"
				icon="pi pi-check"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="checkUploadIndexData"
			/>
			<PButton
				label="취소"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="closeDataCheckPopup"
			/>
		</template>
	</PDialog>
 
	<!--sap연동-->
	<PDialog
		v-model:visible="ui.isOpenSapInfoPopup"
		header="SAP 연동"
		:modal="true"
	>
		<div class="input_lg">
			<span class="dot_text">연도 선택</span>
			<select
				class="p-dropdown p-component p-inputwrapper p-inputtext-sm"
				scroll-height="300px"
				style="width: 14em"
				name="saphryear"
			><option v-for="item in yearList">{{ item.year }}</option>
			</select>
			<PButton
				label="검색"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="getSaphrinfo"
				style="height: 33px;"
			/>
		</div>
		<div style="height: 30px"></div>

		<div class="border_box" style="width: 80vw; height: 60vh">
			<div class="list_area" style="width: 45%; float: left">
				<div>지표데이터</div>
				<br />
				<DataTable
					:value="matchSapList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
				>
					<Column field="num" header="번호" />
					<Column field="categoryNm" header="카테고리" />
					<Column field="keyIssueNm" header="키" />
					<Column field="indexNm" header="인덱스" />
					<Column field="indexValue" header="값" />
					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
			<div class="list_area" style="width: 45%; float: right">
				<div>SAP데이터</div>
				<br />
				<DataTable
					:value="sapList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
					id="sapTable"
				>
					<Column field="num" header="번호" />
					<Column field="categoryNm" header="카테고리" />
					<Column field="keyIssueNm" header="키" />
					<Column field="indexNm" header="인덱스" />
					<Column field="indexValue" header="값" />

					<template #empty>항목이 없습니다.</template>
				</DataTable>
			</div>
		</div>
		<template #footer> 
			<PButton
				label="적용"
				icon="pi pi-check"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="saveSapData"
			/>
			<PButton
				label="닫기"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="closeSapinfoPopup"
			/>
		</template>
	</PDialog>

	<PDialog
		v-model:visible="ui.isOpenApprovalPopup"
		header="결재 예정 목록"
		:modal="true"
	>
		<div class="border_box" style="width: 80vw; height: 60vh">
			<div class="list_area">
				<DataTable
					:value="approvalList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
				>
					<Column field="indexSeq" header="번호" header-style="width: 3%" />
					<Column
						field="categoryNm"
						header="카테고리"
						header-style="width: 8%"
					/>
					<Column
						field="keyIssueNm"
						header="키 이슈"
						header-style="width: 8%"
					/>
					<Column
						field="indexNm"
						header="인덱스"
						bod-style="text-align:left"
						header-style="width: 12%"
					/>
					<Column field="unitCodeNm" header="단위" header-style="width: 6%" />
					<Column
						field="dataType"
						header="데이터 형식"
						header-style="width: 6%"
					>
						<template #body="row">
							{{ getDataTypeNm(row.data.dataType) }}
						</template>
					</Column>
					<Column
						v-for="col in yearList"
						:key="col.field"
						:field="col.field"
						:header="col.header"
						header-style="width: 7%"
					>
						<template #body="row">
							{{ getIndexYearText(row.data.dataType, row.data[col.field]) }}
						 
						</template>
					</Column>
					<Column field="monthDataPopup" header="월별등록" header-style="width: 4%">
						<template #body="row"    >
							<PButton id="monthDataRegistBtn" v-if="row.data.registerType === 'Y'"  disabled  
								label="월별"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openMonthDataPopup(row.data)"
							/>
							<PButton id="monthDataRegistBtn"  v-else  
								label="월별"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openMonthDataPopup(row.data)"
							/>
						</template>
					</Column>
 					<Column
						field="fileNm"
						header="파일"
						header-style="width: 10%"
						body-style="text-align:left"
					/>
					<Column field="linkUrl" header="링크" body-style="text-align:left" />
					<Column field="linkUrl" header="삭제" header-style="width: 2%">
						<template #body="row">
							<PButton
								icon="pi pi-times"
								class="p-button-rounded p-button-danger p-button-text"
								@click="deleteApprovalRow(row)"
							/>
						</template>
					</Column>
					<template #empty>결재할 항목이 없습니다.</template>
				</DataTable>
			</div>
		</div>
		<template #footer>
			<PButton
				label="결재하기"
				icon="pi pi-check"
				class="p-button-sm p-btn-color-s"
				:disabled="!approvalList.length"
				@click="doApproval"
			/>
			<PButton
				label="닫기"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="closeApprovalPopup"
			/>
		</template>
	</PDialog>


	<PDialog
		v-model:visible="ui.isOpenApprovalMonthPopup"
		header="결재 예정 목록(월별)"
		:modal="true"
	>
		<div class="input_lg">
			<!--{{ monthDataPopupRow }}-->
			<span class="dot_text">카테고리 ></span>
			<span>{{ monthDataPopupRow.categoryNm }}</span>
			<span class="dot_text">키이슈 ></span>
			<span>{{ monthDataPopupRow.keyIssueNm }}</span>
			<span class="dot_text">인덱스 ></span>
			<span>{{ monthDataPopupRow.indexNm }}</span>
		</div>
		<div class="border_box"  style="width: 80vw; height: 60vh">
			<div class="list_area"  >
				<br />
				<DataTable
					:value="approvalMonthList"
					responsive-layout="scroll"
					scroll-height="flex"
					:resizable-columns="true"
				>
					<Column field="year" header="년도" header-style="width: 5%" />
					<Column
						field="crud"
						header="상태"
						header-style="width: 3%"
						body-style="color: red"
					>
						<template #body="row">
							{{ getStateText(row.data) }}
						</template>
					</Column>						
					<Column
						field="dataType"
						header="데이터 형식"
						header-style="width: 5%"
					>
						<template #body="row">
							<Dropdown
								v-model="row.data.dataType"
								class="p-inputtext-sm"
								:options="SELECT_OPTION.INDEX_DATA_TYPES"
								option-value="value"
								option-label="text"
								placeholder="선택"
								@change="
									onChangeMonthDataType(row.data);
								changeRowState(row.data);"
							/>
						</template>
					</Column>
					<Column
						v-for="col in monthBasicDataList"
						:key="col.field"
						:field="col.field"
						:header="col.header"
						header-style="width: 4%"
					>
						<template #body="row">
							<InputText
								v-if="row.data.monthDataList?.[col.index].dataType === 'TXT'"
								v-model="row.data.monthDataList[col.index].dataText"
								class="p-inputtext-sm"
								type="text"
								@change="changeRowState(row.data)"
							/>
							<InputNumber
								v-if="row.data.monthDataList?.[col.index].dataType === 'NUM'"
								v-model="row.data.monthDataList[col.index].dataText"
								mode="decimal"
								:min-fraction-digits="0"
								:max-fraction-digits="3"
								input-class="p-inputtext-sm"
								@input="changeRowState(row.data)"
							/>
							<Checkbox
								v-else-if="row.data.monthDataList?.[col.index].dataType === 'CHK'"
								v-model="row.data.monthDataList[col.index].dataText"
								:binary="true"
								true-value="Y"
								false-value="N"
								@change="changeRowState(row.data)"
							/>
						</template>
					</Column>
					<Column field="linkUrl" header="삭제" header-style="width: 2%">
						<template #body="row">
							<PButton
								icon="pi pi-times"
								class="p-button-rounded p-button-danger p-button-text"
								@click="deleteApprovalMonthRow(row)"
							/>
						</template>
					</Column>
					<template #empty>결재할 항목이 없습니다.</template>
				</DataTable>
			</div>
		</div>
		<template #footer>
			<PButton
				label="결재하기"
				icon="pi pi-check"
				class="p-button-sm p-btn-color-s"
				:disabled="!approvalList.length"
				@click="doApproval"
			/>
			<PButton
				label="닫기"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="closeApprovalMonthPopup"
			/>
		</template>
	</PDialog>
</template>
