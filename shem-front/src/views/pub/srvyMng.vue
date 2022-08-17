<template>
    <div class="w1800 cont center">
        <div class="tit_a">설문현황</div>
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
                    <span class="dot_text">설문기간</span><br>
                    <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single" placeholder="설문시작일" />
                </li>
                <li>
                    <Calendar class="period" v-model="surveyEndDt" dateFormat="yy-mm-dd" selectionMode="single"
                        placeholder="설문시작일" />
                </li>
                <li>
                    <span class="dot_text">진행상태</span><br>
                    <div class="checkbox_wrap">
                        <div class="p-field-checkbox">
                            <Checkbox name="" value="" v-model="cities" />
                            <label>진행중</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox name="" value="" v-model="cities" />
                            <label>진행예정</label>
                        </div>
                        <div class="p-field-checkbox">
                            <Checkbox name="" value="" v-model="cities" />
                            <label>완료</label>
                        </div>
                    </div>
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="border_box">
            <DataTable :value="customers" :paginator="true" :rows="10"
                paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <template #header>
                    <div style="text-align:right">
                        <Button label="설문등록" class="registration_btn p-button-sm" v-on:click="showSn= true" />
                    </div>
                </template>
                <ColumnGroup type="header">
                    <Row>
                        <Column header="순번" field="turn" />
                        <Column header="시행년도" field="year" />
                        <Column header="설문구분" field="part" />
                        <Column header="설문명" field="title" />
                        <Column header="설문기간" field="period" />
                        <Column header="버튼활성화 시작일" field="activeStart" />
                        <Column header="버튼활성화 마감일" field="activeEnd" />
                        <Column header="결과조회 시작일" field="searchStart" />
                        <Column header="결과조회 마감일" field="searchEnd" />
                        <Column header="진행상태" field="status" />
                        <Column header="질문" field="question" />
                        <Column header="설문대상" field="target" />
                        <Column header="조회권한" field="authority" />
                        <Column header="수정자ID" field="editInfo" />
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
                <Column>
                    <template #body>
                        <Button type="button" label="등록" class="p-button-primary"></Button>
                    </template>
                </Column>
                <Column>
                    <template #body>
                        <Button type="button" label="등록" class="p-button-primary"></Button>
                    </template>
                </Column>
                <Column>
                    <template #body>
                        <Button type="button" label="등록" class="p-button-primary"></Button>
                    </template>
                </Column>
                <Column field="editInfo"></Column>
            </DataTable>
        </div>
    </div>
    <!--검색 트리-->
    <div class="popup_wrap" v-show="showYn">
        <div class="popup_box_s center">
            <a class="popup_close" v-on:click="showYn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">소속 선택</div>
            <div class="tree_wrap">
                <Tree :value="nodes" selectionMode="checkbox" v-model:selectionKeys="selectedKeys3"
                    @nodeSelect="onNodeSelect" @nodeUnselect="onNodeUnselect">
                </Tree>
            </div>
            <a class="btn_next_sm">선택</a>
        </div>
    </div>
    <!--설문 등록-->
    <div class="popup_wrap" v-show="showSn">
        <div class="popup_box center">
            <a class="popup_close" v-on:click="showSn= false"><i class="pi pi-times" style="font-size:24px;"></i></a>
            <div class="tit_c">설문 등록</div>
            <br>
            <div class="registration_wrap center">
                <table>
                    <colgroup>
                        <col width="30%">
                        <col width="70%">
                    </colgroup>
                    <tbody>
                        <tr>
                            <th>시행년도</th>
                            <td>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="시행년도" />
                            </td>
                        </tr>
                        <tr>
                            <th>설문구분</th>
                            <td>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="직무스트레스" />
                            </td>
                        </tr>
                        <tr>
                            <th>설문명</th>
                            <td>
                                <InputText class="p-inputtext-sm" type="text" v-model="value1"
                                    placeholder="2022 직무스트레스 평가" />
                            </td>
                        </tr>
                        <tr>
                            <th>설문기간</th>
                            <td class="calendar_period">
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="설문 시작일" />&nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="설문 마감일" />
                            </td>
                        </tr>
                        <tr>
                            <th>버튼활성화 기간</th>
                            <td class="calendar_period">
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="버튼활성화 시작일" />&nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="버튼활성화 마감일" />
                            </td>
                        </tr>
                        <tr>
                            <th>결과조회 기간</th>
                            <td class="calendar_period">
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="결과조회 시작일" />&nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="결과조회 마감일" />
                            </td>
                        </tr>
                        <tr>
                            <th>재평가 기간</th>
                            <td class="calendar_period">
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="재평가 시작일" />&nbsp;&nbsp;&nbsp;~&nbsp;&nbsp;&nbsp;
                                <Calendar v-model="surveyBgnDt" dateFormat="yy-mm-dd" selectionMode="single"
                                placeholder="재평가 마감일" />
                            </td>
                        </tr>
                        <tr>
                            <th>질문 순차표시 여부</th>
                            <td>
                                <Checkbox name="" value="" v-model="cities" />
                            </td>
                        </tr>
                        <tr>
                            <th>직무스트레스 참고치</th>
                            <td>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="2022 공단 참조치" />
                            </td>
                        </tr>
                        <tr>
                            <th>질문유형</th>
                            <td>
                                <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                    placeholder="초기 질문유형" />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div class="center">
                <a hef="#" class="btn_pre_sm center">취소</a>
                <a hef="#" class="btn_next_sm center">저장</a>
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
                {name: '직무스레스 평가', code: 'NY'},
                {name: '안전특성 평가', code: 'PRS'}
            ],
            surveyBgnDt: '',
            surveyEndDt: '',
            customers: null,
            showYn: false,
            showSn: false,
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