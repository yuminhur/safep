<template>
    <div class="w1800 center cont">
        <div class="tit_a">질문 유형 관리</div>
        <br><br>
        <div class="box_wrap">
            <div class="left border_box">
                ss
            </div>
            <div class="right border_box">
                dd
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
