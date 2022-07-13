<template>
    <div class="subPageContainer backgroundGray">
        <div class="inputContainer paddingBottom35 marginTop35">
            <ul>
                <li>
                    <div class="input">
                        <div class="head">
                            <h1>비밀번호</h1>
                        </div>
                        <input class="textBox textBoxType2" type="password" v-model="params.guarPw" placeholder="비밀번호를 입력해주세요" />

                        <div v-if="!valid.guarPw" class="errorContainer">
                            <ul>
                                <li><p class="errorText">*</p></li>
                                <li>
                                    <p class="errorText">
                                        비밀번호가 입력되지 않았습니다
                                    </p>
                                </li>
                            </ul>
                        </div>
                    </div>
                </li>
                <li>
                    <div class="input">
                        <div class="head">
                            <h1>해지 사유</h1>
                        </div>
                        <select class="selectBox textBoxType2" v-model="params.relsResnCd">
                            <option value="">
                                해지 사유를 선택해주세요
                            </option>
                            <option v-for="item in code.relsResnCdList" :key="item.cdVal" :value="item.cdVal" :text="item.cdNm"></option>
                        </select>
                        <textarea v-if="params.relsResnCd=='90'" class="textBox textBoxType2 marginTop10" maxlength="100" placeholder="100자 이내로 해지사유를 작성해주시기 바랍니다."></textarea>

                        <div class="errorContainer">
                            <ul>
                                <li>
                                    <p v-if="!valid.relsResnCd" class="errorText">
                                        해지사유 유형을 선택해 주시기 바랍니다
                                    </p>
                                    <p v-if="!valid.relsResnCntn" class="errorText">
                                        기타 사유인 경우, 해지사유내용을 작성해 주시기 바랍니다
                                    </p>
                                </li>
                            </ul>
                        </div>
                    </div>
                </li>
            </ul>
        </div>

        <div class="list">
            <ul>
                <div class="buttonContainer marginTop35">
                    <div class="buttonType1" @click="relsMember">
                        해지하기
                    </div>
                </div>
            </ul>
        </div>
    </div>
</template>

<script>

import router from '@/router'

import { WebUtil } from '@/utils/webUtil.js'
import { SessionUtil } from '@/utils/sessionUtil.js'

import baseMixins from '@/views/common/mixins/baseMixins'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                guarPw: '',
                relsResnCd: '',
                relsResnCntn: '',
            },
            valid: {
                guarPw: true,
                relsResnCd: true,
                relsResnCntn: true,
            },
            code: {
                relsResnCdList: []
            }
        }
    },
    methods: {
        init: function() {
            console.log('init');
        },
        validation: function() {
            let $this = this;
            
            if ( WebUtil.isNull($this.params.guarPw) ) {
                $this.valid.guarPw = false;
            } else {
                $this.valid.guarPw = true;
            }

            if ( WebUtil.isNull($this.params.relsResnCd) ) {
                $this.valid.relsResnCd = false;
            } else {
                if ( $this.params.relsResnCd === '90' ) {
                    $this.valid.relsResnCd = true;

                    if ( WebUtil.isNull($this.params.relsResnCntn) ) {
                        $this.valid.relsResnCntn = false;
                    } else {
                        $this.valid.relsResnCntn = true;
                    }

                } else {
                    $this.valid.relsResnCd = true;
                }
            }
        },
        relsMember: function() {
            console.log('relsMember');
            let $this = this;

            if ( $this.validation() )
            {
                $this.confirm({
                    title: '화원가입을 탈퇴하시겠습니까?',
                    content: '동일 보호자의 휴대전호번호로 다시 가입해도 이전 기록은 복원되지 않습니다.',
                    callback: {
                        yes: function() {

                            const params = _.cloneDeep($this.params);
                            $this.doPost({
                                url: '/accnt/relsMember.ab',
                                param: params,
                                success: function(response) {
                                    if ( response.rtnData.rtnCd == '00' ) 
                                    {
                                        SessionUtil.clearToken();
                                        SessionUtil.clearUserInfo();
                                        router.push({name: 'home'});
                                    }
                                },
                                error: function(msg) {
                                    $this.alert(msg);
                                }
                            });
                        }
                    }
                });
            }
        },
    },
    updated: function () {
    
    },
    computed: {
    },
    watch: {
        
    },
    beforeMount: function() {
        let $this = this;
        $this.getCmonCdList('RELS_RESN_CD', $this.code.relsResnCdList);
    },
    mounted: function() {
        let $this = this;
        $this.setMainMenu();
        $this.hideChildren();
        $this.init();
    }   
}

</script>

