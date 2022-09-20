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
                            <InputNumber v-model="row.data.valueList[idx].valFr" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false" :minFractionDigits="2" :maxFractionDigits="2" :min="0" :max="100" maxlength="4"></InputNumber>
                            <span> ~ </span>
                            <InputNumber v-model="row.data.valueList[idx].valTo" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false" :minFractionDigits="2" :maxFractionDigits="2" :min="0" :max="100" maxlength="4"></InputNumber>
                        </template>
                    </Column>
                    <template #empty>
                        {{paging.noData}}
                    </template>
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
                            <InputNumber v-model="row.data.valueList[idx].valFr" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false" :minFractionDigits="2" :maxFractionDigits="2" :min="0" :max="100"></InputNumber>
                            <span> ~ </span>
                            <InputNumber v-model="row.data.valueList[idx].valTo" style="width:40%; text-align:right" :disabled="params.delYnDiv == 'N'? true : false" :minFractionDigits="2" :maxFractionDigits="2" :min="0" :max="100"></InputNumber>
                        </template>
                    </Column>
                    <template #empty>
                        {{paging.noData}}
                    </template>
                </DataTable>    
            </TabPanel>
        </TabView>
    </div>
    <!-- jcw 임시 v-if='true' 로 변경함 원래꺼는 v-if='params.delYnDiv=="A"'-->
    <a v-if='true' class="btn_next_m" v-on:click="saveRefDetlList">저장</a>
    <a v-else class="btn_next_m_disabled">저장</a>
</template>
<script>
import baseMixins  from '@/views/mixins/baseMixins.vue'   ;
import { WebUtil } from '@/utils/webUtil.js'              ;
import InputNumber from 'primevue/inputnumber'              ;
import DataTable   from 'primevue/datatable'              ;
import Column      from 'primevue/column'                 ;
import TabView     from 'primevue/tabview'                ; 
import TabPanel    from 'primevue/tabpanel'               ;

