<template>
    <div style="height: 100%; width: 100%; display: flex; flex-direction:column;">
        <vue3-chart-js v-bind:style="chartHeight.height"
            :id="chart.id"
            ref="chartRef"
            :type="chart.type"
            :data="chart.data"
            :options="chart.options"
        >
        </vue3-chart-js>
        <!--
        <button @click="updateChart">Update Chart</button>
        
            :height="chart.height"
            :width="chart.width"
        -->
    </div>
</template>

<script>
import { ref } from 'vue'
import Vue3ChartJs from '@j-t-mcc/vue3-chartjs'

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
            id: 'line-chart',
            type: 'line',
            data: {
                labels: [''],
                datasets: [{}]
            },
            // height  : {
            //     height: '250px'
            // },
            // width  : {
            //     height: '100%'
            // },
            options : {
                responsive: true,
                plugins: {
                    legend: {
                        display: false,
                        labels: {
                            // This more specific font property overrides the global property
                            font: {
                                size: 14
                            },
                            boxWidth : 40
                        }
                    },
                    title: {
                        display: true,
                        text: props.title
                    }
                },
                scales: {
                    x: {
                        display: false,
                        title: {
                            display: false,
                            text: ''
                        }
                    },
                    y: {
                        display: false,
                        title: {
                            display: false,
                            text: ''
                        }
                    }
                }
            }
        }

        let chartHeight = {
            height  : {
                height: ''
            }
        }

        const updateChart = (data) => {
            chart.options.plugins.title.text    = data.title
            chart.options.plugins.legend        = data.options.plugins.legend
            chart.options.scales                = data.options.scales
            chart.data.datasets                 = data.datasets
            chart.data.labels                   = data.labels
            chartHeight.height                  = data.height

            console.log("jcw chartHeight.height :: ", chartHeight.height);
            // chart.width                         = data.width
            // console.log("jcw chart.height :: ",  chart.height  );
            // console.log("jcw props.height :: ", props.height);
            // chartRef.value.height =(data.height);
            console.log(chartRef);
            // chartRef.resize;
            // chartRef.value.resize;
            // chartRef.value.destroy();
            // chartRef.value.resize();
            chartRef._value.resize();
            
            // chartRef.value.chartRef.resize;
            chartRef.value.update(250);
        }

        // const setHeight = (data) => {
        //     chartHeight.height = data
        // }
        const resize = () => {
            chartRef.resize();
        }
        return {
            chart,
            updateChart,
            chartRef,
            chartHeight,
            resize
        }
    },
    methods: {
        updateData: function(data) {
            let $this = this;            
            
            console.log("jcw data.height  전 :: ", data.height);
            console.log("jcw $this.height 전 :: ", $this.height);

            // this.setHeight(data.height);

            console.log("jcw data.height  후 :: ", data.height);
            console.log("jcw $this.height 후 :: ", $this.height);

            this.updateChart(data);
        },
        resize: function() {
            this.resize();
        }
    },
    mounted: function() {
        
    }
}
</script>