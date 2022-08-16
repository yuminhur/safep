<template>
    <div v-cloak>
        <div>
            <h3>메인화면</h3>
        </div>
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

export default {
    mixins: [baseMixins],
    props: ['userId', 'userPw'],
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
