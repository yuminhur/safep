<template>
    <div class="wrap">
        <div class="wrap_cont jobstrs">
            <div class="group_tree_wrap left">
                <div class="group_tree">
                    <OrgPersonTree
                        selection-mode="single"
                        @onNodeSelect="onNodeSelect"
                        :set-init-data="true"
                    >
                    </OrgPersonTree>
                </div>
            </div>
            <div class="w1600 border_box left srch">
                <div class="tit_d">직무스트레스 평가 결과</div>
                <div class="wrap_chart" style="height: calc(100vh - 143px)">
                    <!-- <DataTable 
                        :value="customers" 
                        :paginator="true" 
                        :rows="10"
                        paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                        :rowsPerPageOptions="[10,20,50]" 
                        responsiveLayout="scroll" 
                        currentPageReportTemplate="Showing {first} to {last} of {totalRecords}"> -->

                    <DataTable
                        ref="dt"
                        dataKey="id"
                        :value="rsltDataList"
                        :scrollable="true"
                        scrollHeight="flex"
                        :lazy="true" 
                        :paginator="true" 
                        v-model:rows="paging.rowCount"
                        :totalRecords="params.totalCount"
                        :rowsPerPageOptions="paging.rowsPerPageOptions"
                        responsiveLayout="scroll" 
                        v-model:first="params.first"
                        :rowHover="true" 
                        :resizableColumns="true"
                        @page="onPage($event)"
                        currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">

                    

                    <!-- <template #header>
                        <div style="overflow: hidden;">
                            <div class="excel_btn">
                                <span>정렬개수 : </span>
                                <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                            </div>
                            <div class="search_area">
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="평가명" />
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="전체/실시/미실시" />
                                <Button label="검색" class="p-button-sm" v-on:click="searchWorkCharRprtList(true)"></Button>
                            </div>
                        </div>
                    </template> -->

                    <!-- <ColumnGroup type="header">
                        <Row>
                            <Column header="인사정보" field="name" style="width:20%"/>
                            <Column header="점수" style="width:7%"/>
                            <Column header="참고치" style="width:7%"/>
                            <Column header="결과" style="width:44%"/>
                            <Column header="분석표" style="width:10%"/>
                            <Column header="재평가" style="width:10%"/>
                        </Row>
                    </ColumnGroup> -->
                
                    <!-- <ColumnGroup type="header">
                        <Row>
                            <Column header="인사정보" field="name" style="width:20%"/>
                            <Column header="점수" style="width:7%"/>
                            <Column header="참고치" style="width:7%"/>
                            <Column header="결과" style="width:44%"/>
                            <Column header="분석표" style="width:10%"/>
                            <Column header="재평가" style="width:10%"/>
                        </Row>
                    </ColumnGroup> -->

                    <!-- <Column field="name">
                        <template #body="rlst">
                            <div class="table_pf">
                                <div><img :src="require('@/static/img/custom/profile.png')" /></div>
                                <div>
                                    <b>{{rlst.data.name}}</b>
                                    <span>{{rlst.data.titleNm}}</span>
                                </div>
                            </div>
                        </template>
                    </Column> -->
                    <!-- <Column field="score"></Column>
                    <Column field="refer"></Column> -->

                    <!-- <Column>
                        <template #body="rlst">
                            귀하의 항목별 점수와 참고치는 <b>{{rlst.data.refer}}</b>입니다.<br>
                            점수가 <b>{{rlst.data.txt1}}</b> 직무스트레스가 상대적으로 상대적으로 <b>{{rlst.data.txt2}}</b> 것을 의미합니다.<br>
                            각 항목별 참고치의 점수가 낮은 방향으로 <b>{{rlst.data.txt3}}</b>가 필요합니다.
                        </template>
                    </Column> -->


                    <!-- 엑셀 다운로드 -->
                    <template #header>
                        <div style="overflow: hidden;">
                            <div class="excel_btn">
                                <span>정렬개수 : </span>
                                <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                            </div>
                            <div class="search_area">
                                <!-- <Dropdown v-model="selectedSrvyEnfcYy"   :options="srvyEnfcYyList"      optionLabel="val"  @keyup.enter="enterKey()"/> -->
                                <Dropdown v-model="selectedSrvyNm"       :options="srvyNmList"          optionLabel="val"  @keyup.enter="enterKey()"/>
                                <Dropdown v-model="selectedSrvyPrcsStat" :options="srvyPrcsStatList"    optionValue="cdVal" optionLabel="cdNm" placeholder="완료/미완료" />
                                <Button label="검색" class="p-button-sm" @click="searchJobStrsEvlRslt(true)"></Button>
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column header="인사정보"   field="empNm"    style="width:24%"/>
                            <Column header="점수"       field="avgVal"   style="width:7%"/>
                            <Column header="참고치"     field="refVal"   style="width:7%"/>
                            <Column header="결과"       field="rsltCntn" style="width:41%"/>
                            <Column header="분석표"     :style="{wdith : (params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'? '10%': '20%')}"/>
                            <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.roleCd=='SOPER' || params.cheifYn=='Y'">
                            <Column header="재평가"     style="width:10%"/>
                            </template>
                        </Row>
                    </ColumnGroup>
                    <Column field="empNm" style="width:24.04%">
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
                    <Column field="avgVal" style="width:7%"></Column>
                    <Column field="refVal" style="width:7%"></Column>
                    <Column field="rsltCntn" style="width:41%; padding:0.65rem !important;" class="strs_result">
                        <template #body="rslt">
                            <template v-if="rslt.data.refVal">
                                <div>
                                귀하의 항목별 점수와 참고치는 <strong>{{rslt.data.refVal}}</strong>입니다.<br>
                                점수가 <strong>{{rslt.data.str1}}</strong> 직무스트레스가 상대적으로 <strong>{{rslt.data.str2}}</strong> 것을 의미합니다.
                                <br>각 항목별 참고치의 점수가 낮은 방향으로 <strong>유지</strong>가 필요합니다.
                                </div>
                            </template>
                        </template>                
                    </Column>


                    <Column :style="{ width :( params.roleCd =='SYS' || params.roleCd =='OPER' || params.roleCd=='SOPER' || params.cheifYn =='Y' ? '11%' : '21%')}" >
                        <template #body="rslt">
                            <Button :disabled="rslt.data.avgVal==null" type="button" label="보기" class="p-button-primary" @click="openAnal(rslt.data.srvyNo, rslt.data.srvyRd, rslt.data.trgtUserId)"></Button>
                        </template>
                    </Column>
                    <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.roleCd=='SOPER' || params.cheifYn=='Y'">
                    <Column style="width:10%">
                        <template  #body="rslt">
                            <Button :disabled="rslt.data.retryAbleYn!='Y'" type="button" label="재평가" class="p-button-secondary" @click="saveSrvyRetry(rslt)"></Button>
                        </template>
                    </Column>
                    </template>
                    <template #empty>
                        <div class="nodata_alret">{{noData}}</div>
                    </template>
                </DataTable>
            </div>
            </div>
        </div>
    </div>        
    <JobAnal
        ref="jobStrsEvlAnal" 
        :srvyNo="anal.srvyNo"
        :srvyRd="anal.srvyRd"
        :trgtUserId="anal.trgtUserId"
    >
    </JobAnal>

