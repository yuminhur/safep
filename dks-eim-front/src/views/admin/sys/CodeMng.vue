<script>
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
	},
	data() {
		return {
			params: {
				codeId: '',
				userId: '',
			},
			gridBase: [
				{
					crud: '',
					chkYn: '',
					codeId: '',
					codeNm: '',
					useYn: '',
					createId: '',
					updateId: '',
				},
			],
			gridDetl: [
				{
					crud: '',
					chkYn: '',
					parentCodeId: '',
					codeCd: '',
					codeNm: '',
					codeDesc: '',
					etc1: '',
					etc2: '',
					etc3: '',
					orderNo: null,
					useYn: '',
					createId: '',
					updateId: '',
				},
			],
			seltCdGrpNm: '',
			seltCdGrp: null,
			noDataBase: '',
			noDataDetl: '',
			srchCdGrp: '', // 코드그룹 또는 코드그룹명 검색
			chkAllBase: 'N',
			chkAllDetl: 'N',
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
			return this.gridDetl.filter((o) => o.crud === 'C');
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
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.initData();
			this.getParentCodeList();
		},
		initData() {
			// this.params            = {};
			this.gridBase = [];
			this.gridDetl = [];
			this.seltCdGrpNm = '';
			this.seltCdGrp = '';
			this.chkAllBase = 'N';
			this.chkAllDetl = 'N';

			let userId = SessionUtil.getUserId();
			if (WebUtil.isNotNull(userId)) {
				this.params.userId = userId;
			} else {
				alert('로그인 사용자 정보 입수 실패');
				return false;
			}
		},
		// 코드그룹 목록 조회
		getParentCodeList() {
			this.params.codeId = this.srchCdGrp;

			this.doPostJson('/sys/code/getParentCodeList.eim', this.params).then(
				(response) => {
					this.initData();
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData['list'].length) {
							$.each(response.data.rtnData['list'], (index, item) => {
								this.gridBase.push({
									crud: 'U',
									chkYn: 'N',
									codeId: item.codeId,
									codeNm: item.codeNm,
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
		// 코드그룹 선택 시 해당 코드 목록 조회
		getCodeListAll(row) {
			if (row) {
				this.seltCdGrpNm = row.data.codeNm;
				this.seltCdGrp = row.data.codeId;
				this.params.parentCodeId = row.data.codeId;
			}

			this.clearDetailGrid();

			if (!this.params.parentCodeId) {
				alert('선택된 코드그룹이 없습니다.');
				return false;
			}

			this.doPostJson('/sys/code/getCodeListAll.eim', this.params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						if (response.data.rtnData['list'].length) {
							$.each(response.data.rtnData['list'], (index, item) => {
								this.gridDetl.push({
									crud: 'U',
									chkYn: 'N',
									codeId: item.codeId,
									parentCodeId: item.parentCodeId,
									codeCd: item.codeCd,
									codeNm: item.codeNm,
									codeDesc: item.codeDesc,
									etc1: item.etc1,
									etc2: item.etc2,
									etc3: item.etc3,
									orderNo: item.orderNo,
									useYn: item.useYn,
									createId: item.createId,
									updateId: item.updateId,
								});
							});
						} else {
							this.noDataDetl =
								'선택한 코드 그룹에 해당하는 상세 데이터가 없습니다.';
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
		// 하위 코드란 초기화
		clearDetailGrid() {
			this.gridDetl = [];
			this.noDataDetl = '';
		},
		// 상위 코드 저장
		async saveParentCode() {
			if (!this.chkValidBase()) {
				return false;
			}
			if (!(await this.chkDupSaveBase())) {
				return false;
			}

			await this.doPostJson('/sys/code/saveParentCodeList.eim', this.gridBase).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getParentCodeList();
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
		// 하위 코드 저장
		async saveDetailCodeList() {
			if (!this.chkValidDetl()) {
				return false;
			}

			if (!(await this.chkDupSaveDetl())) {
				return false;
			}

			this.gridDetl.forEach((o, i) => {
				o.orderNo = i + 1;
				if (o.crud === 'U') o.updateId = this.userId;
			});

			await this.doPostJson('/sys/code/saveCmonCdSpecList.eim', this.gridDetl).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getCodeListAll();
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
		// 상위 코드 신규 생성 데이터 중복 체크
		async chkDupSaveBase() {
			let rtn = true;
			let paramBase = this.gridBase.filter((item) => item.crud === 'C');
			if (!paramBase.length) {
				return true;
			}

			const cdGrpArr = paramBase.map((o) => o.codeId);
			let cdGrpSet = new Set(cdGrpArr);
			if (cdGrpSet.size !== cdGrpArr.length) {
				alert('신규 입력 데이터 중 중복된 코드그룹이 존재합니다.');
				return false;
			}

			await this.doPostJson('/sys/code/chkDupSaveBase.eim', paramBase).then(
				(response) => {
					if (response.data.rtnCd === '00') {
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
		// 하위 코드 신규 생성 데이터 중복 체크
		async chkDupSaveDetl() {
			let rtn = true;
			let paramDetl = this.gridDetl.filter((item) => item.crud === 'C');
			if (!paramDetl.length) {
				return true;
			}

			let cdValArr = [];
			paramDetl.forEach((item) => {
				cdValArr.push(item.codeCd);
			});

			let cdValSet = new Set(cdValArr);
			if (cdValSet.size !== cdValArr.length) {
				alert('신규 입력 데이터 중 중복된 코드가 존재합니다.');
				return false;
			}

			await this.doPostJson('/sys/code/chkDupSaveDetl.eim', paramDetl).then(
				(response) => {
					if (response.data.rtnCd === '00') {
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
			var byte = 0;
			for (var i = 0; i < str.length; ++i) {
				str.charCodeAt(i) > 127 ? (byte += 3) : byte++;
			}
			return byte;
		},
		// 상위 코드 > 저장 시 유효성 체크
		chkValidBase() {
			const b = this.gridBase.every((o, i) => {
				if (WebUtil.isNull(o.codeId)) {
					this.alert(i + 1 + ' 번째 행 코드그룹이 빈 값입니다.');
					return false;
				} else if (WebUtil.isNull(o.codeNm)) {
					this.alert(i + 1 + ' 번째 행 코드그룹명이 빈 값입니다.');
					return false;
				}
				return true;
			});
			return b;
		},
		// 하위 코드 > 저장 시 유효성 체크
		chkValidDetl() {
			const b = this.gridDetl.every((o, i) => {
				if (WebUtil.isNull(o.codeCd)) {
					this.alert(i + 1 + ' 번째 행 코드가 빈 값입니다.');
					return false;
				} else if (WebUtil.isNull(o.codeNm)) {
					this.alert(i + 1 + ' 번째 행 코드명이 빈 값입니다.');
					return false;
				}
				return true;
			});
			return b;
		},
		chkAllHdBase() {
			let chkAllBase = this.chkAllBase;

			if (chkAllBase === 'Y') {
				$.each(this.gridBase, (index, item) => {
					if (item.crud === 'C') {
						item.chkYn = 'Y';
					}
				});
			} else if (chkAllBase === 'N') {
				$.each(this.gridBase, (index, item) => {
					item.chkYn = 'N';
				});
			}
		},
		chkAllHdDetl() {
			let chkAllDetl = this.chkAllDetl;

			if (chkAllDetl === 'Y') {
				$.each(this.gridDetl, (index, item) => {
					if (item.crud === 'C') {
						item.chkYn = 'Y';
					}
				});
			} else if (chkAllDetl === 'N') {
				$.each(this.gridDetl, (index, item) => {
					item.chkYn = 'N';
				});
			}
		},
		// 상위 코드 행 추가
		addRow() {
			this.gridBase.push({
				crud: 'C',
				chkYn: 'N',
				codeId: '',
				codeNm: '',
				useYn: 'Y',
				createId: this.params.userId,
				updateId: this.params.userId,
			});
		},
		// 하위 코드 행 추가
		addRowDetl() {
			let seltCdGrp = this.seltCdGrp;
			if (WebUtil.isNull(seltCdGrp)) {
				alert('좌측 그리드의 조회된 코드 그룹 행 선택 후 행추가 해주세요.');
				return false;
			} else {
				this.gridDetl.push({
					crud: 'C',
					chkYn: 'N',
					codeId: '',
					parentCodeId: this.seltCdGrp,
					codeCd: '',
					codeNm: '',
					etc1: '',
					etc2: '',
					etc3: '',
					orderNo: '',
					useYn: 'Y',
					createId: this.params.userId,
					updateId: null,
				});
			}
		},
		delRow() {
			let gridBaseTemp = this.gridBase;

			if (this.chkDelAble(gridBaseTemp)) {
				this.gridBase = gridBaseTemp.filter((item) => item.chkYn === 'N');
			} else {
				alert('이미 등록된 그룹코드는 삭제할 수 없습니다.');
				return false;
			}
		},
		delRowDetl() {
			let gridDetlTemp = this.gridDetl;

			if (this.chkDelAble(gridDetlTemp)) {
				this.gridDetl = gridDetlTemp.filter((item) => item.chkYn === 'N');
			} else {
				alert('이미 등록된 코드는 삭제할 수 없습니다.');
				return false;
			}
		},
		chkDelAble(gridData) {
			let rtn = true;
			$.each(gridData, (index, item) => {
				if (item.crud !== 'C' && item.chkYn === 'Y') {
					return (rtn = false);
				}
			});
			return rtn;
		},
		enterKey() {
			this.getParentCodeList();
		},
		// row 드래그 시
		onRowReorder(event) {
			this.gridDetl = event.value;
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="box_wrap">
			<div class="left">
				<div class="border_box_n">
					<div class="tit_d">공통 코드 관리</div>
					<div class="input_lg">
						<span class="dot_text">코드그룹</span>
						<InputText
							type="text"
							class="p-inputtext-sm"
							v-model="srchCdGrp"
							placeholder="코드그룹 또는 코드그룹명 검색"
							@keyup.enter="enterKey()"
						/>
						<a href="#none" @click.prevent="getParentCodeList()">검색</a>
					</div>
				</div>

				<div class="border_box">
					<div class="header_btns" style="text-align: right">
						<a class="table_icons" @click="addRow()"
							><i class="pi pi-plus"></i
						></a>
						<a class="table_icons" @click="delRow()"
							><i class="pi pi-minus"></i
						></a>
					</div>

					<div class="list_area">
						<DataTable
							:value="gridBase"
							selection-mode="single"
							@row-select="getCodeListAll"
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
									<Column header="코드그룹" />
									<Column header="코드그룹명" />
									<Column header="사용여부" />
									<Column header="등록자" />
									<Column header="수정자" />
								</Row>
							</ColumnGroup>
							<Column>
								<template #body="row">
									<Checkbox
										v-model="row.data.chkYn"
										:disabled="row.data.crud === 'U'"
										:binary="true"
										true-value="Y"
										false-value="N"
									/>
								</template>
							</Column>
							<Column field="codeId">
								<template #body="row">
									<InputText
										v-if="row.data.crud === 'C'"
										v-model="row.data.codeId"
										class="p-inputtext-sm"
										type="text"
										maxlength="20"
									/>
									<template v-else>{{ row.data.codeId }}</template>
								</template>
							</Column>
							<Column field="codeNm">
								<template #body="row">
									<InputText
										v-model="row.data.codeNm"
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
					<a class="btn_save" @click="saveParentCode()">저장</a>
				</div>
			</div>

			<div class="right border_box">
				<div class="input_lg">
					<span class="dot_text">코드그룹명</span>
					<InputText
						v-model="seltCdGrpNm"
						:disabled="true"
						class="p-inputtext-sm"
						type="text"
						placeholder="코드그룹 명"
					/>
				</div>
				<div class="line"></div>
				<div class="header_btns" style="text-align: right">
					<a class="table_icons" @click="addRowDetl()"
						><i class="pi pi-plus"></i
					></a>
					<a class="table_icons" @click="delRowDetl()"
						><i class="pi pi-minus"></i
					></a>
				</div>
				<div class="list_area_r">
					<DataTable :value="gridDetl" @row-reorder="onRowReorder">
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
								<Column header="코드그룹" />
								<Column header="코드" />
								<Column header="코드명" />
								<Column header="비고" />
								<Column header="값1" />
								<Column header="값2" />
								<Column header="값3" />
								<Column header="정렬순서" />
								<Column header="등록자" />
								<Column header="수정자" />
							</Row>
						</ColumnGroup>
						<Column :row-reorder="true" :reorderable-column="false" />
						<Column>
							<template #body="row">
								<Checkbox
									v-model="row.data.chkYn"
									:disabled="row.data.crud === 'U'"
									:binary="true"
									true-value="Y"
									false-value="N"
								/>
							</template>
						</Column>
						<Column field="parentCodeId">
							<template #body="row">
								{{ row.data.parentCodeId }}
							</template>
						</Column>
						<Column field="codeCd">
							<template #body="row">
								<InputText
									v-if="row.data.crud === 'C'"
									v-model="row.data.codeCd"
									class="p-inputtext-sm"
									type="text"
									maxlength="20"
								/>
								<template v-else>{{ row.data.codeCd }}</template>
							</template>
						</Column>
						<Column field="codeNm">
							<template #body="row">
								<InputText
									v-model="row.data.codeNm"
									class="p-inputtext-sm"
									type="text"
									maxlength="60"
								/>
							</template>
						</Column>
						<Column field="codeDesc">
							<template #body="row">
								<InputText
									v-model="row.data.codeDesc"
									class="p-inputtext-sm"
									type="text"
									maxlength="400"
								/>
							</template>
						</Column>
						<Column field="etc1">
							<template #body="row">
								<InputText
									v-model="row.data.etc1"
									class="p-inputtext-sm"
									type="text"
									maxlength="100"
								/>
							</template>
						</Column>
						<Column field="etc2">
							<template #body="row">
								<InputText
									v-model="row.data.etc2"
									class="p-inputtext-sm"
									type="text"
									maxlength="100"
								/>
							</template>
						</Column>
						<Column field="etc3">
							<template #body="row">
								<InputText
									v-model="row.data.etc3"
									class="p-inputtext-sm"
									type="text"
									maxlength="100"
								/>
							</template>
						</Column>
						<Column field="useYn">
							<template #body="row">
								<Dropdown
									type="text"
									class="p-inputtext-sm"
									v-model="row.data.useYn"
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
							<div>{{ paging.noData }}</div>
						</template>
					</DataTable>
				</div>
				<div class="center">
					<a class="btn_save" @click="saveDetailCodeList()">저장</a>
				</div>
			</div>
		</div>
	</div>
</template>
