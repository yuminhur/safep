<template>
    <div class="w1800 cont center">
        <div class="tit_a">결과 조회 권한 관리</div>
        <br><br>
        <div class="search_list_wrap">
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
                </ul>
            </div>
            <div class="authority_list_wrap">
                <div>
                    <span class="authority_tit">조회자</span>
                    <ul class="search_list authority_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="소속명" />
                        </li>
                        <li>
                            <span class="dot_text">이름</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="김동국" />
                        </li>
                        <li>
                            <span class="dot_text">사번</span><br>
                            <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="000000" />
                        </li>
                    </ul>
                </div>
                <div>
                    <span class="authority_tit">대상자</span>
                    <ul class="search_list authority_list">
                        <li>
                            <span class="dot_text">소속</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="소속명" />
                        </li>
                        <li>
                            <span class="dot_text">이름</span><br>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="김동국" />
                        </li>
                        <li>
                            <span class="dot_text">사번</span><br>
                            <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="000000" />
                        </li>
                    </ul>
                </div>
            </div>
        </div>
        <div><a class="btn_next_m">검색</a></div>
        <br><br>
        <div class="border_box">
            <DataTable :value="customers" :paginator="true" :rows="10"
                paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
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
            <br><br><br>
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
                            <Button label="권한등록" class="authority_btn p-button-sm" v-on:click="showYn= true" />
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
                        <Column header="조회자 이름" style="width:9%" />
                        <Column header="조회자 사번" style="width:9%" />
                        <Column header="대상자 소속" />
                        <Column header="대상자 이름" style="width:9%" />
                        <Column header="대상자 사번" style="width:9%" />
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
                <Column field="turn"></Column>
                <Column field="turn"></Column>
                <Column field="turn"></Column>
            </DataTable>
            <a class="btn_next_m">저장</a>
        </div>
    </div>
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
            <div class="authority_popup_tit">
                <div class="dot_text left">조회자</div>
                <div class="dot_text left">대상자</div>
            </div>
            <div class="authority_popup">
                <div class=" border_box left">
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
                    <div class="line"></div>
                    <DataTable :value="customers" :paginator="true" :rows="10"
                    paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                    :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
                    currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                        <template #header>
                            <span class="authority_list_tit">조회목록</span>
                            <div style="text-align:right">
                                <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            </div>
                        </template>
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
                                <Column header="" />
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
                        <Column style="width:6%">
                            <template #body>
                                <a href="#none" class="table_icons_s"><i class="pi pi-plus"></i></a>
                            </template>
                        </Column>
                    </DataTable>
                    <div class="line"></div>
                    <DataTable :value="customers">
                        <template #header>
                            <span class="authority_list_tit">등록목록</span>
                            <div style="text-align:right">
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
                                <Column header="소속" />
                                <Column header="성명" />
                                <Column header="ID" />
                                <Column header="" />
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
                        <Column style="width:6%">
                            <template #body>
                                <a href="#none" class="table_icons_s"><i class="pi pi-minus"></i></a>
                            </template>
                        </Column>
                    </DataTable>
                </div>
                <div class=" border_box right">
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
                    <div class="line"></div>
                    <DataTable :value="customers" :paginator="true" :rows="10"
                    paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                    :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
                    currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                        <template #header>
                            <span class="authority_list_tit">조회목록</span>
                            <div style="text-align:right">
                                <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            </div>
                        </template>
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
                                <Column header="" />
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
                        <Column style="width:6%">
                            <template #body>
                                <a href="#none" class="table_icons_s"><i class="pi pi-plus"></i></a>
                            </template>
                        </Column>
                    </DataTable>
                    <div class="line"></div>
                    <DataTable :value="customers">
                        <template #header>
                            <span class="authority_list_tit">등록목록</span>
                            <div style="text-align:right">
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
                                <Column header="소속" />
                                <Column header="성명" />
                                <Column header="ID" />
                                <Column header="" />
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
                        <Column style="width:6%">
                            <template #body>
                                <a href="#none" class="table_icons_s"><i class="pi pi-minus"></i></a>
                            </template>
                        </Column>
                    </DataTable>
                    
                </div>
            </div>
            <a class="btn_next_m">저장</a>
        </div>
    </div>
    <!--검색 트리
    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="trees_wrap center">
                <div>
                    <div class="tit_c">조회자</div>
                    <div class="tree_wrap">
                        <Tree :value="nodes" selectionMode="checkbox" v-model:selectionKeys="selectedKeys3"
                            @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                        </Tree>
                    </div>
                </div>
                <div>
                    <div class="tit_c">대상자</div>
                    <div class="tree_wrap">
                        <Tree :value="nodes" selectionMode="checkbox" v-model:selectionKeys="selectedKeys3"
                            @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                        </Tree>
                    </div>
                </div>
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
import Panel from 'primevue/panel'


export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button, Tree, ColumnGroup, Row, Checkbox, Calendar, Panel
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
            surveyBgnDt: '',
            surveyEndDt: '',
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
                part: '관리직/사장/영업본부/열연영업담당길이가 길어지면',
                name: '박동국',
                id: 'dongkuk.park'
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