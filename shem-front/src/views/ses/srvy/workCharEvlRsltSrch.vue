<template>
    <div class="wrap">
        <div class="wrap_cont">
            <div class="group_tree_wrap left">
                <div class="group_tree">
                    <OrgPersonTree
                        selection-mode="single"
                        :set-init-data="true"
                        @onNodeSelect="onNodeSelect">
                    </OrgPersonTree>
                </div>
            </div>
            <div class="w1600 border_box left">
                <div class="tit_d">근로자 안전특성 평가 결과</div>
                <div class="wrap_chart">
                    <DataTable
                        ref="dt"
                        dataKey="id"
                        :value="rsltDataList" 
                        :lazy="true" 
                        :paginator="true" 
                        v-model:rows="paging.rowCount"
                        :totalRecords="params.totalCount"
                        :rowsPerPageOptions="paging.rowsPerPageOptions"
                        v-model:first="params.first"
                        :rowHover="true" 
                        :resizableColumns="true"
                        @page="onPage($event)">

                    <!-- 엑셀 다운로드 -->
                    <template #header>
                        <div style="overflow: hidden;">
                            <div class="excel_btn">
                                <span>정렬개수 : </span>
                                <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                            </div>
                            <div class="search_area">
                                <Dropdown v-model="selectedSrvyEnfcYy"   :options="srvyEnfcYyList"      optionLabel="val"  @keyup.enter="enterKey()"/>
                                <Dropdown v-model="selectedSrvyNm"       :options="srvyNmList"          optionLabel="val"  @keyup.enter="enterKey()"/>
                                <Dropdown v-model="selectedSrvyPrcsStat" :options="srvyPrcsStatList"    optionValue="cdVal" optionLabel="cdNm" placeholder="완료/미완료" />
                                <Button label="검색" class="p-button-sm" v-on:click="searchWorkCharEvlRslt(true)"></Button>
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">

                        <template v-if="!!noData">
                        <Row>
                            <Column header="인사정보"   :rowspan="2" style="width:20%"/>
                            <Column header="안전행동"   :colspan="2" style="width:20%"/>
                            <Column header="불안전행동" :colspan="2" style="width:20%"/>
                            <Column header="안전소양"   :colspan="2" style="width:20%"/>
                            <Column header="분석표"     :rowspan="2" style="width:10%"/>
                            <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'">
                            <Column header="재평가"     :rowspan="2" style="width:10%"/>
                            </template>
                        </Row>
                        <Row>
                            <Column header="평균"/>
                            <Column header="수준"/>
                            <Column header="평균"/>
                            <Column header="수준"/>
                            <Column header="합계"/>
                            <Column header="수준"/>
                        </Row>
                        <Row>
                            <Column header="조회된 데이터가 없습니다." :colspan="9">                            
                            </Column>                  
                        </Row>
                        </template>

                        <template v-else>
                        <Row>
                            <Column header="인사정보"   :rowspan="2" style="width:20%"/>
                            <Column header="안전행동"   :colspan="2" style="width:20%"/>
                            <Column header="불안전행동" :colspan="2" style="width:20%"/>
                            <Column header="안전소양"   :colspan="2" style="width:20%"/>
                            <Column header="분석표"     :rowspan="2" style="width:10%"/>
                            <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'">
                            <Column header="재평가"     :rowspan="2" style="width:10%"/>
                            </template>
                        </Row>
                        <Row>
                            <Column header="평균"/>
                            <Column header="수준"/>
                            <Column header="평균"/>
                            <Column header="수준"/>
                            <Column header="합계"/>
                            <Column header="수준"/>
                        </Row>
                        </template>
                    </ColumnGroup>

                    <Column field="empNm">
                        <template #body="rslt">
                            <div class="table_pf">
                                <div><img :src="IMAGE_URL + rslt.data.trgtUserId" /></div>
                                <div>
                                    <b>{{rslt.data.empNm}}</b>
                                    <span>{{rslt.data.titleNm}}</span>
                                </div>
                            </div>
                        </template>
                    </Column>
                    <!-- <template v-if="!!noData">
                        <Column field="noData" :colspan="1">
                        </Column>
                        <Column>
                        </Column>
                        <Column>
                        </Column>
                        <Column>
                        </Column>
                        <Column>
                        </Column>
                        <Column>
                        </Column>
                    </template> -->
                    <template>
                        <Column field="safeBhvrAvgVal">
                        </Column>
                        <Column field="safeBhvrAvgGrad">
                        </Column>
                        <Column field="iscrBhvrAvgVal">
                        </Column>
                        <Column field="iscrBhvrAvgGrad">
                        </Column>
                        <Column field="safeKnlgVal">
                        </Column>
                        <Column field="safeKnlgGrad">
                        </Column>                            
                    </template>
                            
                    <Column>
                        <template #body="rlst">
                            <Button :disabled="rlst.data.safeBhvrAvgVal==null" type="button" label="보기" class="p-button-primary" @click="openAnal(rlst.data.srvyNo, rlst.data.srvyRd, rlst.data.trgtUserId)"></Button>
                        </template>
                    </Column>
                    <Column>
                        <template #body="rlst">
                            <Button :disabled="rlst.data.retryAbleYn!='Y'" type="button" label="재평가" class="p-button-secondary" @click="saveSrvyRetry(rlst)"></Button>
                        </template>
                    </Column>
                </DataTable>
            </div>
            </div>
        </div>
    </div>
    <WorkAnal
        ref="workCharEvlAnal" 
        :srvyNo="anal.srvyNo"
        :srvyRd="anal.srvyRd"
        :trgtUserId="anal.trgtUserId"
    >
    </WorkAnal>

    <!--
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
                                <div><img :src="IMAGE_URL + rlst.data.trgtUserId" /></div>
                                <div>
                                    <b>{{rlst.data.empNm}}&nbsp;{{rlst.data.titleNm}}</b>
    -->
                                    <!-- <br> <span>{{rlst.data.levelNm}}</span> --> <!-- 김민석 과장 요청으로 주석 -->
    <!--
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
    -->
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue';
import { WebUtil }      from '@/utils/webUtil.js';
import { SessionUtil}   from '@/utils/sessionUtil.js';
import { DateUtil }     from '@/utils/dateUtil.js';

