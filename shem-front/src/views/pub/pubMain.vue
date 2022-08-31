<template>
     <div v-cloak>
        <div>
            <h3>퍼블</h3>
        </div>
        <div style="width: 600px; height: 500px; margin:0 auto">
            <ul style="display:inline-block">
                <li><router-link to="/pub/srvyMng" class="navi_home">설문관리</router-link></li>
                <li><router-link to="/pub/qustTypeMng" class="navi_home">질문유형관리</router-link></li>
                <li><router-link to="/pub/examTypeMng" class="navi_home">보기유형관리</router-link></li>
                <li><router-link to="/pub/qustMng" class="navi_home">질문관리</router-link></li>
                <li><router-link to="/pub/rsltSrchAtrtMng" class="navi_home">결과조회 권한관리</router-link></li>
                <li><router-link to="/pub/srvyTrgtMng" class="navi_home">설문대상관리</router-link></li>
                <li><router-link to="/pub/jobStrsEvlRefMng" class="navi_home">직무스트레스평가 참고치관리</router-link></li>
            </ul>
            <ul style="display:inline-block; float:right">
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

<style scoped>
li {
    font-size: 20px;
    margin-bottom: 15px;
}
</style>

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