<template>
    <div class="w1200 cont_s center">
        <ul class="main_menu">
            <li>
                <div>근로자 안전특성 평가</div>
                <div>평가기간 : 2022.10.01 - 10.31</div>
                <img :src="require('@/static/img/custom/menu1.png')" class="logo"><br>
               <router-link to="/ses/srvy/srvyGuide/WORK_CHAR">
                    <Button type="button" label="시작하기" class="p-button-primary"></Button>
               </router-link>
            </li>
            <li>
                <div>직무스트레스 평가</div>
                <div>평가기간 : 2022.10.01 - 10.31</div>
                <img :src="require('@/static/img/custom/menu2.png')" class="logo"><br>
                <router-link to="/ses/srvy/srvyGuide/JOB_STRS">
                    <Button type="button" label="시작하기" class="p-button-primary"></Button>
                </router-link>
            </li>
            <!--
            <li>
                <img :src="require('@/static/img/custom/menu3.png')" class="logo"><br>
                <router-link to="/pub/srvyGuide">
                    <Button type="button" label="바로가기" class="p-button-primary" v-on:click="alert('현재 개발 중인 페이지입니다')"></Button>
                 </router-link> 
            </li>
            -->
        </ul>
    </div>
</template>

<script>
import { ComUtil } from '@/utils/commonUtil.js'
import baseMixins from '@/views/mixins/baseMixins.vue'
import router from '@/router'
import Button from 'primevue/button'

export default {
    mixins: [baseMixins],
    props: ['userId', 'userPw'],
    components: {
        Button
    },
    data: function() {
		return {
            params: {
                userId: '',
                userPw: '',
                linkYn: 'N'
            }
        }
    },
    methods: {
        init: function() {
            let $this = this;

            $this.params.userId = $this.$route.params.userId;
            $this.params.userPw = $this.$route.params.userPw;
            
            if ( $this.WebUtil.isNotNull($this.params.userId) )
            {
                $this.params.linkYn = "Y";

                const params = _.cloneDeep($this.params);
                ComUtil.login(params);
                router.replace({name: 'home'});
            }
        },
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
