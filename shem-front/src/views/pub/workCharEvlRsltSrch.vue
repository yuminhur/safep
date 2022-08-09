<template>
    <div class="w1200 cont center">
        <div class="tit_a">근로자 안전특성 평가 결과</div>
        <br><br>
        <div class="border_box_n">
            <ul class="search_list">
                <li>
                    <span class="dot_text">소속</span><br>
                    <InputText Disabled class="p-inputtext-sm" type="text" v-model="value1" placeholder="S1CCL" />
                </li>
                <li>
                    <span class="dot_text">성명</span><br>
                    <InputText Disabled class="p-inputtext-sm" type="text" v-model="value1" placeholder="김동국" />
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
        </div>
        <div class="border_box">
            <DataTable :value="customers" :paginator="true" :rows="10"
                paginatorTemplate="CurrentPageReport FirstPageLink PrevPageLink PageLinks NextPageLink LastPageLink RowsPerPageDropdown"
                :rowsPerPageOptions="[10,20,50]" responsiveLayout="scroll"
                currentPageReportTemplate="Showing {first} to {last} of {totalRecords}">
                <Column field="name" header="Name"></Column>
                <Column field="country.name" header="Country"></Column>
                <Column field="company" header="Company"></Column>
                <Column field="representative.name" header="Representative"></Column>
                <template #paginatorstart>
                    <Button type="button" icon="pi pi-refresh" class="p-button-text" />
                </template>
                <template #paginatorend>
                    <Button type="button" icon="pi pi-cloud" class="p-button-text" />
                </template>
            </DataTable>  
        </div>
    </div>
</template>

<script>
import InputText from 'primevue/inputtext'
import Dropdown from 'primevue/dropdown'

import DataTable from 'primevue/datatable'
import Column from 'primevue/column'
import Button from 'primevue/button'

