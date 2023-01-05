<template>
    <div style="height:100%;width:100%;display: flex;flex-direction:column;">
        <vue3-chart-js
            :id="chart.id"
            ref="chartRef"
            :type="chart.type"
            :data="chart.data"
            :options="chart.options"
        >
        </vue3-chart-js>
        <!--
        <button @click="updateChart">Update Chart</button>
        -->
    </div>
</template>

<script>
import { ref } from 'vue'
import Vue3ChartJs from '@j-t-mcc/vue3-chartjs'
import ChartDataLabels from 'chartjs-plugin-datalabels'

Vue3ChartJs.registerGlobalPlugins([ChartDataLabels])

export default {
    name: 'line-chart',
    components: {
        Vue3ChartJs,
    },
    props: {
        title: {
            type: String
        },
        chartdata: {
            type: Object
        }
    },
    setup (props) {
        const chartRef = ref(null)
        
        const chart = {
            id: 'bar-chart',
            type: 'bar',
            data: {
                labels: [''],
                datasets: [{}]
            },
            plugins: [ChartDataLabels],
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: {
                        display: false /*각 항목 설명 타이틀*/
                    },
                    title: {
                        display: false,
                        text: props.title,
                    },
                    tooltip: {
                        enabled: false /*상세항목 마우스오버시 표시*/
                    },
                },
                layout: {
                    padding: {                
                        top: 20                
                    }
                },
                scales: {
                    x: {
                        grid: {
                            drawBorder: false,
                            display: false /*타이틀 세로선*/
                        },
                        ticks: {
                            display: true, /*가로 수치값 표시*/
                        },
                    },
                    y: {
                        grid: {
                            drawBorder: false,
                            display: false /*타이틀 가로선*/
                        },
                        ticks: {
                            display:false, /*세로 수치값 표시*/
                        },
                        
                    },
                }
            }
        }

        const updateChart = (data) => {
            chart.data.labels   = data.labels
            chart.data.datasets = data.datasets

            chartRef.value.update(250)
        }

        return {
            chart,
            updateChart,
            chartRef
        }
    },
    methods: {
        updateData: function(data) {
            this.updateChart(data);
        }
    },
    mounted: function() {
        console.log('mounted');
    }
}
</script>