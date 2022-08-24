<template>
    <div class="w1200 cont center">
        <!-- <button @click="saveTest()">직무스트레스 결과 저장 테스트</button>
        <button @click="srchTest()">직무스트레스 결과 저장용 데이터 조회 테스트</button>
        {{testData}} -->
        <div class="tit_a">직무 스트레스 평가 결과조회</div>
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
            <a class="btn_next_m" @click="searchJobStrsEvlRslt(true)">검색</a>
        </div>
        <div class="border_box">
            <DataTable
                ref="dt"
                dataKey="id"
                :value="rsltDataList" 
                :lazy="true" 
                :paginator="true" 
                :rows="params.rowCount"
                :totalRecords="params.totalCount"
                :rowsPerPageOptions="paging.rowsPerPageOptions"
                v-model:first="params.first"
                :rowHover="true" 
                :resizableColumns="true"
                @page="onPage($event)"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <ColumnGroup type="header">
                    <Row>
                        <Column header="성명"       field="empNm"/>
                        <Column class="part" header="소속"       field="blngOrg"/>
                        <Column header="시행연도"   field="srvyEnfcYy"/>
                        <Column header="평가명"     field="srvyNm"/>
                        <Column header="점수"       field="avgVal"/>
                        <Column header="참고치"     field="refVal"/>
                        <Column header="결과"       field="rsltCntn"/>
                        <Column header="분석표"     />
                        <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'">
                        <Column header="재평가"     />
                        </template>
                    </Row>
                </ColumnGroup>
                <Column field="empNm" class="table_name">
                    <template #body="rslt">
                            <div class="table_pf">
                                <div><img :src="require('@/static/img/custom/profile.png')" /></div>
                                <div>
                                    <b>{{rslt.data.empNm}}&nbsp;{{rslt.data.titleNm}}</b>
                                    <!-- <br> <span>{{rslt.data.levelNm}}</span> --> <!-- 김민석 과장 요청으로 주석 -->
                                </div>
                            </div>
                    </template>
                </Column>
                <Column field="blngOrg" class="part"></Column>
                <Column field="srvyEnfcYy"></Column>
                <Column field="srvyNm"></Column>
                <Column field="avgVal" ></Column>
                <Column field="refVal" ></Column>
                <Column field="rsltCntn">
                    <template #body="rslt">
                            <div class="table_pf" style="text-align:left;">
                                <div v-if="!!rslt.data.refVal">
                                    귀하의 항목별 점수와 참고치는 <strong>{{rslt.data.refVal}}</strong>입니다.
                                    <br>점수가 <strong>{{rslt.data.str1}}</strong> 직무스트레스가 상대적으로
                                    <br><strong>{{rslt.data.str2}}</strong> 것을 의미합니다. 각 항목별 참고치의
                                    <br>점수가 낮은 방향으로 <strong>유지</strong>가 필요합니다.
                                </div>
                            </div>
                    </template>
                
                </Column>
                <Column>
                    <template #body="rslt">
                        <Button :disabled="rslt.data.avgVal==null" type="button" label="보기" class="p-button-primary" @click="openAnal(rslt.data.srvyNo, rslt.data.srvyRd, rslt.data.trgtUserId)"></Button>
                    </template>
                </Column>
                <template v-if="params.roleCd=='SYS' || params.roleCd=='OPER' || params.cheifYn=='Y'">
                <Column>
                    <template #body="rslt">
                        <Button :disabled="rslt.data.retryAbleYn!='Y'" type="button" label="재평가" class="p-button-secondary" @click="saveSrvyRetry(rslt)"></Button>
                    </template>
                </Column>
                </template>
            </DataTable>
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
    
    import InputText        from 'primevue/inputtext';
    import Dropdown         from 'primevue/dropdown';
    import Button           from 'primevue/button';
    import RadioButton      from 'primevue/radiobutton';
    import DataTable        from 'primevue/datatable';
    import ColumnGroup      from 'primevue/columngroup';
    import Column           from 'primevue/column';
    import Row              from 'primevue/row';
    import JobAnal          from '@/views/ses/srvy/jobStrsEvlAnal.vue';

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
            JobAnal
        },
        data() {
            return {
                list: 'none',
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
                selectedSrvyNm: [{key: '', val:''}],
                selectedSrvyEnfcYy: [{key: '', val:''}],
                rsltDataList:   [],
                srvyNmList:     [],
                srvyEnfcYyList: [],
                cmonSrchAuth:   [],
                testData: {}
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
            // // jcw Test Logic
            // srchTest() {
            //     let $this = this;

            //     const test = $this.params;
            //     test.srvyNo = '2';
            //     test.srvyRd = '1';
            //     test.trgtUserId = 'yongjun.shin';

            //     console.log("jcw 직무 조회 테스트 test :: ", test);

            //     $this.doPost('/ses/srvy/jobStrsEvlAnal/searchJobStrsEvlRsltTdo.ss', test).then(function(response) {
            //         console.log("jcw 직무스트레스 결과 저장용 데이터 조회 테스트~~!!! response :: ", response);
    
            //         if(response.data["rtnCd"] == '00') {
            //             $this.testData = response.data.rtnData.result;
            //         }                    
            //     },
            //     function(error) {
            //         $this.alert(error.response.data["rtnMsg"]);
            //     });  

            // },
            // // jcw Test Logic
            // saveTest() {
            //     let $this = this;

            //     const test = $this.params;
            //     // $this.params.srvyNo = this.srvyNo;
            //     // $this.params.srvyRd = this.srvyRd;
            //     // $this.params.trgtUserId = this.trgtUserId;
            //     test.srvyNo = '2';
            //     test.srvyRd = '1';
            //     test.trgtUserId = 'yongjun.shin';

            //     console.log("jcw 직무 저장 테스트 test :: ", test);

            //     $this.doPost('/ses/srvy/jobStrsEvlAnal/saveJobStrsEvlRsltTest.ss', test).then(function(response) {
            //         console.log("jcw 직무스트레스 결과 저장 테스트~~!!! response :: ", response);
            //     },
            //     function(error) {
            //         $this.alert(error.response.data["rtnMsg"]);
            //     });  

            // },
            enterKey: function()
            {
                let $this = this;
                $this.searchJobStrsEvlRslt(true);
            },
            searchCmonCdList: function() {
                let $this = this;

                this.getCmonCdList("SRVY_SRCH_AUTH", $this.cmonSrchAuth, function(data) {         
                    $.each(data, function(index, item) {
                        if($this.params.userId == item.cdVal) {
                            $this.params.srchAuthYn = 'Y';
                        }
                    })
                    $this.searchJobStrsEvlRslt(true);
                });
            },
            searchCdList: function() {
                let $this = this;

                $this.srvyNmList = [];
                $this.srvyEnfcYyList = [];

                $this.doPost('/ses/srvy/jobStrsEvlRsltSrch/searchCdList.ss').then(function(response) {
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
            searchJobStrsEvlRslt: function(clickYn) {
                let $this = this;

                if(clickYn) {
                    $this.params.currentIndex = 0;
                    $this.params.first        = 0;
                }
                
                const params = $this.params;

                params.trgtOrgNm    = $this.selectedOrgId;
                params.trgtEmpNm    = $this.selectedEmpNm;
                params.srvyEnfcYy   = $this.selectedSrvyEnfcYy.key;
                params.srvyNm       = $this.selectedSrvyNm.key;
                
                if(WebUtil.isNotNull(params)) {
                    $this.doPost('/ses/srvy/jobStrsEvlRsltSrch/searchJobStrsEvlRslt.ss', params).then(function(response) {
                        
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
            saveSrvyRetry: function(rslt) {
                let $this = this;
                const params = rslt.data;

                if(!confirm([params.empNm + " 직원을 재평가 처리 하시겠습니까?"])) {
                    return false;
                }	

                $this.doPost("/ses/srvy/jobStrsEvlRsltSrch/saveSrvyRetry.ss", params).then(function (response) {

                    if(response.status == '200') {
                        $this.searchJobStrsEvlRslt(true);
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
                    $this.$refs.jobStrsEvlAnal.openPopup(srvyNo, srvyRd, trgtUserId);
                }

            },
            onPage(event) {                    
                let $this = this;

                $this.params.currentIndex = event.page;
                $this.searchJobStrsEvlRslt(false);
            },
        },
        computed: {
        
        },
        watch: {

        },
        mounted: function() {
            let $this = this;
            $this.init();
        }   
    };
</script>