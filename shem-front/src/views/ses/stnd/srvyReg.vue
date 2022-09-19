<template>
    <CustomModal ref="baseModal" :is-open="isOpen" @close="closePopup">
        <!--설문 등록-->
        <div class="tit_c">설문 등록</div>
        <br>
        <div class="registration_wrap center">
            <table>
                <colgroup>
                    <col width="30%">
                    <col width="70%">
                </colgroup>
                <tbody>
                    <tr>
                        <th>시행년도</th>
                        <td>
                            <Dropdown :disabled="chkDisabledDt()" v-model="selectedSrvyEnfcYy" :options="srvyEnfcYyList" optionValue="key" optionLabel="val" placeholder="시행년도 선택" />
                        </td>
                    </tr>
                    <tr>
                        <th>설문구분</th>
                        <td>
                            <Dropdown :disabled="chkDisabledDt()" v-model="selectedSrvyDiv" :options="srvyDivList" optionValue="cdVal" optionLabel="cdNm" placeholder="설문구분 선택" />
                        </td>
                    </tr>
                    <tr>
                        <th>설문명</th>
                        <td>
                            <InputText ref="srvyNm" class="p-inputtext-sm" type="text" v-model="params.srvyNm" placeholder="설문명 입력" />
                        </td>
                    </tr>
                    <tr>
                        <th>설문기간</th>
                        <td class="calendar_period">
                            <Calendar :disabled="chkDisabledDt()" v-model="selectedSrvyPerFr" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문 시작일" />
                            &nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                            <Calendar v-model="selectedSrvyPerTo" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문 마감일" />
                        </td>
                    </tr>
                    <tr>
                        <th>버튼활성화 기간</th>
                        <td class="calendar_period">
                            <Calendar v-model="selectedBtnActvPerFr" dateFormat="yy-mm-dd" selectionMode="single" placeholder="버튼활성화 시작일" />
                            &nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                            <Calendar v-model="selectedBtnActvPerTo" dateFormat="yy-mm-dd" selectionMode="single" placeholder="버튼활성화 마감일" />
                        </td>
                    </tr>
                    <tr>
                        <th>결과조회 기간</th>
                        <td class="calendar_period">
                            <Calendar v-model="selectedRsltSrchPerFr" dateFormat="yy-mm-dd" selectionMode="single" placeholder="결과조회 시작일" />
                            &nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                            <Calendar v-model="selectedRsltSrchPerTo" dateFormat="yy-mm-dd" selectionMode="single" placeholder="결과조회 마감일" />
                        </td>
                    </tr>
                    <tr>
                        <th>재평가 기간</th>
                        <td class="calendar_period">
                            <Calendar v-model="selectedRetryPerFr" dateFormat="yy-mm-dd" selectionMode="single" placeholder="재평가 시작일" />
                            &nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                            <Calendar v-model="selectedRetryPerTo" dateFormat="yy-mm-dd" selectionMode="single" placeholder="재평가 마감일" />
                        </td>
                    </tr>
                    <tr>
                        <th>질문 순차표시 여부</th>
                        <td>
                            <Checkbox name="chkSeqYn" v-model="params.chkSeqYn" :binary='true' value="Y" true-value="Y" false-value="N"/>
                        </td>
                    </tr>
                    <tr>
                        <th>뒤로가기 여부</th>
                        <td>
                            <Checkbox name="chkBackYn" v-model="params.chkBackYn" :binary='true' value="Y" true-value="Y" false-value="N"/>
                        </td>
                    </tr>
                    <tr>
                        <th>일시정지 여부</th>
                        <td>
                            <Checkbox name="chkPausYn" v-model="params.chkPausYn" :binary='true' value="Y" true-value="Y" false-value="N"/>
                        </td>
                    </tr>
                    <tr>
                        <th>제한시간(초)</th>
                        <td>
                            <InputText :disabled="chkDisabledLmit()" ref="lmitTm" class="p-inputtext-sm" type="Number" v-model="params.lmitTm" placeholder="20" />
                        </td>
                    </tr>
                    <tr>
                        <th>직무스트레스 참조치</th>
                        <td>
                            <Dropdown :disabled="chkDisabledDiv()" v-model="selectedRefNo" :options="refList" optionValue="key" optionLabel="val" placeholder="참조치 선택" />
                        </td>
                    </tr>
                    <tr>
                        <th>질문유형</th>
                        <td>
                            <Dropdown :disabled="chkDisabledDt()" v-model="selectedQustTypeGrpNo" :options="qustTypeGrpList" optionValue="key" optionLabel="val" placeholder="질문유형 선택" />
                        </td>
                    </tr>                        
                </tbody>
            </table>
        </div>        
        <div class="center">
            <a hef="#" class="btn_pre_sm center" @click="saveSrvyBase('Y')">삭제</a>
            <a hef="#" class="btn_next_sm center" @click="saveSrvyBase()">저장</a>
        </div>
    </CustomModal>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'
