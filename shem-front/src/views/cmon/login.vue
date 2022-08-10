<template>
    <div class="subPageContainer paddingTop35">
        <div class="list paddingBottom0">
            <ul>
                <div class="headType4">
                    <h1>사용자 로그인</h1>
                </div>
            </ul>
        </div>

        <div class="inputContainer">
            <ul>
                <li>
                    <div class="input">
                        <div class="head">
                            <h1>사용자ID</h1>
                        </div>
                        <input type="text" class="textBox" v-model="params.userId" placeholder="사용자ID를 입력하세요" />
                    </div>
                </li>

                <li>
                    <div class="input">
                        <div class="head">
                            <h1>비밀번호</h1>
                        </div>
                        <input type="password" class="textBox" v-model="params.userPw" placeholder="비밀번호를 입력하세요" />
                    </div>
                </li>
            </ul>
        </div>

        <div class="list">
            <ul>
                <li>
                    <div class="buttonContainer marginTop35">
                        <div class="buttonType1" @click="login">로그인</div>
                    </div>
                </li>
            </ul>
        </div>
    </div>

</template>
<script>

import router from '@/router'

import { SessionUtil } from '@/utils/sessionUtil.js'
import { ComUtil } from '@/utils/commonUtil.js'
import { WebUtil } from '@/utils/webUtil.js'

import * as types from '@/store/mutation-types'

import baseMixins from '@/views/mixins/baseMixins.vue'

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
            // $this.params.userId = 'iris.ncp1';
            // $this.params.userPw = 'initpw1!';

            // $this.params.userId = 'seungpil.ko';
            // $this.params.userPw = 'Ho3051!!';
            
            $this.params.userId = '';
            $this.params.userPw = '';
        },
        login: function() {
            
            let $this = this;
            
            const params = _.cloneDeep($this.params);
            
            if ( WebUtil.isNotNull($this.params.userId) )
            {
                $this.doPost('/shem/login.sm', params).then(function(response) {
                    
                    if ( response.data.rtnCd == '00' ) {
                        SessionUtil.setUserInfo(response.data.rtnData.userInfo);
                        SessionUtil.setMenuAuthList(response.data.rtnData.menuAuthList);
                        SessionUtil.setSrvyTrgtList(response.data.rtnData.srvyTrgtList);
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
            }      
        },
    },
    mounted: function() {
        this.init();
    }   
}
</script>