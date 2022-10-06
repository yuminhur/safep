<template>
    <div class="subPageContainer backgroundGray">
        <div class="topInfo paddingBottom90">
            <ul>
                <li>
                    <div class="homeContentType2">

                        <div class="top">
                            <div class="left">
                                <h1>2021.08.15 13:45</h1>
                                <p>
                                    자녀의 심박수는
                                    <span class="textColorBlue"
                                        >평균 수준</span
                                    >이에요
                                </p>
                            </div>
                            <div class="right">
                                <ul>
                                    <li>
                                        <div class="statusBadge">
                                            <div class="inside type4">
                                                <div class="data">
                                                    <h1>평균 .</h1>
                                                    <p>79</p>
                                                </div>
                                            </div>
                                        </div>
                                    </li>
                                </ul>
                            </div>
                        </div>

                        <div class="data marginTop10">
                            <ul>
                                <li>
                                    <p>평균 심박 수.</p>
                                </li>
                                <li class="data">
                                    <p>87</p>
                                </li>
                            </ul>
                            <ul>
                                <li>
                                    <p>이상 심박 수.</p>
                                </li>
                                <li class="data">
                                    <p>112</p>
                                </li>
                            </ul>
                        </div>

                        <div class="bottom">
                            <!-- 신체적 스트레스 지수 -->
                            <ProgressBar
                                :min-val="params1.minVal"
                                :max-val="params1.maxVal"
                                :cur-val="params1.curVal"
                                :title="params1.title"
                                :measure="params1.measure"
                                :color="params1.color"
                                :prog-div="params1.progDiv"
                                @onClicked="click"
                                >
                            </ProgressBar>

                            <ProgressBar
                                :min-val="params2.minVal"
                                :max-val="params2.maxVal"
                                :cur-val="params2.curVal"
                                :title="params2.title"
                                :measure="params2.measure"
                                :color="params2.color"
                                :prog-div="params2.progDiv"
                                @onClicked="click"
                                >
                            </ProgressBar>

                            <ProgressBar
                                :min-val="params3.minVal"
                                :max-val="params3.maxVal"
                                :cur-val="params3.curVal"
                                :title="params3.title"
                                :measure="params3.measure"
                                :color="params3.color"
                                >
                            </ProgressBar>
                        </div>
                    </div>
                </li>
            </ul>
        </div>
    </div>
</template>

<script>

// component
import ProgressBar from '@/components/progressBar.vue'

export default {
    components: {
        ProgressBar
    },
    data() {
        return {
            params1: {
                minVal: 0,
                maxVal: 0,
                curVal: 0,
                title: '',
                measure: '',
                color: '',
                progDiv: ''
            },
            params2: {
                minVal: 0,
                maxVal: 0,
                curVal: 0,
                title: '',
                measure: '',
                color: '',
                progDiv: ''
            },
            params3: {
                minVal: 0,
                maxVal: 0,
                curVal: 0,
                title: '',
                measure: '',
                color: ''
            }
        }
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
        }
        ,initData: function() {
            let $this = this;

            $this.params1.minVal  = 0;
            $this.params1.maxVal  = 500;
            $this.params1.curVal  = 125;
            $this.params1.title   = '단백질 함량';
            $this.params1.measure = 'ng/ml';
            $this.params1.color   = 'blue';
            $this.params1.progDiv = 'Protein';

            $this.params2.minVal  = 0;
            $this.params2.maxVal  = 1000;
            $this.params2.curVal  = 800;
            $this.params2.title   = '지방 함량';
            $this.params2.measure = 'ng/ml';
            $this.params2.color   = 'yellow';
            $this.params2.progDiv = 'Fat';

            $this.params3.minVal  = 0;
            $this.params3.maxVal  = 2000;
            $this.params3.curVal  = 870;
            $this.params3.title   = '탄수화물 함량';
            $this.params3.measure = '';
            $this.params3.color   = 'red';
        }
        ,click: function(div) {
            console.log(div);
        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }
}
</script>