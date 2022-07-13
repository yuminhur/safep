<template>
    <div class="subPageContainer paddingTop35">
        <div class="list paddingBottom0">
            <ul>
                <div class="headType4">
                    <h1>사용자 로그인</h1>
                    <p>전화번호와 비밀번호를 입력해주세요</p>
                </div>
            </ul>
        </div>

        <div class="inputContainer">
            <ul>
                <li>
                    <div class="input">
                        <div class="head">
                            <h1>전화번호</h1>
                        </div>
                        <input type="text" class="textBox" v-model="params.guarTelNo" placeholder="전화번호를 입력하세요" />
                    </div>
                </li>

                <li>
                    <div class="input">
                        <div class="head">
                            <h1>비밀번호</h1>
                        </div>
                        <input type="password" class="textBox" v-model="params.guarPw" placeholder="비밀번호를 입력하세요" />
                    </div>
                </li>

                <li>
                    <div class="input">
                        <div class="horizontalBox">
                            <ul>
                                <li>
                                    <div class="checkRadioBoxCircleType1">
                                        <input type="checkbox" id="autoLoginYn" v-model="params.autoLoginYn" true-value="Y" false-value="N" />
                                        <label for="autoLoginYn">
                                            <div class="circle">
                                                <div class="inside"></div>
                                            </div>
                                            <p>아이디 저장</p>
                                        </label>
                                    </div>
                                </li>
                            </ul>
                        </div>
                    </div>
                </li>
            </ul>
        </div>

        <div class="list">
            <ul>
                <li>
                    <div class="buttonContainer marginTop35">
                        <div class="buttonType1" @click="signIn">로그인</div>
                    </div>
                </li>
                <li>
                    <div class="buttonContainer marginTop35">
                        <a class="buttonType1" @click="gotoPwSet">비밀번호를 잊으셨나요?</a>
                    </div>
                </li>
                <li>
                    <div class="buttonContainer marginTop35">
                        <a class="buttonType1" @click="gotoSignup">회원가입</a>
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

import baseMixins from '@/views/common/mixins/baseMixins.vue'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                guarTelNo: '',
                guarPw: '',
                autoLoginYn: 'Y',
                fcmToknVal: ''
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
            $this.params.guarTelNo   = ComUtil.getTelNo();
            $this.params.fcmToknVal  = ComUtil.getFcmToknVal();
            // $this.params.autoLoginYn = ComUtil.getAutoLoginYn();
            $this.params.autoLoginYn = WebUtil.nvl(SessionUtil.getAutoLoginYn(), 'N');

            $this.params.guarTelNo = '01055010542';
            $this.params.guarPw = '1234';
        },
        signIn: function() {
            
            let $this = this;
            
            const params = _.cloneDeep($this.params);

            if ( WebUtil.isNotNull($this.params.guarTelNo) )
            {
                $this.doPost({
                    url: '/accnt/signIn.ab',
                    param: params,
                    success: function(response) {
                        if ( response.rtnCd == 'ECOM007' ) {
                            $this.alert(response.rtnMsg);
                        } else {

                            // ComUtil.setAutoLoginYn($this.params.autoLoginYn);
                            // console.log(response.rtnData.jwtToken);
                            // console.log(JSON.stringify(response.rtnData.userInfo));
                            // console.log(JSON.stringify(response.rtnData.children));
                            // 쿠키에 로그인 사용자 정보 세팅 store에도 넣는다.
                            SessionUtil.setAutoLoginYn($this.params.autoLoginYn);
                            SessionUtil.setToken(response.rtnData.jwtToken);
                            SessionUtil.setUserInfo(response.rtnData.userInfo);
                            SessionUtil.setChildren(response.rtnData.children);


                            console.log('token : ' + SessionUtil.getToken());
                            console.log('userInfo : ' + JSON.stringify(SessionUtil.getUserInfo()));
                            console.log('children : ' + JSON.stringify(SessionUtil.getChildren()));

                            $this.emitter.emit('onChangeChildren');

                            // 어디서 로그인을 하던지 로그인을 팝업형식으로 띄워서 로그인만 사라지게 하는 건가?
                            router.replace({name: 'home'});
                        }
                    },
                    error: function(msg) {
                        $this.alert(msg);
                    }
                });
            }            
        },
        gotoPwSet: function() {
            console.log('gotoPwSet');
            router.push({name: 'pwSet01'});
        },
        gotoSignup: function() {
            router.replace({name: 'guarTelCert'});
        }
    },
    mounted: function() {
        let $this = this;
        this.init();
    }   
}
</script>