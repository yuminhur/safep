<script>
/**
 * 동국제강 홈페이지 > ESG Data Sheet /public/dksEsgDataSheet
 */
 
import InputText from 'primevue/inputtext';
import Dropdown from 'primevue/dropdown';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';
import Checkbox from 'primevue/checkbox';
import InputNumber from 'primevue/inputnumber';
import PButton from 'primevue/button';
import FileUpload from 'primevue/fileupload';
import PDialog from 'primevue/dialog';
import Badge from 'primevue/badge';
import { SessionUtil } from '@/utils/sessionUtil';
export default {
	components: {
		InputText,
		InputNumber,
		Dropdown,
		DataTable,
		Column,
		Checkbox,
		PButton,
		FileUpload,
		PDialog,
		Badge,
	},
	data() {
		return {
			ui: {
				isAllCollapsed: false,
				isCollapsedList: [],
				esgFilter: ['E', 'S', 'G'],
				esgEnvFilter: ['1', '2', '3', '4', '5', '6'],

				esgAgencyFilter: ['K', 'S'],
				isOpenMonthDataPopup: false,

			},
			// data
			years: [],
			categories: [],
			keyIssues: [],
			indexList: [],
			noDataBase: '',

			yearList: [],
 			monthBasicDataList: [],


			agencyNameList: [
				{ 'cdVal': "K", 'cdNm': "KCGS" },
				{ 'cdVal': "S", 'cdNm': "서스틴베스트" },
			],

			agencyCode: null,
			orgId: null,

			filteringIndexList :[],

			prevKeyIssue: null,
			nowKeyIssue: null,

			isScope3 : [
				'온실가스 배출량 (Scope 3 카테고리 1. 구매한 제품과 서비스) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 2. 자본재) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 3. 연료 및 에너지 관련 활동(Scope 1, 2 제외)) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 4. 업스트림 운송 및 물류) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 5. 사업장 발생 폐기물) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 6. 구성원 출장) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 7. 구성원 통근) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 8. 업스트림 임차 자산) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 9. 다운스트림 운송 및 물류) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 10. 판매 제품의 가공) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 11. 판매 제품의 사용) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 12. 판매 제품의 폐기) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 13. 다운스트림 임대 자산) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리 14. 프랜차이즈) 실적 : 당진',
				'온실가스 배출량 (Scope 3 카테고리  15. 투자) 실적 : 당진'
			]
			
		};
	},
	computed: {

		filteredAgencyList() {
			return this.indexList.filter((o) => {
				if (o.agencyList != '') {
					const nm = o.agencyList;
					let id;
					if (nm.indexOf('K') !== -1) {
						id = 'K';
					} else if (nm.indexOf('S') !== -1) {
						id = 'S';
					} else {
						return false;
					}

					return this.ui.esgAgencyFilter.includes(id);
				}

				return true;
			});
		},

		filteredCategories() {
	 
			return this.categories.filter((c) => {
				if (c.categorySeq === 2) {			 
					//ESG팀(본사), 안전환경기획팀(본사), 안전환경팀(사업장-포항, 인천, 당진) + 시스템 관리자만 환경 데이터 
					if (this.userInfo != null) {
						if (this.userInfo.orgNm.includes("ESG") || this.userInfo.orgNm.includes("안전환경")||  this.userInfo.roleCd == 'SYS') {
							return this.ui.esgFilter.includes('E');
						}
					}
					 
					 
				} else if (c.categorySeq >= 3 && c.categorySeq <= 11) {
					return this.ui.esgFilter.includes('S');
				} else if (c.categorySeq >= 12) {
					return this.ui.esgFilter.includes('G');
				} else {
					return true;
				}
			});
		},

		
		filteredIndexList() {

			
			return this.indexList.filter((o) => {
				//console.log('o',o);
				//this.prevKeyIssue = o.keyIssueSeq;
				//checkPrevKeyIssue(o.keyIssueSeq);
				//o.categorySeq 환경/인권보호
				if (o.categorySeq === 2 || o.categorySeq === 3) {
					const nm = o.indexNm;
					let id;
					if (nm.indexOf(': 본사') !== -1) {
						id = '1';
					}else if (nm.indexOf(': 인천') !== -1) {
						id = '2';
					} else if (nm.indexOf(': 포항') !== -1) {
						id = '3';
					} else if (nm.indexOf(': 당진') !== -1) {
						id = '4';
					} else if (nm.indexOf(': 신평') !== -1) {
						id = '5';
					} else if (nm.indexOf('예방교육') !== -1 || nm.indexOf('인식교육') !== -1 
					|| nm.indexOf('인권') !== -1 || nm.indexOf('직장내') !== -1 || nm.indexOf('장애인') !== -1) {
 
						id = '1';
					} else {
						return false;
					}
 
					
					return this.ui.esgEnvFilter.includes(id);
				}
				return true;
			});
		},


		//지주사전환.sujeong
		userInfo() {
			return SessionUtil.getUserInfo();
		},

	},
	watch: {
		'ui.isAllCollapsed'(b) {
			this.ui.isCollapsedList = this.categories.map(() => b);
		},

		
	},
	mounted() {
		console.log(process.env.NODE_ENV);
		this.init();
		
	},
	methods: { 
		checkPrevKeyIssue(k){
			if(this.prevKeyIssue == k) {
				this.prevKeyIssue = k;
				return false;
			}else{
				this.prevKeyIssue = k;
				return true;
			};
		},
		 
		// 데이터 변경 시 행 상태 변경
		changeRowState(row) {
 
			const str = row.sort();

			if (row == '') {
 				this.agencyCode = 'none';
			} else {
				this.agencyCode = str;
			}
			 
			this.init();
		 
		 
		},

		/**
		 * 팝업
		 */
		//sujeong.월별 데이터 팝업 > 열기
		openMonthDataPopup(row) {
 
			this.yearList = [];
			for (var i = 0; i < this.years.length; i++) {
				this.yearList.push({
					year :  this.years[i].year

				});
			}
			this.saveMonthBasicDataList();		
  			this.getMonthDataList(row);
			this.ui.isOpenMonthDataPopup = true;

		},

		//월별 데이터 넣기.sujeong
		saveMonthBasicDataList() {

			this.monthBasicDataList = [];
			for (var i = 0; i < 12; i++) {
				this.monthBasicDataList.push({
					yer: i + 1,
					header: (i + 1) + '월',
					field: 'data_' + (i + 1),
					index: i,

				});
			}
		},
		//sujeong.월별 데이터 가져오기
		async getMonthDataList(row) {

			const param = {
				indexSeq: row.indexSeq,
			};
			await this.doPostJson('/esg/api/public/getMonthDataList.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						//let list = response.data.rtnData.list;
						this.monthDataList = response.data.rtnData.list;

 
						if (this.monthDataList.length > 0) {

							for (var i = 0; i < this.yearList.length; i++) {

								if (this.yearList[i].monthDataList != undefined) {
									this.yearList[i].monthDataList = undefined
								}

								for (var j = 0; j < this.monthDataList.length; j++) {

									if (this.yearList[i].year == this.monthDataList[j].year) {

										if ((this.yearList[i].monthDataList == undefined || this.yearList[i].monthDataList.length == 12) && this.monthDataList[j].month != "12" && this.monthDataList[j].month == 1) {

											this.yearList[i].monthDataList = [];
											this.yearList[i].monthDataList.push(this.monthDataList[j]);

											this.yearList[i].dataType = this.monthDataList[j].dataType;
											this.yearList[i].indexSeq = row.indexSeq;

										} else {
											if (this.yearList[i].monthDataList.length < 12) {
												this.yearList[i].monthDataList.push(this.monthDataList[j]);
												this.yearList[i].dataType = this.monthDataList[j].dataType;
												this.yearList[i].indexSeq = row.indexSeq;
											}

										}
										if (this.monthDataList[j].dataType == "NUM") {
											this.monthDataList[j].dataText = parseInt(this.monthDataList[j].dataText);
										}

									} else {
										if (this.yearList[i].monthDataList == undefined) {
											this.yearList[i].monthDataList = [];
											this.yearList[i].monthDataList.push({
												indexSeq: '',
												year: '',
												month: '',
												dataText: '',
												dataType: '',
											});

											this.yearList[i].dataType = '';
											this.yearList[i].indexSeq = row.indexSeq;


											this.yearList[i].crud = 'R';

										} else {
											if (this.yearList[i].monthDataList.length < 12) {
												this.yearList[i].monthDataList.push({
													indexSeq: '',
													year: '',
													month: '',
													dataText: '',
													dataType: '',
												});

												this.yearList[i].dataType = '';
												this.yearList[i].indexSeq = row.indexSeq;
												this.yearList[i].crud = 'R';
											}

										}
									}
								}
							}

						} else {

							for (var i = 0; i < this.yearList.length; i++) {
								let monthSize = 12;
								if (this.yearList[i].monthDataList != undefined) {
									this.yearList[i].monthDataList = undefined
								}

								for (var j = 0; j < monthSize; j++) {

									if (this.yearList[i].monthDataList == undefined) {
										this.yearList[i].monthDataList = [];
										this.yearList[i].monthDataList.push({
											indexSeq: '',
											year: '',
											month: '',
											dataText: '',
											dataType: '',
											crud: 'R',
										});


									} else {
										if (this.yearList[i].monthDataList.length < 12) {
											this.yearList[i].monthDataList.push({
												indexSeq: '',
												year: '',
												month: '',
												dataText: '',
												dataType: '',
												crud: 'R',
											});

										}
									}
								}

								this.yearList[i].dataType = '';
							}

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


		async init() {
			await this.getDataSheetInfo();

			var link = document.location.href

			//dashboard 클릭시 링크 이동
			if (link.includes('indexId')) {
				var result = link.split("indexId=")
 				document.getElementById(result[1]).scrollIntoView();
			}
  
		},
		// 카테고리 목록 조회
		async getDataSheetInfo() {

			//console.log("this.userInfo.orgId==" +JSON.stringify(this.userInfo));


  			var url = window.location.href;

			if (url.includes("dksesgDataSheet")) {
				url='dksesgDataSheet'
			} 
 
 
			if (this.userInfo == null) {
				this.orgId = null;
			} else {
				this.orgId = this.userInfo.orgId;
			}
 
 
 			const params = {
				comOrgId: 'DKS',
				url: url,
				orgId: this.orgId
			}
			 
 			await this.doPostJson('/esg/api/public/getDataSheetInfo.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const years = response.data.rtnData.years;
						const categories = response.data.rtnData.categories;
						const indexList = response.data.rtnData.indexList;
						const indexYears = response.data.rtnData.indexYears;
						const files = response.data.rtnData.files;
						const newIndexList = [];
 						indexList.forEach((row) => {
							//console.log('row',row);
							years.forEach((y) => {
								const data = indexYears.find(
									(iy) => iy.indexSeq === row.indexSeq && iy.year === y.year,
								);

								const data2 = indexYears.find(
 									(ty) => ty.test === "TEST_99" && ty.year === y.year && row.indexNm.replace(/\s/gi, "").indexOf(ty.indexNm.replace(/\s/gi, "")) != -1 && row.indexNm.replace(/\s/gi, "").split(ty.indexNm.replace(/\s/gi, ""))[1].length <= 3
  								);
 
								row['data_' + y.year] = data?.dataText ?? null;

								row['data_합계' + y.year] = data2?.dataText ?? null;
							});
							const file = files.find(
								(o) => Number(o.fileGroupKey) === row.indexSeq,
							);
							row.fileSeq = file?.fileSeq ?? null;
							row.fileNm = file?.originalFileNm ?? null;
 

							//열람 권한에 따라  
							if (this.userInfo == null) {
								//비회원일 경우
								if (row['viewOrgId'] != null) {
									row['categorySeq'] = -1;
 								}
	
							} else {
								if (row['viewOrgId'] != null) {
 									if (this.userInfo.orgNm != null) {
										if (!(this.userInfo.orgNm.includes("안전환경")) && !(this.userInfo.orgNm.includes("ESG"))) {

 											if (!row['viewOrgId'].includes(this.orgId)) {
												row['categorySeq'] = -1;

											}
										}
									}
									 
									 
								}

							}
							  
						});


						//데이터열람 권한관리별 인덱스 숨김처리(시스템 관리자 제외)
						/*if (this.userInfo.roleCd != 'SYS') {
							for (var i = 0; i < indexList.length; i++) {
								if (indexList[i].viewOrgId != null && !(indexList[i].viewOrgId.includes(this.userInfo.orgId))) {
									indexList.splice(i, 1);
								}
							}
						}*/
						 
 
						categories.map(() => {
							this.ui.isCollapsedList.push(false);
						});

 
						if (this.agencyCode != null) {
							indexList.forEach((row) => {
								if (this.agencyCode == 'none') {
									if (row.agencyList == null) {
										newIndexList.push(row);			 
									}		
								} else {
									if (row.agencyList != null) {
										if (row.agencyList.includes(this.agencyCode)) {
											newIndexList.push(row);
										}
									}
								}
							});
						}
					 
						this.years = years;
						this.categories = categories;
						this.keyIssues = response.data.rtnData.keyIssues;
 						if (this.agencyCode != null) {
							this.indexList = newIndexList;
						} else {
							this.indexList = indexList;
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
		getUnitCodeNm(row) {
			return row.unitCodeCd === 'NONE' ? '' : row.unitCodeNm;
		},

		getIndexYearTotalText(item, year) {
			const data = item['data_합계' + year];
 
			let r;
			switch (item.dataType) {
				case 'TXT':
					r = data;
					break;
				case 'NUM':
					r = this.$numeral(data).format('0,0[.][000]');
					break;
				case 'CHK':
					r = data === 'Y' ? '✓' : '';
					break;
				case 'NON':
					r = '';
					break;
			}
			return r;
		},
		getIndexYearText(item, year) {
			const data = item['data_' + year];
			let r;
			switch (item.dataType) {
				case 'TXT':
					r = data;
					break;
				case 'NUM':
					r = this.$numeral(data).format('0,0[.][000]');
					break;
				case 'CHK':
					r = data === 'Y' ? '✓' : '';
					break;
				case 'NON':
					r = '';
					break;
			}
			return r;
		},
	},
};
</script>
 
<template>
	<div class="conts02">
		<div class="main_title">
			<h3>동국제강 ESG Data</h3>
			<router-link to="/public/eimGuide">처음화면 바로가기</router-link>
			<a href="#" title="처음화면 바로가기" @click.prevent="goEISDashboard">
				ESG Data Dashboard 바로가기
			</a>
			<p>
				ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG
				경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로
				입증해야 합니다.<br />체계적이고 투명한 동국제강 ESG Data 관리를 위해
				ESG Data 시스템을 시작합니다.
			</p>
		</div>

		<div class="allview_btn">
			<div class="esg_checkbx direction_checkbox">
				<div class="field-checkbox">
					<div v-if="this.userInfo != null">

						<div v-if= "this.userInfo.orgNm.includes('ESG') || this.userInfo.orgNm.includes('안전환경') || this.userInfo.roleCd == 'SYS'" >
							<PCheckbox  
								v-model="ui.esgFilter"
								input-id="esg-filter-e"
								name="esgFilter"
								value="E"
							/>
							<label for="esg-filter-e">환경</label>
						</div>
					</div>
					 
					<div class="field-checkbox">
						<PCheckbox
							v-model="ui.esgFilter"
							input-id="esg-filter-s"
							name="esgFilter"
							value="S"
						/>
						<label for="esg-filter-s">사회</label>
					</div>
					<div class="field-checkbox">
						<PCheckbox
							v-model="ui.esgFilter"
							input-id="esg-filter-g"
							name="esgFilter"
							value="G"
						/>
						<label for="esg-filter-g">지배구조</label>
					</div>
				</div>
				<div class="field-checkbox">
					<!-- 환경 > 전체,인천,포항,당진,부산,신평-->
					<div class="checkbx_color_red" style="margin-left: 0px;">
						<!--<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-1"
							name="esgEnvFilter"
							value="1"
						/>
						<label for="esg-filter-e-1">Total</label>-->
						<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-1"
							name="esgEnvFilter"
							value="1"
						/>
						<label for="esg-filter-e-1">본사</label>

						<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-2"
							name="esgEnvFilter"
							value="2"
						/>
						<label for="esg-filter-e-2">인천</label>

						<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-3"
							name="esgEnvFilter"
							value="3"
						/>
						<label for="esg-filter-e-3">포항</label>

						<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-4"
							name="esgEnvFilter"
							value="4"
						/>
						<label for="esg-filter-e-4">당진</label>

						<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-5"
							name="esgEnvFilter"
							value="6"
						/>
						<label for="esg-filter-e-5">신평</label> 
						<span v-for="item2 in agencyNameList" :key="item2" style="margin-bottom: 5px;">
							<div class="agencyListK" v-if="item2.cdVal == 'K'">
								<PCheckbox :value="item2.cdVal" v-model="ui.esgAgencyFilter"  @change="changeRowState(ui.esgAgencyFilter)" input-id="esg-filter-a-s"/> 
								<label for="esg-filter-a-s">{{ item2.cdNm }}</label>   
							</div>
							<div class="agencyListS" v-else-if="item2.cdVal == 'S'">
								<PCheckbox :value="item2.cdVal" v-model="ui.esgAgencyFilter"  @change="changeRowState(ui.esgAgencyFilter)" input-id="esg-filter-a-s"/> 
								<label for="esg-filter-a-s">{{ item2.cdNm }}</label>   
							</div>		  
						</span>
					</div>	 
				</div>
				
			 
			</div>

			<PToggleButton
				v-model="ui.isAllCollapsed"
				class="w-full sm:w-10rem"
				on-label="전체 펼치기"
				off-label="전체 닫기"
				on-icon="pi pi-arrow-down"
				off-icon="pi pi-arrow-up"
				@click="ui.isAllCollapsed !== ui.isAllCollapsed"
			/>
		</div>

		<div class="pn_border_box">
			<!-- 일반 -->
			<PPanel
				v-for="(c, i) in filteredCategories"
				:key="c.categorySeq"
				v-model:collapsed="ui.isCollapsedList[i]"
				:header="c.categoryNm"
				:toggleable="true"
			>
				<!--				:collapsed="false"-->
				<!-- <template #icons>-->
				<!-- <button class="hide_btn">보기</button>-->
				<!-- </template>-->
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 150px" />
							<col style="width: 170px" />
							<col style="min-width: 170px" />
							<col style="width: 120px" />
							<col style="width: 120px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 50px" />
							<col style="width: 50px" />
							<col style="width: 50px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left">주석사항</th>
								<th class="align_center">KCGS</th>
								<th class="align_center">서스틴베스트</th>
 								<th class="align_center">단위</th>
								<th v-for="y in years" :key="y.year" class="align_center">
									{{ y.year }}
								</th>
								<th class="align_center">월별</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>			 
							<template v-for="item in filteredIndexList" >
								<!---->
								<!-- {{c.categoryNm }} <br> {{ c.categorySeq }} -->
								<tr
									v-if="item.categorySeq === c.categorySeq" 
									:key="item.indexSeq"
									:id="item.indexId"
									:nowKeyIssue="item.keyIssueSeq"
								>
									<td class="align_left">{{ item.keyIssueNm }}</td>
									<td class="align_left">{{ item.indexNm }}</td>
									<td class="align_left">
										{{ item.indexDesc }}
									</td>

									<td class="align_center" v-for="item2 in agencyNameList" :key="item2">
										<template v-for="item3 in item.agencyList">	
											<span v-if="item2.cdVal == 'K' && item2.cdVal == item3">
												<span style="font-weight: bold;color:red">✓</span>  
											</span>
											<span v-if="item2.cdVal == 'S' && item2.cdVal == item3">
												<span style="font-weight: bold;color:blue">✓</span>  
											</span>
										</template>	
									</td>
									<td class="align_center">
										{{ getUnitCodeNm(item) }}
									</td>
									<td v-for="y in years" :key="y.year" class="align_right">
										{{ getIndexYearText(item, y.year) }}
									</td>
									
									<td class="align_center link_btn">
										<PButton id="monthDataRegistBtn" v-if="item.registerType == 'M'"
											label="월별"
											class="p-button-sm p-button-secondary p-button-outlined"
											@click="openMonthDataPopup(item)"
										/>
										
									</td>
									<td class="align_center files_btn">
										<a
											v-if="item.fileSeq"
											:href="`/common/api/public/downloadFile.eim?fileSeq=${item.fileSeq}`"
											class="f_name"
											:title="item.fileNm"
											:download="item.fileNm"
										>
											<i class="pi pi-file"></i>
										</a>
									</td>
									<td class="align_center link_btn">
										<a
											v-if="item.linkUrl"
											:href="item.linkUrl"
											target="_blank"
											title="링크 바로가기"
										>
											<img
												src="@/static/img/custom/link_btn.png"
												alt="linkicon"
											/>
										</a>
									</td>
								</tr>
								
								
								
								<!-- <tr v-if="checkPrevKeyIssue" -->
								 
								 <tr v-if="(item.categorySeq === c.categorySeq && item.indexNm.indexOf('신평') !== -1 ) 
								 || (item.categorySeq === c.categorySeq && this.isScope3.includes(item.indexNm))"
										:key="item.indexSeq"
										:id="item.indexId"
										
										style="background-color:#f6f6f6;">
									<td class="align_left">합계</td>
									<td class="align_left"></td>
									<td class="align_left">
										-
									</td>
									<td class="align_center" v-for="item2 in agencyNameList" :key="item2">
									</td>
									<td class="align_center">
										{{ getUnitCodeNm(item) }}
									</td>
									<td v-for="y in years" :key="y.year" class="align_right">
										{{ getIndexYearTotalText(item, y.year) }}
									</td>
									<td class="align_center link_btn">
										<PButton id="monthDataRegistBtn" v-if="item.registerType == 'M'"
											label="월별"
											class="p-button-sm p-button-secondary p-button-outlined"
											@click="openMonthDataPopup(item)"
										/>
									
									</td>
									<td class="align_center files_btn">
										<a
											v-if="item.fileSeq"
											:href="`/common/api/public/downloadFile.eim?fileSeq=${item.fileSeq}`"
											class="f_name"
											:title="item.fileNm"
											:download="item.fileNm"
										>
											<i class="pi pi-file"></i>
										</a>
									</td>
									<td class="align_center link_btn">
										<a
											v-if="item.linkUrl"
											:href="item.linkUrl"
											target="_blank"
											title="링크 바로가기"
										>
											<img
												src="@/static/img/custom/link_btn.png"
												alt="linkicon"
											/>
										</a>
									</td>
								
								</tr>
 							</template>
						</tbody>
					</table>
				</div>
			</PPanel>
		</div>
	</div>


	<PDialog
			v-model:visible="ui.isOpenMonthDataPopup"
			header="월별 데이터"
			:modal="true"> 
		 
			<div style="height: 30px"></div>
				<div class="border_box" style="width: 70vw; height: 40vh">
					<div class="list_area"  >
	 					<br />
						<DataTable
							:value="yearList"
							responsive-layout="scroll"
							scroll-height="flex"
							:resizable-columns="true"
						>
							<Column field="year" header="년도" header-style="width: 5%" /> 
					 						
							<Column
								field="dataType"
								header="데이터 형식"
								header-style="width: 5%"
							>
								 
							</Column>
							<Column
								v-for="col in monthBasicDataList"
								:key="col.field"
								:field="col.field"
								:header="col.header"
								header-style="width: 4%"
							>	
							<template #body="row"> 
									<span
										v-if="row.data.monthDataList?.[col.index].dataType === 'TXT'"
									>{{ row.data.monthDataList[col.index].dataText }}</span>
									<number
										v-if="row.data.monthDataList?.[col.index].dataType === 'NUM'"
									>{{ row.data.monthDataList[col.index].dataText }}</number> 
									<Checkbox
										v-else-if="row.data.monthDataList?.[col.index].dataType === 'CHK'"
										v-model="row.data.monthDataList[col.index].dataText"
										:binary="true"
										true-value="Y"
										false-value="N"
										disabled 
									/>
								</template>
							</Column>
							<template #empty>항목이 없습니다.</template>
						</DataTable>
					</div>
			 
				</div>
				<template #footer>
				</template>
	 	</PDialog>
</template>
