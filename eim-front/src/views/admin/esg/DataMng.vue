<script>
/**
 * 관리자 > ESG 지표관리 > 인덱스별 데이터 관리
 */
import { WebUtil } from '@/utils/webUtil.js';

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';
import InputNumber from 'primevue/inputnumber';
import Button from 'primevue/button';
import Dialog from 'primevue/dialog';
import FileUpload from 'primevue/fileupload';

export default {
	components: {
		InputText,
		InputNumber,
		Dropdown,
		DataTable,
		Column,
		Checkbox,
		Button,
		Dialog,
		FileUpload,
	},
	data() {
		return {
			years: ['2019', '2020', '2021'],
			YEARS: [
				{
					field: 'data_2019',
					header: '2019',
				},
				{
					field: 'data_2020',
					header: '2020',
				},
				{
					field: 'data_2021',
					header: '2021',
				},
			],
			searchParam: {
				indexNm: '',
			},
			categories: [],
			categorySeq: null,
			keyIssues: [],
			keyIssueSeq: null,

			files: [],
			list: [],
			noDataBase: '',
		};
	},
	computed: {},
	// watch: {
	// 	list: {
	// 		handler(val, oldVal) {
	// 			console.log('book list changed');
	// 			console.log(val);
	// 			console.log(oldVal);
	// 		},
	// 		deep: true,
	// 	},
	// },
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			this.initData();
			await this.getList();
		},
		initData() {
			if (WebUtil.isNotNull(this.userId)) {
				this.searchParam.userId = this.userId;
			} else {
				alert('로그인 사용자 정보 입수 실패');
				return false;
			}
		},
		// 목록 조회
		async getList() {
			await this.getFiles();
			await this.getIndices();
			await this.getIndexYears();
		},
		// 첨부파일 조회
		async getFiles() {
			const p = {
				fileGroupCodeCd: 'ESG_INDEX',
				useYn: 'Y',
				delYn: 'N',
			};
			await this.doPost('/common/getFiles.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.files = response.data.rtnData.list;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					this.alert(error.response.data.rtnMsg);
				},
			);
		},
		// 인덱스 목록 조회
		async getIndices() {
			const p = {
				userYn: 'Y',
				delYn: 'N',
			};
			await this.doPost('/esg/getIndices.eim', p).then(
				(response) => {
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((item) => {
								item.crud = 'R';
								item.fileCrud = 'R';
								this.years.forEach((year) => {
									item['data_' + year] = null;
								});

								const file = this.files.find(
									(o) => o.fileGroupKey == item.indexSeq,
								);
								item.fileSeq = file?.fileSeq ?? null;
								item.fileNm = file?.originalFileNm ?? null;
							});
							this.list = list;
						} else {
							this.noDataBase = '조회된 데이터가 없습니다.';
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
		// 연도별 데이터 조회
		async getIndexYears() {
			const p = {
				indexSeqs: this.list.map((o) => o.indexSeq),
				years: this.years,
			};
			await this.doPost('/esg/getIndexYears.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const yearList = response.data.rtnData.list;
						this.list.forEach((o) => {
							const list2 = yearList.filter((y) => y.indexSeq === o.indexSeq);
							this.years.forEach((year) => {
								const data = list2.find((y) => y.year === year);
								o['data_' + year] = data?.dataText ?? '';
							});
						});
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 저장
		async saveIndexData() {
			// const b = this.validateForm();
			// if (!b) {
			// 	return false;
			// }

			const updateList = this.list.filter((o) => 'CUD'.includes(o.crud));
			updateList.forEach((o) => {
				o.userId = this.userId;
			});

			const param = {
				list: updateList,
				years: this.years,
			};
			await this.doPost('/esg/saveIndexData.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getList();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					this.alert(error.response.data.rtnMsg);
				},
			);
		},
		// 유효성 체크
		validateForm() {
			const b = this.list.some((row, i) => {
				if (row.indexNm.trim() === '') {
					this.alert(i + 1 + ' 번째 행 인덱스명을 입력해 주세요.');
					return true;
				}
			});
			return !b;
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
			this.years.forEach((y) => {
				switch (item.dataType) {
					case 'TXT':
						item['data_' + y] = '';
						break;
					case 'NUM':
						item['data_' + y] = null;
						break;
					case 'CHK':
						item['data_' + y] = 'N';
						break;
					case 'NON':
						item['data_' + y] = null;
						break;
				}
			});
		},
		myUploader(e, row) {
			const formData = new FormData();

			e.files.forEach((f) => {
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
		deleteFile(row) {
			row.crud = 'U';
			row.fileCrud = 'D';
			row.fileSeq = null;
			row.fileNm = null;
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="border_box_n">
			<div class="tit_d">인덱스별 데이터 관리</div>

			<!--				<div class="input_lg">-->
			<!--					<span class="dot_text">인덱스</span>-->
			<!--					<InputText-->
			<!--						v-model="searchParam.indexNm"-->
			<!--						class="p-inputtext-sm"-->
			<!--						type="text"-->
			<!--						placeholder="메뉴번호 또는 메뉴명 검색"-->
			<!--						@keyup.enter="getKeyIssues()"-->
			<!--					/>-->
			<!--					<a href="#none" @click.prevent="getKeyIssues()">검색</a>-->
			<!--				</div>-->
			<!--				<div class="line"></div>-->

			<!--				<Toolbar class="mb-4">-->
			<!--					<template #start>-->
			<!--						<label for="search-category-seq">카테고리:</label>-->
			<!--						<Dropdown-->
			<!--							id="search-category-seq"-->
			<!--							v-model="categorySeq"-->
			<!--							class="p-inputtext-sm mr-2"-->
			<!--							type="text"-->
			<!--							:options="categories"-->
			<!--							option-value="categorySeq"-->
			<!--							option-label="categoryNm"-->
			<!--							placeholder="선택해 주세요."-->
			<!--							style="width: 12em"-->
			<!--						/>-->
			<!--						<label for="search-key-issue-seq">키 이슈:</label>-->
			<!--						<Dropdown-->
			<!--							id="search-key-issue-seq"-->
			<!--							v-model="keyIssueSeq"-->
			<!--							class="p-inputtext-sm ml-2"-->
			<!--							type="text"-->
			<!--							:options="keyIssues"-->
			<!--							option-value="keyIssueSeq"-->
			<!--							option-label="keyIssueNm"-->
			<!--							placeholder="선택해 주세요."-->
			<!--							style="width: 20em"-->
			<!--						/>-->
			<!--					</template>-->
			<!--					<template #end></template>-->
			<!--				</Toolbar>-->
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="list_area">
				<DataTable :value="list">
					<Column
						field="crud"
						header="상태"
						headerStyle="width: 4rem"
						bodyStyle="color: red"
					>
						<template #body="row">
							{{ getStateText(row.data) }}
						</template>
					</Column>
					<Column field="categoryNm" header="카테고리"></Column>
					<Column field="keyIssueNm" header="키 이슈"></Column>
					<Column field="indexNm" header="인덱스" bodyStyle="text-align:left" />
					<!-- <Column field="indexDesc" header="Index 정의 및 참고사항" />-->
					<Column field="unitCodeNm" header="단위" />
					<Column field="dataType" header="데이터 형식">
						<template #body="row">
							<Dropdown
								v-model="row.data.dataType"
								class="p-inputtext-sm"
								:options="SELECT_OPTIONS.INDEX_DATA_TYPE"
								option-value="value"
								option-label="text"
								placeholder="선택"
								style="width: 6em"
								@change="
									onChangeDataType(row.data);
									changeRowState(row.data);
								"
							/>
						</template>
					</Column>
					<Column
						v-for="col in YEARS"
						:field="col.field"
						:header="col.header"
						:key="col.field"
					>
						<template #body="row">
							<InputText
								class="p-inputtext-sm"
								v-if="row.data.dataType === 'TXT'"
								v-model="row.data[col.field]"
								type="text"
								style="width: 10em"
								@change="changeRowState(row.data)"
							/>
							<InputNumber
								v-if="row.data.dataType === 'NUM'"
								v-model="row.data[col.field]"
								mode="decimal"
								:min-fraction-digits="0"
								:max-fraction-digits="3"
								input-class="p-inputtext-sm"
								input-style="width: 10em; text-align: right"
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
					<Column field="file" header="파일" header-style="width: 16rem">
						<template #body="row">
							<div class="f_upload_btn">
								<div class="f_txt_bx">
									<a
										class="f_name"
										:href="`/common/api/public/downloadFile.eim?fileSeq=${row.data.fileSeq}`"
										:download="row.data.fileNm"
										v-if="row.data.fileSeq && row.data.fileCrud === 'R'"
									>
										{{ row.data.fileNm }}
									</a>
									<span
										class="f_name"
										v-else-if="
											row.data.fileCrud === 'C' || row.data.fileCrud === 'U'
										"
									>
										{{ row.data.fileNm }}
									</span>
									<span class="f_name" v-else>선택된 파일 없음</span>
									<!-- 삭제 버튼 -->
									<Button
										class="pi pi-times"
										v-if="row.data.fileSeq"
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
										@uploader="myUploader($event, row.data)"
										choose-label="파일선택"
									/>
								</div>
							</div>
						</template>
					</Column>
					<Column field="linkUrl" header="링크" headerStyle="min-width: 6rem">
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
					<Column field="updateId" header="수정자" headerStyle="width: 8rem" />
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a href="#none" class="btn_save" @click.prevent="saveIndexData()">저장</a>
		</div>
	</div>
</template>
