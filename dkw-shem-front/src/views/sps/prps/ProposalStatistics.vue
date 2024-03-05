<!-- 안전신문고 > 나의 신고 현황 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import Vue3ChartJs from '@j-t-mcc/vue3-chartjs';
import doughnutLabel from 'chartjs-plugin-doughnutlabel-v3';
import ChartDataLabels from 'chartjs-plugin-datalabels';

Vue3ChartJs.registerGlobalPlugins([doughnutLabel, ChartDataLabels]);

const now = new Date();

export default {
	components: {
		Vue3ChartJs,
	},
	data() {
		return {
			ui: {
				isReady: false,
				month: [now.toISOString().substring(5, 7)],
			},
			commonCode: {
				place1CdList: [], // 장소
			},
			searchParam: {
				year: now.toISOString().substring(0, 4),
				month: null,
			},
			doughnutChartData1: null,
			// 전체 사업장 합산(도넛 차트)
			doughnutChart1: {
				type: 'doughnut',
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: null,
							backgroundColor: ['#002452', '#99A7BA', '#D9DEE5'],
						},
					],
				},
				options: {
					responsive: true,
					maintainAspectRatio: false,
					plugins: {
						legend: {
							display: false,
						},
						doughnutLabel: {
							labels: [
								{
									text: 'Total',
									color: '#333333',
									font: {
										size: '14',
										family: 'Arial, Helvetica, sans-serif',
										weight: 'bold',
									},
								},
							],
						},
					},
					layout: {
						padding: 20,
						// padding: {
						// 	top: 20,
						// 	bottom: 20,
						// 	left: 20,
						// 	right: 20,
						// },
					},
				},
			},


			doughnutChartData: null,
			// 전체 사업장 합산(도넛 차트)
			doughnutChart: {
				type: 'doughnut',
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: null,
							backgroundColor: ['#002452', '#99A7BA', '#D9DEE5'],
						},
					],
				},
				options: {
					responsive: true,
					maintainAspectRatio: false,
					plugins: {
						legend: {
							display: false,
						},
						doughnutLabel: {
							labels: [
								{
									text: 'Total',
									color: '#333333',
									font: {
										size: '14',
										family: 'Arial, Helvetica, sans-serif',
										weight: 'bold',
									},
								},
							],
						},
					},
					layout: {
						padding: 20,
						// padding: {
						// 	top: 20,
						// 	bottom: 20,
						// 	left: 20,
						// 	right: 20,
						// },
					},
				},
			},
			// 사업장 별 통계
			stackedBarChart: {
				type: 'bar',
				data: {
					labels: null,
					datasets: [
						{
							label: '접수',
							data: null,
							backgroundColor: '#D9DEE5',
						},
						{
							label: '조치',
							data: null,
							backgroundColor: '#99A7BA',
						},
						{
							label: '완료',
							data: null,
							backgroundColor: '#002452',
						},
					],
				},
				options: {
					responsive: true,
					maintainAspectRatio: false,
					datasets: {
						bar: {
							barPercentage: 0.66,
						},
					},
					plugins: {
						legend: {
							display: true,
						},
					},
					layout: {
						padding: 20,
						// padding: {
						// 	top: 20,
						// 	bottom: 20,
						// 	left: 20,
						// 	right: 20,
						// },
					},
					scales: {
						x: {
							stacked: true,
							grid: {
								display: false,
							},
						},
						y: {
							stacked: true,
							grid: {
								display: true,
								drawBorder: false,
							},
							ticks: {
								display: false,
							},
						},
					},
				},
			},
			// 공장별 바 차트
			barChart: null,
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		// 유저가 안전환경팀인지 여부
		isSafetyEnvTeam() {
			return this.userInfo.isSafetyEnvTeam;
		},
		// 유저가 본사 안전환경기획팀인지 여부
		isSafetyEnvHeadTeam() {
			return this.userInfo.isSafetyEnvHeadTeam;
		},
		workAreas() {
			return this.commonCode.place1CdList;
		},
		yearList() {
			const year = now.getFullYear();
			return Array.from({ length: 10 }, (_, i) => ({
				name: '' + (year - i),
				code: '' + (year - i),
			}));
		},
		monthList() {
			return Array.from({ length: 12 }, (_, i) => {
				const m = i + 1;
				const t = m < 10 ? '0' + m : '' + m;
				return { name: m + '월', code: t };
			});
		},
	},
	watch: {},
	created() {
		this.init();
	},
	methods: {
		async init() {
			await this.initCodeList();
			this.initBarChart();
			await this.initData();
		},
		async initCodeList() {
			await this.getCmonCdList('PLACE1_CD', this.commonCode.place1CdList)

			if (this.userInfo.comOrgId == 'DKW') {

				let testList = this.commonCode.place1CdList
				this.commonCode.place1CdList =[];
				//부산 도성
				testList.forEach((o) => {
					if(o.cdVal == "1600" || o.cdVal == "1800"){
						this.commonCode.place1CdList .push({
							cdVal: o.cdVal,
							cdNm: o.cdNm,
							filtVal1: null,
						});
					}	 
				});
 

			} else if (this.userInfo.comOrgId == 'DKS') {
				
				let testList = this.commonCode.place1CdList
				this.commonCode.place1CdList =[];
				//부산 도성 외
				testList.forEach((o) => {
					if(o.cdVal != "1600" &&  o.cdVal != "1800"){
						this.commonCode.place1CdList .push({
							cdVal: o.cdVal,
							cdNm: o.cdNm,
							filtVal1: null,
						});
					}	 
				});

			} 

		 
 
		},
		initBarChart() {
			this.barChart = Array.from({ length: 7 }, () => ({
				type: 'bar',
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: null,
							backgroundColor: ['#D9DEE5'],
							// barThickness: 35,
							// datalabels: {
							// 	color: '#383737',
							// 	anchor: 'end',
							// 	align: 'top',
							// 	offset: 2,
							// },
							// order: 1,
						},
					],
				},
				options: {
					responsive: true,
					maintainAspectRatio: false,
					datasets: {
						// bar: {
						// 	barPercentage: 0.66,
						// },
					},
					plugins: {
						legend: {
							display: false,
						},
					},
					layout: {
						// padding: 20,
						padding: {
							top: 30,
							bottom: 20,
							// left: 20,
							// right: 20,
						},
					},
					scales: {
						x: {
							stacked: true,
							grid: {
								display: false,
							},
						},
						y: {
							stacked: true,
							grid: {
								display: true,
								drawBorder: false,
							},
							ticks: {
								display: false,
							},
						},
					},
				},
			}));
		},
		async initData() {
			await this.getStatus();
		},
		// 현황 데이터 조회
		async getStatus() {
			const p = {
				year: this.searchParam.year,
				month: this.ui.month[0],
				comOrgId: this.userInfo.comOrgId,
			};


 			await this.doPost('/sps/api/proposal/getWorkAreaStepStatus.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const data = response.data.rtnData;
 
 						// 전체 사업장 합산
						const doughnutChartData = [
							data.status1.find((o) => o.stepCd === '20')?.cnt ?? 0,
							data.status1.find((o) => o.stepCd === '30')?.cnt ?? 0,
							data.status1.find((o) => o.stepCd === '40')?.cnt ?? 0,
						];

					 
						this.doughnutChartData = doughnutChartData;
						this.doughnutChart.data.datasets[0].data = doughnutChartData;


						this.doughnutChartData1 = doughnutChartData;
						this.doughnutChart1.data.datasets[0].data = doughnutChartData;


 						// 사업장 별 통계
						const arr2 = data.status2;
 
						this.stackedBarChart.data.labels = this.workAreas.map(
							(o) => o.cdNm,			
						); 
	 
						this.stackedBarChart.data.datasets[0].data = this.workAreas.map(
							(o) =>
								arr2.find((a) => a.place1Cd === o.cdVal && a.stepCd === '20')
									?.cnt ?? 0,
						);
						this.stackedBarChart.data.datasets[1].data = this.workAreas.map(
							(o) =>
								arr2.find((a) => a.place1Cd === o.cdVal && a.stepCd === '30')
									?.cnt ?? 0,
						);
						this.stackedBarChart.data.datasets[2].data = this.workAreas.map(
							(o) =>
								arr2.find((a) => a.place1Cd === o.cdVal && a.stepCd === '40')
									?.cnt ?? 0,
						);

						// 공장별 바 차트 설정
						this.setBarChart(arr2);

						this.ui.isReady = true;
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
		// 공장별 바 차트 설정
		setBarChart(arr) {
			this.workAreas.forEach((w, i) => {
				const stepsList = arr.filter((a) => a.place1Cd === w.cdVal);
				const data = [
					stepsList.find((s) => s.stepCd === '20')?.cnt ?? 0,
					stepsList.find((s) => s.stepCd === '30')?.cnt ?? 0,
					stepsList.find((s) => s.stepCd === '40')?.cnt ?? 0,
				];
				this.barChart[i].data.datasets[0].data = data;
			});
		},
		// 상세 화면으로 이동
		goDetail(place1Cd) {
			this.$router.push({
				name: 'ProposalStatisticsDetail',
				params: { place1Cd },
			});
		},
		async changeMonth(m) {
			this.ui.month = [m];
			await this.updateChart();
		},
		async updateChart() {
			await this.getStatus();

			this.$refs.doughnutChart.update();

			this.$refs.doughnutChart1.update();

			this.$refs.stackedBarChart.update();
			this.$refs.barChartRef.forEach((b) => {
				b.update();
			});
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="border_box">
			<div class="tit_d">사업장 신고현황 통계</div>
			<div class="chart_search">
				<div class="year">
					<PDropdown
						v-model="searchParam.year"
						:options="yearList"
						option-label="name"
						option-value="code"
						placeholder="운영년도"
						@change="updateChart"
					/>
				</div>
				<ul class="month">
					<li v-for="m in monthList" :key="m.code">
						<PCheckbox
							v-model="ui.month"
							:value="m.code"
							:input-id="'search-param-month-' + m.code"
							@change="changeMonth(m.code)"
						/>
						<label
							:for="'search-param-month-' + m.code"
							style="margin-left: 4px"
						>
							{{ m.name }}
						</label>
					</li>
				</ul>
			</div>
			<div class="chart_wrap1">
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/calculator_icon.png" />
						전체 사업장 합산
					</div>
					<div class="chart_cont doughnut">
						<div
							class="doughnut_chart"
							style="width: 300px; height: 300px; margin-left: 2%"
						>
							<vue3-chart-js
								v-if="ui.isReady"
								ref="doughnutChart"
								v-bind="{ ...doughnutChart }"
							/>
						</div>
						<ul v-if="ui.isReady" class="doughnut_legend">
							<li>
								<b>총 건수</b> : 총
								{{
									doughnutChartData[0] +
									doughnutChartData[1] +
									doughnutChartData[2]
								}}건
							</li>
							<li><b>접수</b> : 총 {{ doughnutChartData[0] }}건</li>
							<li><b>조치</b> : 총 {{ doughnutChartData[1] }}건</li>
							<li><b>완료</b> : 총 {{ doughnutChartData[2] }}건</li>
						</ul>
					</div>
				</div>

				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/calculator_icon.png" />
						신고유형별 합산
					</div>
					<div class="chart_cont doughnut">
						<div
							class="doughnut_chart"
							style="width: 300px; height: 300px; margin-left: 2%"
						>
							<vue3-chart-js
								v-if="ui.isReady"
								ref="doughnutChart1"
								v-bind="{ ...doughnutChart1 }"
							/>
						</div>
						<ul v-if="ui.isReady" class="doughnut_legend">
							<li>
								<b>안전</b> : 총
								{{
									doughnutChartData[0] +
									doughnutChartData[1] +
									doughnutChartData[2]
								}}건
							</li>
							<li><b>보건</b> : 총 {{ doughnutChartData[0] }}건</li>
							<li><b>소방</b> : 총 {{ doughnutChartData[1] }}건</li>
							<li><b>환경</b> : 총 {{ doughnutChartData[2] }}건</li>
						</ul>
					</div>
				</div>



				
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/chart_icon.png" />
						사업장 별 통계
					</div>
					<div class="chart_cont">
						<div style="width: 100%; height: 300px">
							<vue3-chart-js
								v-if="ui.isReady"
								ref="stackedBarChart"
								v-bind="{ ...stackedBarChart }"
							/>
						</div>
					</div>
				</div>
			</div>
			<div class="chart_wrap2">
				<div v-for="(w, i) in workAreas" :key="w.cdVal" class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/office_icon.png" />
						{{ w.cdNm }}
						<a href="#" @click.prevent="goDetail(w.cdVal, w.cdNm)">
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</a>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js
								v-if="ui.isReady"
								ref="barChartRef"
								v-bind="{ ...barChart[i] }"
							/>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>
