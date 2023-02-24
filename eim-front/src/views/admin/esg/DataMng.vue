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
			},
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
			return this.roleCd === 'TEAM';
		},
	},
	watch: {
		categorySeq(seq) {
			this.filteredKeyIssues = this.keyIssues.filter(
				(o) => o.categorySeq === seq,
			);
			this.keyIssueSeq = this.filteredKeyIssues[0].value;
		},
		keyIssueSeq() {
			this.getList();
		},
	},
	mounted() {
		this.init();
	},
	methods: {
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

			console.log('sapList=' + JSON.stringify(this.sapList));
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
			await this.doPostJson('/esg/api/public/getHrdIndexList.eim', {}).then(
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

			const data = {
				years: years,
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
			await Promise.all([this.getYears(), this.getInitData()]);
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
			await this.doPostJson('/esg/getYears.eim', {
				useYn: 'Y',
			}).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							this.yearList = list.map((o) => ({
								year: o.year,
								header: o.year,
								field: 'data_' + o.year,
							}));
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
		async getInitData() {
			const userInfo = SessionUtil.getUserInfo();
			const p = {
				useYn: 'Y',
				delYn: 'N',
				roleCd: userInfo.roleCd,
				orgId: userInfo.orgId,
			};
			await this.doPostJson('/esg/getIndexList.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							let list = response.data.rtnData.list;

							// 카테고리/키 이슈 추출
							const tempArr = [],
								tempArr2 = [],
								categories = [],
								keyIssues = [];
							list.forEach((o) => {
								if (!tempArr.includes(o.categorySeq)) {
									tempArr.push(o.categorySeq);
									categories.push({
										text: o.categoryNm,
										value: o.categorySeq,
									});
								}
								if (!tempArr2.includes(o.keyIssueSeq)) {
									tempArr2.push(o.keyIssueSeq);
									keyIssues.push({
										categorySeq: o.categorySeq,
										value: o.keyIssueSeq,
										text: o.keyIssueNm,
									});
								}
							});
							this.categories = categories;
							this.keyIssues = keyIssues;

							this.categorySeq = categories[0].value;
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
			const userInfo = SessionUtil.getUserInfo();
			const p = {
				categorySeq: this.categorySeq,
				keyIssueSeq: this.keyIssueSeq,
				useYn: 'Y',
				delYn: 'N',
				roleCd: userInfo.roleCd,
				orgId: userInfo.orgId,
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
							});
							this.indexList = list;
						} else {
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

		/**
		 * 팝업
		 */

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
		// 결재 예정 목록 팝업 > 결재하기 버튼
		async doApproval() {
			await this.saveApprovalData();
		},
		// 결재 예정 목록 팝업 > 목록 저장
		async saveApprovalData() {
			if (!this.approvalList.length) {
				this.alert('결재할 항목이 없습니다.');
				return;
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
				// domain = 'http://localhost:8080/';
				domain = 'https://irisdev.dongkuk.com/';
			} else {
				domain = 'https://iris.dongkuk.com/';
			}
			const url = `${domain}approval/legacy/goFormLink.do`;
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
			legacyFormID.value = 'ESG_EIM_INDEX_CHANGE_DATA';
			legacyFormID.type = 'hidden';
			legacyFormID.name = 'legacyFormID';
			approvalForm.appendChild(legacyFormID);

			//7. dataType(JSON/HTML) : 필수
			dataType.value = 'JSON';
			dataType.type = 'hidden';
			dataType.name = 'dataType';
			approvalForm.appendChild(dataType);

			//8. BodyContext : 필수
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
			await this.doPostJson('/esg/api/public/getDataSheetInfo.eim', {}).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const years = response.data.rtnData.years;
						// const categories = response.data.rtnData.categories;
						indexList = response.data.rtnData.indexList;
						const indexYears = response.data.rtnData.indexYears;
						const files = response.data.rtnData.files;

						//비교할 리스트
						this.checkSapList = indexList;

						indexList.forEach((row) => {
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
			<div class="input_lg">
				<span class="dot_text">카테고리</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm mr-2"
					:model-value="categorySeq"
					:options="categories"
					option-value="value"
					option-label="text"
					scroll-height="300px"
					style="width: 14em"
					@change="onChangeCategory"
				/>
				<span class="dot_text">키 이슈</span>
				<Dropdown
					type="text"
					class="p-inputtext-sm"
					:model-value="keyIssueSeq"
					:options="filteredKeyIssues"
					option-value="value"
					option-label="text"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeKeyIssue"
				/>
			</div>

			<div style="text-align: right">
				<PButton
					v-if="isTeamRole"
					type="button"
					class="p-button-sm p-button-outlined"
					:badge="'' + approvalList.length"
					badge-class="p-badge-danger"
					label="결재 예정 목록"
					@click="openApprovalPopup"
				/>
				<PButton
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="ESG Data Sheet 엑셀 다운로드"
					style="margin-left: 0.4rem"
					@click="exportFile"
				/>
				<PButton
					v-if="isSysRole || isOperRole"
					type="button"
					class="p-button-sm p-button-success p-button-outlined"
					label="SAP연동"
					style="margin-left: 0.4rem"
					@click="openSapinfoPopup"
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
						body-style="text-align:left"
						header-style="width: 12%"
					/>
					<!-- <Column field="indexDesc" header="Index 정의 및 참고사항" />-->
					<Column field="unitCodeNm" header="단위" header-style="width: 6%" />
					<Column
						field="dataType"
						header="데이터 형식"
						header-style="width: 7%"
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
									onChangeDataType(row.data);
									changeRowState(row.data);
								"
							/>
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
								input-style="text-align: right"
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
									<FileUpload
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
					<Column field="linkUrl" header="링크" header-style="width: 10%">
						<template #body="row">
							<InputText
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
				v-if="isSysRole || isOperRole"
				href="#none"
				class="btn_save"
				@click.prevent="saveIndexData()"
			>
				저장
			</a>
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

	<PDialog
		v-model:visible="ui.isOpenSapInfoPopup"
		header="SAP 연동"
		:modal="true"
	>
		<div class="input_lg">
			<span class="dot_text">SAP연도 선택</span>
			<select
				class="p-dropdown p-component p-inputwrapper p-inputtext-sm"
				scroll-height="300px"
				style="width: 14em"
				name="saphryear"
			>
				<option v-for="item in yearList">{{ item.year }}</option>
			</select>
			<PButton
				label="검색"
				icon="pi pi-times"
				class="p-button-text p-button-sm p-btn-color-c"
				@click="getSaphrinfo"
				style="height: 33px; width: 90px"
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
						body-style="text-align:left"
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
</template>
