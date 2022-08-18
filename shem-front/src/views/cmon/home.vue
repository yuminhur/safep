<template>
    <div class="w1200 cont_s center">
        <ul class="main_menu">
            <li>
                <img :src="require('@/static/img/custom/menu1.png')" class="logo"><br>
               <router-link to="/ses/srvy/srvyGuide/WORK_CHAR">
                    <Button type="button" label="시작하기" class="p-button-primary"></Button>
               </router-link>
            </li>
            <li>
                <img :src="require('@/static/img/custom/menu2.png')" class="logo"><br>
                <router-link to="/ses/srvy/srvyGuide/JOB_STRS">
                    <Button type="button" label="시작하기" class="p-button-primary"></Button>
                </router-link>
            </li>
            <li>
                <img :src="require('@/static/img/custom/menu3.png')" class="logo"><br>
                <!-- <router-link to="/pub/srvyGuide"> -->
                    <Button type="button" label="바로가기" class="p-button-primary" v-on:click="alert('현재 개발 중인 페이지입니다')"></Button>
                <!-- </router-link> -->
            </li>
        </ul>
    </div>
    
    <div v-cloak style="position:absolute;top:200px;;left:30px;;">
        <div>
            <ul>
                <li>
                    <router-link to="/ses/rprt/workCharEvlRprt" class="navi_home">안전특성 평가 리포트</router-link>
                </li>
                <li>
                    <router-link to="/ses/rprt/jobStrsEvlRprt" class="navi_home">직무스트레스 리포트</router-link>
                </li>
                <li>
                    <router-link to="/ses/srvy/workCharEvlRsltSrch" class="navi_home">결과조회</router-link>
                </li>
                <li>
                    <router-link to="/sample/main" class="navi_home">샘플메인</router-link>
                </li>
                <li>
                    <router-link to="/pub/main" class="navi_home">퍼블메인</router-link>
                </li>
            </ul>
        </div>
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
                ComUtil.clearSession();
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
