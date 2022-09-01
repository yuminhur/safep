<template>
    <div class="w1200 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText :disabled="chkDisabled()" class="p-inputtext-sm" type="text" v-model="selectedOrgId" placeholder="부서" @keyup.enter="enterKey()"/>
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText :disabled="chkDisabled()" class="p-inputtext-sm" type="text" v-model="selectedEmpNm" placeholder="성함" @keyup.enter="enterKey()"/>
                </li>
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedSrvyEnfcYy" :options="srvyEnfcYyList" optionLabel="val" placeholder="시행년도" @keyup.enter="enterKey()"/>
                </li>
                <li>
                    <span class="dot_text">설문 명</span><br>
                    <Dropdown v-model="selectedSrvyNm" :options="srvyNmList" optionLabel="val" placeholder="설문명" @keyup.enter="enterKey()"/>
                </li>
            </ul>
            <a class="btn_next_m" @click="searchWorkCharEvlRslt(true)">검색</a>
        </div>
        <div class="border_box">
            <DataTable
                ref="dt"
                dataKey="id"
                :value="rsltDataList" 
                :lazy="true" 
                :paginator="true" 
                v-model:rows="paging.pageCount"
                :totalRecords="params.totalCount"
                :rowsPerPageOptions="paging.rowsPerPageOptions"
                v-model:first="params.first"
                :rowHover="true" 
                :resizableColumns="true"
                @page="onPage($event)"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <ColumnGroup type="header">
                    <Row>
                        <Column header="성명"       :rowspan="2" field="empNm"/>
                        <Column header="소속"       :rowspan="2" field="blngOrg"/>
                        <Column header="시행연도"   :rowspan="2" field="srvyEnfcYy"/>
                        <Column header="평가명"     :rowspan="2" field="srvyNm"/>
                        <Column header="안전행동"   :colspan="2" />
                        <Column header="불안전행동" :colspan="2" />
                        <Column header="안전소양"   :colspan="2" />
                        <Column header="분석표"     :rowspan="2" />
                        <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'">
                        <Column header="재평가"     :rowspan="2" />
                        </template>
                    </Row>
                    <Row>
                        <Column header="평균" field="safeBhvrAvgVal"/>
                        <Column header="수준" field="safeBhvrAvgGrad"/>
                        <Column header="평균" field="iscrBhvrAvgVal"/>
                        <Column header="수준" field="iscrBhvrAvgGrad"/>
                        <Column header="합계" field="safeKnlgVal"/>
                        <Column header="수준" field="safeKnlgGrad"/>
                    </Row>
                </ColumnGroup>
                <Column field="empNm" class="table_name">
                    <template #body="rlst">
                            <div class="table_pf">
                                <div><img :src="require('@/static/img/custom/profile.png')" /></div>
                                <div>
                                    <b>{{rlst.data.empNm}}&nbsp;{{rlst.data.titleNm}}</b>
                                    <!-- <br> <span>{{rlst.data.levelNm}}</span> --> <!-- 김민석 과장 요청으로 주석 -->
                                </div>
                            </div>
                    </template>
                </Column>
                <Column class="part" field="blngOrg"></Column>
                <Column field="srvyEnfcYy"></Column>
                <Column field="srvyNm"></Column>
                <Column field="safeBhvrAvgVal" ></Column>
                <Column field="safeBhvrAvgGrad"></Column>
                <Column field="iscrBhvrAvgVal"></Column>
                <Column field="iscrBhvrAvgGrad"></Column>
                <Column field="safeKnlgVal"></Column>
                <Column field="safeKnlgGrad"></Column>
                <Column>
                    <template #body="rlst">
                        <Button :disabled="rlst.data.safeBhvrAvgVal==null" type="button" label="보기" class="p-button-primary" @click="openAnal(rlst.data.srvyNo, rlst.data.srvyRd, rlst.data.trgtUserId)"></Button>
                    </template>
                </Column>
                <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'">
                <Column>
                    <template #body="rlst">
                        <Button :disabled="rlst.data.retryAbleYn!='Y'" type="button" label="재평가" class="p-button-secondary" @click="saveSrvyRetry(rlst)"></Button>
                    </template>
                </Column>
                </template>
            </DataTable>  
        </div>
    </div>    
    <WorkAnal
        ref="workCharEvlAnal" 
        :srvyNo="anal.srvyNo"
        :srvyRd="anal.srvyRd"
        :trgtUserId="anal.trgtUserId"
    >
    </WorkAnal>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue';
import { WebUtil }      from '@/utils/webUtil.js';
import { SessionUtil}   from '@/utils/sessionUtil.js';

import InputText        from 'primevue/inputtext';
import Dropdown         from 'primevue/dropdown';
import WorkAnal         from '@/views/ses/srvy/workCharEvlAnal.vue';
import DataTable        from 'primevue/datatable';
import ColumnGroup      from 'primevue/columngroup';
import Column           from 'primevue/column';
import Row              from 'primevue/row';
import Button           from 'primevue/button';

