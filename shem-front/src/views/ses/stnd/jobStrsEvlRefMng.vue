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
            <a class="btn_next_m" v-on:click="searchRefBaseList()" v-on:keyup.enter="searchRefBaseList()">검색</a>
        </div>
        <div class="box_wrap">
            <div class="border_box left">
                <div style="text-align:right" class="header_btns">
                    <a href="#none" class="table_icons" @click="addRow">
                        <i class="pi pi-plus"></i>
                    </a>
                    <a href="#none" class="table_icons" @click="delRow">
                        <i class="pi pi-minus"></i>
                    </a>
                </div>
                <DataTable 
                    :paginator="false"
                     responsiveLayout="scroll"
                    :value="codes.refBaseList"
                    :lazy="true" 
                    :rowHover="true" 
                    :resizableColumns="true"
                    v-model:selection="codes.selectedRefBase"
                    selectionMode="single"
                    @rowSelect="onRowSelect"
                    style="max-height:83.5%;overflow-y:auto;"
                >
                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:6%">
                            </Column>
                            <Column header="참고치 구분" />
                            <Column header="참고치 명" />
                            <Column header="질문 유형" />
                        </Row>
                    </ColumnGroup>
                    <Column>
                        <template #body="{data}" >
                            <Checkbox :value="data" v-model="codes.selectList" :disabled='data.delYnDiv=="N" ? true : false '/>
                        </template>
                    </Column>
                    <Column style="width:18%;">
                        <template #body="{data}">
                             <Dropdown v-model="data.refDivCd" :options="codes.refDivCdList" optionLabel="cdNm" optionValue="cdVal" placeholder="공단/회사" :disabled='data.delYnDiv=="N" ? true : false '/>
                        </template>
                    </Column>
                    <Column style="width:38%;">
                        <template #body="{data}">
                             <InputText v-model="data.refNm" placeholder="참고치 명" :disabled='data.delYnDiv=="N" ? true : false ' />
                        </template>
                    </Column>
                    <Column style="width:38%;">
                        <template #body="{data}">
                             <Dropdown v-model="data.qustTypeGrpNo" :options="codes.qustTypeGrpList" optionLabel="qustTypeGrpNm" optionValue="qustTypeGrpNo" placeholder="질문유형그룹" :disabled='data.delYnDiv=="N" ? true : false '/>
                        </template>
                    </Column>
                </DataTable>
                <a class="btn_next_m" v-on:click="saveRefBase">저장</a>
            </div>
            <div v-show="codes.selectedRefBase == null || codes.selectedRefBase == ''" class="border_box right" style="padding-top:350px">
                참고치를 선택해주세요
            </div>
            <div v-show="codes.selectedRefBase != null && codes.selectedRefBase != ''" class="border_box right" >
                <JobStrsEvlRefDetl ref="jobStrsEvlRefDetl">
                </JobStrsEvlRefDetl>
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
import JobStrsEvlRefDetl from '@/views/ses/stnd/jobStrsEvlRefDetl.vue'

export default {
    components: {
        InputText
      , Dropdown 
      , DataTable
      , Row
      , ColumnGroup
      , Column
      , Checkbox
      , JobStrsEvlRefDetl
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
              , qustTypeGrpList: [] //질문_유형_그룹_리스트
              , editingRows    : []
              , selectedRefBase: [] //참고치_기본_선택_데이터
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
            $this.searchQustTypeGrpList();
        },
        //질문유형그룹 조회
        searchQustTypeGrpList: function()
        {
            let $this  = this;
            let params = $this.params;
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
            $this.codes.refBaseList = [];
            let params = _.cloneDeep($this.params);
            $this.doPost("/ses/stnd/jobStrsEvlRefMng/searchRefBaseList.ss", params).then(function(response){

                if(response.data.rtnCd === '00')
                {
                    $this.codes.refBaseList = response.data.rtnData.refBaseList;
                    _.forEach($this.codes.refBaseList, function(refBase){
                        refBase['crud'] = 'U';
                    });
                }
                else
                {
                    $this.alert(response.data.rtnMsg);
                }
            });
            
        },
        //참고치기본 저장
        saveRefBase: function()
        {
            let $this = this;

            if($this.valid()===false){
                return false;
            }

            let params = {'selectList':$this.codes.selectList
                         ,'deleteList':$this.codes.deleteList};
            
            $this.doPost("/ses/stnd/jobStrsEvlRefMng/saveRefBaseList.ss", params).then(function(response){

            if(response.data.rtnCd === '00')
            {
                $this.alert('저장 완료되었습니다');
                $this.codes.selectList = [];
                $this.searchRefBaseList();   
            }
            else
            {
                $this.alert(response.data.rtnMsg);
            }
            })
        },
        //행 추가
        addRow: function() {
            let $this = this;
            
            let listIdx = $this.codes.refBaseList.length;
            let refNo = ($this.codes.refBaseList[listIdx-1].refNo);
            $this.codes.refBaseList.push({
                'crud'         : 'C'
              , 'delYn'        : 'N'
              , 'delYnDiv'     : 'A'
              , 'qustTypeGrpNo': ''  
              , 'refDivCd'     : ''
              , 'refNm'        : ''
              , 'refNo'        : refNo+1
            });
        },
        //행 삭제
        delRow: function() 
        {
            let $this = this;     

            if($this.codes.selectList == null || $this.codes.selectList.length == 0 ){
                $this.alert("삭제 데이터가 없습니다");
                return false;
            }
            _.forEach($this.codes.selectList, function(selectData)
            {
                //삭제 리스트에 없는 값이면 삭제 리스트에 추가
                if(_.findIndex($this.codes.deleteList, selectData) == -1 && selectData.crud== 'U')
                {
                    $this.codes.deleteList.push(selectData);
                }
                //화면에 보여지는 리스트에서 제거
                let idx = _.findIndex($this.codes.refBaseList, selectData);
                
                $this.codes.refBaseList.splice(idx, 1);
            }); 
                //선택데이터 초기화
                $this.codes.selectList = [];

                _.forEach($this.codes.deleteList, function(delList){
                    delList.crud = 'D';
                });

        },
        valid: function()
        {
            let $this = this;

            if($this.codes.deleteList == 0 && $this.codes.selectList.length == 0){
                $this.alert('저장 데이터를 선택해주세요')

                return false;
            }
            if($this.codes.deleteList == 0 && $this.codes.selectList == null){
                $this.alert('저장 데이터를 선택해주세요');
                return false;
            }
            for(let i = 0; i<$this.codes.selectList.length; i++){
                if($this.codes.selectList[i].refDivCd == '')
                {
                    $this.alert('참고치 구분은 필수 값입니다.');
                    return false;
                }
                else if($this.codes.selectList[i].refNm == '')
                {
                    $this.alert('참고치 명은 필수 값입니다.');
                    return false;
                }
                else if($this.codes.selectList[i].qustTypeGrpNo == '')
                {
                    $this.alert('질문 유형은 필수 값입니다.');
                    return false;
                }                
            }           
            return true;
        },
        //행 선택 시
        onRowSelect: function()
        {
            let $this = this;
            if($this.codes.selectedRefBase.crud=='U')
            {
                $this.$refs.jobStrsEvlRefDetl.searchRefDetlList($this.codes.selectedRefBase);
            }else{
                $this.codes.selectedRefBase = null;
            }
        }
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
