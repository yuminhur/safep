<template>
    <div class="w1800 center cont">
        <div class="tit_a">보기 유형 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="left border_box">
                <div class="search_area">
                    <ul class="search_list">
                        <li>
                            <span class="dot_text">보기유형명</span><br>
                            <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="보기유형" />
                        </li>
                    </ul>
                    <a hef="#" class="btn_next_m center">검색</a>
                </div>
                <div class="list_area">
                    <DataTable :value="customers" :paginator="true" :rows="10"
                        paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink"
                        :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
                        currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                        <template #header>
                            <div style="text-align:right">
                                <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                                <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                            </div>
                        </template>
                        <ColumnGroup type="header">
                            <Row>
                                <Column style="width:7%">
                                    <template #header>
                                        <Checkbox name="" value="" v-model="cities" />
                                    </template>
                                </Column>
                                <Column header="보기유형" style="width:40%;"/>
                                <Column header="비고" />
                            </Row>
                        </ColumnGroup>
                        <Column>
                            <template #body>
                                <Checkbox name="" value="" v-model="cities" />
                            </template>
                        </Column>
                        <Column field="example"></Column>
                        <Column field="note"></Column>
                    </DataTable>
                    <a hef="#" class="btn_next_m center">저장</a>
                </div>
            </div>

            <div class="right border_box">
                <div class="input_lg">
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="사지선다" />
                </div>
                <br>
                <DataTable :value="customers" :paginator="true" :rows="10"
                    paginatorTemplate="FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink"
                    :rows-per-page-options="[10,20,50]" responsiveLayout="scroll"
                    currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                    <template #header>
                        <div style="text-align:right">
                            <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:7%">
                                <template #header>
                                    <Checkbox name="" value="" v-model="cities" />
                                </template>
                            </Column>
                            <Column header="보기번호" />
                            <Column header="보기내용" />
                            <Column header="보기순서" />
                            <Column header="배점" />
                        </Row>
                    </ColumnGroup>
                    <Column>
                        <template #body>
                            <Checkbox name="" value="" v-model="cities" />
                        </template>
                    </Column>
                    <Column field="examNum"></Column>
                    <Column field="examCont"></Column>
                    <Column field="examTurn"></Column>
                    <Column field="point"></Column>
                </DataTable>
                <div class="center">
                    <a hef="#" class="btn_pre_m center">돌아가기</a>
                    <a hef="#" class="btn_next center">저장</a>
                </div>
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

export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button, ColumnGroup, Row, Checkbox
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
            showSn: false,
            
        }
    },
    customerService: null,
    created() {
        
    },
    mounted() {
        this.customers = [
            {   
                note: '사지선다',
                example: '사지선다',
                examNum: '1',
                examCont: '전혀 그렇지 않다',
                examTurn: '1',
                point: '4',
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
