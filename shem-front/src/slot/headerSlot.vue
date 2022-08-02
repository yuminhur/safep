<template>
    <slot name="header">
        <div class="top wrap1200">
            <router-link to="/home"><img :src="require('@/static/img/custom/logo.png')" class="logo"></router-link>
            <div class="right">
                <div class="user_info">
                    <img :src="require('@/static/img/custom/profile.png')" />
                    <span>{{getEmpNm}}</span>
                </div>
                <span>DK SHE에 오신걸 환영합니다!</span>
            </div>
        </div>
        <nav>
            <div class="wrap1200">
                <ul>
                    <li><a href="#">안전신문고</a></li>
                    <li><router-link to="/ses/srvy/srvyPrcs/JOB_STRS">직무스트레스 평가</router-link></li>
                    <li><router-link to="/ses/srvy/srvyGuide/WORK_CHAR">안전특성평가</router-link></li>
                </ul>
            </div>
        </nav>
    </slot>
</template>

<script>

import baseMixins from '@/views/mixins/baseMixins.vue'
import * as types from '@/store/mutation-types'
import { SessionUtil } from '@/utils/sessionUtil.js'
import store from '@/store'

export default {
    mixins: [baseMixins],
    data: function() {
        return {

        }
    },
    methods: {
        init: function() {
            let $this = this;
            $this.initData();
        },
        initData: function() {
            let $this = this;
        },

        resetData: function() {

        }
    },
    watch: {

    },
    computed: {
        getEmpNm: function() {
            console.log('getEmpNm');
            if ( this.WebUtil.isNull(SessionUtil.getUserInfo()) ) {
                return '';
            } else {
                return SessionUtil.getUserInfo().empNm;
            }
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
}

</script>
