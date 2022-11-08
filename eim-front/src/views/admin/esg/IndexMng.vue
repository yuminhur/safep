<script>
/**
 * 관리자 > ESG 지표관리 > 인텍스 관리
 */
import { WebUtil } from '@/utils/webUtil.js';

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Row from 'primevue/row';
import ColumnGroup from 'primevue/columngroup';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';
import PButton from 'primevue/button';
import PTextarea from 'primevue/textarea';
import PDialog from 'primevue/dialog';
import OrgTree from '@/components/common/popup/OrgTree';

export default {
	components: {
		InputText,
		Dropdown,
		DataTable,
		Row,
		ColumnGroup,
		Column,
		Checkbox,
		PButton,
		PTextarea,
		OrgTree,
		PDialog,
	},
	data() {
		return {
			searchParam: {
				indexNm: '',
			},
			categories: [],
			categorySeq: null,
			keyIssues: [],
			keyIssueSeq: null,
			indexList: [],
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
			return this.indexList.filter((o) => o.crud === 'C');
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
			this.initData();
			this.unitCodeCds = await this.getCommonCodes('UNIT');
			await this.getOrgTree();
			await this.getCategories();
		},
		initData() {
			this.indexList = [];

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
			await this.doPostJson('/sys/code/getCodeList.eim', p).then(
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
			this.doPostJson('/common/getOrgTree.eim', {}).then(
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
				crud: 'C',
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
			await this.doPostJson('/esg/getCategories.eim', p).then(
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
					this.alert(error.response.data.rtnMsg);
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
			await this.doPostJson('/esg/getKeyIssues.eim', p).then(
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
					this.alert(error.response.data.rtnMsg);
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
			await this.doPostJson('/esg/getIndices.eim', p).then(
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
							this.indexList = list;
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
		async saveIndexList() {
			const b = this.validateForm();
			if (!b) {
				return false;
			}

			this.indexList.forEach((o, i) => {
				o.orderNo = i + 1;
				if (o.crud === 'U') o.updateId = this.userId;
			});

			const param = {
				indexList: this.indexList,
			};
			await this.doPostJson('/esg/saveIndexList.eim', param).then(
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
			const b = this.indexList.some((row, i) => {
				if (row.indexNm.trim() === '') {
					this.alert(i + 1 + ' 번째 행 인덱스명을 입력해 주세요.');
					return true;
				}
			});
			return !b;
		},
		// 행추가
		addRow() {
			this.indexList.push(this.getRowObject());
		},
		// 행삭제
		delRow() {
			this.indexList = this.indexList.filter((item) => item.chkYn === 'N');
		},
		// row 드래그 시
		onRowReorder(event) {
			// console.log(event);
			this.indexList = event.value;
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
	<div class="w1800 center">
		<div class="border_box_n">
			<div class="tit_d">인덱스 관리</div>
			<div class="input_lg">
				<span class="dot_text">카테고리</span>
				<Dropdown
					v-model="categorySeq"
					type="text"
					class="p-inputtext-sm mr-2"
					:options="categories"
					option-value="categorySeq"
					option-label="categoryNm"
					style="width: 14em"
				/>
				<span class="dot_text">키 이슈</span>
				<Dropdown
					v-model="keyIssueSeq"
					type="text"
					class="p-inputtext-sm"
					:options="keyIssues"
					option-value="keyIssueSeq"
					option-label="keyIssueNm"
					style="width: 16em"
				/>
			</div>
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="header_btns" style="text-align: right">
				<a href="#none" class="table_icons" @click.prevent="addRow()"
					><i class="pi pi-plus"></i
				></a>
				<a href="#none" class="table_icons" @click.prevent="delRow()"
					><i class="pi pi-minus"></i
				></a>
			</div>

			<div class="list_area">
				<DataTable :value="indexList" @row-reorder="onRowReorder">
					<ColumnGroup type="header">
						<Row>
							<Column style="width: 3%" />
							<Column style="width: 3%">
								<template #header>
									<Checkbox
										v-model="allChecked"
										:binary="true"
										:disabled="!newList.length"
									/>
								</template>
							</Column>
							<Column header="카테고리명" style="width: 8%" />
							<Column header="키 이슈명" style="width: 8%" />
							<Column header="인덱스명" style="width: 14%" />
							<Column header="Index 정의 및 참고사항" style="width: 22%" />
							<Column header="단위" style="width: 6%" />
							<Column header="주관부서" style="width: 14%" />
							<Column header="사용여부" style="width: 6%" />
							<Column header="등록자" style="width: 8%" />
							<Column header="수정자" style="width: 8%" />
						</Row>
					</ColumnGroup>
					<Column
						:row-reorder="true"
						header-style="width: 3rem"
						:reorderable-column="false"
					/>
					<Column>
						<template #body="row">
							<Checkbox
								v-if="row.data.crud === 'C'"
								v-model="row.data.chkYn"
								true-value="Y"
								false-value="N"
								:binary="true"
							/>
						</template>
					</Column>
					<!-- <Column field="categorySeq" header="번호"></Column>-->
					<Column field="categoryNm" />
					<Column field="keyIssueNm" />
					<Column field="indexNm">
						<template #body="row">
							<InputText
								v-model="row.data.indexNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="100"
							/>
						</template>
					</Column>
					<Column field="indexDesc">
						<template #body="row">
							<PTextarea
								v-model="row.data.indexDesc"
								:auto-resize="true"
								rows="1"
								cols="30"
								maxlength="1000"
							/>
						</template>
					</Column>
					<Column field="unitCodeCd">
						<template #body="row">
							<Dropdown
								v-model="row.data.unitCodeCd"
								class="p-inputtext-sm"
								type="text"
								:options="unitCodeCds"
								option-value="codeCd"
								option-label="codeNm"
								placeholder="선택"
							/>
						</template>
					</Column>
					<Column :exportable="false">
						<template #body="row">
							<InputText
								v-model="row.data.orgNm"
								class="p-inputtext-sm txtbx-margin"
								type="text"
								disabled
								style="width: 12em"
							/>
							<PButton
								label="선택"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openOrgPopup(row.data)"
							/>
						</template>
					</Column>
					<Column field="useYn">
						<template #body="row">
							<Dropdown
								v-model="row.data.useYn"
								class="p-inputtext-sm"
								type="text"
								:options="ynCdList"
								option-value="key"
								option-label="val"
							/>
						</template>
					</Column>
					<Column field="createId" />
					<Column field="updateId" />
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a href="#none" class="btn_save" @click.prevent="saveIndexList()">저장</a>
		</div>
	</div>

	<!--	<DynamicDialog></DynamicDialog>-->
	<PDialog
		v-model:visible="isOpenOrgPopup"
		header="주관부서 선택"
		:modal="true"
	>
		<OrgTree v-model="selectedOrgs" />
		<template #footer>
			<PButton
				label="선택"
				icon="pi pi-check"
				class="p-btn-color-s"
				@click="selectOrg"
			/>
			<PButton
				label="닫기"
				icon="pi pi-times"
				class="p-button-text p-btn-color-c"
				@click="closeOrgPopup"
			/>
		</template>
	</PDialog>
</template>
