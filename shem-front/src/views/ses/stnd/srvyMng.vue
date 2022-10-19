<template>
    <div class="w1800 center">
        <div class="border_box_n">
            <div class="tit_d">설문 관리</div>
            <ul class="search_list srvymug">
                <li>
                    <span class="dot_text">시행년도</span><br>
                    <Dropdown v-model="selectedSrvyEnfcYy" :options="srvyEnfcYyList" optionLabel="val" />
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="selectedSrvyDiv" :options="srvyDivList" optionLabel="cdNm" />
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="params.srvyNm" placeholder="설문명" @keyup.enter="enterKey()"/>
                </li>
                <li>
                    <span class="dot_text">설문기간</span><br>
                    <Calendar class="period" v-model="selectedSrvyPerFr" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문시작일" />
                </li>
                <li>
                    <Calendar class="period" v-model="selectedSrvyPerTo" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문종료일" style="margin-top:29px"/>
                </li>
                <li> 
                    <span class="dot_text">진행상태</span><br>
                    <div class="checkbox_wrap">
                        <div class="p-field-checkbox">                            
                            <Checkbox id="chkPrgsSchd"  v-model="params.chkPrgsSchd" :binary="true" value="Y" true-value="Y" false-value="N"/>
                            <label for="chkPrgsSchd">진행예정</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox id="chkPrgsIng" v-model="params.chkPrgsIng" :binary="true" value="Y" true-value="Y" false-value="N"/>
                            <label for="chkPrgsIng">진행중</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox id="chkPrgsCmpl" v-model="params.chkPrgsCmpl" :binary="true" value="Y" true-value="Y" false-value="N"/>
                            <label for="chkPrgsCmpl">완료</label>
                        </div>
                    </div>
                </li>
                <li><Button label="검색" class="p-button-sm search_btn" v-on:click="btnSearch"></Button></li>
            </ul>
        </div>
        <div class="border_box test" style="height:calc(100vh - 380px)">
            <DataTable
                ref="dt"
                dataKey="id"
                :value="srvyMngList"
                :lazy="true" 
                :paginator="true" 
                :scrollable="true"
                 scrollHeight="flex"
                v-model:rows="paging.rowCount"
                :totalRecords="params.totalCount"
                :rowsPerPageOptions="paging.rowsPerPageOptions"
                v-model:first="params.first"
                :rowHover="true" 
                :resizableColumns="true"
                @page="onPage($event)"
                >

                <template #header>
                    <div style="text-align:right">
                        <Button label="설문등록" class="registration_btn p-button-sm" v-on:click="openSrvyReg()" />
                    </div>
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <!-- <Column header="순번"               field="srvyNo" /> -->
                        <Column header="시행년도"           field="srvyEnfcYy" style="width:7%"/>
                        <Column header="설문구분"           field="srvyDivNm" style="width:8%"/>
                        <Column header="설문명"             field="srvyNm" style="width:12%"/>
                        <Column header="설문기간(Fr)"       field="srvyPerFr" style="width:8%"/>
                        <Column header="설문기간(To)"       field="srvyPerTo" style="width:8%"/>
                        <Column header="버튼활성화기간(Fr)" field="btnActvPerFr" style="width:6%"/>
                        <Column header="버튼활성화기간(To)" field="btnActvPerTo" style="width:6%"/>
                        <Column header="결과조회기간(Fr)"   field="rsltSrchPerFr" style="width:6%"/>
                        <Column header="결과조회기간(To)"   field="rsltSrchPerTo" style="width:6%"/>
                        <Column header="진행상태"           field="prgsStatNm" style="width:4%"/>
                        <Column header="질문"               field="qustCnt" style="width:4%"/>
                        <Column header="설문대상"           field="trgtCnt" style="width:4%"/>
                        <Column header="조회권한"           field="srchCnt" style="width:4%"/>
                        <Column header="수정자ID"           field="updateUserId" style="width:7%"/>
                        <Column header="수정/삭제"          field="detlSrch" style="width:8%"/>
                    </Row>
                </ColumnGroup>
                <!-- <Column field="srvyNo"></Column> -->
                <Column field="srvyEnfcYy" style="width:7.08%"></Column>
                <Column field="srvyDivNm" style="width:8.05%"></Column>
                <Column field="srvyNm" style="width:12.2%"></Column>
                <Column field="srvyPerFr" style="width:8.05%"></Column>
                <Column field="srvyPerTo" style="width:8.12%"></Column>
                <Column field="btnActvPerFr" style="width:6.02%"></Column>
                <Column field="btnActvPerTo" style="width:6.025%"></Column>
                <Column field="rsltSrchPerFr" style="width:6.05%"></Column>
                <Column field="rsltSrchPerTo" style="width:6.01%"></Column>
                <Column field="prgsStatNm" style="width:4.02%"></Column>
                <Column field="qustCnt" style="width:4%">
                    <template #body="rslt">
                        <template v-if="rslt.data.qustCnt > 0">
                            <a class="report_view" v-on:click="qustReg(rslt.data)" >{{rslt.data.qustCnt}}</a>                            
                        </template>
                        <template v-else>
                            <!-- <Button type="button" label="등록" class="p-button-primary" @click="qustReg(rslt.data)"></Button> -->
                            <a class="report_view" v-on:click="qustReg(rslt.data)" >등록하기</a>
                        </template>
                    </template>
                </Column>
                <Column field="trgtCnt" style="width:4%">
                    <template #body="rslt">
                        <template v-if="rslt.data.trgtCnt > 0">
                            <a class="report_view" v-on:click="trgtReg(rslt.data)" >{{rslt.data.trgtCnt}}</a>
                        </template>
                        <template v-else>                    
                            <!-- <Button type="button" label="등록" class="p-button-primary" @click="trgtReg()"></Button> -->
                            <!-- <Button type="button" label="등록" class="p-button-primary" v-on:click="srvyTrgtDetlPopup(rslt.data)"></Button> -->
                            <a class="report_view" v-on:click="srvyTrgtDetlPopup(rslt.data)" >등록하기</a>
                        </template>
                    </template>
                </Column>
                <Column field="srchCnt" style="width:3.998%">
                    <template #body="rslt">
                        <template v-if="rslt.data.srchCnt > 0">
                            <a class="report_view" v-on:click="srchReg(rslt.data)" >{{rslt.data.srchCnt}}</a>
                        </template>
                        <template v-else>                    
                            <!-- <Button type="button" label="등록" class="p-button-primary" @click="rsltSrchAuthDetlPopup(rslt.data)"></Button> -->
                            <a class="report_view" v-on:click="rsltSrchAuthDetlPopup(rslt.data)" >등록하기</a>
                        </template>
                    </template>
                </Column>
                <Column field="updateUserId" style="width:7.05%"></Column>
                <Column field="detlSrch" style="width:8.06%">
                    <template #body="rslt">
                        <Button type="button" label="상세보기" class="p-button-primary" @click="openSrvyUdt(rslt.data.srvyNo)"></Button>  
                    </template>                    
                </Column>
                <template #empty>
                    {{noData}}
                </template>
            </DataTable>
        </div>
    </div>

    <div v-if="trgtShowYn">
        <SrvyTrgtDetl
            ref="srvyTrgtDetl">
        </SrvyTrgtDetl>
    </div>

    <div v-if="srchShowYn">
        <RsltSrchAuthDetl
            ref="rsltSrchAuthDetl"
            @closePopup = "closePopup"
            v-model:srvyNo   = "params.srvyNo" 
            v-model:srvyDivCd= "params.srvyDivCd">
        </RsltSrchAuthDetl>
    </div>
    
    <SrvyReg
        ref="srvyReg"
        @onClose="btnSearch">
    </SrvyReg>
    
    
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'
import { DateUtil }     from '@/utils/dateUtil.js'
import router           from '@/router'

