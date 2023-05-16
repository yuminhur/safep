<script>
import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';
// import Row from 'primevue/row';

import { SessionUtil } from '@/utils/sessionUtil';

export default {
	components: {
		InputText,
		Dropdown,
		DataTable,
		Column,
		// Row,
	},
	data() {
		return {
			params: {
				paging: 'Y',
				currentIndexBase: 0,
				totalCountBase: 0,
				firstBase: 0,
				currentIndexRole: 0,
				totalCountRole: 0,
				firstRole: 0,
				userNm: '', //사용자_명
				orgNm: '', //소속_명
				roleCd: '', //역할_코드
				//지주사전환.sujeong
				comOrgId: '', //지주사
				comOrgNm: '',
			},
			codes: {
				userBaseList: [], //사용자_기본_목록
				userRoleList: [], //사용자_역할_목록
				roleCdList: [], //역할_코드_목록
				selectUserData: [], //선택_사용자_데이터
				selectRoleData: [], //선택_역할_데이터
				deleteList: [], //삭제_목록
				//지주사전환.sujeong
				companysCdList: [], //지주사
			},
		};
	},
	computed: {
		//지주사전환.sujeong
		userInfo() {
			return SessionUtil.getUserInfo();
		},
	},	 
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.initCodesList();
		},
		initCodesList() {
			this.searchUserBaseList(); //사용자_기본_목록
			this.searchRoleCdList(); //역할_코드_목록

			//지주사전환.sujeong
			let $this = this;
 			$this.getCompanysCdUserList($this.codes.companysCdList);
		},
		//사용자기본목록 조회
		searchUserBaseList(isSearch = true) {
			if (isSearch) {
				this.params.currentIndexBase = 0;
				this.params.firstBase = 0;
				this.codes.userBaseList = [];
				this.codes.selectBaseData = [];
			}


			if (this.userInfo.roleCd != 'SYS') {
				this.params.comOrgId = this.userInfo.comOrgId;
			} 
		 

			let params = {
				paging: this.params.paging,
				currentIndex: this.params.currentIndexBase,
				rowCount: this.paging.rowCount,
				totalCount: this.params.totalCountBase,
				firstBase: this.params.firstBase,
				userNm: this.params.userNm,
				orgNm: this.params.orgNm,
				roleCd: this.params.roleCd,
				//지주사분리.sujeong
				comOrgId: this.params.comOrgId,
			};
		 
			this.doPostJson('/sys/userRoleMng/searchUserBaseList.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.codes.userBaseList = response.data.rtnData.resultList;

						console.log("this.codes.userBaseList="+JSON.stringify(this.codes.userBaseList))
						this.codes.userBaseList.forEach((item) => {
							item['crud'] = 'C';
						});
						this.params.totalCountBase = response.data.totalCount;
					} else {
						this.params.totalCountBase = 0;
					}
				},
			);
		},
		//사용자역할목록 조회
		async searchUserRoleList(isSearch) {
			if (isSearch) {
				this.params.currentIndexRole = 0;
				this.params.firstRole = 0;
				this.codes.userRoleList = [];
				this.codes.selectRoleData = [];
			}


			if (this.userInfo.roleCd != 'SYS') {
				this.params.comOrgId = this.userInfo.comOrgId;
			}


			const params = {
				paging: this.params.paging,
				currentIndex: this.params.currentIndexRole,
				rowCount: this.paging.rowCount,
				totalCount: this.params.totalCountRole,
				firstBase: this.params.firstRole,
				userNm: this.params.userNm,
				orgNm: this.params.orgNm,
				roleCd: this.params.roleCd,
				comOrgId: this.params.comOrgId,
			};
			await this.doPostJson(
				'/sys/userRoleMng/searchUserRoleList.eim',
				params,
			).then((response) => {
				if (response.data.rtnCd === '00') {
					this.codes.userRoleList = response.data.rtnData.resultList;
					this.codes.userRoleList.forEach((item) => {
						item['crud'] = 'R';
					});
					this.params.totalCountRole = response.data.totalCount;
				} else {
					this.params.totalCountRole = 0;
				}
			});
		},
		//역할코드목록 조회
		searchRoleCdList() {
			this.doPostJson(
				'/sys/userRoleMng/searchRoleCdList.eim',
				this.params,
			).then((response) => {
				if (response.data.rtnCd === '00') {
					this.codes.roleCdList = response.data.rtnData.resultList;
				}
			});
		},
		//사용자 추가
		addRow() {
			if (!this.valid('selectUserData')) {
				return false;
			}
			if (this.params.roleCd === '') {
				this.alert('역할을 선택해주세요');
				return false;
			}
			this.codes.selectUserData.forEach((item) => {
				if (
					this.codes.userRoleList.length == null ||
					!this.codes.userRoleList.length
				) {
					this.codes.userRoleList.push(item);
				} else {
					if (
						this.codes.userRoleList.findIndex(
							(roleList) => item.userId === roleList.userId,
						) === -1
					) {
						if (this.codes.userRoleList.length === this.paging.rowCount) {
							this.paging.rowCount = this.paging.rowCount + 1;
						}
						this.codes.userRoleList.push(item);
					}
				}
			});
			this.codes.selectUserData = [];
		},
		//사용자 제거
		delRow() {
			if (!this.valid('selectRoleData')) {
				return false;
			}
			let reverseList = [...this.codes.selectRoleData].reverse();
			reverseList.forEach((item) => {
				let fidx = this.codes.userRoleList.findIndex(
					(idxItem) => item.userId === idxItem.userId,
				);
				if (fidx !== -1) {
					let fidxDelete = this.codes.deleteList.findIndex(
						(deleteItem) => deleteItem.userId === item.userId,
					);
					if (fidxDelete === -1 && item.crud !== 'C') {
						item.crud = 'D';
						this.codes.deleteList.push(item);
					}
				}
				this.codes.userRoleList.splice(fidx, 1);
			});
			this.codes.selectRoleData = [];
		},
		//저장
		saveUserRoleList() {
			if (this.params.roleCd === '') {
				this.alert('역할을 선택해주세요');
				return false;
			}
			if (!this.valid('userRoleList') && !this.valid('deleteList')) {
				this.alert('저장 데이터가 없습니다');
				return false;
			}
			let insertList = this.codes.userRoleList.filter(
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
			this.doPostJson('/sys/userRoleMng/saveUserRoleList.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장 완료되었습니다');
						this.codes.deleteList = [];
						this.searchUserRoleList(true);
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
			);
		},
		//유효성
		valid(div) {
			return !(this.codes[div] == null || !this.codes[div].length);
		},
		onPageBase(event) {
			this.params.currentIndexBase = event.page;
			this.searchUserBaseList(false);
		},
		onPageRole(event) {
			this.params.currentIndexRole = event.page;
			this.searchUserRoleList(false);
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="box_wrap">
			<div class="left">
				<div class="border_box" style="margin-bottom: 13px">
					<div class="tit_d">사용자 역할 관리</div>
					<ul class="input_lg qusttypemng">
						<!--지주사전환,sujeong	  -->
						<li v-if="this.userInfo.roleCd == 'SYS'"  >
							<span class="dot_text">지주사</span>
							<Dropdown v-model="params.comOrgId" :options="codes.companysCdList" optionLabel="cdNm" optionValue="cdVal"
							v-on:change="selectComOrgId" style="width: 120px; margin-right: 10px" />
							<a class="tree_btn" v-on:click="showYn= true">검색</a> 
						</li> 	
						<li> 
							<span class="dot_text">소속</span>
							<InputText
								v-model="params.orgNm"
								class="p-inputtext"
								type="text"
								placeholder="소속 명"
								style="width: 150px; margin-right: 10px"
								@keyup.enter="searchUserBaseList()"
							/>
						</li>
						<li>
							<span class="dot_text">사용자 명</span>
							<InputText
								v-model="params.userNm"
								class="p-inputtext-sm"
								type="text"
								placeholder="사용자 명"
								style="width: 130px"
								@keyup.enter="searchUserBaseList()"
							/>
						</li>
						<li>
							<a @click="searchUserBaseList()">검색</a>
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
							v-model:rows="paging.rowCount"
							v-model:first="params.firstBase"
							v-model:selection="codes.selectUserData"
							:paginator="true"
							:rows-per-page-options="paging.rowsPerPageOptions"
							:total-records="params.totalCountBase"
							:lazy="true"
							:value="codes.userBaseList"
							responsive-layout="scroll"
							scroll-height="flex"
							:row-hover="true"
							:resizable-columns="true"
							@page="onPageBase($event)"
						>
							<Column selection-mode="multiple" header-style="width: 3em" />
							<Column
									field="comOrgNm"
									header="지주사"
									style="width: 60%; text-align: left"
								/>
							<Column
								field="orgNm"
								header="소속"
								style="width: 60%; text-align: left"
							/>
							<Column
								field="userNm"
								header="성명"
								style="width: 20%; text-align: center"
							/>
							<Column
								field="title"
								header="직급"
								style="width: 10%; text-align: center"
							/>
							<Column
								field="userId"
								header="ID"
								style="width: 10%; text-align: left"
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
						@change="searchUserRoleList(true)"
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
						v-model:rows="paging.rowCount"
						v-model:first="params.firstRole"
						v-model:selection="codes.selectRoleData"
						:paginator="true"
						:rows-per-page-options="paging.rowsPerPageOptions"
						:total-records="params.totalCountRole"
						:lazy="true"
						:value="codes.userRoleList"
						responsive-layout="scroll"
						scroll-height="flex"
						:row-hover="true"
						:resizable-columns="true"
						@page="onPageRole($event)"
					>
						<Column selection-mode="multiple" header-style="width: 3em" />
						<Column
							field="comOrgNm"
							header="지주사"
							style="width: 30%; text-align: left"
						/>
						<Column
							field="orgNm"
							header="소속"
							style="width: 60%; text-align: left"
						/>
						<Column
							field="userNm"
							header="성명"
							style="width: 20%; text-align: center"
						/>
						<Column
							field="title"
							header="직급"
							style="width: 10%; text-align: center"
						/>
						<Column
							field="userId"
							header="ID"
							style="width: 10%; text-align: left"
						/>
						<template #empty>
							<div>{{ paging.noData }}</div>
						</template>
					</DataTable>
				</div>
				<div class="center">
					<a hef="#none" class="btn_save" @click.prevent="saveUserRoleList()"
						>저장</a
					>
				</div>
			</div>
		</div>
	</div>
</template>
