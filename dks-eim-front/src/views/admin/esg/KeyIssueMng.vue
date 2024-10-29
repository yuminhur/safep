<script>
/**
 * 관리자 > ESG 지표관리 > 키 이슈 관리
 */
import { WebUtil } from '@/utils/webUtil.js';

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Row from 'primevue/row';
import ColumnGroup from 'primevue/columngroup';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';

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
	},
	data() {
		return {
			searchParam: {
				keyIssueNm: '',
			},
			categories: [],
			delYnKeyIssues: [],

			categorySeq: null,
			keyIssues: [],
			noDataBase: '',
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
			return this.keyIssues.filter((o) => o.crud === 'C');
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
		//지주사전환.sujeong
		userInfo() {
			return SessionUtil.getUserInfo();
		},
	},
	watch: {
		categorySeq() {
			this.getKeyIssues();
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.getCategories();
			this.initData();
			//지주사전환.sujeong
			this.initCodesList();
		},

		//지주사전환.sujeong
		initCodesList() {
			let $this = this;
			$this.getCompanysCdList($this.codes.companysCdList);
		},

		//지주사전환.sujeong
		selectComOrgId() {
			let $this = this;
			this.getCategories();
		},
		initData() {
			this.keyIssues = [];

			if (WebUtil.isNotNull(this.userId)) {
				this.searchParam.userId = this.userId;
			} else {
				alert('로그인 사용자 정보 입수 실패');
				return false;
			}
		},
		getRowObject() {
			return {
				crud: 'C',
				chkYn: 'N',
				keyIssueSeq: null,
				categorySeq: null,
				keyIssueNm: '',
				orderNo: null,
				useYn: 'Y',
				delYn: 'N',
				createId: this.userId,
				updateId: null,
			};
		},
		// 카테고리 목록 조회
		async getCategories() {

			//지주사관리.sujeong
			let comOrgId = '';

			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = this.userInfo.comOrgId;
			} else {
				comOrgId = this.params.comOrgId;
			}
		 
			const p = {
				useYn: 'Y',
				delYn: 'N',
				//지주사분리.sujeong
				comOrgId : comOrgId,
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
		// 키 이슈 목록 조회
		async getKeyIssues() {
			const p = {
				categorySeq: this.categorySeq,
				delYn: 'N',
				//지주사분리.sujeong
				comOrgId: this.userInfo.comOrgId,
			};
			await this.doPostJson('/esg/getKeyIssues.eim', p).then(
				(response) => {
					this.initData();
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((item) => {
								item.crud = 'U';
								item.chkYn = 'N';
							});
							this.keyIssues = list;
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

			this.keyIssues.forEach((o, i) => {
				o.categorySeq = this.categorySeq;
				o.orderNo = i + 1;
				if (o.crud === 'U') o.updateId = this.userId;
			});

			if (this.delYnKeyIssues != '[]') {
				this.delYnKeyIssues.forEach((o) => {
					o.delYn = 'Y'
					o.crud = 'U'
					this.keyIssues.push(o)
				});
			}


			await this.doPostJson('/esg/saveKeyIssues.eim', this.keyIssues).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getKeyIssues();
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
			const b = this.keyIssues.some((row, i) => {
				if (row.keyIssueNm.trim() === '') {
					this.alert(i + 1 + ' 번째 행 카테고리명을 입력해 주세요.');
					return true;
				}
			});
			return !b;
		},
		// 행추가
		addRow() {
			//전체인 경우 카테고리 선택후 수정 가능
			if (this.categorySeq == 0) {
				alert("카테고리 선택 후 수정 가능합니다.");
				return false;
			}
			this.keyIssues.push(this.getRowObject());
		},
		// 행삭제
		delRow() {

			//전체인 경우 카테고리 선택후 수정 가능
			if (this.categorySeq == 0) {
				alert("카테고리 선택 후 수정 가능합니다.");
				return false;
			}

			
			this.keyIssues.forEach((o) => {
				if (o.chkYn === 'Y') {
					this.delYnKeyIssues.push(o);
				}
			});

			this.keyIssues = this.keyIssues.filter((item) => item.chkYn === 'N');
		},
		// row 드래그 시
		onRowReorder(event) {
			// console.log(event);
			this.keyIssues = event.value;
		},
	},
};
</script>

<template>
	<div class="w1000 center">
		<div class="border_box_n">
			<div class="tit_d">키 이슈 관리</div>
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
					type="text"
					class="p-inputtext-sm"
					v-model="categorySeq"
					:options="categories"
					option-value="categorySeq"
					option-label="categoryNm"
					style="width: 16em"
				/>
			</div>
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div v-if="this.userInfo.comOrgId != 'DKH'" class="header_btns" style="text-align: right">
				<a href="#none" class="table_icons" @click.prevent="addRow()"
					><i class="pi pi-plus"></i
				></a>
				<a href="#none" class="table_icons" @click.prevent="delRow()"
					><i class="pi pi-minus"></i
				></a>
			</div>

			<div class="list_area">
				<DataTable :value="keyIssues" @row-reorder="onRowReorder">
					<ColumnGroup type="header">
						<Row>
							<Column header="지주사" style="width: 5rem" />
							<!--<Column style="width: 4rem" />-->
							<Column style="width: 4rem">
								<template #header>
									<Checkbox
										v-model="allChecked"
										:binary="true"
										:disabled="!newList.length"
									/>
								</template>
							</Column> 
							<Column header="카테고리명" style="width: 10rem" />
							<Column header="키 이슈명" />
							<Column header="사용여부" style="width: 8rem" />
							<Column header="등록자" style="width: 8rem" />
							<Column header="수정자" style="width: 8rem" />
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
								v-model="row.data.chkYn"
								true-value="Y"
								false-value="N"
								:binary="true"
								v-if="row.data.crud == 'C'"
							/>
						</template>
					</Column>-->
					<!-- <Column field="categorySeq" header="번호"></Column>-->
					<Column field="comOrgNm" />
					<Column>
						<template #body="row">
							<Checkbox  
								v-model="row.data.chkYn"
								true-value="Y"
								false-value="N"
								v-if="row.data.crud == 'U' && this.userInfo.comOrgId != 'DKH'"
								:binary="true"
							/>		 
						</template>
					</Column> 
					<Column field="categoryNm"></Column>
					<Column field="keyIssueNm">
						<template #body="row">
							<InputText v-if="this.userInfo.comOrgId == 'DKH'" readonly
								v-model="row.data.keyIssueNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="80"
							/>
							<InputText v-else
								v-model="row.data.keyIssueNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="80"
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
							/>
							<Dropdown v-else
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
					<Column :row-reorder="true" :reorderable-column="false" />
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a v-if="this.userInfo.comOrgId != 'DKH'"  href="#none" class="btn_save" @click.prevent="saveKeyIssues()">저장</a>
		</div>
	</div>
</template>
