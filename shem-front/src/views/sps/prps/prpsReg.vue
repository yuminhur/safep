<template>
    <div>
        <div>
            <div>
                <!-- 사용자정보 -->
                <UserInfo v-model:prpsInfo="prpsInfo"></UserInfo>
            </div>
            <div>
                <!-- 제안장소 및 안전등급 -->
                <PrpsClas 
                    :prps-params="params"
                    v-model:prpsInfo="prpsInfo"></PrpsClas>
            </div>
            <div>
                <!-- 제목 및 내용 -->
                <PrpsCntn
                    v-model:prpsInfo="prpsInfo"
                    v-model:prpsCntnFileList="prpsCntnFileList"></PrpsCntn>
            </div>
            <div>
                <!-- 담당자 및 날짜정보 -->
                <ChrgInfo
                    v-model:prpsInfo="prpsInfo"></ChrgInfo>
            </div>
            <div>
                <!-- 개선전 -->
                <ImprBefr
                    v-model:prpsInfo="prpsInfo"
                    v-model:imprBefrFileList="imprBefrFileList"></ImprBefr>
            </div>
            <div>
                <!-- 개선후 -->
                <ImprAftr
                    v-model:prpsInfo="prpsInfo"
                    v-model:imprAftrFileList="imprAftrFileList"></ImprAftr>
            </div>
            <div>
                <!-- 첨부파일 -->
                <AtchFile v-model="atchFileList"></AtchFile>
            </div>
            <div v-if="panel.visible.btnArea">
                <Button class="authority_btn p-button-sm" @click="openPopup('aprvHist')" label="승인이력"/>
                <Button class="authority_btn p-button-sm" @click="openPopup('prcsHist')" label="진행상태이력"/>
                <Button class="authority_btn p-button-sm" @click="openPopup('grdeHist')" label="안전등급이력"/>
                <Button class="authority_btn p-button-sm" @click="openPopup('altnHist')" label="담당자배정이력"/>
                <Button class="authority_btn p-button-sm" @click="savePrpsInfo('010')"   label="임시저장"/>
                <Button class="authority_btn p-button-sm" @click="savePrpsInfo('020')"   label="저장"/>
                <Button class="authority_btn p-button-sm" @click="deletePrpsInfo"        label="삭제"/>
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
import { SessionUtil } from '@/utils/sessionUtil.js'

import UserInfo from '@/views/sps/prps/components/userInfo.vue'    // 사용자 정보
import PrpsClas from '@/views/sps/prps/components/prpsClas.vue'    // 제안장소 및 안전등급
import PrpsCntn from '@/views/sps/prps/components/prpsCntn.vue'    // 제목 및 내용
import ChrgInfo from '@/views/sps/prps/components/chrgInfo.vue'    // 담당자 및 날짜정보
import ImprBefr from '@/views/sps/prps/components/imprBefr.vue'    // 개선전
import ImprAftr from '@/views/sps/prps/components/imprAftr.vue'    // 개선후
import AtchFile from '@/views/sps/prps/components/atchFile.vue'    // 첨부파일
import AprvHist from '@/views/sps/prps/components/aprvHist.vue'    // 승인이력[팝업]
import PrcsHist from '@/views/sps/prps/components/prcsHist.vue'    // 진행상태이력[팝업]
import GrdeHist from '@/views/sps/prps/components/grdeHist.vue'    // 안전등급이력[팝업]
import AltnHist from '@/views/sps/prps/components/altnHist.vue'    // 담당자배정이력[팝업]

import Button from 'primevue/button'