import InputText        from 'primevue/inputtext';
import Dropdown         from 'primevue/dropdown';
import WorkAnal         from '@/views/ses/srvy/workCharEvlAnal.vue';
import DataTable        from 'primevue/datatable';
import ColumnGroup      from 'primevue/columngroup';
import Column           from 'primevue/column';
import Row              from 'primevue/row';
import Button           from 'primevue/button';
import OrgPersonTree    from '@/components/orgPersonTree.vue';
import Template from '@/views/sample/template.vue';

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
        Button,
        OrgPersonTree,
        Template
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
            selectedOrgId:          null,
            selectedEmpNm:          null,
            selectedSrvyNm:         {key: '', val:''},
            selectedSrvyEnfcYy:     {key: '', val:''},
            selectedSrvyPrcsStat:   '',
            rsltDataList:           [],
            srvyNmList:             [],
            srvyEnfcYyList:         [],
            srvyPrcsStatList:       [],
            cmonSrchAuth:           [],
            noData:                 ''
        }
    },
    methods: {
        async init() {
            let $this = this;
            await $this.initData();            
            $this.searchWorkCharEvlRslt(true);
        },
        async initData() {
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

            await $this.searchCdList();
            await $this.searchCmonCdList();
        },
        enterKey: function()
        {
            let $this = this;
            $this.searchWorkCharEvlRslt(true);
        },
        async searchCmonCdList() {
            let $this = this;

            await this.getCmonCdList("SRVY_SRCH_AUTH", $this.cmonSrchAuth, function(data) {         
                $.each(data, function(index, item) {
                    if($this.params.userId == item.cdVal) {
                        $this.params.srchAuthYn = 'Y';
                    }
                })
            });
            await $this.getCmonCdList("SRVY_PRCS_STAT_CD", $this.srvyPrcsStatList, null, 'Y');     
        },
        async searchCdList() {
            let $this = this;

            $this.srvyNmList = [];
            $this.srvyEnfcYyList = [];
            
            await $this.doPost('/ses/srvy/workCharEvlRsltSrch/searchCdList.ss').then(function(response) {
                if(response.data["rtnCd"] == '00') {
                    if (!!response.data["rtnData"]) {                    
                        $.each(response.data["rtnData"]["srvyNmList"], function(index, item){
                            $this.srvyNmList.push({'key': item.srvyNo, 'val': item.srvyNm});
                        }); 
                        $this.selectedSrvyNm = $this.srvyNmList[0];
                        
                        $.each(response.data["rtnData"]["srvyEnfcYyList"], function(index, item){
                            $this.srvyEnfcYyList.push({'key': item.srvyEnfcYy, 'val': item.srvyEnfcYy + '년'});
                        });
                        $this.selectedSrvyEnfcYy = $this.srvyEnfcYyList[0];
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
            
            console.log('jcw :: ');
            if(!$this.chkValid()) {
                return false;
            }

            if(clickYn) {
                $this.params.currentIndex = 0;
                $this.params.first        = 0;
            }
            $this.params.rowCount = $this.paging.rowCount;

            const params = $this.params;

            params.trgtOrgNm    = $this.selectedOrgId;
            params.trgtEmpNm    = $this.selectedEmpNm;
            params.srvyEnfcYy   = $this.selectedSrvyEnfcYy.key;
            params.srvyNm       = $this.selectedSrvyNm.key;

            if(WebUtil.isNotNull(params)) {
                $this.doPost('/ses/srvy/workCharEvlRsltSrch/searchWorkCharEvlRslt.ss', params).then(function(response) {
                    
                    $this.rsltDataList = [];
                    $this.noData = '';
                    if(response.data["rtnCd"] == '00') {

                        if (!!response.data["rtnData"] && response.data["rtnData"]["rsltDataList"].length > 0) {
                            
                            $.each(response.data["rtnData"]["rsltDataList"], function (index, item) {

                                $this.rsltDataList.push(item);
                                
                            });
                            $this.params.totalCount = response.data.totalCount;

                        } else {
                            // $this.rsltDataList.push({
                            //     'noData': '조회된 데이터가 없습니다. ' + DateUtil.getCurrDateTime('YYYY-MM-DD HH시mm분ss초')
                            // });
                            $this.noData = 'Y';
                        }
                        
                        console.log('jcw $this.rsltDataList :: ', $this.rsltDataList);

                    } else {
                        $this.alert(response.data['rtnMsg']);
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
                    $this.alert(params.empNm + "직원은 재평가 처리되어 다시 진행 가능합니다.");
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
        chkValid: function() {
            let $this = this;
            if(WebUtil.isNull($this.selectedSrvyEnfcYy.key) || WebUtil.isNull($this.selectedSrvyNm.key)) {
                this.alert("시행연도 및 설문명 조회 조건은 필수 입력입니다.");
                return false;
            }
            if(WebUtil.isNull($this.selectedSrvyEnfcYy.key) || WebUtil.isNull($this.selectedSrvyNm.key)) {
                this.alert("시행연도 및 설문명 조회 조건은 필수 입력입니다.");
                return false;
            }
            if(WebUtil.isNull($this.params.orgId) && WebUtil.isNull($this.params.userId)) {
                this.alert('조직도에서 조회할 부서를 선택하세요');
                return false;
            }
            return true;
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
        downExcel: function() {
            let $this   = this;

            if(!$this.chkValid()) {
                return false;
            }

            let curDate = DateUtil.getCurrDate('YYYYMMDD');
            let subject = '근로자특성결과조회_' + curDate + '.xls';
            let params  = _.extend({}, $this.params);

            this.doDownExcel('/ses/srvy/workCharEvlRsltSrch/excel.ss', params, subject);
        },
        onNodeSelect: function(node) {
            let $this = this;

            $this.params.orgId  = '';
            $this.params.userId = '';                
            if ( node.div === 'ORG' ) {
                $this.params.orgId = node.key;
            } else if ( node.div === 'EMP' ) {
                $this.params.userId = node.key;
            }

            $this.searchWorkCharEvlRslt(true);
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

        // jcw :: 2022.09.14 
        // 2. 결과 리스트 ORDER BY 확인
    }   
}
</script>
