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
                <span class="strCaution">*남성, 여성 </span>
            </div>
        </template>
        <!--
        <Column v-for="col of codes.colModels" :key="col.field" :field="col.field" :hidden="col.hidden" :bodyStyle="col.bodyStyle" ></Column>
        -->
        <Column field="qustTypeNm" header="유형 구분"  header-style="width:15%;"/>
        <Column v-for="(item, idx) in codes.qutyDivCdList" :key="item" field="valueList" :header="item.cdNm+'%'" >
            <template #body="row">
                <InputText v-model="row.data.valueList[idx].valFr" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false"></InputText>
                <span> ~ </span>
                <InputText v-model="row.data.valueList[idx].valTo" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false"></InputText>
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
import Column from 'primevue/column'

export default {
    name: 'JobStrsEvlRefDetl',
    components: {
        InputText
      , Dropdown 
      , DataTable
      , Column
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params:{
                refNo         : '' //참고치_번호
              , refNm         : '' //참고치_명
              , qustTypeGrpNo : '' //질문_유형_그룹_번호
              , sexCd         : 'M' //성별_코드
              , delYnDiv      : '' //삭제_구분_코드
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

            if(WebUtil.isNotNull(data))
            {
                $this.params.refNo    = data.refNo;
                $this.params.delYnDiv = data.delYnDiv;
                $this.params.sexCd    = 'M';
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
                    _.forEach($this.codes.refDetlList, function(detl) {
                        let valList = _.filter(valueList, function(val) {
                            return val.qustTypeCd === detl.qustTypeCd;
                        });

                        detl.valueList = valList;
                    });
                }
            });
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
