<template>
    <div class="t1200 cont_s center">
        <ul class="main_menu">
            <li>
                <div>근로자 안전특성 평가</div>
                <div>{{srvyTerm.workChar}}</div>
                <img :src="require('@/static/img/custom/menu1.png')" class="logo"><br>
                <Button type="button" class="p-button-primary" @click="gotoLink('WORK_CHAR')">{{btnText.workChar}}</Button>
            </li>
            <li>
                <div>직무스트레스 평가</div>
                <div>{{srvyTerm.jobStrs}}</div>
                <img :src="require('@/static/img/custom/menu2.png')" class="logo"><br>
                <Button type="button" class="p-button-primary" @click="gotoLink('JOB_STRS')">{{btnText.jobStrs}}</Button>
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
    props: ['userId'],
    components: {
        Button
    },
    data: function() {
		return {
            params: {
                userId: '',
                linkYn: 'N'
            },
            srvyTerm: {
                workChar: '',
                jobStrs : '',
            },
            btnText: {
                workChar: '',
                jobStrs : '',
            }
        }
    },
    methods: {
        async init() {
            let $this = this;

            $this.params.userId = $this.$route.params.userId;
            if ( $this.WebUtil.isNotNull($this.params.userId) )
            {
                $this.params.linkYn = "Y";

                const params = _.cloneDeep($this.params);
                await ComUtil.login(params);
                
                await $this.getSrvyTerm('WORK_CHAR');
                await $this.getSrvyTerm('JOB_STRS');

                await $this.getLinkText('WORK_CHAR');
                await $this.getLinkText('JOB_STRS');
            }
            else{
                await $this.getSrvyTerm('WORK_CHAR');
                await $this.getSrvyTerm('JOB_STRS');

                await $this.getLinkText('WORK_CHAR');
                await $this.getLinkText('JOB_STRS');
            }
        },
        gotoLink(srvyDivCd) {
            
            const srvyInfo = ComUtil.getSrvyInfo(srvyDivCd);
            if ( !!srvyInfo ) {
                router.push({
                    name: 'ses/srvy/srvyGuide',
                    params: {
                        srvyDivCds: srvyDivCd
                    }
                });
            } else {
                if ( srvyDivCd === 'WORK_CHAR' ) {
                    router.push({name: 'ses/srvy/workCharEvlRsltSrch'});
                } else {
                    router.push({name: 'ses/srvy/jobStrsEvlRsltSrch'});
                }
            }
        },
        async getSrvyTerm(srvyDivCd) {
            
            let $this = this;
            const srvyInfo = ComUtil.getSrvyInfo(srvyDivCd);
            let termText = '';
            if ( !!srvyInfo ) {
                termText = '평가기간 : ' + this.formatDate(srvyInfo.srvyPerFr) + ' ~ ' + this.formatDate(srvyInfo.srvyPerTo);
            } else {
                termText = '평가 기간이 아닙니다';
            }

            if ( srvyDivCd === 'WORK_CHAR' ) {
                $this.srvyTerm.workChar = termText;
            } else {
                $this.srvyTerm.jobStrs  = termText;
            }
        },
        async getLinkText(srvyDivCd) {

            let $this = this;
            const srvyInfo = ComUtil.getSrvyInfo(srvyDivCd);
            let text = '';
            if ( !!srvyInfo ) {
                text = '평가시작';
            } else if ( ComUtil.getSrvyInfo(srvyDivCd, 'CPL') ) {
                text = '결과보기';
            } else {
                text = '결과보기';
            }

            if ( srvyDivCd === 'WORK_CHAR' ) {
                $this.btnText.workChar = text;
            } else {
                $this.btnText.jobStrs  = text;
            }
        }
    },

    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
