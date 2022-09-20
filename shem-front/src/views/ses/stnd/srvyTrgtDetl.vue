<template>
    <div class="popup_wrap">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="closePopup"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <!-- 설문 선택 영역 -->
            <div class="authority_search">
                <ul class="search_list">
                    <!--시행 연도제거
                         <li>
                            <span class="dot_text">시행 연도</span><br>
                        <Dropdown 
                        v-model="srvyInfo.srvyEnfcYy" :options="codes.srvyEnfcYyList"  optionLabel="cdNm"   optionValue="cdVal" placeholder="시행연도" @change="selectSrvyEnfcYy"/> 
                    </li>-->
                    <li>
                        <span class="dot_text">설문 구분</span><br>
                        <Dropdown v-model="srvyInfo.srvyDivCd" :options="codes.srvyDivCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="selectSrvyDivCd"/>
                    </li>
                    <li>
                        <span class="dot_text">설문 명</span><br>
                        <Dropdown v-model="srvyInfo.srvyNo" :options="codes.srvyNmList" optionLabel="srvyNm"  optionValue="srvyNo" v-on:change="changeSrvyNm"/>
                    </li>
                    <li>
                    </li>
                </ul>
            </div>
            <br>
            <div class="authority_popup suvy_target_wrap">
                <!-- OrgPersonTree-->
                <div class="tree_wrap left">
                    <div class="tree_h" style="height:430px;" >
                        <OrgPersonTree ref="orgTree" selection-mode="checkbox" @onNodeSelect="onNodeSelect" @onNodeUnselect="onNodeUnselect"></OrgPersonTree>
                    </div>
                    <a class="btn_next_m" v-on:click="saveSrvyTrgt">저장</a>
                </div>
                <!-- DataTable -->
                <div class="border_box right" style="width:70%; height:520px;">
                     <ul class="search_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.trgtUserOrgFullNm" placeholder="소속" v-on:keyup.enter="searchSrvyTrgt(true)"/>
                            <!-- <a class="tree_btn" v-on:click="showYn= true">검색</a> -->
                        </li>
                        <li>
                            <span class="dot_text">성명</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.trgtUserNm" placeholder="성명" v-on:keyup.enter="searchSrvyTrgt(true)"/>
                        </li>
                        <!-- <li>
                            <span class="dot_text">ID</span><br>
                            <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model.trim="params.trgtUserId" placeholder="ID" v-on:keyup.enter="searchSrvyTrgt(true)"/>
                        </li> -->
                        <li>
                            <Button label="검색" class="authority_btn p-button-sm" v-on:click="searchSrvyTrgt(true)" />
                        </li>
                    </ul>
                    <br><br>
                    <div class="suvy_target">
                        <!-- 설문대상 조회목록 -->
                        <DataTable  
                            class="p-datatable-sm"  
                            dataKey="id1"
                            :paginator="true"
                            v-model:rows="paging.rowCount"
                            :rowsPerPageOptions="paging.rowsPerPageOptions" 
                            responsiveLayout="scroll"
                            v-model:first="srvyTrgtInfo.first"
                            v-model:selection="srvyTrgtInfo.selectedData"

                            :value="srvyTrgtInfo.srchRsltList"
                            :lazy="true" 
                            :totalRecords="srvyTrgtInfo.totalCount"
                            @page="onPageSrvyTrgt($event)"
                            :rowHover="true" 
                        >   
                            <ColumnGroup type="header">
                                <Row>
                                    <Column style="width:6%">
                                        <template #header>
                                            <Checkbox v-model="srvyTrgtInfo.selectAllYn" :binary="true" true-value="Y" false-value="N" v-on:change="selectAll" />
                                        </template>
                                    </Column>
                                    <Column v-for="col of srvyTrgtInfo.colModels" :key="col.field" :header="col.header" :hidden="col.hidden"  :headerStyle="col.headerStyle"></Column>
                                </Row>
                            </ColumnGroup>
                            <Column field="result" header="선택">
                                <template #body="{data}">
                                    <Checkbox :name="data" v-model="data.checkedYn" :binary="true" true-value="Y" false-value="N" ></Checkbox>
                                </template>
                            </Column>  
                            <Column v-for="col of srvyTrgtInfo.colModels" :key="col.field" :field="col.field" :hidden="col.hidden" :bodyStyle="col.bodyStyle" :headerStyle="col.headerStyle"></Column>
                            <template #empty>
                                {{paging.noData}}
                            </template>
                        </DataTable>
                    </div>
                    <a class="btn_next_m" v-on:click="delData">삭제</a>
                </div>
            </div>
            <a class="btn_next_m" v-on:click="closePopup">닫기</a>
        </div>
    </div>
