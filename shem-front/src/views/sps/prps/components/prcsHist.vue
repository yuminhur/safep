<template>
    <div class="popup_wrap">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="closePopup"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div>
                <h1>진행상태변경이력</h1>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            
        }
    },
    methods: {
        init: function() {

        },
        setParam(prpsNo) {
            console.log(prpsNo);
        },
        closePopup() {
            this.$parent.closePopup('prcsHist');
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
