<!-- 안전신문고 > 나의 신고 현황 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import Vue3ChartJs from '@j-t-mcc/vue3-chartjs';
import doughnutLabel from 'chartjs-plugin-doughnutlabel-v3';
import ChartDataLabels from 'chartjs-plugin-datalabels';

Vue3ChartJs.registerGlobalPlugins([doughnutLabel, ChartDataLabels]);

export default {
	components: {
		Vue3ChartJs,
	},
	data() {
		const now = new Date();
		return {
			ui: {
				isReady: false,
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
			// 사업장 별 통계(스택 바 차트)
			stackedBarChart: {
				type: 'bar',
				data: {
					labels: [
						'본사',
						'인천공장',
						'부산공장',
						'당진공장',
						'포항공장',
						'신평공장',
						'도성센터',
					],
					datasets: [
						{
							label: '접수',
							data: [30, 33, 44, 30, 30, 91, 77],
							backgroundColor: '#D9DEE5',
						},
						{
							label: '조치',
							data: [30, 11, 30, 30, 61, 30, 2],
							backgroundColor: '#99A7BA',
						},
						{
							label: '완료',
							data: [40, 30, 22, 30, 30, 30, 30],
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
			barChart: {
				type: 'bar',
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: [110, 20, 50],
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
			},
			list: [],
			searchParam: {
				page: 1,
				size: 20,
				prpsTypeCd: 'ALL',
				place1Cd: null,
				place2Cd: 'ALL',
				title: '',
				startDt: new Date(now.setMonth(now.getMonth() - 1)),
				endDt: new Date(),
				actionOrgNm: null,
				myProposalYn: 'Y',
				myChargeYn: 'Y',
				stepCd: '10',
			},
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
	},
	watch: {},
	created() {
		console.log(this.userInfo);
		this.init();
	},
	methods: {
		async init() {
			await this.initData();
		},
		async initData() {
			await this.getStatus();
		},
		// 현황 데이터 조회
		async getStatus() {
			await this.doPost('/sps/api/proposal/getWorkAreaStepStatus.sp', {}).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const data = response.data.rtnData;
						const doughnutChartData = [
							data.status1.find((o) => o.stepCd === '20')?.cnt ?? 0,
							data.status1.find((o) => o.stepCd === '30')?.cnt ?? 0,
							data.status1.find((o) => o.stepCd === '40')?.cnt ?? 0,
						];
						this.doughnutChartData = doughnutChartData;
						this.doughnutChart.data.datasets[0].data = doughnutChartData;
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
		// 상세 화면으로 이동
		goDetail(place1Cd, place1Nm) {
			this.$router.push({
				name: 'ProposalStatisticsDetail',
				query: { place1Cd },
				params: { place1Nm },
			});
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="border_box">
			<div class="tit_d">사업장 신고현황 통계</div>
			<div class="chart_wrap1">
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/calculator_icon.png" />
						전체 사업장 합산
					</div>
					<div class="chart_cont doughnut">
						<div
							class="doughnut_chart"
							style="width: 300px; height: 330px; margin-left: 2%"
						>
							<vue3-chart-js v-if="ui.isReady" v-bind="{ ...doughnutChart }" />
						</div>
						<ul class="doughnut_legend" v-if="ui.isReady">
							<li><b>접수</b> : 총 {{ doughnutChartData[0] }}건</li>
							<li><b>조치</b> : 총 {{ doughnutChartData[1] }}건</li>
							<li><b>완료</b> : 총 {{ doughnutChartData[2] }}건</li>
						</ul>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/chart_icon.png" />
						사업장 별 통계
					</div>
					<div class="chart_cont">
						<div style="width: 100%; height: 330px">
							<vue3-chart-js v-bind="{ ...stackedBarChart }" />
						</div>
					</div>
				</div>
			</div>
			<div class="chart_wrap2">
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/office_icon.png" />
						본사
						<a href="#" @click.prevent="goDetail('0001', '본사')">
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</a>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						인천공장
						<router-link
							:to="{
								name: 'ProposalStatisticsDetail',
								params: { place1Cd: '1300', place1Nm: '본사' },
							}"
						>
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</router-link>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						부산공장
						<router-link
							:to="{
								name: 'ProposalStatisticsDetail',
								params: { place1Cd: '1600', place1Nm: '부산공장' },
							}"
						>
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</router-link>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						당진공장
						<router-link
							:to="{
								name: 'ProposalStatisticsDetail',
								params: { place1Cd: '1500', place1Nm: '당진공장' },
							}"
						>
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</router-link>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						포항공장
						<router-link
							:to="{
								name: 'ProposalStatisticsDetail',
								params: { place1Cd: '1200', place1Nm: '포항공장' },
							}"
						>
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</router-link>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						신평공장
						<router-link
							:to="{
								name: 'ProposalStatisticsDetail',
								params: { place1Cd: '1400', place1Nm: '신평공장' },
							}"
						>
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</router-link>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						도성센터
						<router-link
							:to="{
								name: 'ProposalStatisticsDetail',
								params: { place1Cd: '1800', place1Nm: '도성센터' },
							}"
						>
							<img src="@/static/img/custom/zoom_in.png" class="detail_btn" />
						</router-link>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<vue3-chart-js v-bind="{ ...barChart }" />
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>