export default {
    mixins: [baseMixins],
    components: {
        UserInfo, PrpsClas, PrpsCntn, ChrgInfo, ImprBefr, ImprAftr, AtchFile, AprvHist, PrcsHist, GrdeHist, AltnHist,
        Button
    },
    data: function() {
		return {
            params: {
                prpsNo: '',
                prpsPrcsStatCd: '00',
            },
            prpsInfo: {
                prpsNo: '',
                prpsPrcsStatCd: '010',
                prprDvsnOrgId: '',
                prprDvsnOrgNm: '',
                prprMailAddr: '',
                prprUserId: '',
                prprUserNm: '',
                prprTypeCd: '',
                safeGradCd: '',
                workAreaCd: '',
                detlPlac: '',
                myImprYn: '',
                prpsCntn: '',
                imprPlan: '',
                imprBefrCntn: '',
                imprAftrCntn: '',
                prpsRegDt: '',
                epctCplDt: '',
                realCplDt: '',

                chrgOrgId: '',
                chrgOrgNm: '',
                chrgUserId: '',
                chrgUserNm: '',
                altnDt: '',
            },
            prpsCntnFileList: [],
            imprBefrFileList: [],
            imprAftrFileList: [],
            atchFileList: [],
            panel: {
                visible: {
                    userInfo : true,
                    prpsClas : true,
                    prpsCntn : true,
                    chrgInfo : true,
                    imprBefr : true,
                    imprAftr : true,
                    atchFile : true,
                    btnArea  : true,
                },
                disable: {
                    userInfo : true,
                    prpsClas : true,
                    prpsCntn : true,
                    chrgInfo : true,
                    imprBefr : true,
                    imprAftr : true,
                    atchFile : true,
                    btnArea  : true,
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
            console.log('initData');
            let $this = this;
            const params = WebUtil.getStorageData("PRPS_REG");
            if ( !!params ) {
                $this.params.prpsNo         = params.prpsNo;
                $this.params.prpsPrcsStatCd = params.prpsPrcsStatCd;
                WebUtil.removeStorageData("PRPS_REG");
                $this.searchPrpsInfo();
            } else {
                $this.prpsInfo.prprDvsnOrgId = SessionUtil.getUserInfo().orgId;
                $this.prpsInfo.prprDvsnOrgNm = SessionUtil.getUserInfo().orgNm;
                $this.prpsInfo.prprMailAddr  = SessionUtil.getUserInfo().email;
                $this.prpsInfo.prprUserId    = SessionUtil.getUserInfo().userId;
                $this.prpsInfo.prprUserNm    = SessionUtil.getUserInfo().empNm;
            }
        },
        searchPrpsInfo() {

            let $this = this;
            const params = _.cloneDeep($this.params);

            $this.doPost('/sps/prsp/prpsReg/searchPrpsInfo.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' )
                {
                    $this.prpsInfo         = response.data.prpsInfo;

                    $this.prpsCntnFileList = response.data.prpsCntnFileList;
                    $this.imprBefrFileList = response.data.imprBefrFileList;
                    $this.imprAftrFileList = response.data.imprAftrFileList;
                    $this.atchFileList     = response.data.atchFileList;
                }
                else {
                    $this.alert(response.data.rtnMsg);   
                }
            },
            function(error) {
                $this.alert(error.response.data.rtnMsg);
            });
        },
        savePrpsInfo(prpsPrcsStatCd) {

            let $this = this;

            // validation



            $this.prpsInfo.prpsPrcsStatCd = prpsPrcsStatCd;

            let params = _.cloneDeep($this.prpsInfo);
            params.prpsCntnFileList = $this.prpsCntnFileList;
            params.imprBefrFileList = $this.imprBefrFileList;
            params.imprAftrFileList = $this.imprAftrFileList;
            params.atchFileList     = $this.atchFileList;

            $this.doPost('/sps/prsp/prpsReg/savePrpsInfo.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' ) {
                    $this.alert("저장되었습니다.");
                } else {
                    $this.alert(response.data.rtnMsg);   
                }
            },
            function(error) {
                $this.alert(error.response.data.rtnMsg);
            });
        },
        deletePrpsInfo() {

            let $this = this;

            if ( $this.params.prpsPrcsStatCd !== '010' && $this.params.prpsPrcsStatCd !== '020' ) {
                $this.alert('해당 제안은 삭제할 수 없습니다.');
                return false;
            }

            const params = _.cloneDeep($this.params);

            $this.doPost('/sps/prsp/prpsReg/deletePrpsInfo.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' ) {
                    $this.alert("삭제되었습니다.");
                } else {
                    $this.alert(response.data.rtnMsg);   
                }
            },
            function(error) {
                $this.alert(error.response.data.rtnMsg);
            });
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

            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;

            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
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
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat020() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat030() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat040() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat050() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat060() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat070() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat080() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat090() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat900() {
            this.panel.visible.userInfo = true;
            this.panel.visible.prpsClas = true;
            this.panel.visible.prpsCntn = true;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
            this.panel.visible.atchFile = true;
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
    watch: {
        'params.prpsNo'(nv, ov) {
            console.log(nv, ov);
        },
        'prpsInfo.prprMailAddr'(nv, ov) {
            console.log(nv, ov);
        },
        'prpsInfo.prpsClas.myImprYn'(nv, ov) {
            console.log(nv, ov);
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
