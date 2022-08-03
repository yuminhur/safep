<template>
     <div v-cloak>
        <div>
            <h3>퍼블</h3>
        </div>
        <div>
            <ul>
                <li><router-link to="/pub/srvyGuide" class="navi_home">설문시작</router-link></li>
                <li><router-link to="/pub/srvyPrcs" class="navi_home">설문진행</router-link></li>
                <li><router-link to="/pub/surveyEnd" class="navi_home">설문종료</router-link></li>
                <li><router-link to="/pub/workCharEvlRsltSrch" class="navi_home">근로자특성평가 결과조회</router-link></li>
                <li><router-link to="/pub/workCharEvlAnal" class="navi_home">근로자특성평가 분석표</router-link></li>
                <li><router-link to="/pub/jobStrsEvlRsltSrch" class="navi_home">직무 스트레스 평가 결과조회</router-link></li>
                <li><router-link to="/pub/jobStrsEvlAnal" class="navi_home">직무 스트레스 평가 분석표</router-link></li>
                <li><router-link to="/pub/workCharEvlRprt" class="navi_home">근로자 특성 평가 리포트</router-link></li>
                <li><router-link to="/pub/jobStrsEvlRprt" class="navi_home">직무 스트레스 평가 리포트</router-link></li>
            </ul>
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