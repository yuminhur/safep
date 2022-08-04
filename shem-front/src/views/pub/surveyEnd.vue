<template>
    <div class="cont_s">
        <div class="w1200 survey_end center">
            <div class="tit_b">
                평가 제출이 완료되었습니다.<br>
                <sapn class="sub_tit_b">평가에 응해주셔서 감사드립니다.</sapn>
            </div>
            <br><br>
            <a hef="#" class="btn_next_lg center">평가 결과보기</a>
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