import SrvyReg          from '@/views/ses/stnd/srvyReg.vue'
import SrvyTrgtDetl     from '@/views/ses/stnd/srvyTrgtDetl.vue'
import RsltSrchAuthDetl from '@/views/ses/stnd/rsltSrchAuthDetl.vue'
import InputText        from 'primevue/inputtext' 
import Dropdown         from 'primevue/dropdown'
import DataTable        from 'primevue/datatable'
import Row              from 'primevue/row'
import ColumnGroup      from 'primevue/columngroup'
import Column           from 'primevue/column'
import Button           from 'primevue/button'
import Checkbox         from 'primevue/checkbox'
import Calendar         from 'primevue/calendar'

export default {
    components: {
        SrvyReg, SrvyTrgtDetl, RsltSrchAuthDetl, InputText, Dropdown, DataTable, Row, ColumnGroup, Column, Button, Checkbox, Calendar
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                srvyNo:         null,
                srvyDivCd:      '',
                srvyEnfcYy:     '',
                srvyNm:         '',
                srvyPerFr:      '',
                srvyPerTo:      '',
                chkPrgsIng:     'Y',
                chkPrgsSchd:    'Y',
                chkPrgsCmpl:    'Y',
                prgsStatCd:     [],
                first:          0,
                paging:         'Y',
                totalCount:     0,
                rowCount:       5,
                currentIndex:   0
            },
            srvyMngList:        [],
            srvyEnfcYyList:     [],
            srvyDivList:        [],
            selectedSrvyEnfcYy: {key: '', val:''},
            selectedSrvyDiv:    {cdVal: '', cdNm:''},
            selectedSrvyPerFr:  '',
            selectedSrvyPerTo:  '',
            prntSearch:         false,
            noData:             '',
            trgtShowYn:         false,
            srchShowYn:         false
        }
    },
    methods: {
        init: function() {
            let $this = this;

            $this.initData();
        },
        async initData() {
            let $this = this;

            await $this.searchCdList();
            await $this.searchCmonCdList();
            $this.selectedSrvyDiv.cdNm = '전체';
            $this.selectedSrvyEnfcYy.val = '전체';
        },
        enterKey: function()
        {
            let $this = this;
            $this.btnSearch(true);
        },
        async searchCmonCdList() {
            let $this = this;

            await this.getCmonCdList("SRVY_DIV_CD", $this.srvyDivList, function(data) {                   
                $this.btnSearch(true);
            }, 'Y');
        },
        async searchCdList() {
            let $this = this;

            $this.srvyEnfcYyList = [];
            
            await $this.doPost('/ses/stnd/srvyMng/srvyEnfcYyList.ss').then(function(response) {
                if(response.data["rtnCd"] == '00') {
                    if (!!response.data["rtnData"]) {
                        $this.srvyEnfcYyList.push({'key': "", 'val': "전체"});
                        $.each(response.data["rtnData"]["srvyEnfcYyList"], function(index, item){
                            $this.srvyEnfcYyList.push({'key': item.srvyEnfcYy, 'val': item.srvyEnfcYy + '년'});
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
        btnSearch: function(clickYn) {
            let $this = this;

            $this.scrollAble();
            
            // 조회 조건 '진행상태' 체크 여부에 따른 데이터 셋팅
            $this.setPrgsStatCd();
            // 조회 조건 '설문기간' 유효성 검사 및 날짜 포매팅.            
            if(!$this.chkValid()) {
                return false;
            }
            
            if(clickYn) {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }            
            $this.params.rowCount     = $this.paging.rowCount;

            const params = $this.params;

            params.srvyEnfcYy   = $this.selectedSrvyEnfcYy.key;
            params.srvyDivCd    = $this.selectedSrvyDiv.cdVal;
            
            if(WebUtil.isNotNull(params)) {
                $this.doPost('/ses/stnd/srvyMng/searchSrvyMngList.ss', params).then(function(response) {
                    
                    $this.srvyMngList = [];
                    if(response.data["rtnCd"] == '00') {

                        if(response.data["rtnData"]["srvyMngList"].length > 0) {
                            
                            $.each(response.data["rtnData"]["srvyMngList"], function(index, item) {

                                $this.srvyMngList.push(item);
                                if(!!$this.srvyMngList[index].srvyPerFr) {
                                    $this.srvyMngList[index].srvyPerFr      = DateUtil.getDate(item.srvyPerFr);
                                    $this.srvyMngList[index].srvyPerTo      = DateUtil.getDate(item.srvyPerTo);
                                    $this.srvyMngList[index].btnActvPerFr   = DateUtil.getDate(item.btnActvPerFr);
                                    $this.srvyMngList[index].btnActvPerTo   = DateUtil.getDate(item.btnActvPerTo);
                                    $this.srvyMngList[index].rsltSrchPerFr  = DateUtil.getDate(item.rsltSrchPerFr);
                                    $this.srvyMngList[index].rsltSrchPerTo  = DateUtil.getDate(item.rsltSrchPerTo);
                                    $this.srvyMngList[index].retryPerFr     = DateUtil.getDate(item.retryPerFr);
                                    $this.srvyMngList[index].retryPerTo     = DateUtil.getDate(item.retryPerTo);
                                }
                                
                            });
                            $this.params.totalCount = response.data.totalCount;
                        } else {
                            $this.noData = '조회된 데이터가 없습니다.';
                        }

                    } else {
                        $this.alert(response.data['rtnMsg']);
                    }

                }, 
                function(error) {
                    $this.alert(error.response.data["rtnMsg"]);
                });
            }
        },
        onPage: function(event) {
            let $this = this;

            $this.params.currentIndex = event.page;
            $this.btnSearch(false);
        },
        setPrgsStatCd: function() {
            let $this = this;

            $this.params.prgsStatCd = [];

            if($this.params.chkPrgsSchd == "Y") {
                $this.params.prgsStatCd.push("SCHD");
            }
            if($this.params.chkPrgsIng == "Y") {
                $this.params.prgsStatCd.push("ING");
            }
            if($this.params.chkPrgsCmpl == "Y") {           
                $this.params.prgsStatCd.push("CMPL");
            }
        },
        chkValid: function() {
            let $this = this;

            let srvyPerFr = $this.selectedSrvyPerFr;
            let srvyPerTo = $this.selectedSrvyPerTo;

            if(WebUtil.isNull(srvyPerFr) && WebUtil.isNotNull(srvyPerTo)) {
                alert("종료일자만 존재하고 시작일자가 입력되지 않았습니다.");
                return false;  
            }
            if(WebUtil.isNotNull(srvyPerFr) && WebUtil.isNull(srvyPerTo)) {
                alert("시작일자만 존재하고 종료일자가 입력되지 않았습니다.");
                return false;
            }
            if(WebUtil.isNotNull(srvyPerFr) && WebUtil.isNotNull(srvyPerTo)) {                
                if(!DateUtil.isValidTerm(srvyPerFr, srvyPerTo)) {
                    alert("조회 조건 설문 기간의 시작일이 종료일보다 미래입니다.");
                    return false;
                }
            }
            
            $this.params.srvyPerFr = DateUtil.getFormatDate(srvyPerFr, 'YYYYMMDD');
            $this.params.srvyPerTo = DateUtil.getFormatDate(srvyPerTo, 'YYYYMMDD');

            return true;
        },
        openSrvyReg: function() {
            let $this = this;
            $this.scrollDisable();
            $this.$refs.srvyReg.openRegPopup();
        },
        openSrvyUdt: function(srvyNo) {
            let $this = this;

            $this.$refs.srvyReg.openUdtPopup(srvyNo);
        },
        qustReg(row) {
            router.push({
                name: 'ses/stnd/qustMng'
            });
            WebUtil.setStorageData('srvyMngQust', row);
        },
        trgtReg(row) {
            router.push({
                name: 'ses/stnd/srvyTrgtMng'
            });
            WebUtil.setStorageData('srvyMngTrgt', row);
        },
        srchReg(row) {
            router.push({
                name: 'ses/stnd/rsltSrchAuthMng'
            });
            WebUtil.setStorageData('srvyMngSrchAuth', row);
        },
        scrollDisable() {
            $('html, body').addClass('hidden');
        },
        scrollAble() {
            $('html, body').removeClass('hidden');
        },
        //설문대상 팝업 
        async srvyTrgtDetlPopup(row) {
            let $this = this;

            await $this.preTrgtShowSet();
            $this.openTrgtDetlPop(row);
        },
        async preTrgtShowSet() {
            let $this = this;
            $this.trgtShowYn = true;
        },
        openTrgtDetlPop(row) {
            let $this = this;
            $this.scrollDisable();
            $this.$refs.srvyTrgtDetl.openPopup(row.srvyNo, row.srvyDivCd);
        },
        //조회권한 팝업 
        async rsltSrchAuthDetlPopup(row) {
            let $this = this;

            await $this.preSrchAuthShowSet();
            $this.openRsltSrchAuthPop(row);
        },
        async preSrchAuthShowSet() {
            let $this = this;
            $this.srchShowYn = true;
        },
        openRsltSrchAuthPop(row) {
            let $this = this;
            $this.scrollDisable();

            $this.$refs.rsltSrchAuthDetl.openPopup(row.srvyNo, row.srvyDivCd);
        },
        //팝업 닫기
        async closePopup () {
            let $this = this;
            $this.trgtShowYn = false;
            $this.srchShowYn = false;
            $this.scrollAble();
        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {

    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
