<template>
    <div class="w1800 cont center">
        <div class="tit_a">직무스트레스 참조치 관리</div>
        <br><br>
        <div class="border_box_n" style="margin-bottom:20px">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="2022" />
                </li>
                <li>
                    <span class="dot_text">참고치</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="회사/공단" />
                </li>
                <li>
                    <span class="dot_text">참고치명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="2022 공단 참고치" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="box_wrap">
            <div class="border_box left">
                <DataTable :value="customers">
                    <template #header>
                        <div style="text-align:right">
                            <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:6%">
                                <template #header>
                                    <Checkbox name="" value="" v-model="cities" />
                                </template>
                            </Column>
                            <Column header="참고치 구분" />
                            <Column header="질문유형그룹" />
                            <Column header="참고치명" />
                        </Row>
                    </ColumnGroup>
                    <Column>
                        <template #body>
                            <Checkbox name="" value="" v-model="cities" />
                        </template>
                    </Column>
                    <Column style="width:18%;">
                        <template #body>
                             <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="공단/회사" />
                        </template>
                    </Column>
                    <Column style="width:38%;">
                        <template #body>
                             <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="직무스트레스 평가유형" />
                        </template>
                    </Column>
                    <Column style="width:38%;">
                        <template #body>
                            <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="2022년 공단 참고치" />
                        </template>
                    </Column>
                </DataTable>
                <a class="btn_next_m">저장</a>
            </div>

            <div class="border_box right">
                <DataTable :value="customers">
                    <template #header>
                        <div class="table_header_wrap_l" style="margin-bottom:0.6rem;">
                            <div>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="성별" />
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column header="질문유형" />
                            <Column header="하위25%" />
                            <Column header="하위50%" />
                            <Column header="상위50%" />
                            <Column header="상위25%" />
                        </Row>
                    </ColumnGroup>
                    <Column field="qustName"></Column>
                    <Column field="top25"></Column>
                    <Column field="top25"></Column>
                    <Column field="top25"></Column>
                    <Column field="top25"></Column>
                </DataTable>
                <a class="btn_next_m">저장</a>
            </div>
        </div>
    </div>
</template>

<script>
import InputText from 'primevue/inputtext'
import Dropdown from 'primevue/dropdown'
import Checkbox from 'primevue/checkbox'
import DataTable from 'primevue/datatable'
import Row from 'primevue/row'
import ColumnGroup from 'primevue/columngroup'
import Column from 'primevue/column'
import Button from 'primevue/button'
import Tree from 'primevue/tree'
import Calendar from 'primevue/calendar'


export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button, Tree, ColumnGroup, Row, Checkbox, Calendar
    },
    data() {
        return {
            list: 'none',
            value1: '',
            selectedCity: null,
            cities: [
                { name: '직무스레스 평가', code: 'NY' },
                { name: '안전특성 평가', code: 'PRS' }
            ],
            surveyBgnDt: '',
            surveyEndDt: '',
            customers: null,
            showYn: false,
            nodes: [
                {
                    "key": "orgId",
                    "label": "회장",
                    "data": "orgId",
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
                            "data": "Invoices for this month"
                        }]
                    }]
                },
                { "key": "1", "label": "부회장", "data": "Events Folder", "children": [{ "key": "1-0", "label": "Meeting", "data": "Meeting" }, { "key": "1-1", "label": "Product Launch", "data": "Product Launch" }, { "key": "1-2", "label": "Report Review", "data": "Report Review" }] },
                { "key": "2", "label": "동국제강", "data": "Movies Folder", "children": [{ "key": "2-0", "label": "Al Pacino", "data": "Pacino Movies", "children": [{ "key": "2-0-0", "label": "Scarface", "data": "Scarface Movie" }, { "key": "2-0-1", "label": "Serpico", "data": "Serpico Movie" }] }, { "key": "2-1", "label": "Robert De Niro", "data": "De Niro Movies", "children": [{ "key": "2-1-0", "label": "Goodfellas", "data": "Goodfellas Movie" }, { "key": "2-1-1", "label": "Untouchables", "data": "Untouchables Movie" }] }] }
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
                qustName: '물리환경',
                top25: '0 ~ 33.3',
            }
        ]
    },
    methods: {
        init: function () {
            const $this = this;
            $this.searchOrgTree();
        },
        searchOrgTree: function () {
            const $this = this;
            const params = {

            }
            $this.doPost("/ses/cmon/searchOrgTree.ss", params).then(function (response) {
                console.log(response);
            },
                function (error) {
                    console.log(error);
                });

        },
        onNodeSelect: function (node) {
            console.log('onNodeSelect');
            console.log(node);
            console.log(this.selectedKeys3);
        },
        onNodeUnselect: function (node) {
            console.log('onNodeUnselect');
            console.log(node);
            console.log(this.selectedKeys3);
        }
    },
};
</script>