<template>
	<!-- 검색 영역 -->
	<ul class="search_list">
		<!--지주사전환,sujeong
		<li>
			<span class="dot_text">지주사</span>
			<Dropdown v-model="params.comOrgId" :options="codes.companysCdList" optionLabel="cdNm" optionValue="cdVal"
			v-on:change="selectComOrgId" style="width: 120px; margin-right: 10px" />
			  <a class="tree_btn" v-on:click="showYn= true">검색</a> 
		</li>	-->	
		<li>
			<span class="dot_text">소속</span>
			<InputText
				v-model.trim="params.unitFullName"
				class="p-inputtext-sm"
				style="width:150px; border-color: #e3e3e3 !important"
				type="text"
				placeholder="소속"
				@keyup.enter="searchRsltSrchAuth(true)"
			/>
			<!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
		</li>
		<li>
			<span class="dot_text">성명</span>
			<InputText
				v-model.trim="params.displayName"
				class="p-inputtext-sm"
				style="width:150px; border-color: #e3e3e3 !important"
				type="text"
				placeholder="성명"
				@keyup.enter="searchRsltSrchAuth(true)"
			/>
		</li>
		<!-- <li>
        <span class="dot_text">ID</span>
        <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.socialPerId" placeholder="ID" v-on:keyup.enter="searchRsltSrchAuth(true)"/>
    </li> -->
		<li>
			<Button
				label="검색"
				class="search_btn p-button-sm"
				@click="searchRsltSrchAuth(true)"
			/>
		</li>
	</ul>
	<div class="line"></div>

	<!-- 조회목록 -->
	<DataTable
		v-model:first="params.first"
		v-model:rows="paging.rowCount"
		class="p-datatable-sm"
		data-key="id"
		:value="srch.rsltList"
		:lazy="true"
		:row-hover="true"
		:paginator="true"
		:rows-per-page-options="paging.rowsPerPageOptions"
		responsive-layout="scroll"
		@page="onPage($event)"
	>
		<template #header>
			<span class="authority_list_tit">조회목록</span>
			<div style="text-align: right">
				<Button
					icon="pi pi-plus"
					class="table_icons_s"
					@click="plusBtn('List', null)"
				></Button>
			</div>
		</template>
		<ColumnGroup type="header">
			<Row>
				<Column style="width: 6%">
					<template #header>
						<Checkbox
							v-model="srch.checkAll"
							:binary="true"
							value="N"
							true-value="Y"
							false-value="N"
							@change="checkAll('srch')"
						/>
					</template>
				</Column>
				<Column header="지주사" style="width: 16%" />
				<Column header="소속" style="width: 24%" />
				<Column header="성명" style="width: 16%" />
				<Column header="ID" style="width: 12%" />
				<Column header="" style="width: 6%" />
			</Row>
		</ColumnGroup>
		<Column>
			<template #body="{ data }">
				<Checkbox
					v-model="data.checkYn"
					:binary="true"
					value="N"
					true-value="Y"
					false-value="N"
					@change="checkBoxSelect('srch')"
				/>
			</template>
		</Column>
		<Column field="comOrgNm" style="text-align: left"></Column>
		<Column field="unitFullName" style="text-align: left"></Column>
		<Column field="displayName" style="width: 16%"></Column>
		<Column field="socialPerId" style="width: 12%"></Column>
		<Column style="width: 6%">
			<template #body="{ data }">
				<Button
					icon="pi pi-plus"
					class="table_icons_s"
					@click="plusBtn('one', data)"
				></Button>
			</template>
		</Column>
	</DataTable>
	<div class="line"></div>

	<!-- 저장목록 -->
	<DataTable
		class="p-datatable-sm"
		data-key="id2"
		responsive-layout="scroll"
		:value="insrt.rsltList"
		:row-hover="true"
	>
		<template #header>
			<span class="authority_list_tit"> 저장목록</span>
			<div style="text-align: right">
				<Button
					icon="pi pi-minus"
					class="table_icons_s"
					style="background-color: #f5f5f5"
					@click="miusBtn('List', null)"
				></Button>
			</div>
		</template>
		<ColumnGroup type="header">
			<Row>
				<Column style="width: 6%">
					<template #header>
						<Checkbox
							v-model="insrt.checkAll"
							:binary="true"
							value="N"
							true-value="Y"
							false-value="N"
							@change="checkAll('insrt')"
						/>
					</template>
				</Column>
				<Column header="지주사" style="width: 16%" />
				<Column header="소속" style="width: 24%" />
				<Column header="성명" style="width: 16%" />
				<Column header="ID" style="width: 12%" />
				<Column header="" style="width: 6%" />
			</Row>
		</ColumnGroup>
		<Column field="result">
			<template #body="{ data }">
				<Checkbox
					v-model="data.checkYn"
					:binary="true"
					value="N"
					true-value="Y"
					false-value="N"
					@change="checkBoxSelect('insrt')"
				/>
			</template>
		</Column>
		<Column field="comOrgNm" style="text-align: left"></Column>
		<Column field="unitFullName" style="text-align: left"></Column>
		<Column field="displayName" style="width: 16%"></Column>
		<Column field="socialPerId" style="width: 12%"></Column>
		<Column style="width: 6%">
			<template #body="{ data }">
				<Button
					icon="pi pi-minus"
					class="table_icons_s"
					:value="data"
					@click="miusBtn('one', data)"
				></Button>
			</template>
		</Column>
	</DataTable>
