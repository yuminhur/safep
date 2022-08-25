<template>
    <div class="w1800 cont center">
        <div class="tit_a">설문현황</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedSrvyEnfcYy" :options="srvyEnfcYyList" optionLabel="val" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="selectedSrvyDiv" :options="srvyDivList" optionLabel="cdNm" placeholder="설문구분" />
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="params.srvyNm" placeholder="설문명" @keyup.enter="enterKey()"/>
                </li>
                <li>
                    <span class="dot_text">설문기간</span><br>
                    <Calendar v-model="params.srvyPerFr" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문시작일" />
                </li>
                <li>
                    <Calendar class="period" v-model="params.srvyPerTo" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문종료일" />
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
            </ul>
            <a class="btn_next_m" @click="searchSrvyMngList()">검색</a>
        </div>
        <div class="border_box">
            <DataTable 
                :value="srvyMngList" 
                :paginator="true" 
                :rows="params.rowCount"
                :rowsPerPageOptions="paging.rowsPerPageOptions"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <template #header>
                    <div style="text-align:right">
                        <Button label="설문등록" class="registration_btn p-button-sm" v-on:click="showSn= true" />
                    </div>
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <Column header="순번"               field="srvyNo" />
                        <Column header="시행년도"           field="srvyEnfcYy" />
                        <Column header="설문구분"           field="srvyDivNm" />
                        <Column header="설문명"             field="srvyNm" />
                        <Column header="설문기간(Fr)"       field="srvyPerFr" />
                        <Column header="설문기간(To)"       field="srvyPerTo" />
                        <Column header="버튼활성화기간(Fr)" field="btnActvPerFr" />
                        <Column header="버튼활성화기간(To)" field="btnActvPerTo" />
                        <Column header="결과조회기간(Fr)"   field="rsltSrchPerFr" />
                        <Column header="결과조회기간(To)"   field="rsltSrchPerTo" />
                        <Column header="진행상태"           field="prgsStatNm" />
                        <Column header="질문"               field="qustCnt" />
                        <Column header="설문대상"           field="trgtCnt" />
                        <Column header="조회권한"           field="srchCnt" />
                        <Column header="수정자ID"           field="updateUserId" />
                    </Row>
                </ColumnGroup>
                <Column field="srvyNo"></Column>
                <Column field="srvyEnfcYy"></Column>
                <Column field="srvyDivNm"></Column>
                <Column field="srvyNm"></Column>
                <Column field="srvyPerFr"></Column>
                <Column field="srvyPerTo"></Column>
                <Column field="btnActvPerFr"></Column>
                <Column field="btnActvPerTo"></Column>
                <Column field="rsltSrchPerFr"></Column>
                <Column field="rsltSrchPerTo"></Column>
                <Column field="prgsStatNm"></Column>
                <!-- <template #body="rslt">
                    <template v-if="rslt.qustCnt != 0">
                        <Column field="qustCnt"></Column>
                    </template>
                    <template v-else>                    
                        <Column>
                                <Button type="button" label="등록" class="p-button-primary"></Button>                            
                        </Column>
                    </template>
                </template> -->
                <Column field="qustCnt">
                    <template #body="rslt">
                        <template v-if="rslt.data.qustCnt != 0">
                            {{rslt.data.qustCnt}}
                        </template>
                        <template v-else>                    
                            <Button type="button" label="등록" class="p-button-primary"></Button>  
                        </template>
                    </template>
                </Column>
                <Column field="trgtCnt">
                    <template #body="rslt">
                        <template v-if="rslt.data.trgtCnt != 0">
                            {{rslt.data.trgtCnt}}
                        </template>
                        <template v-else>                    
                            <Button type="button" label="등록" class="p-button-primary"></Button>  
                        </template>
                    </template>
                </Column>
                <Column field="srchCnt">
                    <template #body="rslt">
                        <template v-if="rslt.data.srchCnt != 0">
                            {{rslt.data.srchCnt}}
                        </template>
                        <template v-else>                    
                            <Button type="button" label="등록" class="p-button-primary"></Button>  
                        </template>
                    </template>
                </Column>
                <Column field="updateUserId"></Column>
                <!-- <Column>
                    <template #body>
                        <Button type="button" label="등록" class="p-button-primary"></Button>
                    </template>
                </Column>
                <Column>
                    <template #body>
                        <Button type="button" label="등록" class="p-button-primary"></Button>
                    </template>
                </Column>
                <Column>
                    <template #body>
                        <Button type="button" label="등록" class="p-button-primary"></Button>
                    </template>
                </Column> -->
            </DataTable>
        </div>
    </div>
</template>

