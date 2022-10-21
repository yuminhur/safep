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
			params: {
				menuCd: '',
				userId: '',
			},
			gridBase: [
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
	computed: {},
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.initData();
			this.searchMenuBase();
		},
		initData() {
			// this.params            = {};
			this.gridBase = [];
			this.seltMenuUrl = '';
			this.seltMenuNo = '';
			this.chkAllBase = 'N';

			let userId = SessionUtil.getUserId();
			if (WebUtil.isNotNull(userId)) {
				this.params.userId = userId;
			} else {
				alert('로그인 사용자 정보 입수 실패');
				return false;
			}
		},
		async searchMenuBase() {
			this.params.menuCd = this.srchMenuNo;

			await this.doPost(
				'/sys/menuMng/searchMenuBaseList.eim',
				this.params,
			).then(
				(response) => {
					this.initData();
					this.noDataBase = '';

					if (response.data['rtnCd'] == '00') {
						if (response.data['rtnData']['menuBaseList'].length) {
							response.data['rtnData']['menuBaseList'].forEach((item) => {
								this.gridBase.push({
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
					alert(error.response.data.rtnMsg);
				},
			);
		},
		async saveMenuBase() {
			if (!(await this.chkValidBase())) {
				return false;
			}
			if (!(await this.chkDupSaveBase())) {
				return false;
			}

			let paramBase = this.gridBase;
			await this.doPost('/sys/menuMng/saveMenuBaseList.eim', paramBase).then(
				(response) => {
					if (response.data['rtnCd'] == '00') {
						this.alert('저장되었습니다.');
						this.searchMenuBase();
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					this.alert(error.response.data.rtnMsg);
				},
			);
		},
		async chkDupSaveBase() {
			let rtn = true;
			let paramBase = this.gridBase.filter((item) => item.crud == 'I');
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

			await this.doPost('/sys/menuMng/chkDupSaveBase.eim', paramBase).then(
				(response) => {
					if (response.data['rtnCd'] == '00') {
						if (response.data['rtnData']['dupCnt'] > 0) {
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
					this.alert(error.response.data.rtnMsg);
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

			for (let i = this.gridBase.length - 1; i >= 0; i--) {
				if (WebUtil.isNull(this.gridBase[i].menuCd)) {
					alert(i + 1 + ' 번째 행 메뉴번호가 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNull(this.gridBase[i].menuNm) &&
					WebUtil.isNotNull(this.gridBase[i].menuCd)
				) {
					alert(i + 1 + ' 번째 행 메뉴명이 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNull(this.gridBase[i].parentMenuCd) &&
					WebUtil.isNotNull(this.gridBase[i].menuCd) &&
					this.gridBase[i].menuCd != '0'
				) {
					alert(i + 1 + ' 번째 행 상위메뉴번호가 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNull(this.gridBase[i].menuUrl) &&
					WebUtil.isNotNull(this.gridBase[i].menuCd)
				) {
					alert(i + 1 + ' 번째 행 메뉴URL이 빈 값입니다.');
					return false;
				} else if (
					WebUtil.isNotNull(this.gridBase[i].menuCd) &&
					WebUtil.isNotNull(this.gridBase[i].menuNm) &&
					((WebUtil.isNotNull(this.gridBase[i].parentMenuCd) &&
						this.gridBase[i].menuCd != '0') ||
						(WebUtil.isNull(this.gridBase[i].parentMenuCd) &&
							this.gridBase[i].menuCd == '0')) &&
					WebUtil.isNotNull(this.gridBase[i].menuUrl)
				) {
					if (WebUtil.isNotNull(this.gridBase[i].parentMenuCd)) {
						upprMenuNoTemp = this.gridBase[i].parentMenuCd.trim().toUpperCase();
					} else {
						upprMenuNoTemp = this.gridBase[i].parentMenuCd;
					}

					menuNoTemp = this.gridBase[i].menuCd.trim().toUpperCase();
					menuUrlTemp = this.gridBase[i].menuUrl.trim();
					menuNmTemp = this.gridBase[i].menuNm.trim();

					if (this.gridBase[i].crud == 'I') {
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
						crud: this.gridBase[i].crud,
						chkYn: this.gridBase[i].chkYn,
						menuCd: menuNoTemp,
						parentMenuCd: upprMenuNoTemp,
						menuUrl: menuUrlTemp,
						menuNm: menuNmTemp,
						menuDesc: this.gridBase[i].menuDesc,
						orderNo: this.gridBase[i].orderNo,
						useYn: this.gridBase[i].useYn,
						createId: this.gridBase[i].createId,
						updateId: this.gridBase[i].updateId,
					});
				}
			}
			// this.gridBase = gridBaseTemp;
			this.gridBase = [];
			for (let i = gridBaseTemp.length - 1; i >= 0; i--) {
				this.gridBase.push({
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
				$.each(this.gridBase, (index, item) => {
					if (item.crud == 'I') {
						item.chkYn = 'Y';
					}
				});
			} else if (chkAllBase == 'N') {
				$.each(this.gridBase, (index, item) => {
					item.chkYn = 'N';
				});
			}
		},
		chkDelAble(gridData) {
			let rtn = true;
			$.each(gridData, (index, item) => {
				if (item.crud != 'I' && item.chkYn == 'Y') {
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
			this.gridBase.push({
				crud: 'I',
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
			let gridBaseTemp = this.gridBase;
			if (this.chkDelAble(gridBaseTemp)) {
				this.gridBase = gridBaseTemp.filter((item) => item.chkYn == 'N');
			} else {
				alert('이미 등록된 메뉴번호는 삭제할 수 없습니다.');
				return false;
			}
		},
		enterKey() {
			this.searchMenuBase();
		},
	},
};
</script>

<template>
	<div class="w1800 center cont">
		<div class="tit_a">메뉴 관리</div>
		<br /><br />
		<div class="box_wrap">
			<div class="border_box">
				<div class="input_lg">
					<span class="dot_text">메뉴번호</span>
					<InputText
						v-model="srchMenuNo"
						class="p-inputtext-sm"
						type="text"
						placeholder="메뉴번호 또는 메뉴명 검색"
						@keyup.enter="enterKey()"
					/>
					<a @click="searchMenuBase()">검색</a>
				</div>
				<div class="line"></div>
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
						:value="gridBase"
						selection-mode="single"
						@rowSelect="rowSelected"
					>
						<ColumnGroup type="header">
							<Row>
								<Column style="width: 7%">
									<template #header>
										<Checkbox
											v-model="chkAllBase"
											:binary="true"
											true-value="Y"
											false-value="N"
											@change="chkAllHdBase()"
										/>
									</template>
								</Column>
								<Column header="메뉴번호" />
								<Column header="상위메뉴번호" />
								<Column header="메뉴URL" />
								<Column header="메뉴명" />
								<Column header="비고" />
								<Column header="정렬순서" />
								<Column header="사용여부" />
								<Column header="등록자" />
								<Column header="수정자" />
							</Row>
						</ColumnGroup>
						<Column>
							<template #body="row">
								<Checkbox
									v-model="row.data.chkYn"
									:disabled="row.data.crud == 'U'"
									:binary="true"
									true-value="Y"
									false-value="N"
								/>
							</template>
						</Column>
						<Column field="menuCd">
							<template #body="row">
								<InputText
									v-if="row.data.crud == 'I'"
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
									v-if="row.data.crud == 'I'"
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
						<Column field="orderNo">
							<template #body="row">
								<InputText
									v-model="row.data.orderNo"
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
				<a class="btn_next_m center" @click="saveMenuBase()">저장</a>
			</div>
		</div>
	</div>
</template>