</template>

<script>
import { SessionUtil } from '@/utils/sessionUtil';

import Dropdown from 'primevue/dropdown';
import InputText from 'primevue/inputtext';
import Button from 'primevue/button';
import DataTable from 'primevue/datatable';
import ColumnGroup from 'primevue/columngroup';
import Column from 'primevue/column';
import Row from 'primevue/row';
import Checkbox from 'primevue/checkbox';
 

export default {
	components: {
		InputText,
		Button,
		DataTable,
		ColumnGroup,
		Column,
		Row,
		Checkbox,
		Dropdown,
	},

	props: {
		srvyNo: {
			type: Number,
		},
		srvyDivCd: {
			type: String,
		},

		comOrgNm: {
			type: String,
		},

		trgtType: {
			type: String,
			default: 'srch',
			required: true,
		},
	},
	data() {
		return {
			params: {
				paging: 'Y',
				currentIndex: 0,
				totalCount: 0,
				first: 0,
				unitFullName: '', //소속
				displayName: '', //성명
				socialPerId: '', //ID
				trgtType: '',

				//지주사전환.sujeong
				comOrgId: '', //지주사
				comOrgNm: '',
			},
			codes: {
				//지주사전환.sujeong
				companysCdList: [], //지주사
			},
			srch: {
				rsltList: [], //조회_목록
				checkAll: 'N', //조회목록_전체선택
				selectData: [], //선택_데이터
			},
			insrt: {
				rsltList: [], //저장_목록
				checkAll: 'N', //저장목록_전체선택
				selectData: [], //선택_데이터
			},
		};
	},
	mounted() {
		this.params.trgtType = this.trgtType;
		this.init();
	},
	methods: {
		init() {
			this.initData();
			this.initCodes();
		},
		initData() {},
		initCodes() {
			//지주사전환.sujeong
			//let $this = this;
			//$this.getCompanysCdList($this.codes.companysCdList);

			this.params.comOrgId = this.userInfo.comOrgId;
		},
		searchRsltSrchAuth(isSearch) {
 
			this.codes.srchRsltList = [];

			if (isSearch) {
				this.params.currentIndex = 0;
				this.params.first = 0;
			}
			let params = _.extend(
				{},
				this.paging,
				this.params,
				this.srvyNo,
				this.srvyDivCd,

				//지주사전환.sujeong 
				this.params.comOrgId
			);
 			this.doPost(
				'/ses/stnd/rsltSrchAuthMng/searchRsltSrchAuthDetlList.ss',
				params,
			).then((response) => {
				if (response.data.rtnCd === '00') {
			 
					this.srch.rsltList = response.data.rtnData.rsltSrchAuthList;
					this.params.totalCount = response.data.totalCount;

					 
					//console.log("this.srch.rsltList="+ JSON.stringify(this.srch.rsltList))
					this.srch.rsltList.forEach((item) => {
						item['checkYn'] = 'N';
					});
				} else {
					alert("해당하는 성함이 존재하지 않습니다.");

					this.params.totalCount = 0;
					//this.alert(response.data.rtnMsg);
				}
			});
		},
		//체크박스_개별선택
		checkBoxSelect(div) {
			//전체선택 해지 기능
			// let checkYnCnt = this[div].rsltList.filter(item => item.checkYn == 'N');
			// if(checkYnCnt.length == 0){
			//     this[div].checkAll = 'Y'
			// }else{
			//     this[div].checkAll = 'N'
			//}
		},
		//체크박스_전체선택
		checkAll(div) {
			if (this[div].checkAll === 'Y') {
				this[div].rsltList.forEach((item) => (item.checkYn = 'Y'));
			} else {
				this[div].rsltList.forEach((item) => (item.checkYn = 'N'));
			}
		},
		plusBtn(div, data) {
			if (div === 'one') {
				this.srch.selectData = [];
				this.srch.selectData.push(_.cloneDeep(data));
			} else {
				let selectData = [
					...new Set([
						...this.insrt.rsltList,
						...this.srch.rsltList.filter((item) => item.checkYn === 'Y'),
					]),
				];
				this.srch.selectData = _.cloneDeep(selectData);
				//this.srch.checkAll   = 'N'
			}
			this.srch.selectData.forEach((item) => {
				item.checkYn = 'N';
				if (_.findIndex(this.insrt.rsltList, item) === -1) {
					this.insrt.rsltList.push(item);
				}
			});

			//체크해지
			if (div !== 'one') {
				this.srch.checkAll = 'N';
			}
			this.insrt.rsltList.forEach((insrtItem) => {
				this.srch.rsltList.forEach((srchItem) => {
					if (srchItem.socialPerId === insrtItem.socialPerId) {
						srchItem.checkYn = 'N';
					}
				});
			});
		},
		miusBtn(div, data) {
			if (div === 'one') {
				this.insrt.selectData = [];
				this.insrt.selectData.push(_.cloneDeep(data));
				this.insrt.rsltList[0].checkYn = 'N';
			} else {
				let selectData = this.insrt.rsltList.filter(
					(item) => item.checkYn === 'Y',
				);
				this.insrt.selectData = _.cloneDeep(selectData);
				this.insrt.checkAll = 'N';
			}
			this.insrt.selectData.forEach((item) => {
				let idx = _.findIndex(this.insrt.rsltList, item);
				this.insrt.rsltList.splice(idx, 1);
			});
			if (!this.insrt.rsltList.length) {
				this.insrt.checkAll = 'N';
			}
		},
		//insrt.rsltList 추가
		rsltListAdd() {
			let rsltList = [
				...new Set([
					...this.insrt.rsltList,
					...this.srch.rsltList.filter((item) => item.checkYn === 'Y'),
				]),
			];

			this.insrt.rsltList = _.cloneDeep(rsltList);
			this.srch.checkAll = 'N';
			this.insrt.checkAll = 'N';
			this.srch.rsltList.forEach((item) => (item.checkYn = 'N'));
			this.insrt.rsltList.forEach((item) => (item.checkYn = 'N'));
		},
		//더하기_개별
		plusOne(data) {
			if (data.checkYn === 'Y') {
				data.checkYn = 'N';
			}
			let selectData = [];
			selectData.push(data);
			let a = [];
			a = [...new Set([...this.insrt.rsltList, ...selectData])];
			this.insrt.rsltList = _.cloneDeep(a);
			//this.onEmit();
		},
		onPage(event) {
			this.params.currentIndex = event.page;
			this.searchRsltSrchAuth(false);
		},
		insrtListExtr() {
			return this.insrt.rsltList;
		},

		//지주사전환.sujeong
		selectComOrgId() {
			let $this = this;
		},

	},

	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
	},

};
</script>
