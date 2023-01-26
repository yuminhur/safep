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
			ui: {},
			// 전체 사업장 합산(도넛 차트)
			doughnutChart: {
				type: 'doughnut',
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: [542, 234, 105],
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
	mounted() {
		console.log(this.userInfo);
		this.init();
	},
	methods: {
		async init() {
			// await this.initData();
			// this.updateDoughnutChartData();
			// this.aaa();
		},
		async initData() {
			this.searchParam.place1Cd = this.userInfo.prpsPlace1Cd;
			this.searchParam.size = this.paging.rowCount;
		},
		updateDoughnutChartData() {
			this.doughnutChart = {
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: [542, 234, 105],
							backgroundColor: ['#002452', '#99A7BA', '#D9DEE5'],
						},
					],
					doughnutLabel: {
						text: 'Total',
						color: '#333333',
						font: {
							size: '16',
							family: 'Arial, Helvetica, sans-serif',
							weight: 'bold',
						},
					},
				},
			};
			this.$refs.refDoughnutChart.updateData(this.doughnutChart.data);
		},
		aaa() {
			this.barChart = {
				data: {
					labels: ['접수', '조치', '완료'],
					datasets: [
						{
							data: [110, 20, 50],
							backgroundColor: ['#D9DEE5'],
							barThickness: 35,
							datalabels: {
								color: '#383737',
								anchor: 'end',
								align: 'top',
								offset: 2,
							},
							order: 1,
						},
					],
				},
			};
			this.$refs.refBarChart.updateData(this.barChart.data);
		},
		// 인덱스 목록 조회
		async getStatus() {
			const place1Cd = this.searchParam.place1Cd;
			const myProposalYn = this.searchParam.myProposalYn;
			const myChargeYn = this.searchParam.myChargeYn;
			const p = {
				place1Cd: place1Cd === 'ALL' ? null : place1Cd,
				myProposalYn,
				myChargeYn,
			};
			await this.doPost('/sps/api/proposal/getStepStatus.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.ui.status = response.data.rtnData;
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
		// 목록 조회
		async getList(page = 1) {
			if (
				this.searchParam.myProposalYn === 'N' &&
				this.searchParam.myChargeYn === 'N'
			) {
				this.searchParam.myProposalYn = 'Y';
				this.searchParam.myChargeYn = 'Y';
			}

			this.searchParam.page = page;
			const p = {
				...this.searchParam,
				prpsTypeCd:
					this.searchParam.prpsTypeCd === 'ALL'
						? null
						: this.searchParam.prpsTypeCd,
				place1Cd:
					this.searchParam.place1Cd === 'ALL'
						? null
						: this.searchParam.place1Cd,
				place2Cd:
					this.searchParam.place2Cd === 'ALL'
						? null
						: this.searchParam.place2Cd,
				stepCd:
					this.searchParam.stepCd === 'ALL' ? null : this.searchParam.stepCd,
				startDt: this.getDateFormat(this.searchParam.startDt),
				endDt: this.getDateFormat(this.searchParam.endDt),
				myProposalYn: this.searchParam.myProposalYn,
				myChargeYn: this.searchParam.myChargeYn,
			};

			await Promise.all([
				this.doPost('/sps/api/proposal/getList.sp', p).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.list = response.data.rtnData.resultList;
							this.ui.totalCount = response.data.totalCount;
							if (response.data.rtnData.resultList.length) {
								this.noDataBase = '';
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
				),
				this.doPost('/sps/api/proposal/getStepStatus.sp', p).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.ui.status = response.data.rtnData;
						} else {
							this.alert(response.data.rtnMsg);
						}
					},
					(error) => {
						if (error.response?.data?.rtnMsg) {
							this.alert(error.response.data.rtnMsg);
						}
					},
				),
			]);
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
						<div class="doughnut_chart" style="width: 300px;height: 330px;margin-left:2%;">
							<vue3-chart-js v-bind="{ ...doughnutChart }" />
						</div>
						<ul class="doughnut_legend">
							<li>
								<b>접수</b> : 총 2300건
							</li>
							<li>
								<b>조치</b> : 총 3402건
							</li>
							<li>
								<b>완료</b> : 총 9817건
							</li>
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
						<a href="#">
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
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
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
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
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
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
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
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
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
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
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
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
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
