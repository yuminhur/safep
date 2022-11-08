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
		};
	},
	computed: {
		years() {
			return this.yearList.map((o) => o.year);
		},
		modifiedIndexList() {
			return this.indexList.filter((o) => 'CUD'.includes(o.crud));
		},
	},
	watch: {
		categorySeq(seq) {
			this.filteredKeyIssues = this.keyIssues.filter(
				(o) => o.categorySeq === seq,
			);
			this.keyIssueSeq = this.filteredKeyIssues[0].keyIssueSeq;
		},
		keyIssueSeq() {
			this.getList();
		},
	},
	mounted() {
		this.init();
	},
	methods: {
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
				userYn: 'Y',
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
										categorySeq: o.categorySeq,
										categoryNm: o.categoryNm,
									});
								}
								if (!tempArr2.includes(o.keyIssueSeq)) {
									tempArr2.push(o.keyIssueSeq);
									keyIssues.push({
										categorySeq: o.categorySeq,
										keyIssueSeq: o.keyIssueSeq,
										keyIssueNm: o.keyIssueNm,
									});
								}
							});
							this.categories = categories;
							this.keyIssues = keyIssues;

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
		// 인덱스 목록 조회
		async getIndexList() {
			const userInfo = SessionUtil.getUserInfo();
			const p = {
				categorySeq: this.categorySeq,
				keyIssueSeq: this.keyIssueSeq,
				userYn: 'Y',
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
			row.fileSeq = null;
			row.fileNm = null;
		},
		// async downloadExcel() {
		// 	const f = await (
		// 		await fetch('https://sheetjs.com/pres.xlsx')
		// 	).arrayBuffer();
		// 	const wb = read(f);
		// 	const data = utils.sheet_to_json(wb.Sheets[wb.SheetNames[0]]);
		// 	console.log(data);
		// },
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
				views: [{ state: 'frozen', xSplit: 1 }],
				headerFooter: {
					firstHeader: 'Hello Exceljs',
					firstFooter: 'Hello World',
				},
			});

			const rawData = [
				{ header: 'order_id', data: ['12345678', '12345679', '12345680'] },
				{ header: 'store_id', data: ['storeA', 'storeB', 'storeC'] },
				{ header: 'country_id', data: ['KR', 'KR', 'KR'] },
				{ header: 'price', data: ['15000', '10000', '20000'] },
			];

			rawData.forEach((data, index) => {
				worksheet.getColumn(index + 1).values = [data.header, ...data.data];
			});

			await workbook.xlsx.writeFile(`./테스트.xlsx`);
		},

		/**
		 * ESG Data Sheet 엑셀 다운로드
		 */
		// 버튼 클릭한 경우
		async exportFile() {
			try {
				const list = await this.getDataSheetInfo();

				// 엑셀 생성
				const workbook = new ExcelJS.Workbook();
				// 생성자
				workbook.creator = 'ESG 지표관리 시스템';
				// 최종 수정자
				workbook.lastModifiedBy = 'ESG 지표관리 시스템';
				// 생성일(현재 일자로 처리)
				workbook.created = new Date();
				// 수정일(현재 일자로 처리)
				workbook.modified = new Date();

				// addWorksheet() 함수를 사용하여 엑셀 시트를 추가한다.
				// 엑셀 시트는 순차적으로 생성된다.
				workbook.addWorksheet('ESG Data');
				// workbook.addWorksheet('Sheet Two');
				// workbook.addWorksheet('Sheet Three');

				// 엑셀 시트를 접근하는 방법은 세 가지 방법이 존재한다.
				// 1. getWorksheet() 함수에서 시트 명칭 전달
				const sheetOne = workbook.getWorksheet('ESG Data');
				// 2. getWorksheet() 함수에서 시트 인덱스 전달
				// const sheetTwo = workbook.getWorksheet(1);
				// 3. 대괄호 표기법
				// const sheetThree = workbook.worksheets[2];
				// removeWorksheet() 함수를 사용하여 엑셀 시트를 제거한다.
				// workbook.removeWorksheet(sheetThree.id);

				// 컬럼 설정
				// header: 엑셀에 표기되는 이름
				// key: 컬럼을 접근하기 위한 key
				// hidden: 숨김 여부
				// width: 컬럼 넓이
				sheetOne.columns = [
					{ header: '카테고리', key: 'categoryNm', width: 10 },
					{ header: 'Key Issue', key: 'keyIssueNm', width: 10 },
					{ header: 'Index', key: 'indexNm', width: 10 },
					{
						header: 'Index 정의 및 참고사항',
						key: 'indexDesc',
						width: 30,
						// 스타일 설정
						// style: {
						// 	// Font 설정
						// 	font: { name: 'Arial Black', size: 20 },
						// 	// Borders 설정
						// 	border: {
						// 		top: { style: 'thin', color: { argb: 'FF00FF00' } },
						// 		left: { style: 'thin', color: { argb: 'FF00FF00' } },
						// 		bottom: { style: 'thin', color: { argb: 'FF00FF00' } },
						// 		right: { style: 'thin', color: { argb: 'FF00FF00' } },
						// 	},
						// 	// Fills 설정
						// 	fill: {
						// 		type: 'pattern',
						// 		fgColor: { argb: 'FFFFFF00' },
						// 		bgColor: { argb: 'FF0000FF' },
						// 	},
						// },
					},
					{ header: '단위', key: 'unitCodeNm', width: 4 },
				];

				const borderStyle = {
					top: { style: 'thin' },
					left: { style: 'thin' },
					bottom: { style: 'thin' },
					right: { style: 'thin' },
				};

				list.forEach((item, index) => {
					sheetOne.addRow(item);

					// // 추가된 행의 컬럼 설정(헤더와 style이 다를 경우)
					// for (let loop = 1; loop <= 4; loop++) {
					// 	const col = sheetOne.getRow(index + 2).getCell(loop);
					// 	col.border = borderStyle;
					// 	col.font = { name: 'Arial Black', size: 40 };
					// }
				});

				workbook.xlsx.writeBuffer().then((data) => {
					const blob = new Blob([data], {
						type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
					});
					const url = window.URL.createObjectURL(blob);
					const anchor = document.createElement('a');
					anchor.href = url;
					anchor.download = `테스트.xlsx`;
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

						indexList.forEach((row) => {
							years.forEach((y) => {
								const item = indexYears.find(
									(iy) => iy.indexSeq === row.indexSeq && iy.year === y.year,
								);
								// row.unitNm = this.getUnitCodeNm(item);
								row['data_' + y.year] = this.getIndexYearText(item);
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
			console.log(indexList);
			return indexList;
		},
		getUnitCodeNm(item) {
			return item.unitCodeCd === 'NONE' ? '' : item.unitCodeNm;
		},
		getIndexYearText(item, year) {
			let r = '';
			if (item) {
				const data = item?.['data_' + year];
				switch (item.dataType) {
					case 'TXT':
						r = data ?? '';
						break;
					case 'NUM':
						r = data != null ? this.$numeral(data).format('0,0[.][000]') : null;
						break;
					case 'CHK':
						r = data === 'Y' ? '✓' : '';
						break;
					case 'NON':
						r = null;
						break;
				}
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
					:options="filteredKeyIssues"
					option-value="keyIssueSeq"
					option-label="keyIssueNm"
					scroll-height="300px"
					style="width: 16em"
					@change="onChangeKeyIssue"
				/>
			</div>
			<div style="text-align: right">
				<PButton @click="exportFile">ESG Data Sheet 엑셀 다운로드</PButton>
			</div>
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="list_area">
				<DataTable :value="indexList">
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
						header-style="width: 8%"
					>
						<template #body="row">
							<Dropdown
								v-model="row.data.dataType"
								class="p-inputtext-sm"
								:options="SELECT_OPTIONS.INDEX_DATA_TYPE"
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
						:field="col.field"
						:header="col.header"
						:key="col.field"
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
					<Column field="linkUrl" header="링크" header-style="width: 12%">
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
			<a href="#none" class="btn_save" @click.prevent="saveIndexData()">저장</a>
		</div>
	</div>
</template>
