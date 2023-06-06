<script>
/**
 * 동국홀딩스 홈페이지 > ESG Data Sheet
 */

export default {
	components: {},
	data() {
		return {
			ui: {
				isAllCollapsed: false,
				isAllCollapsedForDkw: false,
				isCollapsedList: [],
				isCollapsedListForDkw: [],
				esgFilter: ['E', 'S', 'G'],
				esgEnvFilter: ['1', '2', '3', '4', '5', '6', '7', '8'],
			},
			// data
			years: [],
			categories: [],
			keyIssues: [],
			indexList: [],
			noDataBase: '',


			// data dkw
			yearsForDkw: [],
			categoriesForDkw: [],
			keyIssuesForDkw: [],
			indexListForDkw: [],
			noDataBaseForDkw: '',
			count: 0,
		};
	},
	computed: {
		filteredCategories() {
			return this.categories.filter((c) => {
				if (c.categorySeq === 2) {
					return this.ui.esgFilter.includes('E');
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
				if (o.categorySeq === 2 || o.categorySeq === 3) {
					const nm = o.indexNm;
					let id;
					if (nm.indexOf(': 본사') !== -1) {
						id = '1';
					} else if (nm.indexOf(': 인천') !== -1) {
						id = '2';
					} else if (nm.indexOf(': 포항') !== -1) {
						id = '3';
					} else if (nm.indexOf(': 당진') !== -1) {
						id = '4';
					} else if (nm.indexOf(': 신평') !== -1) {
						id = '5';
					} else if (nm.indexOf('예방교육') !== -1 || nm.indexOf('  인식교육') !== -1) {
						id = '1';
					} else {
						return true;
					}
					return this.ui.esgEnvFilter.includes(id);
				}
				return true;
			});
		},

		filteredIndexListForDkw() {
			return this.indexListForDkw.filter((o) => {
				if (o.categorySeq === 102 || o.categorySeq === 103) {
					const nm = o.indexNm;
					let id;
					if (nm.indexOf(': 본사') !== -1) {
						id = '6';
					} else if (nm.indexOf(': 부산') !== -1) {
						id = '7';
					} else {
						return false;
					}

					return this.ui.esgEnvFilter.includes(id);
				}
				return true;
			});
		},

		filteredCategoriesForDkw() {
			return this.categoriesForDkw.filter((c) => {
				if (c.categorySeq === 2) {
					return this.ui.esgFilter.includes('E');
				} else if (c.categorySeq >= 3 && c.categorySeq <= 11) {
					return this.ui.esgFilter.includes('S');
				} else if (c.categorySeq >= 12) {
					return this.ui.esgFilter.includes('G');
				} else {
					return true;
				}
			});
		},


	},
	watch: {
		'ui.isAllCollapsed'(b) {
			this.ui.isCollapsedList = this.categories.map(() => b);
		},
		'ui.isAllCollapsedForDkw'(b) {
			this.ui.isCollapsedListForDkw = this.categoriesForDkw.map(() => b);
		},


		 
	},
	mounted() {
		console.log(process.env.NODE_ENV);
		this.init();
	},
	methods: {
		async init() {



			await this.getDataSheetInfo();

			var link = document.location.href

			//dashboard 클릭시 링크 이동
			if (link.includes('indexId')) {
				var result = link.split("indexId=")
 				document.getElementById(result[1]).scrollIntoView();
			}

			await this.getDataSheetInfo();

  
		},
		// 카테고리 목록 조회
		async getDataSheetInfo() {
 
			this.count++;
 
			
			if (this.count == 2) {
				this.comOrgId = "DKW"

			} else {
				this.comOrgId = "DKS"
			}
			const params = {
				comOrgId: this.comOrgId,
			};
 

			await this.doPostJson('/esg/api/public/getDataSheetInfo.eim', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const years = response.data.rtnData.years;
						const categories = response.data.rtnData.categories;
						const indexList = response.data.rtnData.indexList;
						const indexYears = response.data.rtnData.indexYears;
						const files = response.data.rtnData.files;
						console.log("categories=" + this.comOrgId + JSON.stringify(categories));
						console.log("indexList="+ this.comOrgId + JSON.stringify(indexList));
						indexList.forEach((row) => {
							years.forEach((y) => {
								const data = indexYears.find(
									(iy) => iy.indexSeq === row.indexSeq && iy.year === y.year,
								);
								row['data_' + y.year] = data?.dataText ?? null;
							});
							const file = files.find(
								(o) => Number(o.fileGroupKey) === row.indexSeq,
							);
							row.fileSeq = file?.fileSeq ?? null;
							row.fileNm = file?.originalFileNm ?? null;
						});

						categories.map(() => {
							this.ui.isCollapsedList.push(false);
						});

						if (this.comOrgId == 'DKS') {
							this.years = years;
							this.categories = categories;
							this.keyIssues = response.data.rtnData.keyIssues;
							this.indexList = indexList;

							categories.map(() => {
								this.ui.isCollapsedList.push(false);
							});

						}else{
							this.yearsForDkw = years;
							this.categoriesForDkw = categories;
							this.keyIssuesForDkw = response.data.rtnData.keyIssues;
							this.indexListForDkw = indexList;

							categories.map(() => {
								this.ui.isCollapsedListForDkw.push(false);
							});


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
			<h3>동국홀딩스 ESG Data</h3>
			<router-link to="/public/eimGuide">처음화면 바로가기</router-link>
			<a href="#" title="처음화면 바로가기" @click.prevent="goEISDashboard">
				ESG Data Dashboard 바로가기
			</a>
			<p>
				ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG
				경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로
				입증해야 합니다.<br />체계적이고 투명한 동국홀딩스 ESG Data 관리를 위해
				ESG Data 시스템을 시작합니다.
			</p>
		</div>

		<div class="main_title" style="margin-bottom:2%">
			<h2>동국제강 ESG Data</h2>
		</div>
		<div class="allview_btn">
			<div class="esg_checkbx direction_checkbox">
				<div class="field-checkbox">
					<PCheckbox
						v-model="ui.esgFilter"
						input-id="esg-filter-e"
						name="esgFilter"
						value="E"
					/>
					<label for="esg-filter-e">환경</label>

					<!-- 환경 > 전체,인천,포항,당진,신평-->
					<div class="checkbx_color_red">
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
							value="5"
						/>
						<label for="esg-filter-e-5">신평</label>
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
							<col style="width: 170px" />
							<col style="width: 275px" />
							<col style="min-width: 400px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 50px" />
							<col style="width: 50px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th v-for="y in years" :key="y.year" class="align_center">
									{{ y.year }}
								</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>
							<template v-for="item in filteredIndexList">
								 
								<tr
									v-if="item.categorySeq === c.categorySeq"
									:key="item.indexSeq"
									:id="item.indexId"
 								>
									<td class="align_left">{{ item.keyIssueNm }}</td>
									<td class="align_left">{{ item.indexNm }}</td>
									<td class="align_left">
										{{ item.indexDesc }}
									</td>
									<td class="align_center">
										{{ getUnitCodeNm(item) }}
									</td>
									<td v-for="y in years" :key="y.year" class="align_right">
										{{ getIndexYearText(item, y.year) }}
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
		<div class="main_title" style="margin-bottom:2%">
			<h2>동국씨엠 ESG Data</h2>
		</div>
		<div class="allview_btn">
			<div class="esg_checkbx direction_checkbox">
				<div class="field-checkbox">
					<PCheckbox
						v-model="ui.esgFilter"
						input-id="esg-filter-e"
						name="esgFilter"
						value="E"
					/>
					<label for="esg-filter-e">환경</label>
					<div class="checkbx_color_red">
						<PCheckbox
							v-model="ui.esgEnvFilter"
							input-id="esg-filter-e-6"
							name="esgEnvFilter"
							value="6"
						/>
						<label for="esg-filter-e-6">본사</label>

						<PCheckbox
								v-model="ui.esgEnvFilter"
								input-id="esg-filter-e-7"
								name="esgEnvFilter"
								value="7"
						/> 
						<label for="esg-filter-e-7">부산</label>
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

			<PToggleButton
				v-model="ui.isAllCollapsedForDkw"
				class="w-full sm:w-10rem"
				on-label="전체 펼치기"
				off-label="전체 닫기"
				on-icon="pi pi-arrow-down"
				off-icon="pi pi-arrow-up"
				@click="ui.isAllCollapsedForDkw !== ui.isAllCollapsedForDkw"
			/>
		</div>
		<div class="pn_border_box">
			<!-- 일반 -->
			<PPanel
				v-for="(c, i) in filteredCategoriesForDkw"
				:key="c.categorySeq"
				v-model:collapsed="ui.isCollapsedListForDkw[i]"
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
							<col style="width: 170px" />
							<col style="width: 275px" />
							<col style="min-width: 400px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 50px" />
							<col style="width: 50px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th v-for="y in years" :key="y.year" class="align_center">
									{{ y.year }}
								</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>
							<template v-for="item in filteredIndexListForDkw">
								
								<tr
									v-if="item.categorySeq === c.categorySeq"
									:key="item.indexSeq"
									:id="item.indexId"
								>
									<td class="align_left">{{ item.keyIssueNm }}</td>
									<td class="align_left">{{ item.indexNm }}</td>
									<td class="align_left">
										{{ item.indexDesc }}
									</td>
									<td class="align_center">
										{{ getUnitCodeNm(item) }}
									</td>
									<td v-for="y in years" :key="y.year" class="align_right">
										{{ getIndexYearText(item, y.year) }}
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


	 
</template>
