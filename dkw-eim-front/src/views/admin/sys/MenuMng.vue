<script>
/**
 * 관리자 > 시스템 > 카테고리 관리
 */

import { WebUtil } from '@/utils/webUtil.js';

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Row from 'primevue/row';
import ColumnGroup from 'primevue/columngroup';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';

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
			params: {
				menuCd: '',
				userId: '',
			},
			menuList: [
				{
					crud: '',
					chkYn: '',
					menuCd: '',
					parentMenuCd: '',
					menuUrl: '',
					menuNm: '',
					menuDesc: '',
					orderNo: 0,
					useYn: '',
					createId: '',
					updateId: '',
				},
			],
			seltMenuNo: '',
			seltMenuUrl: '',
			noDataBase: '',
			srchMenuNo: '',
			chkAllBase: 'N',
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
			return this.menuList.filter((o) => o.crud === 'C');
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
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.initData();
			this.getMenuList();
		},
		initData() {
			this.menuList = [];
			this.seltMenuUrl = '';
			this.seltMenuNo = '';
			this.chkAllBase = 'N';
		},
		async getMenuList() {
			this.params.menuCd = this.srchMenuNo;

			await this.doPostJson('/sys/menuMng/getMenuList.eim', this.params).then(
				(response) => {
					this.initData();
					this.noDataBase = '';

					if (response.data.rtnCd == '00') {
						if (response.data.rtnData.list.length) {
							response.data.rtnData.list.forEach((item) => {
								this.menuList.push({
									crud: 'U',
									chkYn: 'N',
									menuCd: item.menuCd,
									parentMenuCd: item.parentMenuCd,
									menuUrl: item.menuUrl,
									menuNm: item.menuNm,
									menuDesc: item.menuDesc,
									orderNo: item.orderNo,
									useYn: item.useYn,
									createId: item.createId,
									updateId: item.updateId,
								});
							});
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
		// 저장
		async saveList() {
			if (!(await this.chkValidBase())) {
				return false;
			}
			if (!(await this.chkDupSaveBase())) {
				return false;
			}

			this.menuList.forEach((o, i) => {
				o.orderNo = i + 1;
				o.userId = this.userId;
			});

			await this.doPostJson(
				'/sys/menuMng/saveMenuBaseList.eim',
				this.menuList,
			).then(
				(response) => {
					if (response.data.rtnCd == '00') {
						this.alert('저장되었습니다.');
						this.getMenuList();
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
		async chkDupSaveBase() {
			let rtn = true;
			let paramBase = this.menuList.filter((item) => item.crud == 'C');
			if (paramBase.length < 1) {
				return true;
			}

			let menuNoArr = [];
			let menuUrlArr = [];
			$.each(paramBase, (index, item) => {
				menuNoArr.push(item.menuCd);
				menuUrlArr.push(item.menuUrl);
			});

			let menuNoSet = new Set(menuNoArr);
			let menuUrlSet = new Set(menuUrlArr);
			if (menuNoSet.size != menuNoArr.length) {
				alert('신규 입력 데이터 중 중복된 메뉴번호가 존재합니다.');
				return false;
			}
			if (menuUrlSet.size != menuUrlArr.length) {
				alert('신규 입력 데이터 중 중복된 메뉴URL이 존재합니다.');
				return false;
			}

			await this.doPostJson('/sys/menuMng/chkDupSaveBase.eim', paramBase).then(
				(response) => {
					if (response.data.rtnCd == '00') {
						if (response.data.rtnData['dupCnt'] > 0) {
							this.alert('이미 등록된 코드가 존재합니다.');
							return (rtn = false);
						} else {
							return (rtn = true);
						}
					} else {
						this.alert(response.data.rtnMsg);
						return (rtn = false);
					}
				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
					return (rtn = false);
				},
			);
			return rtn;
		},
		async getByteB(str) {
			let byte = 0;
			for (let i = 0; i < str.length; ++i) {
				str.charCodeAt(i) > 127 ? (byte += 3) : byte++;
				// if(byte > 50) {
				//     return 9999
				// }
			}
			return byte;
		},
		async chkValidBase() {
			let gridBaseTemp = [];
			let menuNoTemp = '';
			let upprMenuNoTemp = '';
			let menuUrlTemp = '';
			let menuNmTemp = '';

			for (let i = this.menuList.length - 1; i >= 0; i--) {
				if (WebUtil.isNull(this.menuList[i].menuCd)) {
					alert(i + 1 + ' 번째 행 메뉴번호가 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNull(this.menuList[i].menuNm) &&
					WebUtil.isNotNull(this.menuList[i].menuCd)
				) {
					alert(i + 1 + ' 번째 행 메뉴명이 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNull(this.menuList[i].parentMenuCd) &&
					WebUtil.isNotNull(this.menuList[i].menuCd) &&
					this.menuList[i].menuCd != '0'
				) {
					alert(i + 1 + ' 번째 행 상위메뉴번호가 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNull(this.menuList[i].menuUrl) &&
					WebUtil.isNotNull(this.menuList[i].menuCd)
				) {
					alert(i + 1 + ' 번째 행 메뉴URL이 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNotNull(this.menuList[i].menuCd) &&
					WebUtil.isNotNull(this.menuList[i].menuNm) &&
					((WebUtil.isNotNull(this.menuList[i].parentMenuCd) &&
						this.menuList[i].menuCd != '0') ||
						(WebUtil.isNull(this.menuList[i].parentMenuCd) &&
							this.menuList[i].menuCd == '0')) &&
					WebUtil.isNotNull(this.menuList[i].menuUrl)
				) {
					if (WebUtil.isNotNull(this.menuList[i].parentMenuCd)) {
						upprMenuNoTemp = this.menuList[i].parentMenuCd.trim().toUpperCase();
					} else {
						upprMenuNoTemp = this.menuList[i].parentMenuCd;
					}

					menuNoTemp = this.menuList[i].menuCd.trim().toUpperCase();
					menuUrlTemp = this.menuList[i].menuUrl.trim();
					menuNmTemp = this.menuList[i].menuNm.trim();

					if (this.menuList[i].crud == 'C') {
						if ((await this.getByteB(menuNoTemp)) > 20) {
							alert(
								i +
									1 +
									' 번째 행 메뉴번호 데이터 길이 20 byte를 초과하였습니다.',
							);
							return false;
						}
						if ((await this.getByteB(upprMenuNoTemp)) > 20) {
							alert(
								i +
									1 +
									' 번째 행 상위메뉴번호 데이터 길이 20 byte를 초과하였습니다.',
							);
							return false;
						}
						if ((await this.getByteB(menuUrlTemp)) > 200) {
							alert(
								i +
									1 +
									' 번째 행 메뉴URL 데이터 길이 200 byte를 초과하였습니다.',
							);
							return false;
						}
					}

					gridBaseTemp.push({
						crud: this.menuList[i].crud,
						chkYn: this.menuList[i].chkYn,
						menuCd: menuNoTemp,
						parentMenuCd: upprMenuNoTemp,
						menuUrl: menuUrlTemp,
						menuNm: menuNmTemp,
						menuDesc: this.menuList[i].menuDesc,
						orderNo: this.menuList[i].orderNo,
						useYn: this.menuList[i].useYn,
						createId: this.menuList[i].createId,
						updateId: this.menuList[i].updateId,
					});
				}
			}
			// this.menuList = gridBaseTemp;
			this.menuList = [];
			for (let i = gridBaseTemp.length - 1; i >= 0; i--) {
				this.menuList.push({
					crud: gridBaseTemp[i].crud,
					chkYn: gridBaseTemp[i].chkYn,
					menuCd: gridBaseTemp[i].menuCd,
					parentMenuCd: gridBaseTemp[i].parentMenuCd,
					menuUrl: gridBaseTemp[i].menuUrl,
					menuNm: gridBaseTemp[i].menuNm,
					menuDesc: gridBaseTemp[i].menuDesc,
					orderNo: gridBaseTemp[i].orderNo,
					useYn: gridBaseTemp[i].useYn,
					createId: gridBaseTemp[i].createId,
					updateId: gridBaseTemp[i].updateId,
				});
			}
			return true;
		},
		chkAllHdBase() {
			let chkAllBase = this.chkAllBase;
			if (chkAllBase == 'Y') {
				$.each(this.menuList, (index, item) => {
					if (item.crud == 'C') {
						item.chkYn = 'Y';
					}
				});
			} else if (chkAllBase == 'N') {
				$.each(this.menuList, (index, item) => {
					item.chkYn = 'N';
				});
			}
		},
		chkDelAble(gridData) {
			let rtn = true;
			$.each(gridData, (index, item) => {
				if (item.crud != 'C' && item.chkYn == 'Y') {
					return (rtn = false);
				}
			});
			return rtn;
		},
		rowSelected(row) {
			this.seltMenuNo = row.data.menuCd;
			this.seltMenuUrl = row.data.menuUrl;
		},
		addRowBase() {
			this.menuList.push({
				crud: 'C',
				chkYn: 'N',
				menuCd: '',
				parentMenuCd: this.seltMenuNo,
				menuUrl: this.seltMenuUrl,
				menuNm: '',
				menuDesc: '',
				orderNo: 0,
				useYn: 'Y',
				createId: this.params.userId,
				updateId: this.params.userId,
			});
		},
		delRowBase() {
			let gridBaseTemp = this.menuList;
			if (this.chkDelAble(gridBaseTemp)) {
				this.menuList = gridBaseTemp.filter((item) => item.chkYn == 'N');
			} else {
				alert('이미 등록된 메뉴번호는 삭제할 수 없습니다.');
				return false;
			}
		},
		enterKey() {
			this.getMenuList();
		},
		// row 드래그 시
		onRowReorder(event) {
			this.menuList = event.value;
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="border_box_n">
			<div class="tit_d">메뉴 관리</div>
			<div class="input_lg">
				<span class="dot_text">메뉴번호</span>
				<InputText
					type="text"
					class="p-inputtext-sm"
					v-model="srchMenuNo"
					placeholder="메뉴번호 또는 메뉴명 검색"
					@keyup.enter="enterKey()"
				/>
				<a href="#none" @click.prevent="getMenuList()">검색</a>
			</div>
		</div>

		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="header_btns" style="text-align: right">
				<a class="table_icons" @click="addRowBase()"
					><i class="pi pi-plus"></i
				></a>
				<a class="table_icons" @click="delRowBase()"
					><i class="pi pi-minus"></i
				></a>
			</div>

			<div class="list_area">
				<DataTable
					:value="menuList"
					selection-mode="single"
					@row-select="rowSelected"
					@row-reorder="onRowReorder"
				>
					<ColumnGroup type="header">
						<Row>
							<Column style="width: 3rem" />
							<Column style="width: 3rem">
								<template #header>
									<Checkbox
										v-model="allChecked"
										:binary="true"
										:disabled="!newList.length"
									/>
								</template>
							</Column>
							<Column header="메뉴번호" style="width: 8%" />
							<Column header="상위메뉴번호" style="width: 8%" />
							<Column header="메뉴URL" style="width: 14%" />
							<Column header="메뉴명" />
							<Column header="비고" style="width: 16%" />
							<Column header="사용여부" style="width: 8%" />
							<Column header="등록자" style="width: 8%" />
							<Column header="수정자" style="width: 8%" />
						</Row>
					</ColumnGroup>
					<Column :row-reorder="true" :reorderable-column="false" />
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
					</Column>
					<Column field="menuCd">
						<template #body="row">
							<InputText
								v-if="row.data.crud === 'C'"
								v-model="row.data.menuCd"
								class="p-inputtext-sm"
								type="text"
								maxlength="20"
							/>
							<template v-else>{{ row.data.menuCd }}</template>
						</template>
					</Column>
					<Column field="parentMenuCd">
						<template #body="row">
							<InputText
								v-if="row.data.crud == 'C'"
								v-model="row.data.parentMenuCd"
								class="p-inputtext-sm"
								type="text"
								maxlength="20"
							/>
							<template v-else>{{ row.data.parentMenuCd }}</template>
						</template>
					</Column>
					<Column field="menuUrl">
						<template #body="row">
							<InputText
								v-model="row.data.menuUrl"
								class="p-inputtext-sm"
								type="text"
								maxlength="50"
							/>
						</template>
					</Column>
					<Column field="menuNm">
						<template #body="row">
							<InputText
								v-model="row.data.menuNm"
								class="p-inputtext-sm"
								type="text"
								maxlength="50"
							/>
						</template>
					</Column>
					<Column field="menuDesc">
						<template #body="row">
							<InputText
								v-model="row.data.menuDesc"
								class="p-inputtext-sm"
								type="text"
								maxlength="60"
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
					<Column field="createId">
						<template #body="row">
							{{ row.data.createId }}
						</template>
					</Column>
					<Column field="updateId">
						<template #body="row">
							{{ row.data.updateId }}
						</template>
					</Column>
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a href="#none" class="btn_save" @click.prevent="saveList()">저장</a>
		</div>
	</div>
</template>
