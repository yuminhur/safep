<template>
    <div>
        <div class="row">
            <div class="col-lg-12 mb-4">
                <div class="card shadow mb-4">

                    <div class="card-header py-3">
                        <h6 class="m-0 font-weight-bold text-primary">달력</h6>
                    </div>

                    <div class="card-body">
                        <div class="mb-3">
                            <Datepicker :stnd-dt="params.strtDt" @on-selected="onSelectedDatepicker"></Datepicker>
                        </div>
                        
                        <div class="mb-3">
                            <input type="button" @click="setStrtDt" value="설정" />
                            <input type="button" @click="getStrtDt" value="출력" />
                        </div>

                        <div class="mb-3">
                            <StndDatepicker :stnd-dt="params.strtDt" @on-selected="onSelectedStndDatepicker"></StndDatepicker>
                        </div>

                        <div class="mb-3">
                            <BetweenDatepicker :fr-dt="params.strtDt" :to-dt="params.endDt" @on-selected="onSelectedBetweenDatepicker"></BetweenDatepicker>
                        </div>

                        <div class="mb-3">
                            <WeekDatepicker :stnd-dt="params.strtDt" :fill-list="params.fillList" @on-selected="onSelectedWeekDatepicker"></WeekDatepicker>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<script>

// utils
import moment from 'moment'
import { DateUtil, DATE_FORMAT, TIME_FORMAT, DATETIME_FORMAT, SHORT_DATETIME_FORMAT, DATE_FORMAT_WITHOUT_DELIMETER, TIME_FORMAT_WITHOUT_DELIMETER, DATETIME_FORMAT_WITHOUT_DELIMETER } from '@/utils/dateUtil.js'

// mixins
import baseMixins from '@/views/common/mixins/baseMixins'

// component
// import GlobalDatepicker  from '@/components/datepicker.vue'
import Datepicker        from '@/components/datepicker/datepicker.vue'
import StndDatepicker    from '@/components/datepicker/stndDatepicker.vue'
import BetweenDatepicker from '@/components/datepicker/betweenDatepicker.vue'
import WeekDatepicker    from '@/components/datepicker/weekDatepicker.vue'

export default {
    data() {
        return {
            params: {
                strtDt: '',
                endDt: '',
                fillList: []
            }
        }
    },
    mixins : [baseMixins],
    components: {
        Datepicker,
        StndDatepicker,
        BetweenDatepicker,
        WeekDatepicker
    },
    methods: {
        init: function() {
            let $this = this;
            
            $this.initData();
        }
        ,initData: function() {
            let $this = this;

            $this.params.strtDt = DateUtil.getCurrDate();
            // console.log($this.params.strtDt);

            $this.params.strtDt = DateUtil.addDay($this.params.strtDt, -2);
            // console.log($this.params.strtDt);

            $this.params.endDt = DateUtil.getCurrDate();

            $this.params.endDt = DateUtil.addDay($this.params.endDt, 10);

            $this.params.fillList = [];
            $this.params.fillList.push('20220319');
            $this.params.fillList.push('20220321');
            $this.params.fillList.push('20220323');
            $this.params.fillList.push('20220325');
            $this.params.fillList.push('20220327');
            $this.params.fillList.push('20220328');
            $this.params.fillList.push('20220330');


            console.log(DateUtil.getDate('20220518'));
            console.log(DateUtil.getDate('2022/05/18'));
            console.log(DateUtil.getDate('20220518', DATE_FORMAT));
            console.log(DateUtil.getDate('20220518', DATE_FORMAT_WITHOUT_DELIMETER));
            console.log(DateUtil.getCurrDateTime(DATETIME_FORMAT));
            console.log(DateUtil.getCurrDateTime(SHORT_DATETIME_FORMAT));
            console.log(DateUtil.getCurrDateTime(DATE_FORMAT_WITHOUT_DELIMETER));
            console.log(DateUtil.getShortCurrDateTime());
            console.log(DateUtil.getCurrDate());
            console.log(DateUtil.getCurrDate(DATE_FORMAT));
            console.log(DateUtil.getCurrDate(DATE_FORMAT_WITHOUT_DELIMETER));
            console.log(DateUtil.getCurrTime());
            console.log(DateUtil.getCurrTime(TIME_FORMAT));
            console.log(DateUtil.getCurrTime(TIME_FORMAT_WITHOUT_DELIMETER));
            
        }
        ,setStrtDt: function() {
            this.params.strtDt = DateUtil.getCurrDate('2022/01/01');
        }
        ,getStrtDt: function() {
            moment(this.params.strtDt)
            console.log(this.params.strtDt);
        }
        ,onSelectedDatepicker: function(selectedDate) {
            console.log('onSelectedDatepicker : ' + selectedDate);
        }
        ,onSelectedGlobalDatepicker: function(selectedDate) {
            console.log('onSelectedGlobalDatepicker : ' + selectedDate);
        }
        ,onSelectedStndDatepicker: function(selectedDate) {
            console.log('onSelectedStndDatepicker : ' + selectedDate);
        }
        ,onSelectedBetweenDatepicker: function(selectedDate) {
            console.log('onSelectedBetweenDatepicker : ' + selectedDate.frDt);
            console.log('onSelectedBetweenDatepicker : ' + selectedDate.toDt);
        }
        ,onSelectedWeekDatepicker: function(selectedDate) {
            console.log('onSelectedStndDatepicker : ' + selectedDate);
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