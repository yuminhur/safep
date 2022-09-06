<template>
    <div class="card">
        <TabView v-model:activeIndex="params.tabIndex">
            <TabPanel header="남성">
                <DataTable  :paginator="false"
                    :value="codes.maleRefDetlList"
                    :lazy="true" 
                    :rowHover="true" 
                    >
                    <Column field="qustTypeNm" header="유형 구분"  header-style="width:15%;"/>
                    <Column v-for="(item, idx) in codes.qutyDivCdList" :key="item" field="valueList" :header="item.cdNm+'%'" >
                        <template #body="row">
                            <InputText v-model="row.data.valueList[idx].valFr" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false"></InputText>
                            <span> ~ </span>
                            <InputText v-model="row.data.valueList[idx].valTo" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false"></InputText>
                        </template>
                    </Column>
                </DataTable>    
            </TabPanel>
            <TabPanel header="여성">
                <DataTable  :paginator="false"
                            :value="codes.femaleRefDetlList"
                            :lazy="true" 
                            :rowHover="true" 
                            >
                    <Column field="qustTypeNm" header="유형 구분"  header-style="width:15%;"/>
                    <Column v-for="(item, idx) in codes.qutyDivCdList" :key="item" field="valueList" :header="item.cdNm+'%'" >
                        <template #body="row">
                            <InputText v-model="row.data.valueList[idx].valFr" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false"></InputText>
                            <span> ~ </span>
                            <InputText v-model="row.data.valueList[idx].valTo" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false"></InputText>
                        </template>
                    </Column>
                </DataTable>    
            </TabPanel>
        </TabView>
    </div>
    <a class="btn_next_m" v-on:click="saveRefDetlList">저장</a>
</template>
<script>
import baseMixins  from '@/views/mixins/baseMixins.vue'   ;
import { WebUtil } from '@/utils/webUtil.js'              ;
import InputText   from 'primevue/inputtext'              ;
import DataTable   from 'primevue/datatable'              ;
import Column      from 'primevue/column'                 ;
import TabView     from 'primevue/tabview'                ; 
import TabPanel    from 'primevue/tabpanel'               ;

export default {
    name: 'JobStrsEvlRefDetl',
    components: {
        InputText
      , DataTable
      , Column
      , TabView
      , TabPanel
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
              , tabIndex      : 0
            },
            codes:{
                qutyDivCdList : [] //사분위_구분_코드_리스트
              , sexCdList     : [] //성별_코드_리스트
              , refDetlList   : [] //참고치_상세_조회_리스트 
              , colModels     : []
              , femaleRefDetlList : [] //참고치_상세_리스트_여성
              , maleRefDetlList   : [] //참고치_상세_리스트_남성`
            }
            
        }
    },
    methods: {
        tabIndexd:function(){
            console.log(this.params.tabIndex);
        },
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
                $this.params.refNo         = data.refNo;
                $this.params.delYnDiv      = data.delYnDiv;
                $this.params.qustTypeGrpNo = data.qustTypeGrpNo;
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
                              , sexCd     : refDetl.sexCd  
                              , qutyDivCd : refDetl.qutyDivCd
                              , valFr     : refDetl.valFr
                              , valTo     : refDetl.valTo  
                        }

                        valueList.push(valuInfo);

                        if(qustTypeCd != refDetl.qustTypeCd)
                        {
                            let masterInfo =   
                                {   'qustTypeGrpNo' : data.qustTypeGrpNo
                                  , 'qustTypeCd'    : refDetl.qustTypeCd
                                  , 'qustTypeNm'    : refDetl.qustTypeNm
                                  , 'refNo'         : refDetl.refNo
                                  , 'sexCd'         : refDetl.sexCd  
                                  , 'valueList'     : []
                            }
                            qustTypeCd = refDetl.qustTypeCd;
                            $this.codes.refDetlList.push(masterInfo);
                        }
                    });

                    //참고치상세리스트_여성
                    $this.codes.femaleRefDetlList = _.filter($this.codes.refDetlList, function(detl){
                        return detl.sexCd == 'F'
                    })                        
                    _.forEach($this.codes.femaleRefDetlList, function(fDetl) {
                        let valList = _.filter(valueList, function(val) {
                            return val.qustTypeCd === fDetl.qustTypeCd && val.sexCd === fDetl.sexCd;
                        });
                        fDetl.valueList = valList;
                    });

                    //참고치상세리스트_남성
                    $this.codes.maleRefDetlList = _.filter($this.codes.refDetlList, function(detl){
                        return detl.sexCd =='M'
                    })                
                    _.forEach($this.codes.maleRefDetlList, function(mDetl) {
                        let valList = _.filter(valueList, function(val) {
                            return val.qustTypeCd === mDetl.qustTypeCd && val.sexCd === mDetl.sexCd;
                        });
                        mDetl.valueList = valList;
                    });
                }
            });
        },
        //성별_선택
        selectSexCd: function()
        {
            let $this = this;
            $this.searchRefDetlList();
        },
        //참고치상세 저장
        saveRefDetlList: function()
        {
            let $this  = this;
            let refDetlList = $this.codes.maleRefDetlList;
            if(params.sexCd ==='F')
            { refDetlList = $this.codes.femaleRefDetlList}
            
            let params = { 'refDetlList' : refDetlList }

            $this.doPost("/ses/stnd/jobStrsEvlRefMng/saveRefDetlList.ss", params).then(function(response)
            {
                if(response.data.rtnCd == '00')
                {
                    $this.alert('저장되었습니다');
                    $this.searchRefDetlList();
                }else
                {
                    $this.alert('저장 오류');
                }
            });
            
        },
        valid: function()
        {
            let $this = this;
            let valList = [];
            // console.log($this.codes.femaleRefDetlList);
            // console.log($this.codes.maleRefDetlList);
            
            _.forEach($this.codes.femaleRefDetlList, function(fRef)
            {
                valList = fRef.valueList;
            });


            return false;
            for(let i = 0; i < valList.length; i++)
            {
                if(valList[i].valFr ==''|| valList[i].valFr ==null)
                {
                    $this.alert('빈 값은 저장할 수 없습니다')
                    return false;
                }
            }
            return true;
        }
    },
    computed: {
    
    },
    watch: {
        'params.tabIndex': function(newVal){
            let $this = this;
            if(newVal == 1)
            {
                $this.params.sexCd = 'F'
            }else
            {
                $this.params.sexCd = 'M'
            }
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>