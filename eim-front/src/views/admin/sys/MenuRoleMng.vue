<script>
/**
 * 관리자 > 시스템 > 역할별 메뉴 관리
 */

import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';

export default {
	components: {
		InputText,
		Dropdown,
		DataTable,
		Column,
	},
	data() {
		return {
			params: {
				menuCd: '', //메뉴_번호
				menuNm: '', //메뉴_명
				roleCd: '', //역할_코드
			},
			codes: {
				menuBaseList: [], //메뉴_기본_목록
				menuRoleList: [], //메뉴_역할_목록
				roleCdList: [], //역할_코드_목록
				selectMenuData: [], //선택_메뉴_데이터
				selectRoleData: [], //선택_역할_데이터
				deleteList: [], //삭제_목록
			},
		};
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.initCodesList();
		},
		initCodesList() {
			this.searchMenuBaseList(); //메뉴_기본_목록
			this.searchRoleCdList(); //역할_코드_목록
		},
		//메뉴기본목록 조회
		searchMenuBaseList() {
			this.doPost('/sys/menuRoleMng/searchMenuBaseList.eim', this.params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.codes.menuBaseList = response.data.rtnData.resultList;
						this.codes.menuBaseList.forEach((item) => {
							item['crud'] = 'C';
						});
					}
				},
			);
		},
		//메뉴역할목록 조회
		async searchMenuRoleList() {
			this.codes.selectRoleData = [];
			await this.doPost(
				'/sys/menuRoleMng/searchMenuRoleList.eim',
				this.params,
			).then((response) => {
				if (response.data.rtnCd === '00') {
					this.codes.menuRoleList = response.data.rtnData.resultList;
					this.codes.menuRoleList.forEach((item) => {
						item['crud'] = 'R';
					});
				}
			});
		},
		// 역할코드 목록 조회
		searchRoleCdList() {
			this.doPost('/sys/menuRoleMng/searchRoleCdList.eim', this.params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.codes.roleCdList = response.data.rtnData.resultList;
					}
				},
			);
		},
		//메뉴 추가
		addRow() {
			if (!this.valid('selectMenuData')) {
				return false;
			}
			if (this.params.roleCd === '') {
				this.alert('역할을 선택해주세요');
				return false;
			}
			this.codes.selectMenuData.forEach((item) => {
				if (
					this.codes.menuRoleList.length == null ||
					!this.codes.menuRoleList.length
				) {
					this.codes.menuRoleList.push(item);
				} else {
					if (
						this.codes.menuRoleList.findIndex(
							(roleList) => item.menuCd === roleList.menuCd,
						) === -1
					) {
						this.codes.menuRoleList.push(item);
					}
				}
			});
			this.codes.selectMenuData = [];
		},
		//메뉴 제거
		delRow() {
			if (!this.valid('selectRoleData')) {
				return false;
			}
			let reverseList = [...this.codes.selectRoleData].reverse();
			reverseList.forEach((item) => {
				let fidx = this.codes.menuRoleList.findIndex(
					(idxItem) => item.menuCd === idxItem.menuCd,
				);
				if (fidx !== -1) {
					let fidxDelete = this.codes.deleteList.findIndex(
						(deleteItem) => deleteItem.menuCd === item.menuCd,
					);
					if (fidxDelete === -1 && item.crud !== 'C') {
						item.crud = 'D';
						this.codes.deleteList.push(item);
					}
				}
				this.codes.menuRoleList.splice(fidx, 1);
			});
			this.codes.selectRoleData = [];
		},
		//저장
		saveMenuRoleList() {
			if (this.params.roleCd === '') {
				this.alert('역할을 선택해주세요');
				return false;
			}
			if (!this.valid('menuRoleList') && !this.valid('deleteList')) {
				this.alert('저장 데이터가 없습니다');
				return false;
			}
			let insertList = this.codes.menuRoleList.filter(
				(item) => item.crud === 'C',
			);
			insertList = insertList.concat(this.codes.deleteList);

			if (!insertList.some((item) => item.crud === 'C' || item.crud === 'D')) {
				this.alert('변경 데이터가 없습니다');
				return false;
			}

			let params = {
				roleCd: this.params.roleCd,
				insertList: insertList,
			};
			this.doPost('/sys/menuRoleMng/saveMenuRoleList.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장 완료되었습니다');
						this.codes.deleteList = [];
						this.searchMenuRoleList();
					} else {
						this.alert('저장 실패하였습니다');
					}
				},
			);
		},
		//유효성
		valid(div) {
			return !(this.codes[div] == null || !this.codes[div].length);
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="box_wrap">
			<div class="left">
				<div class="border_box" style="margin-bottom: 13px">
					<div class="tit_d">메뉴 역할 관리</div>
					<ul class="input_lg qusttypemng">
						<li>
							<span class="dot_text">메뉴번호</span>
							<InputText
								v-model="params.menuCd"
								class="p-inputtext-sm"
								type="text"
								placeholder="메뉴번호"
								@keyup.enter="searchMenuBaseList()"
								style="width: 165px; margin-right: 10px"
							/>
						</li>
						<li>
							<span class="dot_text">메뉴명</span>
							<InputText
								v-model="params.menuNm"
								class="p-inputtext-sm"
								type="text"
								placeholder="메뉴명"
								@keyup.enter="searchMenuBaseList()"
								style="width: 165px"
							/>
						</li>
						<li>
							<a href="#none" @click.prevent="searchMenuBaseList()">검색</a>
						</li>
					</ul>
				</div>
				<div class="border_box">
					<div class="header_btns" style="text-align: right">
						<a class="table_icons" @click="addRow()"
							><i class="pi pi-plus"></i
						></a>
					</div>
					<div class="list_area">
						<DataTable
							v-model:selection="codes.selectMenuData"
							:value="codes.menuBaseList"
							responsive-layout="scroll"
							scroll-height="flex"
							:row-hover="true"
							:resizable-columns="true"
						>
							<Column selection-mode="multiple" header-style="width: 3em" />
							<Column
								field="level"
								header="Level"
								style="width: 10%; text-align: center"
							/>
							<Column
								field="menuCd"
								header="메뉴번호"
								style="width: 20%; text-align: left"
							/>
							<Column
								field="menuNm"
								header="메뉴명"
								style="width: 20%; text-align: left"
							/>
							<Column
								field="menuDesc"
								header="내용"
								style="width: 50%; text-align: left"
							/>
							<template #empty>
								<div>{{ paging.noData }}</div>
							</template>
						</DataTable>
					</div>
				</div>
			</div>
			<div class="right border_box">
				<div class="input_lg">
					<span class="dot_text">역할</span>
					<Dropdown
						v-model="params.roleCd"
						:options="codes.roleCdList"
						option-label="roleNm"
						option-value="roleCd"
						@change="searchMenuRoleList()"
					/>
				</div>
				<div class="line"></div>
				<div class="header_btns" style="text-align: right">
					<a class="table_icons" @click="delRow()"
						><i class="pi pi-minus"></i
					></a>
				</div>
				<div class="list_area_r">
					<DataTable
						v-model:selection="codes.selectRoleData"
						:value="codes.menuRoleList"
						responsive-layout="scroll"
						scroll-height="flex"
						:row-hover="true"
						:resizable-columns="true"
					>
						<Column selection-mode="multiple" header-style="width: 3em" />
						<Column
							field="level"
							header="Level"
							style="width: 10%; text-align: center"
						/>
						<Column
							field="menuCd"
							header="메뉴번호"
							style="width: 20%; text-align: left"
						/>
						<Column
							field="menuNm"
							header="메뉴명"
							style="width: 20%; text-align: left"
						/>
						<Column
							field="menuDesc"
							header="내용"
							style="width: 50%; text-align: left"
						/>
						<template #empty>
							<div>{{ paging.noData }}</div>
						</template>
					</DataTable>
				</div>
				<div class="center">
					<a href="#none" class="btn_save" @click.prevent="saveMenuRoleList()"
						>저장</a
					>
				</div>
			</div>
		</div>
	</div>
</template>