export default {
    mixins: [baseMixins],
    components: {
        InputText,
        Dropdown,
        WorkAnal,
        DataTable,
        ColumnGroup,
        Column,
        Row,
        Button
    },
    data: function() {
		return {
            params: {
                srvyNo:     0,
                srvyRd:     0,
                empNm:      '',
                orgId:      '',
                userId:     '',
                roleCd:     '',
                cheifYn:    '',
                trgtUserId: '',
                trgtOrgNm:  '',
                trgtEmpNm:  '',
                srvyEnfcYy: '',
                srvyNm:     '',
                srchAuthYn: 'N',
                first:      0,
                paging:     'Y',
                totalCount: 0,
                rowCount:   5,
                currentIndex: 0
            },
            anal: {
                srvyNo:     '',
                srvyRd:     '',
                trgtUserId: ''
            },
            selectedOrgId: null,
            selectedEmpNm: null,
            selectedSrvyNm: {key: '', val:''},
            selectedSrvyEnfcYy: {key: '', val:''},
            rsltDataList:   [],
            srvyNmList:     [],
            srvyEnfcYyList: [],
            cmonSrchAuth:   []
        }
    },
    methods: {
        init: function() {
            let $this = this;
            $this.initData();
        },
        initData: function() {
            let $this = this;
            
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {   
                $this.params.userId     = userInfo.userId;
                $this.params.orgId      = userInfo.orgId;
                $this.params.empNm      = userInfo.empNm;
                $this.params.roleCd     = userInfo.roleCd;
                $this.params.cheifYn    = userInfo.cheifYn;
            }

            $this.searchCdList();
            $this.searchCmonCdList();
        },
        enterKey: function()
        {
            let $this = this;
            $this.searchWorkCharEvlRslt(true);
        },
        searchCmonCdList: function() {
            let $this = this;

            this.getCmonCdList("SRVY_SRCH_AUTH", $this.cmonSrchAuth, function(data) {         
                $.each(data, function(index, item) {
                    if($this.params.userId == item.cdVal) {
                        $this.params.srchAuthYn = 'Y';
                    }
                })
                $this.searchWorkCharEvlRslt(true);
            });
        },
        searchCdList: function() {
            let $this = this;

            $this.srvyNmList = [];
            $this.srvyEnfcYyList = [];
            
            $this.doPost('/ses/srvy/workCharEvlRsltSrch/searchCdList.ss').then(function(response) {
                if(response.data["rtnCd"] == '00') {
                    if (!!response.data["rtnData"]) {                        
                        $.each(response.data["rtnData"]["srvyNmList"], function(index, item){
                            $this.srvyNmList.push({'key': "", 'val': "전체"});
                            $this.srvyNmList.push({'key': item.srvyNm, 'val': item.srvyNm});
                        }); 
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
        searchWorkCharEvlRslt: function(clickYn) {
            let $this = this;

            if(clickYn) {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            $this.params.rowCount = $this.paging.pageCount;

            const params = $this.params;

            params.trgtOrgNm    = $this.selectedOrgId;
            params.trgtEmpNm    = $this.selectedEmpNm;
            params.srvyEnfcYy   = $this.selectedSrvyEnfcYy.key;
            params.srvyNm       = $this.selectedSrvyNm.key;

            if(WebUtil.isNotNull(params)) {
                $this.doPost('/ses/srvy/workCharEvlRsltSrch/searchWorkCharEvlRslt.ss', params).then(function(response) {
                    
                    $this.rsltDataList = [];
                    if(response.data["rtnCd"] == '00') {

                        if (!!response.data["rtnData"] && response.data["rtnData"]["rsltDataList"].length > 0) {
                            
                            $.each(response.data["rtnData"]["rsltDataList"], function (index, item) {

                                $this.rsltDataList.push(item);
                                
                            });
                            $this.params.totalCount = response.data.totalCount;

                        }

                    } else {
                        $this.alert("설문 결과 조회 실패 :: ",response.data["rtnCd"]);
                    }
                }, 
                function(error) {
                    $this.alert(error.response.data["rtnMsg"]);
                });
            }
        },
        saveSrvyRetry: function(rlst) {
            let $this = this;
            const params = rlst.data;

            if(!confirm([params.empNm + " 직원을 재평가 처리 하시겠습니까?"])) {
                return false;
            }	

            $this.doPost("/ses/srvy/workCharEvlRsltSrch/saveSrvyRetry.ss", params).then(function (response) {

                if(response.status == '200') {
                    $this.searchWorkCharEvlRslt(true);
                } else {
                    $this.alert("재평가 처리 중 오류가 발생하였습니다.");
                }
            },
            function(error) {
                $this.alert(error.response.data["rtnMsg"]);
            })
        },
        chkDisabled: function() {
            let $this = this;
            let disableYn = false;
            let roleCd = $this.params.roleCd;
            let cheifYn = $this.params.cheifYn;

            if(roleCd == 'USER' && cheifYn == 'N') {
                disableYn = true;
            }
            
            return disableYn;
        },
        openAnal: function(srvyNo, srvyRd, trgtUserId) {            
            let $this = this;

            if(WebUtil.isNull(srvyNo) || WebUtil.isNull(srvyRd) || WebUtil.isNull(trgtUserId)) {
                return false;
            } else {
                $this.$refs.workCharEvlAnal.openPopup(srvyNo, srvyRd, trgtUserId);
            }

        },
        onPage(event) {                    
            let $this = this;

            $this.params.currentIndex = event.page;
            $this.searchWorkCharEvlRslt(false);
        },
    },
    computed: {
    
    },
    watch: {
        // selectedSrvyNm: function(newVal) {
        // },
        // selectedSrvyEnfcYy: function(newVal) {
        // }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
