<script>
/**
 * 관리자 > ESG 지표관리 > 카테고리 관리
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
				categoryNm: '',
				delYn: 'N',
				comOrgId: '',
			},
			categories: [],

			delYnCategories: [],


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
			return this.categories.filter((o) => o.crud === 'C');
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
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.getList();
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
 		},

		getRowObject() {
			return {
				crud: 'C',
				chkYn: 'N',
				categorySeq: null,
				categoryNm: '',
				orderNo: null,
				useYn: 'Y',
				delYn: 'N',
				createId: this.userId,
				updateId: null,
			};
		},
		async getList() {
			//지주사관리.sujeong
			let userInfo = SessionUtil.getUserInfo();

 			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				this.searchParam.comOrgId = userInfo.comOrgId;
			} else {
				this.searchParam.comOrgId = this.params.comOrgId;
			}
		 
 			await this.doPostJson('/esg/getCategories.eim', this.searchParam).then(
				(response) => {
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((item) => {
								item.crud = 'U';
								item.chkYn = 'N';
							});
							this.categories = list;

							//console.log("this.categories======"+JSON.stringify(this.categories))
						} else {
							alert("조회된 데이터가 없습니다.");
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
		// 저장
		async saveList() {
			const b = this.validateForm();
			if (!b) {
				return false;
			}

			let userInfo = SessionUtil.getUserInfo();
			
			this.categories.forEach((o, i) => {
				o.orderNo = i + 1;
				if (o.crud === 'U') o.updateId = this.userId;
				o.comOrgId = userInfo.comOrgId;
 
			});


			if (this.delYnCategories != '[]') {
				this.delYnCategories.forEach((o) => {
					o.delYn = 'Y'
					o.crud = 'U'
					this.categories.push(o)
				});
			}
	 
 
			await this.doPostJson('/esg/saveCategories.eim', this.categories).then(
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
		// 유효성 체크
		validateForm() {
			const b = this.categories.some((row, i) => {
				if (row.categoryNm.trim() === '') {
					this.alert(i + 1 + ' 번째 행 카테고리명을 입력해 주세요.');
					return true;
				}
			});
			return !b;
		}, 
		// 행추가
		addRow() {
			this.categories.push(this.getRowObject());
		},
		delRow() {

			this.categories.forEach((o) => {
				if (o.chkYn === 'Y') {
						this.delYnCategories.push(o);
				}
			});

			this.categories = this.categories.filter((item) => item.chkYn === 'N');

 
 		},
		// row 드래그 시
		onRowReorder(event) {
			this.categories = event.value;
		},
	},
};
</script>

<template>
	<div class="w1000 center">
		<div class="border_box_n">
			<div class="tit_d">카테고리 관리</div>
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
					<span class="dot_text">카테고리명</span>
					<InputText
						type="text"
						v-model="searchParam.categoryNm"
						class="p-inputtext-sm"
						@keyup.enter="getList()"
					/>
					<a href="#none" @click.prevent="getList()">검색</a>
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
				<DataTable :value="categories" @row-reorder="onRowReorder">
					<ColumnGroup type="header">
						<Row>
							<Column header="지주사" style="width: 5rem" />
							<!--<Column style="width: 4rem" /> -->
							<Column style="width: 4rem">
								<template #header>
									<Checkbox
										v-model="allChecked"
										:binary="true"
										:disabled="!newList.length"
									/>
								</template>
							</Column> 
							<Column header="카테고리명" />
							<Column header="사용여부" style="width: 8rem" />
							<Column header="등록자" style="width: 8rem" />
							<Column header="수정자" style="width: 8rem" />
							<Column header="정렬" style="width: 3rem" />
						</Row>
					</ColumnGroup>
					<!--<Column :row-reorder="true" :reorderable-column="false" />-->
					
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
					<!-- <Column field="categorySeq" header="번호"></Column>-->
					<Column field="categoryNm">
						<template #body="row">
							<InputText  v-if="this.userInfo.comOrgId == 'DKH'" readonly
								v-model="row.data.categoryNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="20"
							/>
							<InputText v-else
								v-model="row.data.categoryNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="20"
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
			<a v-if="this.userInfo.comOrgId != 'DKH'"  href="#none" class="btn_save" @click.prevent="saveList()">저장</a>
		</div>
	</div>
</template>