export default {
    name: 'JobStrsEvlRefDetl',
    components: {
        InputNumber
      , DataTable
      , Column
      , TabView
      , TabPanel
    },
    mixins: [baseMixins],
    data: function() {
		return {
            params:{
                refNo             : '' //참고치_번호
              , refNm             : '' //참고치_명
              , qustTypeGrpNo     : '' //질문_유형_그룹_번호
              , sexCd             : '' //성별_코드
              , delYnDiv          : '' //삭제_구분_코드
              , tabIndex          : 0
            },    
            codes:{    
                qutyDivCdList     : [] //사분위_구분_코드_리스트
              , sexCdList         : [] //성별_코드_리스트
              , refDetlList       : [] //참고치_상세_조회_리스트 
              , femaleRefDetlList : [] //참고치_상세_리스트_여성
              , maleRefDetlList   : [] //참고치_상세_리스트_남성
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
            $this.params.sexCd = 'M';
        },
        initCodeList: function()
        {
            let $this = this;
            $this.getCmonCdList("QUTY_DIV_CD", $this.codes.qutyDivCdList); //사분위_구분_코드_리스트
            $this.getCmonCdList("SEX_CD"     , $this.codes.sexCdList);     //성별_코드_리스트
        },
        //참고치상세 조회
        searchRefDetlList: function(data)
        {
            let $this = this;
            $this.params.tabIndex = 0;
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
                                {   'qustTypeGrpNo' : $this.params.qustTypeGrpNo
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
        //참고치상세 저장
        saveRefDetlList: function()
        {
            let $this  = this;
            let refDetlList = $this.codes.maleRefDetlList;
            if($this.params.sexCd =='F')
            { refDetlList = $this.codes.femaleRefDetlList}
            
            if($this.valid(refDetlList)==false){
                return false;
            }

            let params = { 'refNo'       : $this.params.refNo
                         , 'refDetlList' : refDetlList 
            } 
            $this.doPost("/ses/stnd/jobStrsEvlRefMng/saveRefDetlList.ss", params).then(function(response)
            {
                if(response.data.rtnCd == '00')
                {
                    $this.alert('저장되었습니다');
                }else
                {
                    $this.alert('저장 오류');
                }
            });
            
        },
        valid: function(refDetlList)
        {
            console.log('jcw 참고치 상세 valid refDetlList ::', refDetlList);
            let $this = this;

            let qustTypeCdTemp = '';
            let qutyDivCdTemp = '';
            let valFrTemp = null;
            let valToTemp = null;
            let rtn = true;

            for(let i = 0; i < refDetlList.length; i++){

                if((refDetlList[i].valueList.filter(item => item.valFr == null || item.valTo == null)).length != 0)
                {
                    console.log('jcw 참고치 상세 valid refDetlList[i].valueList ::', refDetlList[i].valueList);
                    // console.log('jcw 참고치 상세 valid item ::', item);
                    $this.alert('참고치 값은 필수 입력입니다');
                    return false;
                }
                if((refDetlList[i].valueList.filter(item => item.valFr > item.valTo)).length != 0)
                {
                    console.log('jcw 참고치 상세 valid refDetlList[i].valueList ::', refDetlList[i].valueList);
                    // console.log('jcw 참고치 상세 valid item ::', item);
                    $this.alert('시작 값은 끝 값 보다 클 수 없습니다');
                    return false;
                }

                refDetlList[i].valueList.filter(function(item) {
                    
                    // console.log('jcw refDetlList[i].valueList ::', refDetlList[i].valueList);
                    // console.log('jcw item :: ', item);

                    if(WebUtil.isNull(qustTypeCdTemp)) {
                        qustTypeCdTemp  = item.qustTypeCd;
                        qutyDivCdTemp   = item.qutyDivCd;
                        valFrTemp       = item.valFr;
                        valToTemp       = item.valTo;
                    }
                    else if(qustTypeCdTemp == item.qustTypeCd) {
                        if(qutyDivCdTemp != item.qutyDivCd) {
                            // jcw 2022.09.19
                            // num.toFixed(x) 함수 등에서도 일부 케이스에서 버그 발생 등 등.. 
                            // (가령 2.35는 한자리로 표현시 2.4가 되지만 2.55는 2.5가 되는 현상.. 물론 다른 함수 쓰면 될듯한데 아래 이유도 있으므로..)
                            // 따라서 화면 표현 및 저장 시 소수점 첫째짜리까지만 처리 되게
                            // 또 DB속성도 NUMBER(10,2)가 아닌 NUMBER(10,1)로 변경하는 것으로 건의 하기.
                            if(valToTemp > 0) {
                                if((item.valFr > valToTemp) && (item.valFr != valToTemp) && (item.valFr - valToTemp < 0.11)) {
                                    console.log('jcw Fr ~ To 범위 정상임!! item.valFr :: ', item.valFr, ' // valToTemp :: ', valToTemp);                                    
                                }
                                else {
                                    console.log('jcw Fr ~ To 범위 이건 머임!! item.valFr :: ', item.valFr, ' // valToTemp :: ', valToTemp);
                                    alert(refDetlList[i].qustTypeNm + '의 From~To 수 범위 값이 잘못 입력되었습니다.');
                                    rtn = false;
                                }
                            }
                            qutyDivCdTemp   = item.qutyDivCd;
                            valFrTemp       = item.valFr;
                            valToTemp       = item.valTo;

                            // if(!rtn) {
                            //     return rtn;
                            // }
                        }
                        else {
                            alert('jcw 이 케이스가 걸렸다는 건 애초 화면 데이터 구조(혹은 순서) 문제라는 뜻.');
                        }
                        // if(!rtn) {
                        //     return rtn;
                        // }
                    }
                    else if(qustTypeCdTemp != item.qustTypeCd) {
                        qustTypeCdTemp  = item.qustTypeCd;
                        qutyDivCdTemp   = item.qutyDivCd;
                        valFrTemp       = item.valFr;
                        valToTemp       = item.valTo;                       
                    }
                    else {
                        alert('jcw 이건 머냥!');
                    }
                    // if(!rtn) {
                    //     return rtn;
                    // }
                });
            }
            return rtn;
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