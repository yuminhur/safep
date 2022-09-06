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
            <div class="w1600 border_box left">
                <div class="tit_d">근로자 안전특성 평가 리포트</div>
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
                            <Column header="인사정보" :colspan="6" />
                            <Column header="설문회차" :rowspan="2" style="width:4%"/>
                            <Column header="불안전행동" :colspan="5" />
                            <Column header="안전행동" :colspan="5" />
                            <Column header="기타" :colspan="4" />
                        </Row>
                        <Row>
                            <Column header="1" style="width:7.5%"/>
                            <Column header="2" style="width:8.5%"/>
                            <Column header="3" style="width:9%"/>
                            <Column header="4" style="width:8.5%"/>
                            <Column header="이름" style="width:5.5%"/>
                            <Column header="직급" style="width:4.5%"/>
                            <Column header="준수" style="width:3%"/>
                            <Column header="습관" style="width:3%"/>
                            <Column header="주의력" style="width:3%"/>
                            <Column header="안전지식" style="width:4%"/>
                            <Column header="평균/등급" style="width:4%"/>
                            <Column header="준수" style="width:3%"/>
                            <Column header="습관" style="width:3%"/>
                            <Column header="주의력" style="width:3%"/>
                            <Column header="안전지식" style="width:4%"/>
                            <Column header="평균/등급" style="width:4%"/>
                            <Column header="이탈행동" style="width:4%"/>
                            <Column header="안전소양/등급" style="width:5.5%"/>
                            <Column header="사고경험정도" style="width:5%"/>
                            <Column header="분석표" style="width:4%"/>
                        </Row>
                    </ColumnGroup>
                    <Column field="grd1"></Column>
                    <Column field="grd2"></Column>
                    <Column field="grd3"></Column>
                    <Column field="grd31"></Column>
                    <Column field="grd4"></Column>
                    <Column field="grd5"></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column field="grd15"></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column field="grd15"></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column ></Column>
                    <Column>
                        <template #body>
                            <a class="report_view">보기</a>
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
                grd1: '부산공장(생)',
                grd2: '중앙기술연구소(생)',
                grd31: '안전환경기획팀',
                grd3: 'Appsteel생산팀(생)',
                grd4: '김현철',
                grd5: '과장',
                grd6: '관리직',
                grd7: '20년 미만',
                grd8: '54',
                grd9: '54',
                grd10: '54',
                grd11: '54',
                grd12: '54',
                grd13: '54',
                grd14: '54',
                grd15: '54/A',
                grd16: '54'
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