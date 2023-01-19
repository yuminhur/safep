<!-- 안전신문고 > 나의 신고 현황 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import DoughnutChart from '@/components/chart/doughnutChart.vue';
import BarLineChart from '@/components/chart/barLineChart.vue';
import ChartDataLabels from 'chartjs-plugin-datalabels';
import Vue3ChartJs from '@j-t-mcc/vue3-chartjs';

Vue3ChartJs.registerGlobalPlugins([ChartDataLabels]);

export default {
	components: {
		DoughnutChart,
		BarLineChart,
	},
	data() {
		const now = new Date();
		return {
			ui: {},
			doughnutChart: {
				title: '',
				data: null,
				options: null,
			},
			barChart: {
				title: '바차트 타이틀',
				data: null,
				options: null,
				showYn: false,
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
			this.updateDoughnutChartData();
			this.aaa();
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
		<div class="border_box_n">
			<div class="tit_d">사업장 신고현황 통계</div>
			<div class="chart_wrap1">
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/calculator_icon.png" />
						전체 사업장 합산
					</div>
					<div class="chart_cont" style="height: 400px">
						<DoughnutChart
							ref="refDoughnutChart"
							:title="doughnutChart.title"
							:chartdata="doughnutChart.data"
							:options="doughnutChart.options"
						>
						</DoughnutChart>
					</div>
				</div>

				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/chart_icon.png" />
						사업장 별 통계
					</div>
					<div class="chart_cont"></div>
				</div>
			</div>

			<div class="chart_wrap2">
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/office_icon.png" />
						본사
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
					</div>
					<div class="chart_cont">
						<div class="status_chart">
							<BarLineChart
								:chartdata="barChart.data"
								:options="barChart.options"
								ref="refBarChart"
							>
							</BarLineChart>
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
					<div class="chart_cont"></div>
				</div>

				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						부산공장
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
					</div>
					<div class="chart_cont"></div>
				</div>

				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						당진공장
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
					</div>
					<div class="chart_cont"></div>
				</div>
				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						포항공장
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
					</div>
					<div class="chart_cont"></div>
				</div>

				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						신평공장
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
					</div>
					<div class="chart_cont"></div>
				</div>

				<div class="chart_box">
					<div class="chart_tit">
						<img src="@/static/img/custom/factory_icon.png" />
						도성센터
						<a href="#"
							><img src="@/static/img/custom/zoom_in.png" class="detail_btn"
						/></a>
					</div>
					<div class="chart_cont"></div>
				</div>
			</div>
		</div>
	</div>
</template>
