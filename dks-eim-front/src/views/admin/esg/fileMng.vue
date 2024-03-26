<script>
/**
 * 관리자 > ESG 지표관리 > 첨부파일 관리
 */
import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';

import { SessionUtil } from '@/utils/sessionUtil';

export default {
	components: {
		Dropdown,
		DataTable,
		Column,
		InputText
	},
	data() {
		return {
			fileList: [],
			noDataBase: '',
			fileNm: null,
		  
		  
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

			this.getList();
 
		},
	 
		async getList() {

			const params = {
				fileGroupCodeCd: 'ESG_UPLOAD',
				useYn: 'Y',
				delYn: 'N',
				fileNm: this.fileNm,
				 
			}


			await this.doPostJson('/common/getFiles.eim', params).then(
				(response) => {

					this.fileList = response.data.rtnData.list;
					console.log(" list=="+JSON.stringify(this.fileList))

				},
				(error) => {
					if (error.response?.data?.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		}
	},
};
</script>
 
<template>
	<div class="w800 center">
		<div class="border_box_n">
			<div class="tit_d">첨부파일 관리</div>
			<div class="input_lg">
				<span class="dot_text">검색</span>
				<InputText
					type="text"
					v-model="this.fileNm"
					class="p-inputtext-sm"
					@keyup.enter="getList()"
				/>
				<a href="#none" @click.prevent="getList()">검색</a>
			</div>
		</div> 
		<div class="border_box" style="height: calc(100vh - 345px)">
			<div class="list_area">
				<DataTable :value="fileList" @row-reorder="onRowReorder" responsive-layout="scroll">
					<Column field="rown" header="번호" style="width: 3rem" />
					<Column field="originalFileNm"  header="파일명" style="width: 8rem" />
					<Column header="다운로드" style="width: 8rem"  >
					 <template #body="row">
						<a		
							:href="`/common/api/public/downloadFile.eim?fileSeq=${row.data.fileSeq}`"
							class="f_name"
							:title="row.data.fileNm"
							:download="row.data.fileNm"
						>
							<i class="pi pi-file"></i>
						</a>
					</template>		 
					</Column>
					<Column field="createId" header="등록자" style="width: 8rem" />
					<Column field="createDt" header="등록자" style="width: 8rem" />

 				</DataTable>
			</div>
 		</div>
	</div>
</template>
