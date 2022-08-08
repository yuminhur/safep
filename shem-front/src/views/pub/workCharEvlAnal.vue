<template>
    <div class="popup_wrap">
        <div class="popup_box center">
            <a class="popup_close">
                <i class="pi pi-times" style="font-size:24px;"></i>
            </a>
            <div class="tit_c">근로자 안전특성 평가 결과</div>
            <div class="chart_wrap work_chart center">



                <table class="table_a">
                    <tbody>
                        <tr>   
                            <td rowspan="5" class="table_tit">최근 3년간<br>사고 경험의 정도</td>
                            <td>작업 중 아차사고를 자주 경험한다.</td>
                        </tr>
                         <tr>
                            <td>작업 중 경미 상해를 경험했다.(부상으로 1일 미만 휴무치료)</td>
                        </tr>
                         <tr>
                            <td>-</td>
                        </tr>
                         <tr>
                            <td>-</td>
                        </tr>
                         <tr>
                            <td>자신으로 인하여 타인에게 상해를 경험하게 한 사실이 있다.</td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <a class="btn_next_lg">인쇄하기</a>
        </div> 
    </div>
</template>



<script>
    import RadioButton from 'primevue/radiobutton';

    export default {
        components: {
            RadioButton: RadioButton
        },
        data() {
            return {
                list: 'none'
            }
        }
    };
</script>