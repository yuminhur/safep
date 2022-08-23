<template>
    <div class="w1200 center cont_s">
        <div class="survey_end login_wrap">
            <div class="login_tit">
                <b>DK SHE</b><br>
                <span>Safety, Health, Enviroment</span>
            </div>
            <div class="id"><input type="text" class="textBox" v-model="params.userId" placeholder="아이디" @keyup.enter="login"/></div>
            <div class="pw"><input type="password" class="textBox" v-model="params.userPw" placeholder="비밀번호" @keyup.enter="login"/></div>
            <div class="login_btn" @click="login">로그인</div>
        </div>
    </div>
</template>
<script>

import { ComUtil } from '@/utils/commonUtil.js'
import { WebUtil } from '@/utils/webUtil.js'

import baseMixins from '@/views/mixins/baseMixins.vue'
import 'primeicons/primeicons.css';

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                userId: '',
                userPw: '',
            }
        }
    },
    methods: {
        init: function() {
            let $this = this;
            $this.initData();
        },
        initData: function() {
            let $this = this;
            ComUtil.clearSession();
            // $this.params.userId = 'jaehyun.kim.ptn';
            // $this.params.userPw = '1234';
            
            $this.params.userId = '';
            $this.params.userPw = '';
        },
        login: function() {
            
            let $this = this;
            
            const params = _.cloneDeep($this.params);
            
            if ( WebUtil.isNotNull($this.params.userId) )
            {
                ComUtil.login(params);
                /*
                $this.doPost('/shem/login.sm', params).then(function(response) {
                    
                    if ( response.data.rtnCd == '00' ) {
                        SessionUtil.setUserInfo(response.data.rtnData.userInfo);
                        SessionUtil.setMenuAuthList(response.data.rtnData.menuAuthList);
                        SessionUtil.setSrvyTrgtList(response.data.rtnData.srvyTrgtList);
                        $this.$store.commit(types.ROLE_CD, response.data.rtnData.userInfo.roleCd);
                        $this.$store.commit(types.USER_NM, response.data.rtnData.userInfo.empNm);
                        console.log(SessionUtil.getUserInfo());
                        console.log(SessionUtil.getMenuAuthList());
                        console.log(SessionUtil.getSrvyTrgtList());
                        router.replace({name: 'home'});
                    } else {
                        $this.alert(response.data.rtnMsg);
                    }
                }, function(error) {
                    if ( !!error.response.data.rtnMsg ) {
                        $this.alert(error.response.data.rtnMsg);
                    }
                });
                */
            }      
        },
    },
    mounted: function() {
        this.init();
    }   
}
</script>