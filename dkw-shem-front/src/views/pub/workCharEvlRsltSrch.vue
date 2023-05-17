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
                <div class="tit_d">근로자 안전특성 평가 결과</div>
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
                            <Column header="인사정보" :rowspan="2" field="name" style="width:20%"/>
                            <Column header="안전행동" :colspan="2" style="width:20%"/>
                            <Column header="불안전행동" :colspan="2" style="width:20%"/>
                            <Column header="안전소양" :colspan="2" style="width:20%"/>
                            <Column header="분석표" :rowspan="2" style="width:10%"/>
                            <Column header="재평가" :rowspan="2" style="width:10%"/>
                        </Row>
                        <Row>
                            <Column header="평균" field="avg1" />
                            <Column header="수준" field="grd1" />
                            <Column header="평균" field="avg2" />
                            <Column header="수준" field="grd2" />
                            <Column header="평균" field="avg3" />
                            <Column header="수준" field="grd3" />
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
                    <Column field="avg1"></Column>
                    <Column field="grd1"></Column>
                    <Column field="avg2"></Column>
                    <Column field="grd2"></Column>
                    <Column field="avg3"></Column>
                    <Column field="grd3"></Column>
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
    <!--
    <div class="w1200 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText Disabled class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text"
                        v-model="value1" placeholder="S1CCL" />
                    <a class="tree_btn" v-on:click="showYn= true">검색</a>
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText Disabled class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text"
                        v-model="value1" placeholder="김동국" />
                </li>
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">평가명</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="직무스트레스 평가" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="border_box">
            <DataTable :value="customers" :paginator="true" :rows="10"
                paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink"
                :responsiveLayout="scroll" currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <ColumnGroup type="header">
                    <Row>
                        <Column header="성별" :rowspan="2" field="name" />
                        <Column header="소속" :rowspan="2" field="blng" />
                        <Column header="시행년도" :rowspan="2" field="year" />
                        <Column header="평가평" :rowspan="2" field="title" />
                        <Column header="안전행동" :colspan="2" />
                        <Column header="불안전행동" :colspan="2" />
                        <Column header="안전소양" :colspan="2" />
                        <Column header="분석표" :rowspan="2" />
                        <Column header="재평가" :rowspan="2" />
                    </Row>
                    <Row>
                        <Column header="평균" field="avg1" />
                        <Column header="수준" field="grd1" />
                        <Column header="평균" field="avg2" />
                        <Column header="수준" field="grd2" />
                        <Column header="평균" field="avg3" />
                        <Column header="수준" field="grd3" />
                    </Row>
                </ColumnGroup>
                <Column field="name">
                    <template #body="rlst">
                        <div class="table_pf">
                            <div><img :src="require('@/static/img/custom/profile.png')" /></div>
                            <div>
                                <b>{{rlst.data.name}}{{rlst.data.titleNm}}</b><br>
                                <span>{{rlst.data.levelNm}}</span>
                            </div>
                        </div>
                    </template>
                </Column>
                <Column field="blng"></Column>
                <Column field="year"></Column>
                <Column field="title"></Column>
                <Column field="avg1"></Column>
                <Column field="grd1"></Column>
                <Column field="avg2"></Column>
                <Column field="grd2"></Column>
                <Column field="avg3"></Column>
                <Column field="grd3"></Column>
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

    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_s center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">소속선택</div>
            <div class="tree_wrap">
                <Tree :value="nodes" selectionMode="checkbox" v-model:selectionKeys="selectedKeys3"
                    @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                </Tree>
            </div>
            <a class="btn_next_sm">선택</a>
        </div>
    </div>
    -->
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
                levelNm: 'Manager2',
                blng: '동반협력실 안전환경기획팀',
                year: '2022년',
                title: '근로자 안전특성 평가',
                avg1: 4.2,
                grd1: 'B',
                avg2: 4.7,
                grd2: 'A',
                avg3: 4.0,
                grd3: 'C',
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