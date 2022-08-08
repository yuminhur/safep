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
            테이블..ddd
        </div>
    </div>
    <!--
    <div class="popup_wrap">
        <div class="popup_box center">
            <a class="popup_close">
                <i class="pi pi-times" style="font-size:24px;"></i>
            </a>
            <div class="tit_c">근로자 안전특성 평가 결과</div>
            <div class="chart_wrap center">
                d
            </div>
            <a class="btn_next_lg">인쇄하기</a>
        </div> 
    </div>
    -->
</template>



<script>
    import InputText from 'primevue/inputtext'
    import Dropdown from 'primevue/dropdown';

    export default {
        components: {
            InputText: InputText,
            Dropdown: Dropdown
        },
        data() {
            return {
                list: 'none',

                selectedCity: null,
                cities: [
                    {name: '직무스레스 평가', code: 'NY'},
                    {name: '안전특성 평가', code: 'PRS'}
                ]
            }
            
        }
    };
</script>