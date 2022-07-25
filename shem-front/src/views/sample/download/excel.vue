<template>
    <div>
        <button @click="downExcel">엑셀다운로드</button>
    </div>
</template>

<script>
import baseMixins from '@/views/common/mixins/baseMixins.vue'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            
        }
    },
    methods: {
        init: function() {

        },
        downExcel: function() {
            this.doDownExcel('/ses/download/excel', null, '파일입니다.xls');
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
