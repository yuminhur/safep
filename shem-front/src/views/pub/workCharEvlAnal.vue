<template>
    <div class="popup_wrap">
        <div class="popup_box center">
            <a class="popup_close">
                <i class="pi pi-times" style="font-size:24px;"></i>
            </a>
            <div class="tit_c">근로자 안전특성 평가 결과</div>
            <div class="chart_wrap work_chart center">
                <!--관리자 결과표 화면-->
                <!--인적사항-->
                <!--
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
                            <td class="table_tit">성명</td>
                            <td>김민석</td>
                            <td class="table_tit">소속</td>
                            <td>동반협력실 안전환경기획팀</td>
                            <td class="table_tit">직책</td>
                            <td>과장</td>
                            <td class="table_tit">나이</td>
                            <td>00</td>
                            <td class="table_tit">근속연수</td>
                            <td>00년</td>
                        </tr>
                    </tbody>
                </table>
                -->
                <table>
                    <thead>
                        
                    </thead>
                </table>
                <table class="table_b">
                    <thead>
                        <tr>
                            <th>최근 3년간 사고 경험의 정도</th>
                            <th>점수</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>작업 중 아차사고를 자주 경험한다</td>
                            <td>1</td>
                        </tr>
                        <tr>
                            <td>작업 중 경미 상해를 경험했다.(부상으로 1일 미만 휴무치료)</td>
                            <td>1</td>
                        </tr>
                        <tr>
                            <td>작업 중 경상해를 경험했다.(부상 1일 이상~14 미만 휴무치료)</td>
                            <td>0</td>
                        </tr>
                        <tr>
                            <td>작업 중 중상해를 경험했다.(2주 이상 휴무치료)</td>
                            <td>0</td>
                        </tr>
                        <tr>
                            <td>자신으로 인하여 타인에게 상해를 경험하게 한 사실이 있다</td>
                            <td>1</td>
                        </tr>
                    </tbody>
                </table>
                <!--일반 사용자 결과표 화면-->
                <!--안전행동/불안전행동-->
                <div class="table_align">
                    <table class="table_b">
                        <thead>
                            <tr>
                                <th colspan="4">안전행동</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td><strong>평균</strong></td>
                                <td>3.7점</td>
                                <td><strong>수준</strong></td>
                                <td>보통(B)</td>
                            </tr>
                        </tbody>
                    </table>
                    <table class="table_b">
                        <thead>
                            <tr>
                                <th colspan="4" class="table_tit_r">불안전행동</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td><strong>평균</strong></td>
                                <td>3.7점</td>
                                <td><strong>수준</strong></td>
                                <td>보통(B)</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <!--차트-->
                <div class="chart_a">
                    <BarLineChart
                        :chartdata="barChart.data"
                        :options="barChart.options"
                        ref="refBarChart">
                    </BarLineChart>
                </div>
                <table class="table_b">
                    <colgroup>
                        <col width="13%">
                        <col width="10.9%">
                        <col width="10.9%">
                        <col width="10.9%">
                        <col width="10.9%">
                        <col width="10.9%">
                        <col width="10.9%">
                        <col width="10.9%">
                        <col >
                    </colgroup>
                    <thead>
                        <tr>
                            <th></th>
                            <th>준수</th>
                            <th>습관</th>
                            <th>주의력</th>
                            <th>안전지식</th>
                            <th>실수</th>
                            <th>위반</th>
                            <th>심적갈등</th>
                            <th>건강문제</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="table_tit">평균</td>
                            <td>3.6점</td>
                            <td>3.4점</td>
                            <td>3.4점</td>
                            <td>4.2점</td>
                            <td>3.8점</td>
                            <td>4.4점</td>
                            <td>2.6점</td>
                            <td>4.0점</td>
                        </tr>
                        <tr>
                            <td class="table_tit">수준</td>
                            <td>보통(B)</td>
                            <td>보통(B)</td>
                            <td>보통(B)</td>
                            <td class="posi">좋음(A)</td>
                            <td>보통(B)</td>
                            <td class="neg">많음(C)</td>
                            <td>보통(B)</td>
                            <td class="neg">많음(C)</td>
                        </tr>
                        <tr>
                            <td class="table_tit">이탈행동</td>
                            <td>1개</td>
                            <td>1개</td>
                            <td>0개</td>
                            <td>0개</td>
                            <td>3개</td>
                            <td>4개</td>
                            <td>1개</td>
                            <td>4개</td>
                        </tr>
                        <tr>
                            <td class="table_tit">주의력과의<br>관계</td>
                            <td class="neg">불안전행동<br>경향성</td>
                            <td class="posi">안전행동<br>경향성</td>
                            <td>-</td>
                            <td class="neg">불안전행동<br>경향성</td>
                            <td class="neg">불안전행동<br>경향성</td>
                            <td class="neg">불안전행동<br>경향성</td>
                            <td class="posi">안전행동<br>경향성</td>
                            <td class="neg">불안전행동<br>경향성</td>
                        </tr>
                    </tbody>
                </table>
                <!--해설내용-->
                <table class="table_a">
                    <thead class="table_tit">
                        <tr>
                            <th>해설내용</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                           <td class="descript_wrap">
                                <div class="description">
                                    <div class="dot_text">1.</div>
                                    <div>
                                    안전행동은 평균 3.7점으로 보통(B) 수준임. 하위 요소별로는 준수 보통(B), 습관 보통(B), 주의력 보통(B), 안전 지식 좋음(A)이며,
                                    이탈행동 문항 개수 는 준수 1개, 습관 1개, 주의력 0개, 안전지식 0개임.
                                    </div>
                                </div>
                                <div class="dot_text description">
                                    <div>2.</div>
                                    <div>
                                    불안전행동은 평균 3.7점으로 보통(B) 수준임. 하위요소별로는 실수 보통(B), 위반 많음(C), 심적갈등 보통(B), 건강 문제 많음(C)이며,
                                    이탈행동 문항 개수는 실수 3개, 위반 4개, 심적갈등 1개, 건강 문제 4개임.
                                    </div>
                                </div>
                                <div class="dot_text description">
                                    <div>3.</div>
                                    <div>
                                    주의력과의 관계는 준수, 안전지식, 실수, 위반, 건강 문제 > 주의력이므로 불안전행동경향성이 있고, 습관, 심적 갈등주의력이므로
                                    안전행동경향성이 있음
                                    </div>
                                </div>
                                <div class="dot_text description">
                                    <div>4.</div>
                                    <div>
                                    최근 3년간 사고 경험의 정도는 작업 중 아차사고를 자주 경험한다, 작업 중 경미 상해를 경험했다.(부상으로 1일 미만 휴무치료),
                                    자신으로 인하여 타 인에게 상해를 경험하게 한 사실이 있다임.
                                    </div>
                                </div>
                                <div class="dot_text description">
                                    <div>5.</div>
                                    <div>
                                    안전 소양은 A(좋음) 수준임.
                                    </div>
                                </div>
                           </td>
                        </tr>
                    </tbody>
                </table>
                <!--최근 3년간 사고 경험의 정도-->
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
                            <td>&nbsp;</td><!--값이 없을때-->
                        </tr>
                         <tr>
                            <td>&nbsp;</td>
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
    import BarLineChart from '@/components/chart/barLineChart.vue'
    export default {
        components: {
            RadioButton, BarLineChart
        },
        data() {
            return {
                list: 'none',
                barChart: {
                    title: '바차트 타이틀',
                    data: null,
                    options: null
                },
            }
        },
        mounted: function() {
            let $this = this;

            $this.barChart = {
                data: {
                    labels : ['준수', '습관', '주의력', '안전지식', '실수', '위반', '심적갈등', '건강문제'],
                    datasets: [{
                        data: [3.6, 3.4, 3.4, 4.2, 3.6, 4.4, 2.6, 4.0],
                        backgroundColor: ['#E7E7E7'],
                        barThickness: 52,
                        datalabels: {
                            color: '#373737',
                            anchor: 'end',
                            align: 'top',
                            offset: 2
                        },
                        order: 1
                    }, {
                        data: [3.5, 3.5, 3.5, 3.5, 3.5, 3.5, 3.5, 3.5],
                        type: 'line',
                        datalabels: {
                            display: false,
                            color: '#373737',
                            anchor: 'end',
                            align: 'top',
                            offset: 2
                        },
                        order: 2
                    }]
                },
            }
            $this.$refs.refBarChart.updateData($this.barChart.data);
        }
    };
</script>