</template>

<script>
import baseMixins    from '@/views/mixins/baseMixins.vue'    
import {SessionUtil} from '@/utils/sessionUtil';
import InputText     from 'primevue/inputtext' 
import Dropdown      from 'primevue/dropdown'
import Checkbox      from 'primevue/checkbox'
import DataTable     from 'primevue/datatable'
import Row           from 'primevue/row'
import ColumnGroup   from 'primevue/columngroup'
import Column        from 'primevue/column'
import Button        from 'primevue/button'
import { WebUtil }   from '@/utils/webUtil';
import OrgPersonTree from '@/components/orgPersonTree.vue'

export default {
    mixins: [baseMixins],
    components: {
        InputText
      , Dropdown
      , DataTable
      , Column
      , Button
      , ColumnGroup
      , Row
      , Checkbox
      , OrgPersonTree
    },
    data() {
        return {
            params:{
                userId:'' 
              , trgtUserOrgFullNm : '' //대상자_부서_전체_명
              , trgtUserNm        : '' //대상자_명
              , trgtUserId        : '' //대상자_ID  
              , saveYn            : 'N'
            },
            srvyInfo:{            
                srvyEnfcYy: ''             //설문_시행_년             
              , srvyDivCd : ''             //설문_구분_코드
              , srvyNo    : ''             //설문_번호
              , divCd     : 'srvyTrgt' //설문명_조회_시_구분_코드
            },
            //설문대상정보
            srvyTrgtInfo:{
                paging        : 'Y'
              , currentIndex  : 0
              , totalCount    : 0
              , first         : 0
              , colModels     : []
              , srchRsltList  : [] //조회_결과_리스트
              , trgtPersonList: [] //대상_사람_별_리스트
              , selectedData  : [] //선택 리스트
              , insertList    : [] //저장 리스트
              , selectAllYn   :'N'
            },
            codes:{
                srvyEnfcYyList: [] //설문_시행_년_리스트
              , srvyDivCdList : [] //설문_구분_코드_리스트
              , srvyNmList    : [] //설문_명_리스트

            }
        }
    },
    methods: {
        init() 
        {
            let $this = this;
            $this.initData();
        },
        initData() 
        {
            let $this = this;
            $this.initcodes();
            $this.initGridSrvyTrgt();
            
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {   
                $this.params.userId     = userInfo.userId;
            }
        },
        initcodes() 
        {
            let $this = this;
            //시행 연도 제거 
            //$this.getCurYrList(5, $this.codes.srvyEnfcYyList);            // 시행년도 
            $this.getCmonCdList("SRVY_DIV_CD", $this.codes.srvyDivCdList); // 설문구분
            $this.searchSrvyNm();
        }
        //시행_연도-선택 제거
        // selectSrvyEnfcYy()
        // {
        //     let $this = this;
        //     $this.srvyInfo.srvyDivCd = '' ;
        //     $this.srvyInfo.srvyNo    = '' ;
        // }, 
       , async openPopup(_srvyNo, _srvyDivCd)
         {
                let $this = this;
                
                $this.srvyInfo.srvyDivCd = _srvyDivCd;
                $this.srvyInfo.srvyNo    = _srvyNo;

                $this.searchSrvyTrgt(true);
        }
        //설문_명 조회
      , searchSrvyNm()
        {
            let $this  = this;
            const params = _.cloneDeep($this.srvyInfo);

            $this.codes.srvyNmList = [];

            $this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' )
                {
                    response.data.rtnData.srvyNmList.forEach(item=>$this.codes.srvyNmList.push({srvyNm:item.srvyNm, srvyNo:item.srvyNo, srvyDivCd:item.srvyDivCd}));
                }
                else
                {
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        },
        //설문_구분_선택
        selectSrvyDivCd()
        {
            let $this = this;
            $this.srvyInfo.srvyNo = '' ;
            $this.searchSrvyNm();
        },
        //설문_명 선택
        async changeSrvyNm()
        {
            let $this = this;
            //설문_구분_역선택
            let _srvyDivCd = $this.codes.srvyNmList.filter(item=> item.srvyNo == $this.srvyInfo.srvyNo);
            $this.srvyInfo.srvyDivCd = (_srvyDivCd[0].srvyDivCd);

            // $this.$refs.orgTree.initData();
            await $this.searchSrvyTrgt(true);
        },
        //설문대상 그리드 init
        initGridSrvyTrgt()
        {
            let $this = this;
            $this.srvyTrgtInfo.colModels  = 
            ([  
                {field: "trgtUserOrgFullNm" , header: "소속"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }                                    },
                {field: "trgtUserNm"        , header: "성명"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle:{ 'width':'16%' }     },
                {field: "titleNm"           , header: "직급"    , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}, headerStyle:{ 'width':'16%' }     },
                // {field: "trgtUserId"        , header: "ID"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'left'  }, headerStyle:{ 'width':'16%' }     },
            ]);
        },
        //설문대상 조회
        async searchSrvyTrgt (isSearch)
        {
            let $this = this;    
            if($this.valid() == false)
            {
                return false;
            }

            $this.srvyTrgtInfo.srchRsltList = [];

            if ( isSearch ) 
            {
                $this.srvyTrgtInfo.currentIndex = 0;
                $this.srvyTrgtInfo.first        = 0;
            }
            let params = {
                'paging'            : $this.paging.paging       
              , 'rowCount'          : $this.paging.rowCount     
              , 'currentIndex'      : $this.srvyTrgtInfo.currentIndex 
              , 'totalCount'        : $this.srvyTrgtInfo.totalCount   
              , 'srvyNo'            : $this.srvyInfo.srvyNo
              , 'trgtUserOrgFullNm' : $this.params.trgtUserOrgFullNm //조회자_부서_전체_명
              , 'trgtUserNm'        : $this.params.trgtUserNm        //조회자_명
              , 'trgtUserId'        : $this.params.trgtUserId        //조회자_ID
            }
            await $this.doPost("/ses/stnd/srvyTrgtMng/searchSrvyTrgtDetlList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                { 
                    $this.srvyTrgtInfo.srchRsltList = response.data.rtnData.srchRsltList;
                    $this.srvyTrgtInfo.totalCount   = response.data.totalCount;

                    _.forEach($this.srvyTrgtInfo.srchRsltList, function(rslt)
                    {
                        rslt['checkedYn'] = 'N';
                    });
                    
                    console.log($this.srvyTrgtInfo.srchRsltList);
                }
                else
                {
                    $this.srvyTrgtInfo.totalCount = 0;
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        },
        onPageSrvyTrgt(event) 
        {
            this.srvyTrgtInfo.currentIndex = event.page;
            this.searchSrvyTrgt(false);
        },
        //설문대상 저장
        saveSrvyTrgt()
        {
            let $this  = this;
            console.log('jcw')
            
            $this.srvyTrgtInfo.insertList = [];
            const extractKeys = $this.$refs.orgTree.extractKeys();
            if($this.valid()===false)
            {
                return false;
            }
            if(extractKeys==null || extractKeys.length==0)
            {
                $this.alert("대상을 선택해 주세요")
                return false;
            }else
            {
                _.forEach(extractKeys, function(trgtUserId){
                    
                    let idx = _.findIndex($this.srvyTrgtInfo.insertList, trgtUserId);
                    if(idx == -1)
                    {
                        let trgtUserInfo = {'socialPerId': trgtUserId}
                        $this.srvyTrgtInfo.insertList.push(trgtUserInfo);
                    }
                })   
            }
            let params = {
                'insertList' : $this.srvyTrgtInfo.insertList
              , 'srvyNo'     : $this.srvyInfo.srvyNo  
            }
            console.log('어디');
            $this.doPost("/ses/stnd/srvyTrgtMng/saveSrvyTrgtData.ss", params).then(function(response){
                if(response.data.rtnCd == '00')
                {
            console.log('어디:저장완료');
                    $this.params.saveYn = 'Y'
                    $this.alert('저장 완료되었습니다');
                    $this.$refs.orgTree.initData();
                    $this.searchSrvyTrgt(true);
                }else
                {
                    //$this.alert(response.data.rtnMsg);    
                }
            })
        },
        //설문대상 삭제
        delData()
        {
            let $this = this;
            if($this.valid() == false)
            {
                return false;
            }
            
            $this.srvyTrgtInfo.selectedData = $this.srvyTrgtInfo.srchRsltList.filter(item => item.checkedYn == 'Y');

            if($this.srvyTrgtInfo.selectedData.length==0)
            {
                $this.alert('대상을 선택해 주세요')
                return false;
            }
            let params = {
                'srvyNo'       : $this.srvyInfo.srvyNo
              , 'selectedData' : $this.srvyTrgtInfo.selectedData 
            }
            $this.doPost("/ses/stnd/srvyTrgtMng/deleteSrvyTrgtData.ss", params).then(function(response)
            {
                
                if(response.data.rtnCd =='00')
                {                    
                    $this.searchSrvyTrgt(); 
                    $this.alert("삭제 완료되었습니다");
                    $this.$refs.orgTree.initData();
                    $this.srvyTrgtInfo.selectedData = [];
                    if($this.srvyTrgtInfo.selectAllYn == 'Y'){
                        $this.srvyTrgtInfo.selectAllYn = 'N'
                    }

                }else{
                    //$this.alert(response.data.rtnMsg);
                }
            })
        },       
        selectAll()
        {
            let $this = this;
            if($this.srvyTrgtInfo.selectAllYn == 'Y')
            {
                $this.srvyTrgtInfo.srchRsltList.forEach(item => item.checkedYn = 'Y')
            }else
            {
                $this.srvyTrgtInfo.srchRsltList.forEach(item => item.checkedYn = 'N')
            }

        },
        valid()
        {
            let $this = this;
            if(WebUtil.isNull($this.srvyInfo.srvyNo))
            {
                $this.alert("설문을 선택해주세요");
                return false;
            }
            return true;
        },
        //부서 선택 시
        selectOrg: function(node)
        {
            let $this    = this;
            const params = { 'ordId' : node.key }
            
            $this.doPost("/ses/stnd/srvyTrgtMng/searchTrgtPerson.ss", params).then(function(response)
            {   
                if ( response.data.rtnCd === '00' )
                {
                    $this.srvyTrgtInfo.trgtPersonList = response.data.rtnData.trgtPersonList;
                }
                else
                {
                    //$this.alert(response.data.rtnMsg);    
                }
            });
        },  
        unSelectOrg: function(node)
        {

        },
        onNodeSelect: function(node)
        {
            let $this = this;
            $this.srvyTrgtInfo.insertList.push(node);
        },
        onNodeUnselect: function(node)
        {
            let $this = this;
                let idx = _.findIndex($this.srvyTrgtInfo.insertList, node);
                $this.srvyTrgtInfo.insertList.splice(idx, 1);
        },
        //닫기
        closePopup()
        {
            let $this = this;
            $this.$parent.closePopup($this.params.saveYn, $this.srvyInfo.srvyNo, $this.srvyInfo.srvyDivCd);
        },
    },
    mounted() {
        let $this = this;
        $this.init();
        //openPopup(_srvyNo, _srvyDivCd) 실행 시 넘겨받은 값 $this.srvyInfo.srvyNo에 들어가지 않음
        //중복 제외 저장
        //저장 안 됨
    }  
};
</script>