import { DateUtil }     from '@/utils/dateUtil.js'

import CustomModal      from '@/components/dialog/customModal.vue'
import InputText        from 'primevue/inputtext' 
import Dropdown         from 'primevue/dropdown'
import Checkbox         from 'primevue/checkbox'
import Calendar         from 'primevue/calendar'


export default {    
    mixins: [baseMixins],
    components: {
        CustomModal, InputText, Dropdown, Checkbox, Calendar
    },
    data() {
        return {
            params: {
                srvyNo:         '',
                srvyNm:         '',
                srvyEnfcYy:     '',
                srvyDiv:        '',
                srvyPerFr:      '',
                srvyPerTo:      '',
                btnActvPerFr:   '',
                btnActvPerTo:   '',
                rsltSrchPerFr:  '',
                rsltSrchPerTo:  '',
                retryPerFr:     '',
                retryPerTo:     '',
                chkSeqYn:       'Y',
                chkBackYn:      'Y',
                chkPausYn:      'Y',
                lmitTm:         0,
                refNo:          '',
                qustTypeGrpNo:  '',
                delYn:          'N',
            },
            result: {
                srvyNo:         '',
                qustTypeGrpNo:  '',
                srvyPerFr:      '',
                srvyPerTo:      ''
            },
            srvyEnfcYyList:         [],
            srvyDivList:            [],
            refList:                [],
            qustTypeGrpList:        [],
            qustTypeGrpListTemp:    [],
            selectedSrvyEnfcYy:     null,
            selectedSrvyDiv:        null,
            selectedSrvyPerFr:      null,
            selectedSrvyPerTo:      null,
            selectedBtnActvPerFr:   null,
            selectedBtnActvPerTo:   null,
            selectedRsltSrchPerFr:  null,
            selectedRsltSrchPerTo:  null,
            selectedRetryPerFr:     null,
            selectedRetryPerTo:     null,
            selectedRefNo:          null,
            selectedQustTypeGrpNo:  null,
            
            isOpen: false
        }
    },
    methods: {
        init: function() {
            let $this = this;
            $this.initData();
            $this.searchCdList();
            $this.searchCmonCdList();
        },
        initData: function() {
            let $this = this;
            
            $this.params = {
                srvyNo:         '',
                srvyNm:         '',
                srvyEnfcYy:     '',
                srvyDiv:        '',
                srvyPerFr:      '',
                srvyPerTo:      '',
                btnActvPerFr:   '',
                btnActvPerTo:   '',
                rsltSrchPerFr:  '',
                rsltSrchPerTo:  '',
                retryPerFr:     '',
                retryPerTo:     '',
                chkSeqYn:       'Y',
                chkBackYn:      'Y',
                chkPausYn:      'Y',
                lmitTm:         0,
                refNo:          '',
                qustTypeGrpNo:  '',
                delYn:          'N'
            };
            $this.result                = {};
            $this.selectedSrvyEnfcYy    = DateUtil.getCurrDate('YYYY');
            $this.selectedSrvyDiv       = null;
            $this.selectedSrvyPerFr     = null;
            $this.selectedSrvyPerTo     = null;
            $this.selectedBtnActvPerFr  = null;
            $this.selectedBtnActvPerTo  = null;
            $this.selectedRsltSrchPerFr = null;
            $this.selectedRsltSrchPerTo = null;
            $this.selectedRetryPerFr    = null;
            $this.selectedRetryPerTo    = null;
            $this.selectedRefNo         = null;
            $this.selectedQustTypeGrpNo = null;
        },
        searchCmonCdList: function() {
            let $this = this;

            $this.srvyDivList = [];

            $this.getCmonCdList("SRVY_DIV_CD", $this.srvyDivList, function(data) {   
                
            });
        },
        searchCdList: function() {
            let $this = this;

            
            $this.srvyEnfcYyList        = [];
            $this.refList               = [];
            $this.qustTypeGrpList       = [];
            $this.qustTypeGrpListTemp   = [];
            
            $this.doPost('/ses/stnd/srvyMng/searchCdList.ss').then(function(response) {
                if(response.data["rtnCd"] == '00') {
                    if (!!response.data["rtnData"]) {
                        
                        let curYy = Number(DateUtil.getCurrDate('YYYY'));
                        curYy += 1; // 예를들어 연말에 익년에 대한 설문 등록 시 필요할듯하여..
                        for(let i = 0; i < 7; i++) {
                            $this.srvyEnfcYyList.push({'key': String(curYy - i), 'val': curYy - i + '년'});
                        }

                        // $this.srvyEnfcYyList.push({'key': "", 'val': "전체"});
                        // $.each(response.data["rtnData"]["srvyEnfcYyList"], function(index, item){
                        //     $this.srvyEnfcYyList.push({'key': item.srvyEnfcYy, 'val': item.srvyEnfcYy + '년'});
                        // });

                        $.each(response.data["rtnData"]["refList"], function(index, item){
                            $this.refList.push  ({
                                                'key': item.refNo, 
                                                'val': item.refNm
                                                });
                        });

                        $.each(response.data["rtnData"]["qustTypeGrpList"], function(index, item){
                            $this.qustTypeGrpList.push      ({
                                                            'key': item.qustTypeGrpNo, 
                                                            'val': item.qustTypeGrpNm, 
                                                            'srvyDivCd' : item.srvyDivCd}
                                                            );
                            $this.qustTypeGrpListTemp.push  ({
                                                            'key': item.qustTypeGrpNo, 
                                                            'val': item.qustTypeGrpNm, 
                                                            'srvyDivCd' : item.srvyDivCd
                                                            });
                        });
                    }
                    
                } else {
                    $this.alert(response.data['rtnMsg']);
                }
            },
            function(error) {
                $this.alert(error.response.data["rtnMsg"]);
            });
        },
        saveSrvyBase: function(delYn) {
            let $this = this;            

            let saveDivNm = '저장';

            if(delYn == "Y" && !$this.chkDel(delYn)) {
                return false;
            }
            if(delYn == "Y") {
                saveDivNm = '삭제';
            }

            if(delYn != "Y" &&!$this.chkValid()) {
                return false;
            }

            $this.doPost('/ses/stnd/srvyMng/saveSrvyBase.ss', $this.params).then(function(response) {

                if(response.data["rtnCd"] == '00') {
                    $this.alert(saveDivNm + "되었습니다.");
                    $this.closePopup();
                } else {
                    $this.alert(response.data['rtnMsg']);
                }
            },
            function(error) {
                $this.alert(error.response.data["rtnMsg"]);
            });
            
        },
        searchSrvyBase: function() {
            let $this = this;

            $this.doPost('/ses/stnd/srvyMng/searchSrvyBase.ss', $this.params).then(function(response) {
                if(response.data["rtnCd"] == '00') {
                    if(!!response.data["rtnData"]["srvyBase"]) {
                        $this.params = response.data["rtnData"]["srvyBase"];
                        $this.selectedSrvyEnfcYy    = $this.params.srvyEnfcYy;
                        $this.selectedSrvyDiv       = $this.params.srvyDiv;
                        $this.selectedSrvyPerFr     = DateUtil.getDate($this.params.srvyPerFr);
                        $this.selectedSrvyPerTo     = DateUtil.getDate($this.params.srvyPerTo);
                        $this.selectedBtnActvPerFr  = DateUtil.getDate($this.params.btnActvPerFr);
                        $this.selectedBtnActvPerTo  = DateUtil.getDate($this.params.btnActvPerTo);
                        $this.selectedRsltSrchPerFr = DateUtil.getDate($this.params.rsltSrchPerFr);
                        $this.selectedRsltSrchPerTo = DateUtil.getDate($this.params.rsltSrchPerTo);
                        $this.selectedRetryPerFr    = DateUtil.getDate($this.params.retryPerFr);
                        $this.selectedRetryPerTo    = DateUtil.getDate($this.params.retryPerTo);
                        $this.selectedRefNo         = $this.params.refNo;
                        $this.selectedQustTypeGrpNo = $this.params.qustTypeGrpNo;

                        $this.result.srvyNo         = $this.params.srvyNo;
                        $this.result.qustTypeGrpNo  = $this.params.qustTypeGrpNo;
                        $this.result.srvyPerFr      = DateUtil.getDate($this.params.srvyPerFr);
                        $this.result.srvyPerTo      = DateUtil.getDate($this.params.srvyPerTo);
                    }                    
                } else {
                    $this.alert(response.data['rtnMsg']);
                }
            },
            function(error){
                $this.alert(error.response.data["rtnMsg"]);
            });
        },
        chkDel: function(delYn) {
            let $this = this;

            if(!this.confirm("삭제 하시겠습니까?")) {
                return false;
            }

            let srvyNo = $this.result.srvyNo;
            if( WebUtil.isNull(srvyNo) ) {
                this.alert("삭제 대상이 아닙니다.\n조회 후 다시 시도해주세요.");
                return false;
            }

            if($this.chkDisabledDt()) {
                this.alert("설문이 이미 진행된 경우\n삭제할 수 없습니다.");
                return false;
            }

            $this.params.delYn = delYn;

            // Back-end에서는 실제 삭제하고자 하는 설문 번호에 응답자가 1이상 있을 경우 못하도록 구현하기.
            return true;            
        },
        chkValid: function() {
            let $this = this;
            
            let srvyEnfcYy      = $this.selectedSrvyEnfcYy;            
            if(WebUtil.isNull(srvyEnfcYy)) {
                alert("시행년도 값은 필수 입력 값입니다.");
                return false;
            } else {
                $this.params.srvyEnfcYy = srvyEnfcYy;
            }            

            let srvyDiv         = $this.selectedSrvyDiv;
            if(WebUtil.isNull(srvyDiv)) {
                alert("설문구분 값은 필수 입력 값입니다.");
                return false;
            } else {
                $this.params.srvyDiv = srvyDiv;
            }

            let srvyNm          = $this.params.srvyNm.trim();
            $this.params.srvyNm = srvyNm;
            if(WebUtil.isNull(srvyNm)) {
                alert("설문명 값은 필수 입력 값입니다.");
                $this.$refs.srvyNm.$el.focus();
                return false;
            }

            let lmitTm          = $this.params.lmitTm;
            $this.params.lmitTm = lmitTm;
            if((WebUtil.isNull(lmitTm) || lmitTm == 0 ) && $this.params.chkPausYn == 'Y') {
                alert("일시정지 여부 값이 'Y'(체크상태)일때 제한시간 값은 필수입니다.");
                $this.$refs.lmitTm.$el.focus();
                return false;
            }
            
            let refNo           = $this.selectedRefNo;
            if(WebUtil.isNull(refNo) && srvyDiv == 'JOB_STRS') {
                alert("설문구분이 직무스트레스일때 참조치 값은 필수입니다.");
                return false;
            } else if(WebUtil.isNotNull(refNo) && srvyDiv == 'JOB_STRS') {
                $this.params.refNo = refNo;
            }

            let qustTypeGrpNo   = $this.selectedQustTypeGrpNo;
            if(WebUtil.isNull(qustTypeGrpNo)) {
                alert("질문유형 값은 필수 입력 값입니다.");
                return false;
            } else {
                $this.params.qustTypeGrpNo = qustTypeGrpNo;
            }  

            let curDate         = DateUtil.getCurrDate('YYYY-MM-DD');
            let srvyPerFr       = $this.selectedSrvyPerFr;
            let srvyPerTo       = $this.selectedSrvyPerTo;
            let srvyNo          = $this.result.srvyNo;

            if ( WebUtil.isNull(srvyNo) && WebUtil.isNotNull(curDate) && WebUtil.isNotNull(srvyPerFr)) {                
                if(!DateUtil.isValidTerm(curDate, srvyPerFr)) {
                    alert("설문기간 시작일이 현재일보다 과거 날짜입니다.");
                    return false;
                }
            }
            if ( WebUtil.isNotNull(srvyNo) && WebUtil.isNotNull(curDate) && WebUtil.isNotNull(srvyPerFr)) { 
                if(srvyPerFr != $this.result.srvyPerFr && !DateUtil.isValidTerm(curDate, srvyPerFr)) {
                    alert("설문기간 시작일을 과거일자로 수정할 수 없습니다.");
                    return false;
                }
            }

            if(WebUtil.isNull(srvyPerFr) && WebUtil.isNull(srvyPerTo)) {
                alert("설문기간은 필수 입력 값입니다.");
                return false;  
            }
            if(WebUtil.isNull(srvyPerFr) && WebUtil.isNotNull(srvyPerTo)) {
                alert("설문기간 종료일자만 존재하고 시작일자가 입력되지 않았습니다.");
                return false;  
            }
            if(WebUtil.isNotNull(srvyPerFr) && WebUtil.isNull(srvyPerTo)) {
                alert("설문기간 시작일자만 존재하고 종료일자가 입력되지 않았습니다.");
                return false;
            }
            if(WebUtil.isNotNull(srvyPerFr) && WebUtil.isNotNull(srvyPerTo)) {                
                if(!DateUtil.isValidTerm(srvyPerFr, srvyPerTo)) {
                    alert("설문 기간의 시작일이 종료일보다 미래입니다.");
                    return false;
                }
                else {
                    $this.params.srvyPerFr = DateUtil.getFormatDate(srvyPerFr, 'YYYYMMDD');
                    $this.params.srvyPerTo = DateUtil.getFormatDate(srvyPerTo, 'YYYYMMDD');
                }
            }            
            
            let btnActvPerFr    = $this.selectedBtnActvPerFr;
            let btnActvPerTo    = $this.selectedBtnActvPerTo;

            if(WebUtil.isNull(btnActvPerFr) && WebUtil.isNull(btnActvPerTo)) {
                alert("버튼활성화 기간은 필수 입력 값입니다.");
                return false;  
            }
            if(WebUtil.isNull(btnActvPerFr) && WebUtil.isNotNull(btnActvPerTo)) {
                alert("버튼활성화 기간 종료일자만 존재하고 시작일자가 입력되지 않았습니다.");
                return false;  
            }
            if(WebUtil.isNotNull(btnActvPerFr) && WebUtil.isNull(btnActvPerTo)) {
                alert("버튼활성화 기간 시작일자만 존재하고 종료일자가 입력되지 않았습니다.");
                return false;
            }
            if(WebUtil.isNotNull(btnActvPerFr) && WebUtil.isNotNull(btnActvPerTo)) {                
                if(!DateUtil.isValidTerm(btnActvPerFr, btnActvPerTo)) {
                    alert("버튼활성화 기간의 시작일이 종료일보다 미래입니다.");
                    return false;
                }
                else {
                    $this.params.btnActvPerFr = DateUtil.getFormatDate(btnActvPerFr, 'YYYYMMDD');
                    $this.params.btnActvPerTo = DateUtil.getFormatDate(btnActvPerTo, 'YYYYMMDD');
                }
            }

            let rsltSrchPerFr   = $this.selectedRsltSrchPerFr;
            let rsltSrchPerTo   = $this.selectedRsltSrchPerTo;

            if(WebUtil.isNull(rsltSrchPerFr) && WebUtil.isNull(rsltSrchPerTo)) {
                alert("결과조회 기간은 필수 입력 값입니다.");
                return false;  
            }
            if(WebUtil.isNull(rsltSrchPerFr) && WebUtil.isNotNull(rsltSrchPerTo)) {
                alert("결과조회 기간 종료일자만 존재하고 시작일자가 입력되지 않았습니다.");
                return false;  
            }
            if(WebUtil.isNotNull(rsltSrchPerFr) && WebUtil.isNull(rsltSrchPerTo)) {
                alert("결과조회 기간 시작일자만 존재하고 종료일자가 입력되지 않았습니다.");
                return false;
            }
            if(WebUtil.isNotNull(rsltSrchPerFr) && WebUtil.isNotNull(rsltSrchPerTo)) {                
                if(!DateUtil.isValidTerm(rsltSrchPerFr, rsltSrchPerTo)) {
                    alert("결과조회 기간의 시작일이 종료일보다 미래입니다.");
                    return false;
                }
                else {
                    $this.params.rsltSrchPerFr = DateUtil.getFormatDate(rsltSrchPerFr, 'YYYYMMDD');
                    $this.params.rsltSrchPerTo = DateUtil.getFormatDate(rsltSrchPerTo, 'YYYYMMDD');
                }
            }
            

            let retryPerFr      = $this.selectedRetryPerFr;
            let retryPerTo      = $this.selectedRetryPerTo;

            if(WebUtil.isNull(retryPerFr) && WebUtil.isNotNull(retryPerTo)) {
                alert("재평가 기간 종료일자만 존재하고 시작일자가 입력되지 않았습니다.");
                return false;  
            }
            if(WebUtil.isNotNull(retryPerFr) && WebUtil.isNull(retryPerTo)) {
                alert("재평가 기간 시작일자만 존재하고 종료일자가 입력되지 않았습니다.");
                return false;
            }
            if(WebUtil.isNotNull(retryPerFr) && WebUtil.isNotNull(retryPerTo)) {                
                if(!DateUtil.isValidTerm(retryPerFr, retryPerTo)) {
                    alert("재평가 기간의 시작일이 종료일보다 미래입니다.");
                    return false;
                }
                else {
                    $this.params.retryPerFr = DateUtil.getFormatDate(retryPerFr, 'YYYYMMDD');
                    $this.params.retryPerTo = DateUtil.getFormatDate(retryPerTo, 'YYYYMMDD');
                }
            }            
            

            return true;
        },
        chkDisabledDt: function() {
            let $this= this;

            let curDate = DateUtil.getCurrDate('YYYY-MM-DD');
            let srvyPerFr = $this.result.srvyPerFr;

            if(WebUtil.isNotNull(srvyPerFr) && !DateUtil.isValidTerm(curDate, srvyPerFr)) {
                return true;
            }
            return false;
        },
        chkDisabledDiv: function() {
            let $this = this;
            
            let srvyDiv         = $this.selectedSrvyDiv;
            if(WebUtil.isNull(srvyDiv) || srvyDiv == "WORK_CHAR") {
                $this.selectedRefNo = null;
                return true;
            }
            
            if($this.chkDisabledDt()) {
                return true;
            }

            return false
        },
        chkDisabledLmit: function() {
            let $this = this;
            
            if($this.params.chkPausYn == 'N') {
                $this.params.lmitTm = 0;
                return true;
            }

            return false
        },
        openRegPopup: function() {
            let $this = this;

            $this.isOpen = true;
            $this.initData();
        },
        openUdtPopup: function(srvyNo) {
            let $this = this;
            
            $this.initData();
            $this.isOpen = true;
            $this.params.srvyNo = srvyNo;
            $this.searchSrvyBase();            
        },
        closePopup: function() {
            let $this = this;
            $this.isOpen = false;
            $this.$emit('onClose', true);
        }
    },
    watch: {
        selectedSrvyDiv: function(newVal) {
            let $this = this;

            if(WebUtil.isNotNull(newVal)) {
                $this.qustTypeGrpList = [];
                $this.selectedQustTypeGrpNo = null;
                $this.qustTypeGrpList = $this.qustTypeGrpListTemp.filter((item) => item["srvyDivCd"] == newVal);

                let qustTypeGrpNo = $this.result.qustTypeGrpNo;
                if(WebUtil.isNotNull(qustTypeGrpNo)) {
                    $this.selectedQustTypeGrpNo = qustTypeGrpNo;
                }
            }
        }
    },
    mounted() {
        let $this = this;

        $this.init();
    },
};
</script>