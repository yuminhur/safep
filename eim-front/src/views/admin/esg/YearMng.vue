<script>
/**
 * 관리자 > ESG 지표관리 > 연도 관리
 */

import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';

import { SessionUtil } from '@/utils/sessionUtil';

export default {
	components: {
		Dropdown,
		DataTable,
		Column,
	},
	data() {
		return {
			years: [],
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
		//지주사전환.sujeong
		userInfo() {
			return SessionUtil.getUserInfo();
		}
		
	},
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			this.getYears();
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
			$this.getYears()
		},

		async getYears() {
 			//지주사관리.sujeong
			let userInfo = SessionUtil.getUserInfo();

			let comOrgId = '';
 
 			if ((this.params.comOrgId == '' || this.params.comOrgId == 'ALL') && this.userInfo.comOrgId != "DKH") {
				comOrgId = userInfo.comOrgId;
			} else {
				comOrgId = this.params.comOrgId;
			}
		  
 			const params = {
				comOrgId : comOrgId,
			};

			await this.doPostJson('/esg/getYears.eim', params).then(
				(response) => {
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.list.length) {
							const list = response.data.rtnData.list;
							list.forEach((o) => {
								o.userId = this.userId;
							});
							this.years = list;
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
			const $this = this;
			let userInfo = SessionUtil.getUserInfo();

			//지주사분리.sujeong
			$this.years.forEach(function (item) {
				item['comOrgId'] = userInfo.comOrgId;
 			});

	 
			await this.doPostJson('/esg/saveYears.eim', $this.years).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('저장되었습니다.');
						this.getYears();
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
	},
};
</script>
 
<template>
	<div class="w800 center">
		<div class="border_box_n">
			<div class="tit_d">연도 관리</div>
			<div v-if="this.userInfo.comOrgId == 'DKH' || this.userInfo.roleCd == 'SYS'" class="input_lg">
				<span class="dot_text">지주사구분</span>
					<Dropdown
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
			</div>
		</div> 
		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="list_area">
				<DataTable :value="years">
					<Column field="comOrgNm" header="지주사" header-style="width: 5rem" />
					<Column field="year" header="연도" body-style="font-weight: bold" />
					<Column
						field="announceYn"
						header="공시여부"
						header-style="width: 8rem"
					>
						<template #body="row">
							<Dropdown v-if="this.userInfo.comOrgId == 'DKH'" disabled
								v-model="row.data.announceYn"
								class="p-inputtext-sm"
								type="text"
								:options="ynCdList"
								option-value="key"
								option-label="val"
							/>
							<Dropdown v-else
								v-model="row.data.announceYn"
								class="p-inputtext-sm"
								type="text"
								:options="ynCdList"
								option-value="key"
								option-label="val"
							/>
						</template>
					</Column>
					<Column field="useYn" header="사용여부" header-style="width: 8rem">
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
					<Column field="createId" header="등록자" header-style="width: 8rem" />
					<Column field="updateId" header="수정자" header-style="width: 8rem" />
					<template #empty>
						{{ noDataBase }}
					</template>
				</DataTable>
			</div>
			<a v-if="this.userInfo.comOrgId != 'DKH'" href="#none" class="btn_save" @click.prevent="saveList()">저장</a>
		</div>
	</div>
</template>
