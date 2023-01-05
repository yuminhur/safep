<script>
    import RadioButton from 'primevue/radiobutton';
    import BarLineChart from '@/components/chart/barLineChart.vue'
    import ChartDataLabels from 'chartjs-plugin-datalabels'

    Vue3ChartJs.registerGlobalPlugins([ChartDataLabels])

    export default {
        components: {
            RadioButton, BarLineChart
        },
        data() {
            return {
                list: 'none',
                barChart: {
                    title: '바차트 타이틀',
                    data: null,
                    options: null,
                    showYn: false,
                },
            }
        },  
        
        mounted: function() {
            let $this = this;

            $this.barChart = {
                data: {
                    labels : ['접수', '조치', '완료'],
                    datasets: [{
                        data: [110, 20, 50],
                        backgroundColor: ['#D9DEE5'],
                        barThickness: 35,
                        datalabels: {
                            color: '#383737',
                            anchor: 'end',
                            align: 'top',
                            offset: 2
                        },
                        order: 1
                    }]
                },
            }
            $this.$refs.refBarChart.updateData($this.barChart.data);
        }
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
                    <div class="chart_cont"></div>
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
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont">
                        <div class="status_chart">
                            <BarLineChart
                                :chartdata="barChart.data"
                                :options="barChart.options"
                                ref="refBarChart">
                            </BarLineChart>
                        </div>
                    </div>
                </div>


                <div class="chart_box">
                    <div class="chart_tit">
                        <img src="@/static/img/custom/factory_icon.png" />
                        인천공장
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont"></div>
                </div>

                <div class="chart_box">
                    <div class="chart_tit">
                        <img src="@/static/img/custom/factory_icon.png" />
                        부산공장
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont"></div>
                </div>

                <div class="chart_box">
                    <div class="chart_tit">
                        <img src="@/static/img/custom/factory_icon.png" />
                        당진공장
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont"></div>
                </div>
                <div class="chart_box">
                    <div class="chart_tit">
                        <img src="@/static/img/custom/factory_icon.png" />
                        포항공장
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont"></div>
                </div>

                <div class="chart_box">
                    <div class="chart_tit">
                        <img src="@/static/img/custom/factory_icon.png" />
                        신평공장
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont"></div>
                </div>

                <div class="chart_box">
                    <div class="chart_tit">
                        <img src="@/static/img/custom/factory_icon.png" />
                        도성센터
                        <a href="#"><img src="@/static/img/custom/zoom_in.png" class="detail_btn"/></a>
                    </div>
                    <div class="chart_cont"></div>
                </div>

            </div>
		</div>
    </div>
</template>
