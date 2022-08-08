<template>
    <div class="cont_s">
        <div class="w800 survey_guide_wrap center">
            <div class="tit_a">
                근로자 안전특성 평가<br>
                <p class="sub_tit_c">
                    본 조사는 전 근로자를 대상으로 실시하는 동국제강의 안전보건 특성 및 수준에 관한 조사입니다.<br>
                    근로자의 소중한 설문조사를 통해 동국제강의 안전보건 수준 향상에 활용하고자 하오니 적극적인 협조바랍니다.
                </p>
            </div>
            <br>
            <div class="w800 center border_box">
                <ul class="survey_guide">
                    <li>
                        <span class="dot_text">
                            <strong>설문기간</strong>&nbsp;:&nbsp;22년 00월 00일 ~ 00월 00일
                        </span>
                    </li>
                    <li>
                        <span class="dot_text">
                            <strong>조사대상</strong>&nbsp;:&nbsp;사업장 소속의 전 근로자
                        </span>
                    </li>
                    <li>
                        <span class="dot_text">
                            <strong>문항 및 소요시간</strong>&nbsp;:&nbsp;48문항 / 약 30분 소요 예상
                            <span class="limit_caution">※ 제한시간내 평가 미완료시 평가가 처음부터 재진행 됩니다.</span>
                        </span>
                    </li>
                    <li>
                        <span class="dot_text">
                            <strong>문의처</strong>&nbsp;:&nbsp;각 사업장 안전환경팀 및 안전환경기획팀 <span class="contact_num">(&nbsp;<i class="pi pi-phone" style="font-size:14px;"></i>&nbsp;02-317-1184)</span>
                        </span>
                    </li>
                </ul>
                <div class="guide_caution">※ 본 설문은 동국제강 내 안전보건의 목적으로만 활용됩니다. </div>
            </div>
            <br><br>
            <a hef="#" class="btn_next_lg center">평가 참여하기</a>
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