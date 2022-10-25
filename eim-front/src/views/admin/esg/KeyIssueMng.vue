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
import Toolbar from 'primevue/toolbar';

export default {
	components: {
		InputText,
		Dropdown,
		DataTable,
		Row,
		ColumnGroup,
		Column,
		Checkbox,
		Toolbar,
	},
	data() {
		return {
			searchParam: {
				keyIssueNm: '',
			},
			categories: [],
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
		};
	},
	computed: {
		newList() {
			return this.keyIssues.filter((o) => o.crud === 'I');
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
				crud: 'I',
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
				delYn: 'N',
			};
			await this.doPost('/esg/getKeyIssues.eim', p).then(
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

			await this.doPost('/esg/saveKeyIssues.eim', this.keyIssues).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getKeyIssues();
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
			this.keyIssues.push(this.getRowObject());
		},
		// 행삭제
		delRow() {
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
	<div class="w1800 center cont">
		<div class="tit_a">키 이슈 관리</div>
		<br /><br />
		<div class="box_wrap">
			<div class="border_box">
				<div class="input_lg">
					<span class="dot_text">카테고리</span>
					<Dropdown
						v-model="categorySeq"
						class="p-inputtext-sm ml-2"
						type="text"
						:options="categories"
						option-value="categorySeq"
						option-label="categoryNm"
						placeholder="선택해 주세요."
						style="width: 20em"
					/>
					<!--					<span class="dot_text">키 이슈명</span>-->
					<!--					<InputText-->
					<!--						v-model="searchParam.keyIssueNm"-->
					<!--						class="p-inputtext-sm"-->
					<!--						type="text"-->
					<!--						placeholder="메뉴번호 또는 메뉴명 검색"-->
					<!--						@keyup.enter="getKeyIssues()"-->
					<!--					/>-->
					<!--					<a href="#none" @click.prevent="getKeyIssues()">검색</a>-->
				</div>
				<div class="line"></div>

				<!--				<Toolbar class="mb-4">-->
				<!--					<template #start>-->
				<!--						카테고리:-->
				<!--						<Dropdown-->
				<!--							v-model="categorySeq"-->
				<!--							class="p-inputtext-sm ml-2"-->
				<!--							type="text"-->
				<!--							:options="categories"-->
				<!--							option-value="categorySeq"-->
				<!--							option-label="categoryNm"-->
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
					<DataTable :value="keyIssues" @rowReorder="onRowReorder">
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
								<Column header="키 이슈명" />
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
						<Column field="categoryNm"></Column>
						<Column field="keyIssueNm">
							<template #body="row">
								<InputText
									v-model="row.data.keyIssueNm"
									class="p-inputtext-sm"
									type="text"
									maxlength="80"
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
