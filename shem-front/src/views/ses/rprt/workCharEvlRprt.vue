<template>
    <div class="cont_s">
        <!-- 검색조건 영역 -->
        <div style="display: inline-block; width:100%; text-align: center;">
            <ul >
                <li>
                    <span>시행 년도</span>
                    <select style="width:120px;" v-model="params.srvyEnfcYy" v-on:change="selectSrvyEnfcYy">
                        <option value="PRE_FIVE_YEAR">최근 5년</option>
                        <option v-for="(item, idx) in codeList.srvyEnfcYyList" v-bind:key="idx" :value="item.cdVal" v-text="item.cdNm"></option>
                        <!-- <option v-for="(item, idx) in codeList.srvyEnfcYyList" v-bind:key="idx" value="item.cdVal" v-text="item.cdNm"></option> -->
                    </select>
                </li>
                <li>
                    <span>설문 명</span>
                    <input type="text" v-model="params.srvyNm"/>
                </li>
                <li>
                    <span>부서 명</span>                    
                    <input type="text" v-model="params.orgId"/>
                </li>
                <li>
                    <span>이름</span>                    
                    <input type="text" v-model="params.empNm"/>
                </li>
                <li>
                    <span>사번</span>                    
                    <input type="text" v-model="params.empNo"/>
                </li>
            </ul>
            <button type="button" class="btn btn-w-m btn-primary" v-on:click="searchWorkCharRprtList()"><span>조회</span></button>
        </div>
        <!-- 리스트 영역 -->
        <div>
            <DataTable 
                :value="rprtData.rprtList"
                :lazy="true" 
                :paginator="true"
                :rows="params.rowCount"
                 ref="dt"
                 dataKey="id"
                :totalRecords="params.totalCount"
                :loading="params.loading"
                 @page="onPage($event)"
                 @sort="onSort($event)"
                 responsiveLayout="scroll"
                 v-model:selection="rprtData.selectedCustomers" 
                :selectAll="rprtData.selectAll"
                @select-all-change="onSelectAllChange"
                @row-select="onRowSelect"
                @row-unselect="onRowUnselect">



                <Column field="empNm" header="이름"></Column>
                <Column field="srvyNm" header="설문명"></Column>
                <Column field="mstkVal" header="점수1"></Column>
                <Column field="obsrVal" header="점수2"></Column>
            </DataTable>    
        </div>
    </div>
</template>
<script>

import baseMixins   from '@/views/mixins/baseMixins.vue'
import moment       from  "moment"

import DataTable from 'primevue/datatable';
import Column from 'primevue/column';


export default {
    mixins : [baseMixins],
    components: {
        DataTable, Column
    },
    data() {
        return {
            params : {
                paging          : 'Y'
              , rowCount        : 2
              , currentIndex    : 0
              , totalCount      : 0
              , loading         : false
              , userId          : '' //사용자_ID
              , srvyEnfcYy      : '' //시행_년도  
              , srvyEnfcYyPerFr : '' //시행_년도_기간_FR
              , srvyEnfcYyPerTo : '' //시행_년도_기간_TO
              , srvyNm          : '' //설문_명
              , orgId           : '' //부서_명
              , empNm           : '' //사원_이름
              , empNo           : '' //사원_번호
            },
            codeList: {
                srvyEnfcYyList : [] //설문_시행_년
            },
            rprtData: {
                rprtList : [],
                rowCount: 2,
                
                totalRecords: 0,
                customers: null,
                selectedCustomers: null,
                selectAll: false
            }

        }
    },
    methods: {
        init: function()
        {
            let $this = this;
            $this.initData();
            $this.searchWorkCharRprtList();
        },
        initData: function()
        {
            let $this = this;
            $this.initCdList();

            $this.params.loading = true;
        },
        initCdList: function()
        {
            let $this = this;
            $this.getCurYrList(5,$this.codeList.srvyEnfcYyList);    
        },
        selectSrvyEnfcYy: function()
        {
            let $this = this;
            if($this.params.srvyEnfcYy =='PRE_FIVE_YEAR')
            {
                var nowDate = new Date();
                $this.params.srvyEnfcYyPerFr = moment(nowDate).add(-5, "years").format('YYYY-MM-DD');
                $this.params.srvyEnfcYyPerTo = moment(nowDate).format('YYYY-MM-DD');
                $this.params.srvyEnfcYy = '';
            }else
            {
                $this.params.srvyEnfcYyPerFr = '' ; 
                $this.params.srvyEnfcYyPerTo = '' ;
            } 
        },
        searchWorkCharRprtList: function()
        {
            let $this = this;

            $this.params.loading = true;
            let params = _.extend({}, $this.params);

            $this.doPost("/ses/rprt/workCharEvlRprt/searchWorkCharRprtList.ss", params).then(function(response)
            { 
                if( response.data.rtnCd !='00' )
                {
                    $this.alert("조회 오류");
                }
                else if( response.data.rtnData.workCharRprtList != null)
                { 
                    $this.rprtData.rprtList=response.data.rtnData.workCharRprtList;

                    $this.params.totalCount = response.data.totalCount;
                    $this.params.loading = false;
                }
            },
            function(error){
                console.log(error);
            });
        },
        onPage(event) {
            console.log(event);
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList();
        },
        onSort(event) {
            this.params.currentIndex = event.page;
            this.searchWorkCharRprtList();
        },
        onSelectAllChange(event) {
            const selectAll = event.checked;

            // if (selectAll) {
            //     this.customerService.getCustomers().then(data => {
            //         this.selectAll = true;
            //         this.selectedCustomers = data.customers;
            //     });
            // }
            // else {
            //     this.selectAll = false;
            //     this.selectedCustomers = [];
            // }
        },
        onRowSelect() {
            this.rprtData.selectAll = this.rprtData.selectedCustomers.length === this.rprtData.totalRecords
        },
        onRowUnselect() {
            this.rprtData.selectAll = false;
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    },
};
</script>
<style scoped>
ul{
    padding: 2% 0% 0% 17%;
}
li{
    float:left;
    margin-right:2%;
}
li span {
    margin-right:5px;
}
</style>