<template>
    <div class="wrap">
        <div class="wrap_cont">
            <div class="group_tree_wrap left">
                <div class="group_tree">
                    <OrgPersonTree
                selection-mode="single"
                @nodeSelect="onNodeSelect"
                @nodeUnselect="onNodeUnselect"></OrgPersonTree>
                </div>
            </div>
            <div class="w1200 border_box left">
                <div class="tit_d">직무스트레스 평가 결과</div>
                <div class="wrap_chart">
                    <DataTable :value="customers" :paginator="true" :rows="10"
                    paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                    :rowsPerPageOptions="[10,20,50]" responsiveLayout="scroll" currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                    <!-- 엑셀 다운로드 -->
                    <template #header>
                        <div style="overflow: hidden;">
                            <div class="excel_btn">
                                <span>정렬개수 : </span>
                                <Button label="Excel download" icon="pi pi-file-excel" v-on:click="downExcel"></Button>
                            </div>
                            <div class="search_area">
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="평가명" />
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="전체/실시/미실시" />
                                <Button label="검색" class="p-button-sm" v-on:click="searchWorkCharRprtList(true)"></Button>
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column header="인사정보" field="name" style="width:20%"/>
                            <Column header="점수" style="width:10%"/>
                            <Column header="참고치" style="width:10%"/>
                            <Column header="결과" style="width:40%"/>
                            <Column header="분석표" style="width:10%"/>
                            <Column header="재평가" style="width:10%"/>
                        </Row>
                    </ColumnGroup>
                    <Column field="name">
                        <template #body="rlst">
                            <div class="table_pf">
                                <div><img :src="require('@/static/img/custom/profile.png')" /></div>
                                <div>
                                    <b>{{rlst.data.name}}</b>
                                    <span>{{rlst.data.titleNm}}</span>
                                </div>
                            </div>
                        </template>
                    </Column>
                    <Column field="score"></Column>
                    <Column field="refer"></Column>
                    <Column>
                        <template #body="rlst">
                            귀하의 항목별 점수와 참고치는 <b>{{rlst.data.refer}}</b>입니다.<br>
                            점수가 <b>{{rlst.data.txt1}}</b> 직무스트레스가 상대적으로 상대적으로 <b>{{rlst.data.txt2}}</b> 것을 의미합니다.<br>
                            각 항목별 참고치의 점수가 낮은 방향으로 <b>{{rlst.data.txt3}}</b>가 필요합니다.
                        </template>
                    </Column>
                    <Column>
                        <template #body>
                            <Button type="button" label="보기" class="p-button-primary"></Button>
                        </template>
                    </Column>
                    <Column>
                        <template #body>
                            <Button type="button" label="재평가" class="p-button-secondary"></Button>
                        </template>
                    </Column>
                </DataTable>
            </div>
            </div>
        </div>
    </div>
</template>

<script>
import InputText from 'primevue/inputtext' 
import Dropdown from 'primevue/dropdown'

import DataTable from 'primevue/datatable'
import Row from 'primevue/row'
import ColumnGroup from 'primevue/columngroup'
import Column from 'primevue/column'
import Button from 'primevue/button'
import Tree from 'primevue/tree'
import OrgPersonTree from '@/components/orgPersonTree.vue'

export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button, Tree, ColumnGroup, Row, OrgPersonTree
    },
    data() {
        return {
            list: 'none',
            value1: '',
            selectedCity: null,
            cities: [
                {name: '직무스레스 평가', code: 'NY'},
                {name: '안전특성 평가', code: 'PRS'}
            ],
            customers: null,
            showYn: false,
            nodes : [
                {
                    "key":"orgId",
                    "label":"회장",
                    "data":"orgId",
                    "children": [{
                        "key": "0-0",
                        "label": "Work",
                        "data": "Work Folder",
                        "children": [{
                            "key": "0-0-0",
                            "label": "Expenses.doc",
                            "data": "Expenses Document"
                         }, {
                            "key": "0-0-1",
                            "label": "Resume.doc", 
                            "data": "Resume Document" 
                        }]
                    }, {
                        "key": "0-1",
                        "label": "Home",
                        "data": "Home Folder",
                        "children": [{ 
                            "key": "0-1-0", 
                            "label": "Invoices.txt", 
                            "data": "Invoices for this month" }]
                    }]
                },
                {"key":"1","label":"부회장","data":"Events Folder","children": [{ "key": "1-0", "label": "Meeting", "data": "Meeting" },{ "key": "1-1", "label": "Product Launch", "data": "Product Launch" },{ "key": "1-2", "label": "Report Review", "data": "Report Review" }]},
                {"key":"2","label":"동국제강","data":"Movies Folder","children": [{"key": "2-0","label": "Al Pacino","data": "Pacino Movies","children": [{ "key": "2-0-0", "label": "Scarface", "data": "Scarface Movie" }, { "key": "2-0-1", "label": "Serpico", "data": "Serpico Movie" }]},{"key": "2-1","label": "Robert De Niro", "data": "De Niro Movies","children": [{ "key": "2-1-0", "label": "Goodfellas", "data": "Goodfellas Movie" }, { "key": "2-1-1", "label": "Untouchables", "data": "Untouchables Movie" }]}]}
            ],
            selectedKeys3: null
            
        }
    },
    customerService: null,
    created() {
        
    },
    mounted() {
        this.customers = [
            {
                name: '김민석',
                titleNm: '과장',
                score: '25.02점',
                refer: '하위 25%',
                txt1: '낮을수록',
                txt2: '낮다는',
                txt3: '유지',
            }
        ]
    },
    methods: {
    init: function() {
            const $this = this;
            $this.searchOrgTree();
        },
        searchOrgTree: function() {
            const $this = this;
            const params = {

            }
            $this.doPost("/ses/cmon/searchOrgTree.ss", params).then(function(response) {
                console.log(response);
            },
            function(error){
                console.log(error);
            });

        },
        onNodeSelect: function(node) {
            console.log('onNodeSelect');
            console.log(node);
            console.log(this.selectedKeys3);
        },
        onNodeUnselect: function(node) {
            console.log('onNodeUnselect');
            console.log(node);
            console.log(this.selectedKeys3);
        }
    },
};
</script>