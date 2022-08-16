<template> 
    <div class="w1800 cont center">
        <div class="tit_a">근로자 안전특성 평가 리포트</div>
        <br><br>
        <div class="border_box_n">
             <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">평가명</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="직무스트레스 평가" />
                </li>
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="value1" placeholder="S1CCL" />
                    <a class="tree_btn" v-on:click="showYn= true">검색</a>
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="value1" placeholder="김동국" />
                </li>
                <li>
                    <span class="dot_text">사번</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="value1" placeholder="00000000" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="border_box">
            
        </div>
    </div>
    <!--검색 트리-->
    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_s center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">소속 선택</div>
            <div class="tree_wrap">
                <Tree 
                    :value="nodes" 
                    selectionMode="checkbox"
                    v-model:selectionKeys="selectedKeys3"
                    @nodeSelect="onNodeSelect"
                    @nodeUnselect="onNodeUnselect">
                </Tree>
            </div>
            <a class="btn_next_sm">선택</a>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
// import { WebUtil } from '@/utils/webUtil.js'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            
        }
    },
    methods: {
        init: function() {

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
