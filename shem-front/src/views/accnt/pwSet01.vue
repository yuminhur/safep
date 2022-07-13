<template>
    <div class="subPageContainer paddingTop35">
        <div class="list paddingBottom0">
            <ul>
                <div class="headType4">
                    <h1>비밀번호 설정</h1>
                    <p>전화번호를 인증해주세요</p>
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
                        <div class="findFoodBox">
                            <div class="button" @click="reqCertNo">
                                <h1>인증요청</h1>
                            </div>
                            <input class="textBox" type="text" placeholder="전화번호를 입력해주세요" v-model="params.guarTelNo" readonly/>
                        </div>
                    </div>

                    <div class="errorContainer">
                        <ul>
                            <li>
                                <p class="errorText errorTextBlue">
                                    {{residueTime}}
                                </p>
                            </li>
                        </ul>
                    </div>
                </li>
                
                <li>
                    <div class="input">
                        <div class="head">
                            <h1>인증번호</h1>
                        </div>
                        <input class="textBox" type="text" :disabled="!params.reqYn" v-model="params.certNo" placeholder="인증번호를 입력하세요"/>
                    </div>
                </li>
            </ul>
        </div>
        
        <div class="list">
            <ul>
                <div class="infoText">
                    <p>
                        수신한 인증번호를 입력해 주시기 바랍니다
                    </p>
                </div>

                <div class="buttonContainer marginTop35">
                    <div class="buttonType1" :disabled="!params.reqYn" @click="authCertNo" >다음</div>
                </div>
            </ul>
        </div>

    </div>
</template>

<script>

import router from '@/router'

import { WebUtil } from '@/utils/webUtil.js'
import { ComUtil } from '@/utils/commonUtil.js'

import baseMixins from '@/views/common/mixins/baseMixins.vue'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                guarTelNo: '',
                certNo: '',
                expireTime: 0,
                reqYn: false
            }
        }
    },
    methods: {
        init: function() {

            this.params.guarTelNo = ComUtil.getTelNo();
        },
        reqCertNo: function() {

            let $this = this;
            if ( WebUtil.isNotNull($this.params.guarTelNo) ) {
                const params = _.cloneDeep($this.params);

                $this.doPost({
                    url: '/accnt/reqCertNo.ab',
                    param: params,
                    success: function(response) {
                        $this.params.reqYn = true;
                        $this.startTimer();
                    },
                    error: function(msg) {
                        $this.alert(msg);
                    }
                });
            }
        },
        authCertNo: function() {
            let $this = this;

            const params = _.cloneDeep($this.params);

            $this.doPost({
				url: '/accnt/authCertNo.ab',
                param: params,
                success: function(response) {
                    if ( response.rtnData.authYn === 'Y' ) {
                        $this.stopTime();
                        router.push({name: 'pwSet02'});
                    } else {
                        $this.alert("전송된 인증번호와 다릅니다.");
                    }
                },
                error: function(msg) {
                    $this.alert(msg);
                }
			});
        },
        startTimer: function() {
            let $this = this;
            
            $this.params.expireTime = 180;

            const interval = setInterval(function() {
                if ( $this.params.expireTime > 0 && $this.params.reqYn ) {
                    $this.params.expireTime = $this.params.expireTime - 1;
                } else { 
                    clearInterval(interval);
                }
            }, 1000);
        },
        stopTime: function() {
            this.params.reqYn = false;
        }
    },
    updated: function () {
    
    },
    computed: {
        residueTime: function() {
            let time = '';
            if ( this.params.reqYn ) {
                if ( this.params.expireTime > 0 ) {
                    let min = Math.trunc(this.params.expireTime / 60);
                    let sec = WebUtil.pad(this.params.expireTime % 60, 2);
                    time = min + '분 ' + sec + '초';
                } else {
                    time = '제한시간이 지났습니다. 다시 요청하시기 바랍니다.';
                }
            }

            return time;
        }
    },
    watch: {
        
    },
    mounted: function() {
        let $this = this;
        $this.hideChildren();
        $this.init();
    }   
}

</script>

