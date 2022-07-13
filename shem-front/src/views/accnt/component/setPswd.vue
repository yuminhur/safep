<template>
    <li>
        <div class="input">
            <div class="head">
                <h1>비밀번호</h1>
            </div>
            <input class="textBox" placeholder="비밀번호를 입력하세요" type="password" v-model="params.guarPw" maxlength="20" />
        </div>
    </li>
    <!-- //li -->
    <!-- li -->
    <li>
        <div class="input">
            <div class="head">
                <h1>비밀번호 확인</h1>
            </div>
            <input class="textBox" placeholder="비밀번호를 한번 더 입력하세요" type="password" v-model="params.guarPwRe" maxlength="20" />
        </div>
        <!-- 에러 -->
        <div class="errorContainer" v-if="!valid.guarPw">
            <ul>
                <li>
                    <p class="errorText">*</p>
                </li>
                <li v-if="valid.guarPwDiv==='EMPTY'">
                    <p class="errorText">비밀번호가 입력되지 않았습니다.</p>
                </li>
                <li v-if="valid.guarPwDiv==='DIFF'">
                    <p class="errorText">비밀번호 확인과 비밀번호가 다릅니다.</p>
                </li>
                <li v-if="valid.guarPwDiv==='MORE'">
                    <p class="errorText">비밀번호는 4자리 이상 입력해야 합니다.</p>
                </li>
            </ul>
        </div>
        <!-- //에러 -->
    </li>
</template>

<script>

import baseMixins from '@/views/common/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                guarPw: '',
                guarPwRe: '',
            },
            valid: {
                guarPw: true,
                guarPwDiv: '',
            }
        }
    },
    methods: {
        init: function() {
            let $this = this;
        },
        validation: function() {

            if ( WebUtil.isNull(this.params.guarPw) ) {
                this.valid.guarPw = false;
                this.valid.guarPwDiv = 'EMPTY';
            } else {
                if ( WebUtil.isNull(this.params.guarPwRe) ) {
                    this.valid.guarPw = false;
                    this.valid.guarPwDiv = 'EMPTY';
                } else {
                    if ( this.params.guarPw.length < 4 ) {
                        this.valid.guarPw = false;
                        this.valid.guarPwDiv = 'MORE';
                    } else if ( this.params.guarPw !== this.params.guarPwRe ) {
                        this.valid.guarPw = false;
                        this.valid.guarPwDiv = 'DIFF';
                    } else {
                        this.valid.guarPw = true;
                        this.valid.guarPwDiv = '';
                    }
                }
            }

            return this.valid.guarPw;
        },
        getPassword: function() {
            return this.params;
        }
    },
    updated: function () {
    
    },
    mounted: function() {
        let $this = this;
    }   
}

</script>