export default {
    components: {
        InputText, Dropdown, DataTable, Column, Button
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
            customers: null
        }
    },
    customerService: null,
    created() {
        
    },
    mounted() {
        this.customers = [
            {
                "id":1000,
                "name":"James Butt",
                "country":{
                    "name":"Algeria",
                    "code":"dz"
                },
                "company":"Benton, John B Jr",
                "date":"2015-09-13",
                "status":"unqualified",
                "verified":true,
                "activity":17,
                "representative":{
                    "name":"Ioni Bowcher",
                    "image":"ionibowcher.png"
                },
                "balance":70663
            },
            {
                "id":1001,
                "name":"Josephine Darakjy",
                "country":{
                    "name":"Egypt",
                    "code":"eg"
                },
                "company":"Chanay, Jeffrey A Esq",
                "date":"2019-02-09",
                "status":"proposal",
                "verified":true,
                "activity":0,
                "representative":{
                    "name":"Amy Elsner",
                    "image":"amyelsner.png"
                },
                "balance":82429
            },
            {
                "id":1002,
                "name":"Art Venere",
                "country":{
                    "name":"Panama",
                    "code":"pa"
                },
                "company":"Chemel, James L Cpa",
                "date":"2017-05-13",
                "status":"qualified",
                "verified":false,
                "activity":63,
                "representative":{
                    "name":"Asiya Javayant",
                    "image":"asiyajavayant.png"
                },
                "balance":28334
            },
            {
                "id":1003,
                "name":"Lenna Paprocki",
                "country":{
                    "name":"Slovenia",
                    "code":"si"
                },
                "company":"Feltz Printing Service",
                "date":"2020-09-15",
                "status":"new",
                "verified":false,
                "activity":37,
                "representative":{
                    "name":"Xuxue Feng",
                    "image":"xuxuefeng.png"
                },
                "balance":88521
            },
            {
                "id":1004,
                "name":"Donette Foller",
                "country":{
                    "name":"South Africa",
                    "code":"za"
                },
                "company":"Printing Dimensions",
                "date":"2016-05-20",
                "status":"proposal",
                "verified":true,
                "activity":33,
                "representative":{
                    "name":"Asiya Javayant",
                    "image":"asiyajavayant.png"
                },
                "balance":93905
            },
            {
                "id":1005,
                "name":"Simona Morasca",
                "country":{
                    "name":"Egypt",
                    "code":"eg"
                },
                "company":"Chapman, Ross E Esq",
                "date":"2018-02-16",
                "status":"qualified",
                "verified":false,
                "activity":68,
                "representative":{
                    "name":"Ivan Magalhaes",
                    "image":"ivanmagalhaes.png"
                },
                "balance":50041
            },
            {
                "id":1006,
                "name":"Mitsue Tollner",
                "country":{
                    "name":"Paraguay",
                    "code":"py"
                },
                "company":"Morlong Associates",
                "date":"2018-02-19",
                "status":"renewal",
                "verified":true,
                "activity":54,
                "representative":{
                    "name":"Ivan Magalhaes",
                    "image":"ivanmagalhaes.png"
                },
                "balance":58706
            },
            {
                "id":1007,
                "name":"Leota Dilliard",
                "country":{
                    "name":"Serbia",
                    "code":"rs"
                },
                "company":"Commercial Press",
                "date":"2019-08-13",
                "status":"renewal",
                "verified":true,
                "activity":69,
                "representative":{
                    "name":"Onyama Limba",
                    "image":"onyamalimba.png"
                },
                "balance":26640
            },
            {
                "id":1008,
                "name":"Sage Wieser",
                "country":{
                    "name":"Egypt",
                    "code":"eg"
                },
                "company":"Truhlar And Truhlar Attys",
                "date":"2018-11-21",
                "status":"unqualified",
                "verified":true,
                "activity":76,
                "representative":{
                    "name":"Ivan Magalhaes",
                    "image":"ivanmagalhaes.png"
                },
                "balance":65369
            },
            {
                "id":1009,
                "name":"Kris Marrier",
                "country":{
                    "name":"Mexico",
                    "code":"mx"
                },
                "company":"King, Christopher A Esq",
                "date":"2015-07-07",
                "status":"proposal",
                "verified":false,
                "activity":3,
                "representative":{
                    "name":"Onyama Limba",
                    "image":"onyamalimba.png"
                },
                "balance":63451
            },
            {
                "id":1010,
                "name":"Minna Amigon",
                "country":{
                    "name":"Romania",
                    "code":"ro"
                },
                "company":"Dorl, James J Esq",
                "date":"2018-11-07",
                "status":"qualified",
                "verified":false,
                "activity":38,
                "representative":{
                    "name":"Anna Fali",
                    "image":"annafali.png"
                },
                "balance":71169
            },
            {
                "id":1011,
                "name":"Abel Maclead",
                "country":{
                    "name":"Singapore",
                    "code":"sg"
                },
                "company":"Rangoni Of Florence",
                "date":"2017-03-11",
                "status":"qualified",
                "verified":true,
                "activity":87,
                "representative":{
                    "name":"Bernardo Dominic",
                    "image":"bernardodominic.png"
                },
                "balance":96842
            },
            {
                "id":1012,
                "name":"Kiley Caldarera",
                "country":{
                    "name":"Serbia",
                    "code":"rs"
                },
                "company":"Feiner Bros",
                "date":"2015-10-20",
                "status":"unqualified",
                "verified":false,
                "activity":80,
                "representative":{
                    "name":"Onyama Limba",
                    "image":"onyamalimba.png"
                },
                "balance":92734
            },
            {
                "id":1013,
                "name":"Graciela Ruta",
                "country":{
                    "name":"Chile",
                    "code":"cl"
                },
                "company":"Buckley Miller & Wright",
                "date":"2016-07-25",
                "status":"negotiation",
                "verified":false,
                "activity":59,
                "representative":{
                    "name":"Amy Elsner",
                    "image":"amyelsner.png"
                },
                "balance":45250
            },
            {
                "id":1014,
                "name":"Cammy Albares",
                "country":{
                    "name":"Philippines",
                    "code":"ph"
                },
                "company":"Rousseaux, Michael Esq",
                "date":"2019-06-25",
                "status":"new",
                "verified":true,
                "activity":90,
                "representative":{
                    "name":"Asiya Javayant",
                    "image":"asiyajavayant.png"
                },
                "balance":30236
            },
            {
                "id":1015,
                "name":"Mattie Poquette",
                "country":{
                    "name":"Venezuela",
                    "code":"ve"
                },
                "company":"Century Communications",
                "date":"2017-12-12",
                "status":"negotiation",
                "verified":false,
                "activity":52,
                "representative":{
                    "name":"Anna Fali",
                    "image":"annafali.png"
                },
                "balance":64533
            },
            {
                "id":1016,
                "name":"Meaghan Garufi",
                "country":{
                    "name":"Malaysia",
                    "code":"my"
                },
                "company":"Bolton, Wilbur Esq",
                "date":"2018-07-04",
                "status":"unqualified",
                "verified":false,
                "activity":31,
                "representative":{
                    "name":"Ivan Magalhaes",
                    "image":"ivanmagalhaes.png"
                },
                "balance":37279
            },
            {
                "id":1017,
                "name":"Gladys Rim",
                "country":{
                    "name":"Netherlands",
                    "code":"nl"
                },
                "company":"T M Byxbee Company Pc",
                "date":"2020-02-27",
                "status":"renewal",
                "verified":true,
                "activity":48,
                "representative":{
                    "name":"Stephen Shaw",
                    "image":"stephenshaw.png"
                },
                "balance":27381
            },
            {
                "id":1018,
                "name":"Yuki Whobrey",
                "country":{
                    "name":"Israel",
                    "code":"il"
                },
                "company":"Farmers Insurance Group",
                "date":"2017-12-21",
                "status":"negotiation",
                "verified":true,
                "activity":16,
                "representative":{
                    "name":"Bernardo Dominic",
                    "image":"bernardodominic.png"
                },
                "balance":9257
            },
            {
                "id":1019,
                "name":"Fletcher Flosi",
                "country":{
                    "name":"Argentina",
                    "code":"ar"
                },
                "company":"Post Box Services Plus",
                "date":"2016-01-04",
                "status":"renewal",
                "verified":true,
                "activity":19,
                "representative":{
                    "name":"Xuxue Feng",
                    "image":"xuxuefeng.png"
                },
                "balance":67783
            },
            {
                "id":1020,
                "name":"Bette Nicka",
                "country":{
                    "name":"Paraguay",
                    "code":"py"
                },
                "company":"Sport En Art",
                "date":"2016-10-21",
                "status":"renewal",
                "verified":false,
                "activity":100,
                "representative":{
                    "name":"Onyama Limba",
                    "image":"onyamalimba.png"
                },
                "balance":4609
            }
        ];
    }
};
</script>