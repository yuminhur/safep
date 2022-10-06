<template>
    <div style="height:100%;width: 100%;display: flex;flex-direction:column;">
        <vue3-chart-js
            :id="chart.id"
            ref="chartRef"
            :type="chart.type"
            :data="chart.data"
            :options="chart.options"
        >
        </vue3-chart-js>
    </div>
</template>

<script>
import { ref, toRefs } from 'vue'
import Vue3ChartJs from '@j-t-mcc/vue3-chartjs'
import doughnutlabel from 'chartjs-plugin-doughnutlabel-v3'

Vue3ChartJs.registerGlobalPlugins([doughnutlabel])

export default {
    name: 'doughnut-chart',
    components: {
        Vue3ChartJs,
    },
    props: {
        title: {
            type: String,
            default: ''
        },
        chartdata: {
            type: Object,
            default(rawProps) {
                return {
                    labels: [],
                    datasets: [],
                    doughnutLabel: {}
                }
            }
        }
    },
    setup (props) {

        const chartRef = ref(null)

        let chartdata = props.chartdata;
        const title   = props.title;

        if ( chartdata === null ) {
            chartdata = {
                labels : [],
                datasets : [{}],
                doughnutLabel : {}
            }
        }

        if ( chartdata.labels == null ) {
            chartdata.labels = [];
        }

        if ( chartdata.datasets == null ) {
            chartdata.datasets = [{}];
        }

        if ( chartdata.doughnutLabel == null ) {
            chartdata.doughnutLabel = {};
        }

        const chart = {
            id: 'doughnut-chart',
            type: 'doughnut',
            data: {
                labels       : chartdata.labels,
                datasets     : chartdata.datasets
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        display: false
                    },
                    title: {
                        display: true,
                        text: title,
                    },
                    doughnutLabel: {
                        labels: [chartdata.doughnutLabel]
                    }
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
            this.$refs.chartRef.options.plugins.doughnutLabel.labels[0] = data.doughnutLabel;
            this.updateChart(data);
        }
    },
    mounted: function() {
        
    }
}
</script>