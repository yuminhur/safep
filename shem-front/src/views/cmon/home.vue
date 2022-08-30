<template>
    <div class="w1200 cont_s center">
        <ul class="main_menu">
            <li>
                <div>근로자 안전특성 평가</div>
                <div>{{getSrvyTerm('WORK_CHAR')}}</div>
                <img :src="require('@/static/img/custom/menu1.png')" class="logo"><br>
                <Button type="button" class="p-button-primary" @click="gotoLink('WORK_CHAR')">{{getLinkText('WORK_CHAR')}}</Button>
            </li>
            <li>
                <div>직무스트레스 평가</div>
                <div>{{getSrvyTerm('JOB_STRS')}}</div>
                <img :src="require('@/static/img/custom/menu2.png')" class="logo"><br>
                <Button type="button" class="p-button-primary" @click="gotoLink('JOB_STRS')">{{getLinkText('JOB_STRS')}}</Button>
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
import { SessionUtil } from '@/utils/sessionUtil.js'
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
        gotoLink(srvyDivCd) {
            const srvyInfo = _.find(SessionUtil.getSrvyTrgtList(), function(srvy) { return srvy.srvyDivCd ===  srvyDivCd });
            if ( srvyInfo ) {
                if ( srvyInfo.srvyPrcsStatCd === 'CPL' ) {
                    if ( srvyDivCd === 'WORK_CHAR' ) {
                        router.push({name: 'srvy/workCharEvlRsltSrch'});
                    } else {
                        router.push({name: 'srvy/jobStrsEvlRsltSrch'});
                    }
                } else {
                    router.push({
                        name: 'srvy/srvyGuide',
                        params: {
                            srvyDivCds: srvyDivCd
                        }
                    });
                }
            }
        },
        getSrvyTerm: function(srvyDivCd) {
            const srvyInfo = _.find(SessionUtil.getSrvyTrgtList(), function(srvy) { return srvy.srvyDivCd ===  srvyDivCd });
            if ( !!srvyInfo ) {
                return '평가기간 : ' + this.formatDate(srvyInfo.srvyPerFr) + ' ~ ' + this.formatDate(srvyInfo.srvyPerTo);
            } else {
                return '';
            }
        },
        getLinkText(srvyDivCd) {
            const srvyInfo = _.find(SessionUtil.getSrvyTrgtList(), function(srvy) { return srvy.srvyDivCd ===  srvyDivCd });
            if ( srvyInfo ) {
                if ( srvyInfo.srvyPrcsStatCd === 'CPL' ) {
                    return '결과보기';
                } else {
                    return '평가시작';
                }
            } else {
                return '준비중';
            }
        }
    },
    computed: {


    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
