<script>
/**
 * 관리자 > ESG 지표관리 > 인덱스별 데이터 관리
 */
import { WebUtil } from '@/utils/webUtil.js';

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Row from 'primevue/row';
import ColumnGroup from 'primevue/columngroup';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';
// import { SessionUtil } from '@/utils/sessionUtil';
import InputNumber from 'primevue/inputnumber';

import Toolbar from 'primevue/toolbar';
import Button from 'primevue/button';
import Textarea from 'primevue/textarea';
import Dialog from 'primevue/dialog';

export default {
	components: {
		InputText,
		InputNumber,
		Dropdown,
		DataTable,
		Row,
		ColumnGroup,
		Column,
		Checkbox,
		Toolbar,
		Button,
		Textarea,
		Dialog,
	},
	data() {
		return {
			YEARS: [
				{
					field: 'data2019',
					header: '2019',
				},
				{
					field: 'data2020',
					header: '2020',
				},
				{
					field: 'data2021',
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
			indices: [],
			noDataBase: '',
			// 단위
			unitCodeCds: [],
			// 주관부서 팝업
			orgList: [],
			isOpenOrgPopup: false,
			orgPopupRow: null,
			selectedOrgs: null,
			ynCdList: [
				{
					key: 'Y',
					val: '예',
				},
				{
					key: 'N',
					val: '아니오',
				},
			],
		};
	},
	computed: {
		newList() {
			return this.indices.filter((o) => o.crud === 'I');
		},
		allChecked: {
			get: function () {
				return (
					this.newList.length &&
					this.newList.length ===
						this.newList.filter((o) => o.chkYn === 'Y').length
				);
			},
			set: function (b) {
				this.newList.forEach((o) => (o.chkYn = b ? 'Y' : 'N'));
			},
		},
		categoryNm() {
			return this.categories.find((o) => o.categorySeq === this.categorySeq)
				.categoryNm;
		},
		keyIssueNm() {
			return this.keyIssues.find((o) => o.keyIssueSeq === this.keyIssueSeq)
				.keyIssueNm;
		},
	},
	watch: {
		categorySeq() {
			this.getKeyIssues();
		},
		keyIssueSeq() {
			this.getIndices();
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			this.unitCodeCds = await this.getCommonCodes('UNIT');
			await this.getOrgTree();
			this.getCategories();
			this.initData();
		},
		initData() {
			this.indices = [];

			if (WebUtil.isNotNull(this.userId)) {
				this.searchParam.userId = this.userId;
			} else {
				alert('로그인 사용자 정보 입수 실패');
				return false;
			}
		},
		// 단위 공통코드 조회
		async getUnitCodeCds() {
			const p = {
				parentCodeId: 'UNIT',
			};
			await this.doPost('/sys/code/getCodeList.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.unitCodeCds = response.data.rtnData.list;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 부서 목록 조회
		async getOrgTree() {
			this.doPost('/common/getOrgTree.eim', {}).then(
				(response) => {
					this.orgList = response.data.rtnData;
				},
				(error) => {
					console.log(error);
				},
			);
		},
		getRowObject() {
			return {
				crud: 'I',
				chkYn: 'N',
				indexSeq: null,
				categorySeq: this.categorySeq,
				categoryNm: this.categoryNm,
				keyIssueSeq: this.keyIssueSeq,
				keyIssueNm: this.keyIssueNm,
				indexNm: '',
				indexDesc: '',
				unitCodeCd: 'NONE',
				orderNo: null,
				orgId: null,
				orgNm: '',
				useYn: 'Y',
				delYn: 'N',
				createId: this.userId,
				updateId: null,
			};
		},
		// 카테고리 목록 조회
		async getCategories() {
			const p = {
				useYn: 'Y',
				delYn: 'N',
			};
			await this.doPost('/esg/getCategories.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
						this.categories = list;
						this.categorySeq = list[0].categorySeq;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 키 이슈 목록 조회
		async getKeyIssues() {
			const p = {
				categorySeq: this.categorySeq,
				useYn: 'Y',
				delYn: 'N',
			};
			await this.doPost('/esg/getKeyIssues.eim', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const list = response.data.rtnData.list;
						this.keyIssues = list;
						this.keyIssueSeq = list[0].keyIssueSeq;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					alert(error.response.data.rtnMsg);
				},
			);
		},
		// 인덱스 목록 조회
		async getIndices() {
			const p = {
				keyIssueSeq: this.keyIssueSeq,
				indexNm: this.searchParam.indexNm,
				delYn: 'N',
			};
			await this.doPost('/esg/getIndices.eim', p).then(
				(response) => {
					this.initData();
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((item) => {
								item.crud = 'U';
								item.chkYn = 'N';
								item.orgNm =
									this.orgList.find((o) => o.orgId === item.orgId)?.orgNm ?? '';
							});
							this.indices = list;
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
		// 저장
		async saveKeyIssues() {
			const b = this.validateForm();
			if (!b) {
				return false;
			}

			this.indices.forEach((o, i) => {
				o.orderNo = i + 1;
				if (o.crud === 'U') o.updateId = this.userId;
			});

			await this.doPost('/esg/saveIndices.eim', this.indices).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getIndices();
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
			const b = this.indices.some((row, i) => {
				if (row.indexNm.trim() === '') {
					this.alert(i + 1 + ' 번째 행 인덱스명을 입력해 주세요.');
					return true;
				}
			});
			return !b;
		},
		// 행추가
		addRow() {
			this.indices.push(this.getRowObject());
		},
		// 행삭제
		delRow() {
			this.indices = this.indices.filter((item) => item.chkYn === 'N');
		},
		// 주관부서 선택 팝업
		openOrgPopup(row) {
			this.orgPopupRow = row;
			this.isOpenOrgPopup = true;
		},
		closeOrgPopup() {
			this.isOpenOrgPopup = false;
		},
		selectOrg() {
			this.orgPopupRow.orgId = this.selectedOrgs[0].orgId;
			this.orgPopupRow.orgNm = this.selectedOrgs[0].orgNm;
			this.closeOrgPopup();
		},
	},
};
</script>

<template>
	<div class="w1800 center cont">
		<div class="tit_a">인덱스별 데이터 관리</div>
		<br /><br />
		<div class="box_wrap">
			<div class="border_box">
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

				<div class="header_btns" style="text-align: right">
					<a class="table_icons" @click="addRow()"
						><i class="pi pi-plus"></i
					></a>
					<a class="table_icons" @click="delRow()"
						><i class="pi pi-minus"></i
					></a>
				</div>

				<div class="list_area">
					<DataTable :value="indices">
						<!-- <Column field="categorySeq" header="번호"></Column>-->
						<Column field="categoryNm" header="카테고리"></Column>
						<Column field="keyIssueNm" header="키 이슈"></Column>
						<Column field="indexNm" header="인덱스">
							<template #body="row">
								<InputText
									v-model="row.data.indexNm"
									class="p-inputtext-sm"
									type="text"
									maxlength="100"
								/>
							</template>
						</Column>
						<Column field="indexDesc" header="Index 정의 및 참고사항">
							<template #body="row">
								<Textarea
									v-model="row.data.indexDesc"
									:autoResize="true"
									rows="1"
									cols="30"
									maxlength="1000"
								/>
							</template>
						</Column>
						<Column field="unitCodeCd" header="단위" />
						<Column field="dataType" header="데이터 타입">
							<template #body="row">
								<InputText
									v-model="row.data.dataType"
									class="p-inputtext-sm"
									type="text"
								/>
							</template>
						</Column>
						<Column
							v-for="col of YEARS"
							:field="col.field"
							:header="col.header"
							:key="col.field"
						>
							<template #body="row">
								<InputText class="p-inputtext-sm" type="text" />
							</template>
						</Column>
						<Column field="file" header="파일" />
						<Column field="linkUrl" header="링크">
							<template #body="row">
								<InputText
									v-model="row.data.linkUrl"
									class="p-inputtext-sm"
									type="text"
									maxlength="400"
								/>
							</template>
						</Column>
						<Column field="createId" header="등록자" />
						<Column field="updateId" header="수정자" />
						<template #empty>
							{{ noDataBase }}
						</template>
					</DataTable>
				</div>
				<a
					href="#none"
					class="btn_next_m center"
					@click.prevent="saveKeyIssues()"
					>저장</a
				>
			</div>
		</div>
	</div>
</template>
