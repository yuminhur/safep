<template>
    <div class="w1800 cont center">
        <div class="tit_a">직무스트레스 참고치 관리</div>
        <br><br>
        <div class="border_box_n" style="margin-bottom:20px">
            <ul class="search_list">
                <li>
                    <span class="dot_text">참고치 구분</span><br>
                    <Dropdown v-model="params.refDivCd" :options="codes.refDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="내부/공단" />
                </li>
                <li>
                    <span class="dot_text">참고치 명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model.trim="params.refNm" placeholder="2022 공단 참고치" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="box_wrap">
            <div class="border_box left">
                <DataTable 
                    :paginator="false"
                    responsiveLayout="scroll"
                    :value="codes.refBaseList"
                    :lazy="true" 
                    :rowHover="true" 
                    :resizableColumns="true"
                >
                    <template #header>
                        <div style="text-align:right">
                            <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:6%">
                                <template #header>
                                    <Checkbox name="" value="" v-model="codes.selectList" />
                                </template>
                            </Column>
                            <Column header="참고치 구분" />
                            <Column header="참고치명" />
                            <Column header="질문유형그룹" />
                        </Row>
                    </ColumnGroup>
                    <Column>
                        <template #body>
                            <Checkbox name="" value="" v-model="codes.selectList" />
                        </template>
                    </Column>
                    <Column style="width:18%;">
                        <template #body="{data}">
                             <Dropdown v-model="data.refDivCd" :options="codes.refDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="공단/회사" />
                        </template>
                    </Column>
                    <Column style="width:38%;">
                        <template #body="{data}">
                             <InputText v-model="data.refNm" :options="cities" optionLabel="name" placeholder="직무스트레스 평가유형" />
                        </template>
                    </Column>
                    <Column style="width:38%;">
                        <template #body="{data}">
                             <Dropdown v-model="data.qustTypeGrpNo" :options="codes.qustTypeGrpList" optionLabel="qustTypeGrpNm" optionValue="qustTypeGrpNo" placeholder="질문유형그룹" />
                        </template>
                    </Column>
                </DataTable>
                <a class="btn_next_m">저장</a>
            </div>

            <div class="border_box right">
                <!-- <DataTable :value="customers">
                    <template #header>
                        <div class="table_header_wrap_l" style="margin-bottom:0.6rem;">
                            <div>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="성별" />
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column header="질문유형" />
                            <Column header="하위25%" />
                            <Column header="하위50%" />
                            <Column header="상위50%" />
                            <Column header="상위25%" />
                        </Row>
                    </ColumnGroup>
                    <Column field="qustName"></Column>
                    <Column field="top25"></Column>
                    <Column field="top25"></Column>
                    <Column field="top25"></Column>
                    <Column field="top25"></Column>
                </DataTable> -->
                <a class="btn_next_m">저장</a>
            </div>
        </div>
    </div>
</template>
<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import InputText from 'primevue/inputtext'
import Dropdown from 'primevue/dropdown'
import DataTable from 'primevue/datatable'
import Row from 'primevue/row'
import ColumnGroup from 'primevue/columngroup'
import Checkbox from 'primevue/checkbox'
import Column from 'primevue/column'

export default {
    components: {
        InputText
      , Dropdown 
      , DataTable
      , Row
      , ColumnGroup
      , Column
      , Checkbox
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params:{
                refDivCd      : '' //참고치_구분_코드 
              , refNm         : '' //참고치_명
              , qustTypeGrpNo : '' //질문_유형_그룹_번호
            },
            codes:{
                refDivCdList   : [] //참고치_구분_리스트  
              , refBaseList    : [] //참고치_기본_리스트
              , selectList     : [] //참고치_기본_선택_리스트
              , deleteList     : [] //참고치_기본_삭제_리스트
              , refDetlList    : [] //참고치_상세_리스트
              , qustTypeGrpList: [] //질문_유형_그룹_리스트
            }
            
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initData();
            $this.initCodeList();
            $this.searchRefBaseList()
        },
        initData()
        {

        },
        initCodeList: function()
        {
            let $this = this;
            $this.getCmonCdList("REF_DIV_CD", $this.codes.refDivCdList); //참고치_구분_코드_리스트
            $this.searchRefBaseList();
        },
        //질문유형그룹 조회
        searchQustTypeGrpList: function()
        {
            let $this = this;
            let params = null;
            $this.doPost("/ses/stnd/jobStrsEvlRefMng/searchQustTypeGrpList.ss", params).then(function(response)
            {
                if(response.data.rtnCd== '00')
                {
                    $this.codes.qustTypeGrpList = response.data.rtnData.qustTypeGrpList;
                }else
                {
                    $this.alert(response.data.rtnMsg);
                }

            })
        },  
        //참고치기본 조회
        searchRefBaseList: function()
        {
            let $this  = this;
            let params = _.cloneDeep($this.params);
            $this.doPost("/ses/stnd/jobStrsEvlRefMng/searchRefBaseList.ss", params).then(function(response){

                if(response.data.rtnCd === '00')
                {
                    $this.codes.refBaseList = response.data.rtnData.refBaseList;
                }
                else
                {
                    $this.alert(response.data.rtnMsg);
                }

                console.log($this.codes.qustTypeGrpList);

            })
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
}
</script>
