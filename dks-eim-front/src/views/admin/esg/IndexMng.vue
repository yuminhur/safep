<script>
/**
 * 관리자 > ESG 지표관리 > 인텍스 관리
 */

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

import { SessionUtil } from '@/utils/sessionUtil';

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

			delYnIndexList: [],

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

			//지주사전환.sujeong
			codes: {
				companysCdList: [], //지주사
			},
			params: {
				comOrgId: 'ALL',
			}

		};
	},
	computed: {
		newList() {
			return this.indexList.filter((o) => o.crud === 'C');
		},
		allChecked: {
			
			get: function () {
				return (
					this.indexList.length &&
					this.indexList.length ===
					this.indexList.filter((o) => o.chkYn === 'Y').length
				);
			},
			set: function (b) {
				this.indexList.forEach((o) => (o.chkYn = b ? 'Y' : 'N'));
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
		modifiedIndexList() {
			return this.indexList.filter((o) => 'CUD'.includes(o.crud));
		},

		//지주사전환.sujeong
		userInfo() {
			return SessionUtil.getUserInfo();
		},
	},
	watch: {
		categorySeq() {
			this.getKeyIssues();
		},
		keyIssueSeq() {
			this.getIndexList();
		},
	},
	mounted() {
		this.init();
	},
	methods: {

		initData() {
			this.indexList = [];
		},


		async init() {
			this.unitCodeCds = await this.getCommonCodes('UNIT');
			await this.getOrgTree();

			//지주사전환.sujeong
			this.initCodesList();

			await this.getCategories();
		},

		
		//지주사전환.sujeong
		initCodesList() {
			let $this = this;
			$this.getCompanysCdList($this.codes.companysCdList);

			$this.params.comOrgId= $this.codes.companysCdList[0].cdVal
		},

		//지주사전환.sujeong
		selectComOrgId() {
			let $this = this;
			this.getCategories();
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
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 부서 목록 조회
		async getOrgTree() {

			const params = {
				//지주사분리.sujeong
				comOrgId: this.userInfo.comOrgId,
			}

		 	 
			 this.doPostJson('/common/getOrgTree.eim', params).then(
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
				approvalYn: 'Y',
				orgNm: '',
				useYn: 'Y',
				delYn: 'N',
				createId: this.userId,
				updateId: null,
				userId: this.userId,
				comOrgId: this.userInfo.comOrgId,
				comOrgNm: this.userInfo.comOrgNm,
			};
		},
		// 카테고리 목록 조회
		async getCategories() {

			
			//지주사관리.sujeong
			let comOrgId = '';

			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else if (this.params.comOrgId == 'DKS' && this.userInfo.comOrgId == 'DKW') {
				comOrgId = this.userInfo.comOrgId;
			} else {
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
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 키 이슈 목록 조회
		async getKeyIssues() {
   			const p = {
				categorySeq: this.categorySeq,
				useYn: 'Y',
				delYn: 'N',
				//지주사분리.sujeong
				comOrgId: this.userInfo.comOrgId,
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
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
		// 인덱스 목록 조회
		async getIndexList() {
			const p = {
				keyIssueSeq: this.keyIssueSeq,
				indexNm: this.searchParam.indexNm,
				delYn: 'N',
				//지주사분리.sujeong
				comOrgId: this.userInfo.comOrgId,
			};

 
			await this.doPostJson('/esg/getIndexList.eim', p).then(
				(response) => {

					this.initData();

					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((item) => {
								item.crud = 'R';
								item.chkYn = 'N';
								item.orgNm =
									this.orgList.find((o) => o.orgId === item.orgId)?.orgNm ?? '';
								item.userId = this.userId;
							});
							this.indexList = list;
 						} else {
							alert('조회된 데이터가 없습니다.')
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

		/**
		 * 검색
		 */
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

		/**
		 * 저장
		 */
		// 저장
		async saveIndexList() {

			if (this.delYnIndexList != '[]') {
				this.delYnIndexList.forEach((o) => {
					o.delYn = 'Y'
					o.crud = 'U'
					this.modifiedIndexList.push(o)
				});
			}



			if (!this.modifiedIndexList.length) {
				this.alert('수정된 항목이 없습니다.');
				return;
			}

			const b = this.validateForm();
			if (!b) {
				return false;
			}

			this.indexList.forEach((o, i) => {
				o.orderNo = i + 1;
			});


		 
			const param = {
				indexList: this.modifiedIndexList,
			};
 
			await this.doPostJson('/esg/saveIndexList.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getIndexList();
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

		/**
		 * 테이블
		 */
		// 행추가
		addRow() {
			this.indexList.push(this.getRowObject());
		},
		// 행삭제
		delRow() {
			this.indexList.forEach((o) => {
				if (o.chkYn === 'Y') {
					this.delYnIndexList.push(o);
				}
			});
				
			this.indexList = this.indexList.filter((item) => item.chkYn === 'N');
		},
		// row 드래그 시
		onRowReorder(event) {
			// console.log(event);
			this.indexList = event.value;
			this.indexList.forEach((o, i) => {
				o.orderNo = i + 1;
				o.crud = 'U';
			});
		},

		/**
		 * 데이터 상태변경
		 */
		// 데이터 변경 시 행 상태 변경
		changeRowState(row) {
			if (row.crud === 'R') row.crud = 'U';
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

		/**
		 * 팝업
		 */
		// 주관부서 선택 팝업
		openOrgPopup(row) {
			this.orgPopupRow = row;
 
			this.isOpenOrgPopup = true;
		},
		closeOrgPopup() {
			this.isOpenOrgPopup = false;
		},
		selectOrg() {
 			this.changeRowState(this.orgPopupRow);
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
				<span v-if="this.userInfo.comOrgId == 'DKH' || this.userInfo.roleCd == 'SYS'"  class="dot_text">지주사구분</span>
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
					v-model="categorySeq"
					type="text"
					class="p-inputtext-sm mr-2"
					:options="categories"
					option-value="categorySeq"
					option-label="categoryNm"
					style="width: 14em"
					@change="onChangeCategory"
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
					@change="onChangeKeyIssue"
				/>
			</div>
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div v-if="this.userInfo.comOrgId != 'DKH'"  class="header_btns" style="text-align: right">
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
							<Column header="지주사" style="width: 5rem" />
							<!--<Column style="width: 3%" />-->
							<Column style="width: 3%">
								<template #header>
									<Checkbox
										v-model="allChecked"
										:binary="true"
										:disabled="!indexList.length"
									/>
								</template>
							</Column> 
							<Column header="상태" style="width: 3%" />
							<Column header="카테고리명" style="width: 5%" />
							<Column header="키 이슈명" style="width: 8%" />
							<Column header="인덱스명" style="width: 14%" />
							<Column header="Index 정의 및 참고사항" style="width: 22%" />
							<Column header="단위" style="width: 6%" />
							<Column header="주관부서" style="width: 14%" />
							<Column header="사용여부" style="width: 6%" />
							<Column header="등록자" style="width: 8%" />
							<Column header="수정자" style="width: 8%" />
							<Column header="정렬" style="width: 3rem" />
						</Row>
					</ColumnGroup>
					<!--<Column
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
					</Column>-->
					<Column field="comOrgNm" />
					<Column>
						<template #body="row">
							<Checkbox
								v-if="this.userInfo.comOrgId != 'DKH'"
								v-model="row.data.chkYn"
								true-value="Y"
								false-value="N"
								:binary="true"
 							/>
						</template>
					</Column>
					<Column field="crud" style="color: red">
						<template #body="row">
							{{ getStateText(row.data) }}
						</template>
					</Column>
					<!-- <Column field="categorySeq" header="번호"></Column>-->
					<Column field="categoryNm" />
					<Column field="keyIssueNm" />
					<Column field="indexNm">
						<template #body="row">
							<InputText  v-if="this.userInfo.comOrgId == 'DKH'" readonly="readonly"
								v-model="row.data.indexNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="100"
								@change="changeRowState(row.data)"
							/>
							<InputText  v-else
								v-model="row.data.indexNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="100"
								@change="changeRowState(row.data)"
							/>
						</template>
					</Column>
					<Column field="indexDesc">
						<template #body="row">
							<PTextarea v-if="this.userInfo.comOrgId == 'DKH'" readonly
								v-model="row.data.indexDesc"
								:auto-resize="true"
								rows="1"
								cols="30"
								maxlength="1000"
								@change="changeRowState(row.data)"
							/>
							<PTextarea v-else
								v-model="row.data.indexDesc"
								:auto-resize="true"
								rows="1"
								cols="30"
								maxlength="1000"
								@change="changeRowState(row.data)"
							/>
						</template>
					</Column>
					<Column field="unitCodeCd">
						<template #body="row">
							<Dropdown v-if="this.userInfo.comOrgId == 'DKH'" disabled
								v-model="row.data.unitCodeCd"
								class="p-inputtext-sm"
								type="text"
								:options="unitCodeCds"
								option-value="codeCd"
								option-label="codeNm"
								placeholder="선택"
								@change="changeRowState(row.data)"
							/>
							<Dropdown v-else
								v-model="row.data.unitCodeCd"
								class="p-inputtext-sm"
								type="text"
								:options="unitCodeCds"
								option-value="codeCd"
								option-label="codeNm"
								placeholder="선택"
								@change="changeRowState(row.data)"
							/>
						</template>
					</Column>
					<Column :exportable="false">
						<template #body="row">
							<InputText v-if="this.userInfo.comOrgId == 'DKH'" readonly
								v-model="row.data.orgNm"
								class="p-inputtext-sm txtbx-margin"
								type="text"
								disabled
								style="width: 12em"
							/>
							<InputText v-else
								v-model="row.data.orgNm"
								class="p-inputtext-sm txtbx-margin"
								type="text"
								disabled
								style="width: 12em"
							/>

							<PButton v-if="this.userInfo.comOrgId == 'DKH'" disabled
								label="선택"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openOrgPopup(row.data)"
							/>
							<PButton v-else
								label="선택"
								class="p-button-sm p-button-secondary p-button-outlined"
								@click="openOrgPopup(row.data)"
							/>
						</template>
					</Column>
					<Column field="useYn">
						<template #body="row">
							<Dropdown v-if="this.userInfo.comOrgId == 'DKH'" disabled
								v-model="row.data.useYn"
								class="p-inputtext-sm"
								type="text"
								:options="ynCdList"
								option-value="key"
								option-label="val"
								@change="changeRowState(row.data)"
							/>
							<Dropdown v-else
								v-model="row.data.useYn"
								class="p-inputtext-sm"
								type="text"
								:options="ynCdList"
								option-value="key"
								option-label="val"
								@change="changeRowState(row.data)"
							/>
						</template>
					</Column>
					<Column field="createId" />
					<Column field="updateId" />
					<Column :row-reorder="true" :reorderable-column="false" />
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a v-if="this.userInfo.comOrgId != 'DKH'"  href="#none" class="btn_save" @click.prevent="saveIndexList()">저장</a>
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
