<template>
    <div>
        <div>
            <div>
                <!-- 사용자정보 -->
                <UserInfo></UserInfo>
            </div>
            <div>
                <!-- 제안장소 및 안전등급 -->
                <PrpsClas v-model="params.prpsClas"></PrpsClas>
            </div>
            <div>
                <!-- 제목 및 내용 -->
                <PrpsCntn></PrpsCntn>
            </div>
            <div>
                <!-- 담당자 및 날짜정보 -->
                <ChrgInfo></ChrgInfo>
            </div>
            <div>
                <!-- 개선전 -->
                <ChngBefr></ChngBefr>
            </div>
            <div>
                <!-- 개선후 -->
                <ChngAftr></ChngAftr>
            </div>
            <div>
                <!-- 첨부파일 -->
                <AtchFile></AtchFile>
            </div>
            <div>
                <Button class="authority_btn p-button-sm" @click="openPopup('aprvHist')" label="승인이력"/>
                <Button class="authority_btn p-button-sm" @click="openPopup('prcsHist')" label="진행상태이력"/>
                <Button class="authority_btn p-button-sm" @click="openPopup('grdeHist')" label="안전등급이력"/>
                <Button class="authority_btn p-button-sm" @click="openPopup('altnHist')" label="담당자배정이력"/>
                <Button class="authority_btn p-button-sm" label="저장"/>
            </div>
        </div>

        <!-- 팝업 -->
        <div>
            <div v-show="popup.aprvHist">
                <!-- 승인이력[팝업] -->
                <AprvHist ref="aprvHist"></AprvHist>
            </div>
            <div v-show="popup.prcsHist">
                <!-- 진행상태이력[팝업] -->
                <PrcsHist ref="prcsHist"></PrcsHist>
            </div>
            <div v-show="popup.grdeHist">
                <!-- 안전등급이력[팝업] -->
                <GrdeHist ref="grdeHist"></GrdeHist>
            </div>
            <div v-show="popup.altnHist">
                <!-- 담당자배정이력[팝업] -->
                <AltnHist ref="altnHist"></AltnHist>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

import UserInfo from '@/views/sps/prps/components/userInfo.vue'    // 사용자 정보
import PrpsClas from '@/views/sps/prps/components/prpsClas.vue'    // 제안장소 및 안전등급
import PrpsCntn from '@/views/sps/prps/components/prpsCntn.vue'    // 제목 및 내용
import ChrgInfo from '@/views/sps/prps/components/chrgInfo.vue'    // 담당자 및 날짜정보
import ChngBefr from '@/views/sps/prps/components/chngBefr.vue'    // 개선전
import ChngAftr from '@/views/sps/prps/components/chngAftr.vue'    // 개선후
import AtchFile from '@/views/sps/prps/components/atchFile.vue'    // 첨부파일
import AprvHist from '@/views/sps/prps/components/aprvHist.vue'    // 승인이력[팝업]
import PrcsHist from '@/views/sps/prps/components/prcsHist.vue'    // 진행상태이력[팝업]
import GrdeHist from '@/views/sps/prps/components/grdeHist.vue'    // 안전등급이력[팝업]
import AltnHist from '@/views/sps/prps/components/altnHist.vue'    // 담당자배정이력[팝업]

import Button        from 'primevue/button'

export default {
    mixins: [baseMixins],
    components: {
        UserInfo, PrpsClas, PrpsCntn, ChrgInfo, ChngBefr, ChngAftr, AtchFile, AprvHist, PrcsHist, GrdeHist, AltnHist,
        Button
    },
    data: function() {
		return {
            params: {
                prpsNo: '',
                prpsPrcsStatCd: '00',

                prpsClas : {
                    신고유형 : '',
                    장소: '',
                    세부장소: '',
                    본인개선여부: '',
                }
            },
            panel: {
                visible: {
                    userInfo : true,
                    prpsClas : true,
                    prpsCntn : true,
                    chrgInfo : true,
                    chngBefr : true,
                    chngAftr : true,
                    atchFile : true,
                },
                disable: {
                    userInfo : true,
                    prpsClas : true,
                    prpsCntn : true,
                    chrgInfo : true,
                    chngBefr : true,
                    chngAftr : true,
                    atchFile : true,
                }                
            },
            popup: {
                aprvHist : false,
                prcsHist : false,
                grdeHist : false,
                altnHist : false
            }
        }
    },
    methods: {
        init() {
            this.initData();
        },
        initData() {
            let $this = this;
            const params = WebUtil.getStorageData("PRPS_REG");
            if ( !!params ) {
                $this.params.prpsNo         = params.prpsNo;
                $this.params.prpsPrcsStatCd = params.prpsPrcsStatCd;
                WebUtil.removeStorageData("PRPS_REG");
            }
        },
        controlVisiblePanel() {
            let $this = this;
            switch( $this.params.prpsPrcsStatCd )
            {
                case '010' : $this.prcsStat010();   break;  // 임시저장
                case '020' : $this.prcsStat020();   break;  // 접수등록
                case '030' : $this.prcsStat030();   break;  // 배정진행
                case '040' : $this.prcsStat040();   break;  // 배정완료
                case '050' : $this.prcsStat050();   break;  // 개선계획작성중
                case '060' : $this.prcsStat060();   break;  // 개선계획등록완료
                case '070' : $this.prcsStat070();   break;  // 개선완료등록
                case '080' : $this.prcsStat080();   break;  // 개선완료확인중
                case '090' : $this.prcsStat090();   break;  // 개선완료
                case '900' : $this.prcsStat900();   break;  // DROP
            }
        },
        prcsStat010() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.chngBefr = true;
            this.panel.visible.chngAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat020() {

        },
        prcsStat030() {

        },
        prcsStat040() {

        },
        prcsStat050() {

        },
        prcsStat060() {

        },
        prcsStat070() {

        },
        prcsStat080() {

        },
        prcsStat090() {

        },
        prcsStat900() {

        },
        openPopup(div) {
            let $this = this;
            if ( div === 'aprvHist' ) {
                $this.$refs.aprvHist.setParam($this.params.prpsNo);
            } else if ( div === 'prcsHist' ) {
                $this.$refs.prcsHist.setParam($this.params.prpsNo);
            } else if ( div === 'grdeHist' ) {
                $this.$refs.grdeHist.setParam($this.params.prpsNo);
            } else if ( div === 'altnHist' ) {
                $this.$refs.altnHist.setParam($this.params.prpsNo);
            }

            $this.popup[div] = true;
        },
        closePopup(div) {
            this.popup[div] = false;
        }
    },
    updated: function () {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
