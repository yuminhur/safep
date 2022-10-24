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
import InputNumber from 'primevue/inputnumber';

import Toolbar from 'primevue/toolbar';
import Button from 'primevue/button';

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
	},
	data() {
		return {
			searchParam: {
				categoryNm: '',
			},
			categories: [],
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
		};
	},
	computed: {
		newList() {
			return this.categories.filter((o) => o.crud === 'I');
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
				console.log(b);
				this.newList.forEach((o) => (o.chkYn = b ? 'Y' : 'N'));
			},
		},
	},
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.initData();
			this.getList();
		},
		initData() {
			this.categories = [];

			if (WebUtil.isNotNull(this.userId)) {
				this.searchParam.userId = this.userId;
			} else {
				alert('로그인 사용자 정보 입수 실패');
				return false;
			}
		},
		getRowObject() {
			return {
				crud: 'I',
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
			await this.doPost('/api/esg/getCategories.eim', this.searchParam).then(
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
							this.categories = list;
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
		async saveList() {
			const b = this.validateForm();
			if (!b) {
				return false;
			}

			this.categories.forEach((o, i) => {
				o.orderNo = i + 1;
				if (o.crud === 'U') o.updateId = this.userId;
			});

			await this.doPost('/api/esg/saveCategories.eim', this.categories).then(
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
			this.categories = this.categories.filter((item) => item.chkYn === 'N');
		},
		// row 드래그 시
		onRowReorder(event) {
			// console.log(event);
			this.categories = event.value;
		},
	},
};
</script>

<template>
	<div class="w1800 center cont">
		<div class="tit_a">카테고리 관리</div>
		<br /><br />
		<div class="box_wrap">
			<div class="border_box">
				<div class="input_lg">
					<span class="dot_text">카테고리명</span>
					<InputText
						v-model="searchParam.categoryNm"
						class="p-inputtext-sm"
						type="text"
						placeholder="메뉴번호 또는 메뉴명 검색"
						@keyup.enter="getList()"
					/>
					<a href="#none" @click="getList()">검색</a>
				</div>
				<div class="line"></div>
				<div class="header_btns" style="text-align: right">
					<a class="table_icons" @click="addRow()"
						><i class="pi pi-plus"></i
					></a>
					<a class="table_icons" @click="delRow()"
						><i class="pi pi-minus"></i
					></a>
				</div>

				<div class="list_area">
					<DataTable :value="categories" @rowReorder="onRowReorder">
						<ColumnGroup type="header">
							<Row>
								<Column />
								<Column style="width: 7%">
									<template #header>
										<Checkbox
											v-model="allChecked"
											:binary="true"
											:disabled="!newList.length"
										/>
									</template>
								</Column>
								<Column header="카테고리명" />
								<Column header="사용여부" />
								<Column header="등록자" />
								<Column header="수정자" />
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
									v-model="row.data.chkYn"
									true-value="Y"
									false-value="N"
									:binary="true"
									v-if="row.data.crud == 'I'"
								/>
							</template>
						</Column>
						<!-- <Column field="categorySeq" header="번호"></Column>-->
						<Column field="categoryNm">
							<template #body="row">
								<InputText
									v-model="row.data.categoryNm"
									class="p-inputtext-sm"
									type="text"
									maxlength="20"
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
				<a href="#none" class="btn_next_m center" @click.prevent="saveList()"
					>저장</a
				>
			</div>
		</div>
	</div>
</template>
