<template>
    <div class="w1200 center cont">
        <div class="tit_a">질문관리</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">시행연도</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="2022" />
                </li>
                <li>
                    <span class="dot_text">설문구분</span><br>
                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="근로자안전특성" />
                </li>
                <li>
                    <span class="dot_text">평가명</span><br>
                    <InputText class="p-inputtext-sm" type="text" v-model="value1" placeholder="2022 근로자안전특성 평가" />
                </li>
            </ul>
            <a class="btn_next_m">검색</a>
        </div>
        <div class="border_box">
            <Panel header="안전행동 > 준수" :toggleable="true" v-model:collapsed="isCollapsed">
                <DataTable :value="customers">
                    <template #header>
                        <div class="table_header_wrap">
                            <div style="text-align:right">
                                <div>
                                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                        placeholder="보기유형" />
                                </div>
                                <div>
                                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                        placeholder="안전소양" />
                                </div>
                                <div>
                                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                        placeholder="게시" />
                                </div>
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:7%">
                                <template #header>
                                    <Checkbox name="" value="" v-model="cities" />
                                </template>
                            </Column>
                            <Column header="순서" style="width:7%;" />
                            <Column header="질문내용" />
                            <Column header="보기유형" />
                            <Column header="안전소양" />
                            <Column header="게시" />
                        </Row>
                    </ColumnGroup>
                    <Column>
                        <template #body>
                            <Checkbox name="" value="" v-model="cities" />
                        </template>
                    </Column>
                    <Column field="turn"></Column>
                    <Column>
                        <template #body>
                            <InputText class="p-inputtext-sm" type="text" v-model="value1"
                                placeholder="ex) 수시로 업무에 필요한 장비 및 공구의 이상유무 확인을 노력한다." />
                        </template>
                    </Column>
                    <Column style="width:12%">
                        <template #body>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="사지선다" />
                        </template>
                    </Column>
                    <Column style="width:12%">
                        <template #body>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="N" />
                        </template>
                    </Column>
                    <Column style="width:12%">
                        <template #body>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="Y" />
                        </template>
                    </Column>
                    <template #footer>
                        <div style="text-align:right">
                            <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                        </div>
                    </template>
                </DataTable>
            </Panel>
            <Panel header="안전행동 > 준수" :toggleable="true" v-model:collapsed="isCollapsed">
                <DataTable :value="customers">
                    <template #header>
                        <div class="table_header_wrap">
                            <div style="text-align:right">
                                <div>
                                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                        placeholder="보기유형" />
                                </div>
                                <div>
                                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                        placeholder="안전소양" />
                                </div>
                                <div>
                                    <Dropdown v-model="selectedCity" :options="cities" optionLabel="name"
                                        placeholder="게시" />
                                </div>
                            </div>
                        </div>
                    </template>
                    <ColumnGroup type="header">
                        <Row>
                            <Column style="width:7%">
                                <template #header>
                                    <Checkbox name="" value="" v-model="cities" />
                                </template>
                            </Column>
                            <Column header="순서" style="width:7%;" />
                            <Column header="질문내용" />
                            <Column header="보기유형" />
                            <Column header="안전소양" />
                            <Column header="게시" />
                        </Row>
                    </ColumnGroup>
                    <Column>
                        <template #body>
                            <Checkbox name="" value="" v-model="cities" />
                        </template>
                    </Column>
                    <Column field="turn"></Column>
                    <Column>
                        <template #body>
                            <InputText class="p-inputtext-sm" type="text" v-model="value1"
                                placeholder="ex) 수시로 업무에 필요한 장비 및 공구의 이상유무 확인을 노력한다." />
                        </template>
                    </Column>
                    <Column style="width:12%">
                        <template #body>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="사지선다" />
                        </template>
                    </Column>
                    <Column style="width:12%">
                        <template #body>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="N" />
                        </template>
                    </Column>
                    <Column style="width:12%">
                        <template #body>
                            <Dropdown v-model="selectedCity" :options="cities" optionLabel="name" placeholder="Y" />
                        </template>
                    </Column>
                    <template #footer>
                        <div style="text-align:right">
                            <a href="#none" class="table_icons"><i class="pi pi-plus"></i></a>
                            <a href="#none" class="table_icons"><i class="pi pi-minus"></i></a>
                        </div>
                    </template>
                </DataTable>
            </Panel>
            <a class="btn_next_m">저장</a>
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
import Panel from 'primevue/panel'

export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button, ColumnGroup, Row, Checkbox, Panel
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
                turn: '1',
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
