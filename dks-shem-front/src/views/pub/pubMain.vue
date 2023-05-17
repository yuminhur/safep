<template>
     <div v-cloak>
        <div>
            <h3>퍼블</h3>
        </div>
        <div style="width:1200px;margin:0 auto;">
            <ul style="display:block">
                <li><router-link to="/pub/statsDetail">통계_사업장별 상세</router-link></li>
                <li><router-link to="/pub/rprtstatusStats">사업장 신고현황 통계</router-link></li>
                <li><router-link to="/pub/unaprvMng">미승인 리스트 관리</router-link></li>
                <li><router-link to="/pub/prpsReg">신고하기_수정</router-link></li>
                <li><router-link to="/pub/prpsEnd">신고하기 완료</router-link></li>
                <li><router-link to="/pub/prpsStat">신고현황_수정</router-link></li>
                <li><router-link to="/pub/prpsstatPopup">신고내용</router-link></li>
                <li><router-link to="/pub/prpsstatTreePopup">조직도 팝업/미승인 사유 팝업</router-link></li>
                <li><router-link to="/pub/prpsActionPopup">신고내용조치 팝업</router-link></li>
                <li><router-link to="/pub/prpsEditPopup">신고내용조치 작성 팝업</router-link></li>
            </ul>
            <br><br>
            <ul style="display:block">
                <li><router-link to="/pub/srvyMng">설문관리</router-link></li>
                <li><router-link to="/pub/qustTypeMng">질문유형관리</router-link></li>
                <li><router-link to="/pub/examTypeMng">보기유형관리</router-link></li>
                <li><router-link to="/pub/qustMng">질문관리</router-link></li>
                <li><router-link to="/pub/rsltSrchAtrtMng">결과조회 권한관리</router-link></li>
                <li><router-link to="/pub/srvyTrgtMng">설문대상관리</router-link></li>
                <li><router-link to="/pub/jobStrsEvlRefMng">직무스트레스평가 참고치관리</router-link></li>
            </ul>
            <br><br>
            <ul style="display:block;">
                <li><router-link to="/pub/srvyGuide">설문시작</router-link></li>
                <li><router-link to="/pub/srvyPrcs">설문진행</router-link></li>
                <li><router-link to="/pub/surveyEnd">설문종료</router-link></li>
                <li><router-link to="/pub/workCharEvlRsltSrch">근로자특성평가 결과조회</router-link></li>
                <li><router-link to="/pub/workCharEvlAnal">근로자특성평가 분석표</router-link></li>
                <li><router-link to="/pub/jobStrsEvlRsltSrch">직무 스트레스 평가 결과조회</router-link></li>
                <li><router-link to="/pub/jobStrsEvlAnal">직무 스트레스 평가 분석표</router-link></li>
                <li><router-link to="/pub/workCharEvlRprt">근로자 특성 평가 리포트</router-link></li>
                <li><router-link to="/pub/jobStrsEvlRprt">직무 스트레스 평가 리포트</router-link></li>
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