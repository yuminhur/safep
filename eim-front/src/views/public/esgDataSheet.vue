<script>
/**
 * 동국제강 홈페이지 > ESG Data Sheet
 */

import Panel from 'primevue/panel';
import ToggleButton from 'primevue/togglebutton';

export default {
	components: {
		Panel,
		ToggleButton,
	},
	data() {
		return {
			ui: {
				checked2: true,
			},
			// data
			years: [],
			categories: [],
			keyIssues: [],
			indices: [],
			indexYears: [],
			noDataBase: '',
		};
	},
	computed: {},
	watch: {},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			await this.getDataSheetInfo();
		},
		// 카테고리 목록 조회
		async getDataSheetInfo() {
			await this.doPost('/esg/api/public/getDataSheetInfo.eim', {}).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.years = response.data.rtnData.years;
						this.categories = response.data.rtnData.categories;
						this.keyIssues = response.data.rtnData.keyIssues;
						this.indices = response.data.rtnData.indices;
						this.indexYears = response.data.rtnData.indexYears;
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					this.alert(error.response.data.rtnMsg);
				},
			);
		},
	},
};
</script>

<template>
	<div class="conts02">
		<div class="main_title">
			<h3>동국제강 ESG Data</h3>
			<p>
				ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG
				경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로
				입증해야 합니다.<br />체계적이고 투명한 동국제강 ESG Data 관리를 위해
				ESG Data 시스템을 시작합니다.
			</p>
		</div>

		<div class="allview_btn">
			<ToggleButton
				v-model="ui.checked2"
				class="w-full sm:w-10rem"
				on-label="전체 펼치기"
				off-label="전체 닫기"
				on-icon="pi pi-arrow-down"
				off-icon="pi pi-arrow-up"
			/>
		</div>

		<div class="pn_border_box">
			<!-- 일반 -->
			<Panel
				v-for="c in categories"
				:key="c.categorySeq"
				:header="c.categoryNm"
				:toggleable="true"
				:collapsed="false"
			>
				<!-- <template #icons>-->
				<!-- <button class="hide_btn">보기</button>-->
				<!-- </template>-->
				<div class="table_scroll">
					<table>
						<colgroup>
							<col style="width: 160px" />
							<col style="width: 240px" />
							<col style="min-width: 230px" />
							<col style="width: 90px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 103px" />
							<col style="width: 60px" />
							<col style="width: 60px" />
						</colgroup>
						<thead>
							<tr>
								<th class="align_left">Key Issue</th>
								<th class="align_left">Index</th>
								<th class="align_left">Index 정의 및 참고사항</th>
								<th class="align_center">단위</th>
								<th class="align_right">2019</th>
								<th class="align_right">2020</th>
								<th class="align_right">2021</th>
								<th class="align_center">Files</th>
								<th class="align_center">Link</th>
							</tr>
						</thead>
						<tbody>
							<template v-for="i in indices">
								<tr v-if="i.categorySeq === c.categorySeq" :key="i.indexSeq">
									<td class="align_left">{{ i.keyIssueNm }}</td>
									<td class="align_left">{{ i.indexNm }}</td>
									<td class="align_left">{{ i.indexDesc }}</td>
									<td class="align_center">{{ i.unitCodeNm }}</td>
									<td class="align_right">1234567</td>
									<td class="align_right">1234567</td>
									<td class="align_right">1234567</td>
									<td class="align_center files_btn">
										<a href="#" title="파일다운로드">
											<i class="pi pi-file"></i>
										</a>
									</td>
									<td class="align_center link_btn">
										<a
											v-if="i.linkUrl"
											:href="i.linkUrl"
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
			</Panel>
		</div>
	</div>
</template>
