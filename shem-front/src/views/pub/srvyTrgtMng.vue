<template>
    <div class="w1800 cont center">
        <div class="tit_a">설문 대상 관리</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="시행년도" />
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="설문구분" />
                </li>
                <li>
                    <span class="dot_text">설문명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="2022 직무스트레스 평가" />
                </li>
                <li>
                    <span class="dot_text">부서명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="부서명" />
                </li>
                <li>
                    <span class="dot_text">이름</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="이름" />
                </li>
                <li>
                    <span class="dot_text">사번</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="사번" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <br><br>
        <div class="border_box">
            <DataTable :value="customers" :paginator="true" :rows="10"
                paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                :rows-per-page-options="[10, 20, 50]" responsiveLayout="scroll"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <ColumnGroup type="header">
                    <Row>
                        <Column header="설문순번" field="turn" />
                        <Column header="시행년도" field="year" />
                        <Column header="설문구분" field="part" />
                        <Column header="설문명" field="title" />
                        <Column header="조회자 소속" field="period" />
                        <Column header="조회자 이름 " field="activeStart" />
                        <Column header="조회사 사번" field="activeEnd" />
                        <Column header="대상자 소속" field="searchStart" />
                        <Column header="대상자 이름" field="searchEnd" />
                        <Column header="대상자 사번" field="status" />
                    </Row>
                </ColumnGroup>
                <Column field="turn"></Column>
                <Column field="year"></Column>
                <Column field="part"></Column>
                <Column field="title"></Column>
                <Column field="period"></Column>
                <Column field="activeStart"></Column>
                <Column field="activeEnd"></Column>
                <Column field="searchStart"></Column>
                <Column field="searchEnd"></Column>
                <Column field="status"></Column>
            </DataTable>
        </div>
        <br>
        <div class="border_box">
            <DataTable :value="customers">
                <template #header>
                    <div class="table_header_wrap_l">
                        <div style="text-align:right">
                            <div>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="시행년도" />
                            </div>
                            <div>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="설문구분" />
                            </div>
                            <div>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="설문명" />
                            </div>
                        </div>
                        <div>
                            <Button label="대상등록" class="authority_btn p-button-sm" v-on:click="showYn = true" />
                        </div>
                    </div>
                    <div style="text-align:right">
                        <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                    </div>
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <Column style="width:5%">
                            <template #header>
                                <Checkbox name="" value="" v-model="cities" />
                            </template>
                        </Column>
                        <Column header="조회자 소속" />
                        <Column header="조회자 이름" />
                        <Column header="조회자 사번" />
                    </Row>
                </ColumnGroup>
                <Column>
                    <template #body>
                        <Checkbox name="" value="" v-model="cities" />
                    </template>
                </Column>
                <Column field="turn"></Column>
                <Column field="turn"></Column>
                <Column field="turn"></Column>
            </DataTable>
            <a class="btn_next_m">저장</a>
        </div>
    </div>
    <!--팝업-->
    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="authority_search">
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
                        <span class="dot_text">평가명</span><br>
                        <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                            placeholder="2022 직무스트레스 평가" />
                    </li>
                    <li>
                        <Button label="검색" class="authority_btn p-button-sm" />
                    </li>
                </ul>
            </div>
            <br>
            <div class="authority_popup suvy_target_wrap">
                <div class="tree_wrap left">
                    <div class="tree_h">
                        <Tree :value="nodes" selectionMode="checkbox" v-model:selectionKeys="selectedKeys3"
                        @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                        </Tree>
                    </div>
                    <a class="btn_next_sm">선택</a>
                </div>
                <div class="border_box right" style="width:65%;height:505px;">
                    <ul class="search_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="부서명" />
                        </li>
                        <li>
                            <span class="dot_text">성명</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="성명" />
                        </li>
                        <li>
                            <span class="dot_text">ID</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="ID" />
                        </li>
                        <li>
                            <Button label="검색" class="authority_btn p-button-sm" />
                        </li>
                    </ul>
                    <br><br>
                    <div class="suvy_target">
                        <DataTable :value="customers" class="p-datatable-sm" :paginator="true" :rows="10"
                        paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                        :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
                        currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                            <ColumnGroup type="header">
                                <Row>
                                    <Column style="width:6%">
                                        <template #header>
                                            <Checkbox name="" value="" v-model="cities" />
                                        </template>
                                    </Column>
                                    <Column header="소속" />
                                    <Column header="성명" />
                                    <Column header="ID" />
                                </Row>
                            </ColumnGroup>
                            <Column>
                                <template #body>
                                    <Checkbox name="" value="" v-model="cities" />
                                </template>
                            </Column>
                            <Column field="part" style="text-align:left;"></Column>
                            <Column style="width:16%" field="name"></Column>
                            <Column style="width:12%" field="id"></Column>
                        </DataTable>
                    </div>
                    <a class="btn_next_m">삭제</a>
                </div>
            </div>
            <a class="btn_next_m">저장</a>
        </div>
    </div>
    <!--검색 트리
    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_s center">
            <a class="popup_close" v-on:click="showYn = false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">설문대상</div>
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
                turn: '1',
                year: '2022',
                part: '직무스트레스',
                title: '2022 직무스트레스',
                period: '2022-08-01 ',
                activeStart: '2022-08-01',
                activeEnd: '2022-08-18',
                searchStart: '2022-08-01',
                searchEnd: '2022-08-18',
                status: '진행중',
                editInfo: 'dongkuk',
                authority: '6',
                question: '48',
                target: '306',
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