</template>



<script>

    import baseMixins       from '@/views/mixins/baseMixins.vue';
    import { WebUtil }      from '@/utils/webUtil.js';
    import { SessionUtil}   from '@/utils/sessionUtil.js';
    import { DateUtil }     from '@/utils/dateUtil.js';
    
    import InputText        from 'primevue/inputtext';
    import Dropdown         from 'primevue/dropdown';
    import Button           from 'primevue/button';
    import RadioButton      from 'primevue/radiobutton';
    import DataTable        from 'primevue/datatable';
    import ColumnGroup      from 'primevue/columngroup';
    import Column           from 'primevue/column';
    import Row              from 'primevue/row';
    import JobAnal          from '@/views/ses/srvy/jobStrsEvlAnal.vue';
    import OrgPersonTree    from '@/components/orgPersonTree.vue';

    export default {
        mixins: [baseMixins],
        components: {
            InputText,
            Dropdown,
            Button,
            RadioButton: RadioButton,
            DataTable,
            ColumnGroup,
            Column,
            Row,
            JobAnal,
            OrgPersonTree
        },
        data() {
            return {
                list: 'none',
                params: {
                    srvyNo:         0,
                    srvyRd:         0,
                    empNm:          '',
                    orgId:          '',
                    userId:         '',
                    loginOrgId:     '',
                    loginUserId:    '',
                    roleCd:         '',
                    cheifYn:        '',
                    trgtUserId:     '',
                    trgtOrgNm:      '',
                    trgtEmpNm:      '',
                    srvyEnfcYy:     '',
                    srvyNm:         '',
                    srvyPrcsStatCd: '',
                    srchAuthYn:     'N',
                    first:          0,
                    paging:         'Y',
                    totalCount:     0,
                    rowCount:       5,
                    currentIndex:   0
                },
                anal: {
                    srvyNo:         '',
                    srvyRd:         '',
                    trgtUserId:     ''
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
                testData:               {},
                noData:                 ''
            }
        },
        methods: {
            async init() {
                let $this = this;

                await $this.initData();
                // setTimeout(function() {$this.searchJobStrsEvlRslt(true)}, 600);    
                $this.searchJobStrsEvlRslt(true)
            },
            async initData() {
                let $this = this;

                // $this.params.orgId      = $this.getSessionOrgId();
                let userInfo = SessionUtil.getUserInfo();
                if (WebUtil.isNotNull(userInfo))
                {   
                    $this.params.loginUserId= userInfo.userId;
                    $this.params.loginOrgId = userInfo.orgId;
                    $this.params.empNm      = userInfo.empNm;
                    $this.params.roleCd     = userInfo.roleCd;
                    $this.params.cheifYn    = userInfo.cheifYn;

                    if ( userInfo.cheifYn === 'N' ) {
                        $this.params.userId = $this.params.loginUserId;
                    }
                    $this.params.orgId = $this.params.loginOrgId;
                }
                else {
                    alert("사용자 정보 조회 실패");
                }
                
                await $this.searchCdList();
                await $this.searchCmonCdList();
                
            },
            async searchCmonCdList() {
                let $this = this;

                await this.getCmonCdList("SRVY_SRCH_AUTH", $this.cmonSrchAuth, function(data) {         
                    $.each(data, function(index, item) {
                        if($this.params.loginUserId == item.cdVal) {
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

                await $this.doPost('/ses/srvy/jobStrsEvlRsltSrch/searchCdList.ss').then(function(response) {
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
            searchJobStrsEvlRslt: function(clickYn) {
                let $this = this;

                if(!$this.chkValid()) {
                    return false;
                }

                if(clickYn) {
                    $this.params.currentIndex = 0;
                    $this.params.first        = 0;
                }

                $this.params.rowCount = $this.paging.rowCount;                

                // 시행년도 조회 조건 사용 안하기로 하여 null처리
                $this.params.srvyEnfcYy = null;
                $this.selectedSrvyEnfcYy.key = null;

                const params = $this.params;
                params.trgtOrgNm        = $this.selectedOrgId;
                params.trgtEmpNm        = $this.selectedEmpNm;
                params.srvyEnfcYy       = $this.selectedSrvyEnfcYy.key;
                params.srvyNo           = $this.selectedSrvyNm.key;
                params.srvyPrcsStatCd   = $this.selectedSrvyPrcsStat;

                if(WebUtil.isNotNull(params)) {
                    $this.doPost('/ses/srvy/jobStrsEvlRsltSrch/searchJobStrsEvlRslt.ss', params).then(function(response) {
                        
                        $this.rsltDataList = [];
                        $this.noData = '';
                        if(response.data["rtnCd"] == '00') {

                            if (response.data["rtnData"] && response.data["rtnData"]["rsltDataList"].length > 0) {
                                
                                $.each(response.data["rtnData"]["rsltDataList"], function (index, item) {
                                    $this.rsltDataList.push(item);                                    
                                });
                                $this.params.totalCount = response.data.totalCount;
                                
                            } else {
                                //$this.noData = '조회된 데이터가 없습니다.  ' + DateUtil.getCurrDateTime('YYYY-MM-DD  HH시mm분ss초');
                                $this.noData = '조회 권한이 없습니다.'
                                $this.alert($this.noData);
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
            saveSrvyRetry: function(rslt) {
                let $this = this;
                const params = rslt.data;

                if(!confirm([params.empNm + " 직원을 재평가 처리 하시겠습니까?"])) {
                    return false;
                }	

                $this.doPost("/ses/srvy/jobStrsEvlRsltSrch/saveSrvyRetry.ss", params).then(function (response) {

                    if(response.status == '200') {
                        $this.alert(params.empNm + "직원은 재평가 처리되어 다시 진행 가능합니다.");
                        $this.searchJobStrsEvlRslt(true);
                    } else {
                        $this.alert("재평가 처리 중 오류가 발생하였습니다.");
                    }
                },
                function(error) {
                    $this.alert(error.response.data["rtnMsg"]);
                })
            },
            onNodeSelect: function(node) {
                let $this = this;

                $this.params.orgId  = '';
                $this.params.userId = '';                
                if ( node.div === 'ORG' ) {
                    $this.params.orgId = node.key;
                } else if ( node.div === 'EMP' ) {
                    $this.params.orgId  = node.orgId;
                    $this.params.userId = node.key;
                }

                $this.searchJobStrsEvlRslt(true);
            },
            chkValid: function() {
                let $this = this;
                // if(WebUtil.isNull($this.selectedSrvyEnfcYy.key) || WebUtil.isNull($this.selectedSrvyNm.key)) {
                //     this.alert("시행연도 및 설문명 조회 조건은 필수 입력입니다.");
                //     return false;
                // }
                if(WebUtil.isNull($this.selectedSrvyNm.key)) {
                    this.alert("설문명 조회 조건은 필수 입력입니다.");
                    return false;
                }
                if(WebUtil.isNull($this.params.orgId) && WebUtil.isNull($this.params.userId)) {
                    this.alert('조직도에서 조회할 부서를 선택하세요');
                    return false;
                }
                return true;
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
            enterKey: function() {
                let $this = this;
                $this.searchJobStrsEvlRslt(true);
            },
            openAnal: function(srvyNo, srvyRd, trgtUserId) {            
                let $this = this;

                if(WebUtil.isNull(srvyNo) || WebUtil.isNull(srvyRd) || WebUtil.isNull(trgtUserId)) {
                    return false;
                } else {
                    $this.$refs.jobStrsEvlAnal.openPopup(srvyNo, srvyRd, trgtUserId);
                }

            },
            onPage(event) {                    
                let $this = this;
                $this.params.currentIndex = event.page;
                $this.searchJobStrsEvlRslt(false);
            },
            downExcel: function() {
                let $this   = this;

                if(!$this.chkValid()) {
                    return false;
                }

                $this.params.trgtOrgNm        = $this.selectedOrgId;
                $this.params.trgtEmpNm        = $this.selectedEmpNm;
                $this.params.srvyEnfcYy       = $this.selectedSrvyEnfcYy.key;
                $this.params.srvyNo           = $this.selectedSrvyNm.key;
                $this.params.srvyPrcsStatCd   = $this.selectedSrvyPrcsStat;

                let curDate = DateUtil.getCurrDate('YYYYMMDD');
                let subject = '직무스트레스결과조회_' + curDate + '.xls';
                let params  = _.extend({}, $this.params);

                this.doDownExcel('/ses/srvy/jobStrsEvlRsltSrch/excel.ss', params, subject);
            },
        },
        computed: {
        
        },
        watch: {

        },
        mounted: function() {
            let $this = this;
            $this.init();

            // jcw :: 2022.09.07 
            // 2. 결과 리스트 ORDER BY 확인
        }   
    };
</script>