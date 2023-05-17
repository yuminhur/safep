<template>
    <div style="width:100%; height:40px;">
        <div style="float:left">
            <datepicker :stnd-dt="strtDt" ref="picker" @on-selected="onSelectedStrtDatepicker"></datepicker>
        </div>
        <div style="float:left; padding-left:10px; padding-right: 10px;" >
            <span> ~ </span>
        </div>
        <div style="float:left">
            <datepicker :stnd-dt="endDt" ref="picker" @on-selected="onSelectedEndDatepicker"></datepicker>
        </div>
    </div>
</template>
<script>

import { WebUtil } from '@/utils/webUtil.js'
import { DateUtil } from '@/utils/dateUtil.js'

import Datepicker from '@/components/datepicker/datepicker.vue'

export default {
    name: 'between-datepicker',
    props: {
        frDt: {
            type: String,
            require: false
        },
        toDt: {
            type: String,
            require: false
        }
    },
    data() {
        return {
            strtDt: '',
            endDt: ''
        }
    },
    components: {
        'datepicker' : Datepicker,
        DateUtil
    },
    methods: {
        init: function() {
            let $this = this;
        }
        
        ,onSelectedStrtDatepicker: function(selectedDate) {
            let $this = this;
            if ( DateUtil.isValidTerm(selectedDate, $this.endDt) ) {
                console.log($this.strtDt + '/' + $this.endDt + '/' + selectedDate);
                $this.strtDt = selectedDate;
                const params = {
                    frDt : selectedDate,
                    toDt : $this.endDt
                };
                
                this.$emit('onSelected', params);
            } else {
                this.$refs.picker.setDate($this.strtDt);
                WebUtil.alert('시작일자는 종료일자보다 미래이면 안됩니다.');
            }
        }

        ,onSelectedEndDatepicker: function(selectedDate) {
            let $this = this;
            if ( DateUtil.isValidTerm($this.strtDt, selectedDate) ) {
                console.log($this.strtDt + '/' + $this.endDt + '/' + selectedDate);
                $this.endDt = selectedDate;
                const params = {
                    frDt : $this.strtDt,
                    toDt : selectedDate
                };
                
                this.$emit('onSelected', params);
            } else {
                this.$refs.picker.setDate($this.endDt);
                WebUtil.alert('종료일자는 시작일자보다 과거이면 안됩니다.');
            }
        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
        frDt: function(newVal) {
            this.strtDt = newVal;
        },
        toDt: function(newVal) {
            this.endDt = newVal;
        }
    },
    mounted: function() {
        let $this = this;
    }
}
</script>