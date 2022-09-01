<template>
    <DataTable  :paginator="false"
                :value="codes.refDetlList"
                :lazy="true" 
                :rowHover="true" 
                >
        <template #header>
            <div class="table_header_wrap_l" style="margin-bottom:0.6rem;">
                <div>
                    <Dropdown v-model="params.sexCd" :options="codes.sexCdList" optionLabel="cdNm" optionValue="cdVal" v-on:change="selectSexCd"/>
                </div>
            </div>
        </template>
        <ColumnGroup type="header">
            <Row>
                <Column header="유형 구분" />
                <Column v-for="item in codes.qutyDivCdList" v-bind:key="item" :header="item.cdNm+'%'" />
            </Row>
        </ColumnGroup>
        <!--
        <Column v-for="col of codes.colModels" :key="col.field" :field="col.field" :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
        -->
        <Column field="qustTypeNm" />
        <Column v-for="(item, idx) in codes.qutyDivCdList" :key="item" field="valueList" >
            <template #body="row">
                {{row.data.valueList[idx].valFr}}
                {{row.data.valueList[idx].valTo}}
            </template>
        </Column>
    </DataTable>    
    <a class="btn_next_m">저장</a>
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
    name: 'JobStrsEvlRefDetl',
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
                refNo         : '' //참고치_번호
              , refNm         : '' //참고치_명
              , qustTypeGrpNo : '' //질문_유형_그룹_번호
              , sexCd         : 'F' //성별_코드
            },
            codes:{
                qutyDivCdList : [] //사분위_구분_코드_리스트
              , sexCdList     : [] //성별_코드_리스트
              , refDetlList   : [] //참고치_상세_조회_리스트 
              , colModels     : []
            }
            
        }
    },
    methods: {
        init: function() 
        {
            let $this = this;
            $this.initData();
            $this.initCodeList();
        },
        initData: function()
        {
            let $this = this;
        },
        initCodeList: function()
        {
            let $this = this;
            $this.getCmonCdList("QUTY_DIV_CD", $this.codes.qutyDivCdList); //사분위_구분_코드
            $this.getCmonCdList("SEX_CD"     , $this.codes.sexCdList); //성별_코드
        },
        //참고치상세 조회
        searchRefDetlList: function(data)
        {
            let $this = this;
            $this.initGridRefDetlList();

            if(WebUtil.isNotNull(data))
            {
                $this.params.refNo = data.refNo;
            }

            let params = {
                'refNo' : $this.params.refNo
              , 'sexCd' : $this.params.sexCd 
            }
            $this.doPost("/ses/stnd/jobStrsEvlRefMng/searchRefDetlList.ss", params).then(function(response)
            {
                let valueList = [];
                $this.codes.refDetlList = [];
                if(response.data.rtnCd == '00')
                {
                    let qustTypeCd = '';

                    _.forEach(response.data.rtnData.refDetlList, function(refDetl)
                    {
                        let valuInfo =   
                            {   qustTypeCd: refDetl.qustTypeCd
                              , qutyDivCd : refDetl.qutyDivCd
                              , valFr     : refDetl.valFr
                              , valTo     : refDetl.valTo  
                        }

                        valueList.push(valuInfo);

                        if(qustTypeCd != refDetl.qustTypeCd)
                        {
                            let masterInfo =   
                                {   'qustTypeCd' : refDetl.qustTypeCd
                                  , 'qustTypeNm' : refDetl.qustTypeNm
                                  , 'refNo'      : refDetl.refNo
                                  , 'sexCd'      : refDetl.sexCd  
                                  , 'valueList'  : []
                            }

                            if(masterInfo.qustTypeNm == null && masterInfo.qustTypeCd =='TOTAL')
                            {
                                masterInfo.qustTypeNm ="총합"
                            }
                            
                            qustTypeCd = refDetl.qustTypeCd;
                            $this.codes.refDetlList.push(masterInfo);
                        }
                    });

                    console.log(valueList);

                    _.forEach($this.codes.refDetlList, function(detl) {
                        let valList = _.filter(valueList, function(val) {
                            return val.qustTypeCd === detl.qustTypeCd;
                        });

                        detl.valueList = valList;
                    });
                    /*
                    _.forEach($this.codes.refDetlList, function(master){
                        
                        _.forEach(response.data.rtnData.refDetlList, function(refDetl)
                        {
                            if(master.qustTypeCd == refDetl.qustTypeCd)
                            {
                                let valuInfo =   
                                {   qustTypeCd: refDetl.qustTypeCd
                                    , qutyDivCd : refDetl.qutyDivCd
                                    , valFr     : refDetl.valFr
                                    , valTo     : refDetl.valTo  
                                }
                                master.valueList.push(valuInfo);
                            }
                        });
                    })
                    */
                    console.log($this.codes.refDetlList);
                }
            });
        },
        //참고치상세 그리드 init
        initGridRefDetlList: function()
        {
            let $this = this;
            $this.codes.colModels  = 
            ([          
                {field: "qustTypeNm"  , header: "유형 구분"      , hidden : false ,  sortable: true , bodyStyle: {'text-align': 'center'}     },
            ])


        },
        selectSexCd: function()
        {
            let $this = this;
            $this.searchRefDetlList();
        },
        //설문대상 기본 그리드 init
        initGridSrchBase: function()
        {
            let $this = this;
            $this.codes.refDetlList  = 
            ([          
            
            ])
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
