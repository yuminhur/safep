<template>
    <div class="popup_wrap">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="closePopup"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div>
                <h1>승인이력</h1>
            </div>
            <div>
                <DataTable
                    dataKey="id"
                    :paginator="true"
                    v-model:rows="paging.rowCount"
                    :rowsPerPageOptions=paging.rowsPerPageOptions
                    responsiveLayout="scroll"
                    v-model:first="params.first"
                    :scrollable="true"
                    scrollHeight="flex"

                    :value="list"
                    :lazy="true" 
                    :totalRecords="params.totalCount"
                    :resizableColumns="true"
                    :rowHover="true" 
                    >

                    <ColumnGroup type="header">
                        <Row>
                            <Column header="순번"/>
                            <Column header="진행상태"/>
                            <Column header="승인상태"/>
                            <Column header="승인부서명"/>
                            <Column header="승인자"/>
                            <Column header="승인일자"/>
                            <Column header="사유"/>
                            <Column header="등록일자"/>
                            <Column header="등록자ID"/>
                        </Row>
                    </ColumnGroup>

                    <Column field="seq"/> 
                    <Column field="prcsStatNm"/> 
                    <Column field="aprvStatNm"/> 
                    <Column field="aprvOrgNm"/> 
                    <Column field="aprvUserNm"/>
                    <Column style="width:6.95%">
                        <template #body="{data}">
                            <div>
                                <span>{{formatDt(data.aprvDt)}}</span>
                            </div>
                        </template>
                    </Column>
                    <Column field="resn"/>
                    <Column style="width:6.95%">
                        <template #body="{data}">
                            <div>
                                <span>{{formatDt(data.creatDt)}}</span>
                            </div>
                        </template>
                    </Column>
                    <Column field="creatUserId"></Column>
                </DataTable>
            </div>
        </div>
    </div>
</template>

<script>
import baseMixins   from '@/views/mixins/baseMixins.vue'
import { WebUtil }  from '@/utils/webUtil.js'
import { DateUtil } from '@/utils/dateUtil.js'

import DataTable       from 'primevue/datatable'            
import Row             from 'primevue/row'
import ColumnGroup     from 'primevue/columngroup'
import Column          from 'primevue/column'

export default {
    mixins: [baseMixins],
    components: {
         DataTable   
       , Row         
       , ColumnGroup 
       , Column      
    },
    data: function() {
		return {
            params: {
                prpsNo: '',
            },
            list: []
        }
    },
    methods: {
        init: function() {

        },
        setParam(prpsNo) {
            if ( WebUtil.isNotNull(prpsNo) ) {
                this.params.prpsNo = prpsNo;
            }
            this.searchHist();
        },
        searchHist() {
            let $this = this;
            const params = _.cloneDeep($this.params);
            $this.doPost('/sps/prps/prpsHist/searchAprvHist.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' ) {
                    $this.list = response.data.rtnData;
                } else {
                    $this.alert(response.data.rtnMsg);
                }
            });
        },
        formatDt(data){
            return DateUtil.getFormatDate(data);
        },
        closePopup() {
            this.$parent.closePopup('aprvHist');
        }
    },
    mounted: function() {
        
    }   
}
</script>
