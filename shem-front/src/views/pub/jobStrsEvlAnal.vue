<template>
    <div class="popup_wrap">
        <div class="popup_box center">
            <a class="popup_close">
                <i class="pi pi-times" style="font-size:24px;"></i>
            </a>
            <div class="tit_c">직무스트레스 평가 결과</div>
            <div class="chart_wrap stress_chart center">
                <table class="table_b">
                    <colgroup>
                        <col width="6%">
                        <col width="11%">
                        <col width="6%">
                        <col width="31%">
                        <col width="6%">
                        <col width="8%">
                        <col width="6%">
                        <col width="8%">
                        <col width="10%">
                        <col width="8%">
                    </colgroup>
                    <tbody>
                        <tr>
                            <th>성명</th>
                            <td>김민석</td>
                            <th>소속</th>
                            <td>동반협력실 안전환경기획팀</td>
                            <th>직책</th>
                            <td>과장</td>
                            <th>나이</th>
                            <td>00</td>
                            <th>근속연수</th>
                            <td>00년</td>
                        </tr>
                    </tbody>
                </table>
                
                <table class="table_b">
                    <colgroup>
                        <col width="12%">
                        <col width="68%">
                        <col width="10%">
                        <col width="10%">
                    </colgroup>
                    <thead>
                        <tr>
                            <th>항목</th>
                            <th>내용</th>
                            <th>점수</th>
                            <th>참고치</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>물리환경</td>
                            <td>작업 방식의 위험성, 공기의 오염, 신체 부담 등</td>
                            <td>22.22</td>
                            <td>하위25%</td>
                        </tr>
                        <tr>
                            <td>직무요구</td>
                            <td>시간적 압박, 업무량 증가, 업무 중 중단, 책임감, 과도한 직무 부담 등</td>
                            <td>58.33</td>
                            <td>하위25%</td>
                        </tr>
                        <tr>
                            <td>직무자율</td>
                            <td>기술적 재량 및 자율성, 업무 예측 가능성, 직무수행 권한 등</td>
                            <td>20.00</td>
                            <td>하위25%</td>
                        </tr>
                        <tr>
                            <td>관계갈등</td>
                            <td>동료의 지지, 상사의 지지, 전반적 지지 등</td>
                            <td>8.00</td>
                            <td>하위50%</td>
                        </tr>
                        <tr>
                            <td>직무 불안정</td>
                            <td>구직 기회, 고용 불안정성 등</td>
                            <td>16.67</td>
                            <td>하위50%</td>
                        </tr>
                        <tr>
                            <td>조직체계</td>
                            <td>조직의 정략 및 운영 체계, 조직의 자원, 조직 내 갈등, 합리적 의사소통 등</td>
                            <td>19.05</td>
                            <td>하위50%</td>
                        </tr>
                        <tr>
                            <td>보상 부적절</td>
                            <td>존중, 내적 동기, 기대 부적합 등</td>
                            <td>22.22</td>
                            <td>하위25%</td>
                        </tr>
                        <tr>
                            <td>직장문화</td>
                            <td>한국적인 집단주의적 문화, 비합리적인 의사소통체계, 비공식적 직장문화 등</td>
                            <td>33.33</td>
                            <td>하위50%</td>
                        </tr>
                    </tbody>
                </table>
                <div class="table_align">
                    <table class="table_a">
                        <thead>
                            <tr>
                                <th>총점</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    <span class="dot_text">
                                        <strong>성별</strong> : 
                                        남
                                    </span><br>
                                    <span class="dot_text">
                                        <strong>점수</strong> : 
                                        25.02점
                                    </span><br>
                                    <span class="dot_text">
                                        <strong>참고치</strong> : 
                                        하위 25%
                                    </span>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <table class="table_a">
                        <thead>
                            <tr>
                                <th>
                                    진단결과
                                </th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    귀하의 항목별 점수와 참고치는 <strong>하위 25%</strong>입니다.<br>
                                    점수가 <strong>낮을수록</strong> 직무스트레스가 상대적으로 <strong>낮다는</strong> 것을 의미합니다.<br>
                                    각 항목별 참고치의 점수가 낮은 방향으로 <strong>유지</strong>가 필요합니다.
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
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