<template>
    <input class='dt' readonly/>
</template>

<script>

import 'jquery-ui/ui/widgets/datepicker.js';

import 'jquery-ui/themes/base/base.css';
import 'jquery-ui/themes/base/theme.css';

import { DateUtil } from '@/utils/dateUtil.js'

export default {
    name: 'datepicker',
    props: {
        stndDt: {
            type: String,
            require: false
        }
    },
    data() {
        return {
            dt: ''
        }
    },
    components: {
        DateUtil
    },
    methods: {
        init: function() {
            let $this = this;
            $this.makeDatepicker();
        },
        makeDatepicker: function() {
            
            let $this = this;
            $this.dateObj = $($this.$el).datepicker({
                dateFormat: "yy/mm/dd",
                monthNames: ['1월', '2월', '3월', '4월', '5월', '6월', '7월', '8월', '9월', '10월', '11월', '12월'],
                monthNamesShort: ['1월', '2월', '3월', '4월', '5월', '6월', '7월', '8월', '9월', '10월', '11월', '12월'],
                dayNames: ['일', '월', '화', '수', '목', '금', '토'],
                dayNamesShort: ['일', '월', '화', '수', '목', '금', '토'],
                dayNamesMin: ['일', '월', '화', '수', '목', '금', '토'],
                changeMonth: true, // 월선택 select box 표시 (기본은 false)
                changeYear: true, // 년선택 selectbox 표시 (기본은 false)
                showMonthAfterYear: true, // 다음년도 월 보이기
                showOtherMonths: true, // 다른 월 달력에 보이기
                selectOtherMonths: true, // 다른 월 달력에 보이는거 클릭 가능하게 하기
                onSelect: function(selectedDate) {
                    $this.$emit('onSelected', selectedDate);
                }
            });

            $this.setDate(DateUtil.getCurrDate());
        }
        ,setDate: function(date) {
            $(this.$el).datepicker('setDate', date);
        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
        stndDt: function() {
            this.setDate(this.stndDt);
        }
    },
    beforeUnmount: function() {
        $(this.$el).datepicker('hide').datepicker('destroy')
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }
}
</script>

<style scoped>
.dt {
    width : 120px;
    text-align: center;
}
</style>