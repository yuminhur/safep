<template>
    <div class="w1800 cont center">
        <div class="tit_a">근로자 안전특성 평가 리포트</div>
        <br><br>
        <div class="border_box_n">
             <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">평가명</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="직무스트레스 평가" />
                </li>
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="value1" placeholder="S1CCL" />
                    <a class="tree_btn" v-on:click="showYn= true">검색</a>
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="value1" placeholder="김동국" />
                </li>
                <li>
                    <span class="dot_text">사번</span><br>
                    <InputText class="p-inputtext-sm" style="border-color:#e3e3e3 !important" type="text" v-model="value1" placeholder="00000000" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="border_box">
            <DataTable :value="customers" :paginator="true" :rows="10"
                paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink"
                :responsiveLayout="scroll"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <ColumnGroup type="header">
                    <Row>
                        <Column header="기본정보" :colspan="7" />
                        <Column header="직업요소" :colspan="2" />
                        <Column header="간접요소"   :colspan="2" />
                        <Column header="평균" :rowspan="2" />
                        <Column header="이탈행동" :rowspan="2" />
                        <Column header="안전소양" :rowspan="2" />
                        <Column header="사고의 경험" :rowspan="2" />
                        <Column header="분석표" :rowspan="2" />
                    </Row>
                    <Row>
                        <Column header="공장" field="grd1"/>
                        <Column header="팀" field="grd2"/>
                        <Column header="소속(파트)" field="grd3"/>
                        <Column header="이름" field="grd4"/>
                        <Column header="사번" field="grd5"/>
                        <Column header="관리직/기능직" field="grd6"/>
                        <Column header="근속기간" field="grd7"/>
                        <Column header="실수" field="grd8"/>
                        <Column header="위반" field="grd9"/>
                        <Column header="심적갈등" field="grd10"/>
                        <Column header="건강문제" field="grd11"/>
                    </Row>
                </ColumnGroup>
                <Column field="grd1"></Column>
                <Column field="grd2"></Column>
                <Column field="grd3"></Column>
                <Column field="grd4"></Column>
                <Column field="grd5"></Column>
                <Column field="grd6"></Column>
                <Column field="grd7"></Column>

                <Column field="grd8"></Column>
                <Column field="grd9"></Column>
                <Column field="grd10"></Column>
                <Column field="grd11"></Column>
                <Column field="grd12"></Column>
                <Column field="grd13"></Column>
                <Column field="grd15"></Column>
                <Column field="grd16"></Column>
                <Column>
                    <template #body>
                        <Button type="button" label="보기" class="p-button-primary"></Button>
                    </template>
                </Column>
            </DataTable>  
        </div>
    </div>
    <!--검색 트리-->
    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_s center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">소속 선택</div>
            <div class="tree_wrap">
                <Tree 
                    :value="nodes" 
                    selectionMode="checkbox"
                    v-model:selectionKeys="selectedKeys3"
                    @nodeSelect="onNodeSelect"
                    @nodeUnselect="onNodeUnselect">
                </Tree>
            </div>
            <a class="btn_next_sm">선택</a>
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

export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button, Tree, ColumnGroup, Row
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
                grd1: '부산공장',
                grd2: '냉연도금생산팀',
                grd3: '1EGL',
                grd4: '김현철',
                grd5: '00000000',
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