<script>
import baseMixins   from '@/views/mixins/baseMixins.vue'
import { WebUtil }  from '@/utils/webUtil.js'

import InputText    from 'primevue/inputtext' 
import Dropdown     from 'primevue/dropdown'
import DataTable    from 'primevue/datatable'
import Row          from 'primevue/row'
import ColumnGroup  from 'primevue/columngroup'
import Column       from 'primevue/column'
import Button       from 'primevue/button'
import Checkbox     from 'primevue/checkbox'
import Calendar     from 'primevue/calendar'

export default {
    components: {
        InputText, Dropdown, DataTable, Row, ColumnGroup, Column, Button, Checkbox, Calendar
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                srvyNo:         '',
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
            selectedSrvyEnfcYy: {key: '', val:''},
            srvyDivList:        [],
            selectedSrvyDiv:    []
        }
    },
    methods: {
        init: function() {
            let $this = this;

            $this.initData();
        },
        initData: function() {
            let $this = this;

            $this.searchCdList();
            $this.searchCmonCdList();
        },
        enterKey: function()
        {
            let $this = this;
            $this.searchSrvyMngList(true);
        },
        searchCmonCdList: function() {
            let $this = this;

            this.getCmonCdList("SRVY_DIV_CD", $this.srvyDivList, function(data) {   
                $this.searchSrvyMngList(true);
            });
        },
        searchCdList: function() {
            let $this = this;

            $this.srvyEnfcYyList = [];
            
            $this.doPost('/ses/srvy/srvyMng/searchCdList.ss').then(function(response) {
                if(response.data["rtnCd"] == '00') {
                    if (!!response.data["rtnData"]) {
                        $.each(response.data["rtnData"]["srvyEnfcYyList"], function(index, item){
                            $this.srvyEnfcYyList.push({'key': "", 'val': "전체"});
                            $this.srvyEnfcYyList.push({'key': item.srvyEnfcYy, 'val': item.srvyEnfcYy + '년'});
                        });
                    }
                    
                } else {
                    console.log("CodeList 조회 실패 :: ",response.data["rtnCd"]);
                }
            },
            function(error) {
                $this.alert(error.response.data["rtnMsg"]);
            });
        },
        searchSrvyMngList: function(clickYn) {
            let $this = this;
            
            // 조회 조건 '진행상태' 체크 여부에 따른 데이터 셋팅
            $this.setPrgsStatCd();

            console.log("jcw !!날짜!! params.srvyPerFr 조회 전 :: ", $this.params.srvyPerFr);
            console.log("jcw !!날짜!! params.srvyPerTo 조회 전 :: ", $this.params.srvyPerTo);

            
            if(clickYn) {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }

            const params = $this.params;

            params.srvyEnfcYy   = $this.selectedSrvyEnfcYy.key;
            params.srvyDivCd    = $this.selectedSrvyDiv.cdVal;
            
            console.log("jcw this.params :: ", $this.params);
            console.log("jcw params :: ", params);

            if(WebUtil.isNotNull(params)) {
                $this.doPost('/ses/srvy/srvyMng/searchSrvyMngList.ss', params).then(function(response) {
                    
                    $this.srvyMngList = [];
                    if(response.data["rtnCd"] == '00') {

                        if (!!response.data["rtnData"] && response.data["rtnData"]["srvyMngList"].length > 0) {
                            console.log("jcw 데이터 입수 :: ");
                            $.each(response.data["rtnData"]["srvyMngList"], function (index, item) {

                                $this.srvyMngList.push(item);
                                
                            });
                            $this.params.totalCount = response.data.totalCount;

                        }

                    } else {
                        $this.alert("설문 결과 조회 실패 :: ",response.data["rtnCd"]);
                    }

                    console.log("jcw this.srvyMngList :: ", $this.srvyMngList);
                    console.log("jcw response :: ", response);
                }, 
                function(error) {
                    $this.alert(error.response.data["rtnMsg"]);
                });
            }
        },
        setPrgsStatCd: function() {
            let $this = this;
            $this.params.prgsStatCd = [];

            console.log("jcw setPrgsStatCd");
            if($this.params.chkPrgsSchd == "Y") {
                console.log("jcw setPrgsStatCd chkPrgsSchd");
                $this.params.prgsStatCd.push("SCHD");
            }
            if($this.params.chkPrgsIng == "Y") {
                console.log("jcw setPrgsStatCd chkPrgsIng");
                $this.params.prgsStatCd.push("ING");
            }
            if($this.params.chkPrgsCmpl == "Y") {           
                console.log("jcw setPrgsStatCd chkPrgsCmpl");
                $this.params.prgsStatCd.push("CMPL");
            }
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
