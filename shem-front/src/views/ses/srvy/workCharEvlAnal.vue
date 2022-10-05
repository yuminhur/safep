<template>
    <CustomModal ref="baseModal" :is-open="isOpen" @close="closePopup">
        <div class="tit_c">근로자 안전특성 평가 결과</div>
        <div class="chart_wrap work_chart center">
            <!--관리자 결과표 화면-->
            <!--인적사항-->
            <div style="page-break-after: always">
            <table class="table_b">
                <colgroup>
                    <col width="6%">
                    <col width="31%">
                    <col width="6%">
                    <col width="11%">
                    <col width="6%">
                    <col width="8%">
                    <col width="10%">
                    <col width="8%">
                    <col width="6%">
                    <col width="8%">
                </colgroup>
                <tbody>
                    <tr>
                        <th>소속</th>
                        <td>{{trgtUserInfo.blngOrg}}</td>
                        <th>성명</th>
                        <td>{{trgtUserInfo.empNm}}</td>
                        <th>직급</th>
                        <td>{{trgtUserInfo.titleNm}}</td>
                        <th>근속연수</th>
                        <td>{{trgtUserInfo.cnsvPer}}년</td>
                        <th>나이</th>
                        <td>{{trgtUserInfo.age}}</td>
                    </tr>
                </tbody>
            </table>
            <!--산출표-->
            <table v-if="roleCd=='SYS' || roleCd=='OPER'" class="table_b work_total">
                <thead>
                    <tr>
                        <th rowspan="2" colspan="2">구분</th>
                        <th colspan="5">안전행동</th>
                        <th colspan="5">불안전 행동</th>
                        <th rowspan="2">산출근거</th>
                    </tr>
                    <tr>
                        <th style="border:1px solid #CDD2DD">준수</th>
                        <th>습관</th>
                        <th>주의력</th>
                        <th>안전지식</th>
                        <th>평균</th>
                        <th>실수</th>
                        <th>위반</th>
                        <th>심적갈등</th>
                        <th>건강문제</th>
                        <th>평균</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <th rowspan="2">안전행동<br>불안전행동</th>
                        <th>지수</th>
                        <td>{{bhvrIdx.aaa01Idx}}</td>
                        <td>{{bhvrIdx.aaa02Idx}}</td>
                        <td>{{bhvrIdx.aaa03Idx}}</td>
                        <td>{{bhvrIdx.aaa04Idx}}</td>
                        <td>{{bhvrIdx.aa001Idx}}</td>
                        <td>{{bhvrIdx.aaa05Idx}}</td>
                        <td>{{bhvrIdx.aaa06Idx}}</td>
                        <td>{{bhvrIdx.aaa07Idx}}</td>
                        <td>{{bhvrIdx.aaa08Idx}}</td>
                        <td>{{bhvrIdx.aa002Idx}}</td>
                        <td>요소별 점수는 5개 문항 5점 척도의 평균 점수</td>
                    </tr>
                    <tr>
                        <th style="border:1px solid #CDD2DD">등급</th>
                        <td>{{bhvrIdx.aaa01Grad}}</td>
                        <td>{{bhvrIdx.aaa02Grad}}</td>
                        <td>{{bhvrIdx.aaa03Grad}}</td>
                        <td>{{bhvrIdx.aaa04Grad}}</td>
                        <td>{{bhvrIdx.aa001Grad}}</td>
                        <td>{{bhvrIdx.aaa05Grad}}</td>
                        <td>{{bhvrIdx.aaa06Grad}}</td>
                        <td>{{bhvrIdx.aaa07Grad}}</td>
                        <td>{{bhvrIdx.aaa08Grad}}</td>
                        <td>{{bhvrIdx.aa002Grad}}</td>
                        <td>안전행동 A수준 4점 이상, B수준 2점 초과 4점 미만,
                            C수준 2점 이하 불안전행동 A수준 2점 이하,
                            B수준 2점 초과 4점 미만, C수준 4점 이상
                        </td>
                    </tr>
                    <tr>
                        <th rowspan="2">이탈<br>행동</th>
                        <th>문항수</th>
                        <td>{{brkIdx.aaa01BrkVal}}</td>
                        <td>{{brkIdx.aaa02BrkVal}}</td>
                        <td>{{brkIdx.aaa03BrkVal}}</td>
                        <td>{{brkIdx.aaa04BrkVal}}</td>
                        <td></td>
                        <td>{{brkIdx.aaa05BrkVal}}</td>
                        <td>{{brkIdx.aaa06BrkVal}}</td>
                        <td>{{brkIdx.aaa07BrkVal}}</td>
                        <td>{{brkIdx.aaa08BrkVal}}</td>
                        <td></td>
                        <td>이탈행동 (안전행동 1,2점 해당, 불안전행동 4,5점 해당) 문항 개수</td>
                    </tr>
                    <tr>
                        <th style="border:1px solid #CDD2DD">등급</th>
                        <td>{{brkIdx.aaa01BrkGrd}}</td>
                        <td>{{brkIdx.aaa02BrkGrd}}</td>
                        <td>{{brkIdx.aaa03BrkGrd}}</td>
                        <td>{{brkIdx.aaa04BrkGrd}}</td>
                        <td></td>
                        <td>{{brkIdx.aaa05BrkGrd}}</td>
                        <td>{{brkIdx.aaa06BrkGrd}}</td>
                        <td>{{brkIdx.aaa07BrkGrd}}</td>
                        <td>{{brkIdx.aaa08BrkGrd}}</td>
                        <td></td>
                        <td>이탈행동 A수준 0개, B수준 1~2개, C수준 3~5개</td>
                    </tr>
                    <tr>
                        <th colspan="2">주의력과의 관계</th>
                        <td>{{bhvrIdx.aaa01Mins}}</td>
                        <td>{{bhvrIdx.aaa02Mins}}</td>
                        <td>0</td>
                        <td>{{bhvrIdx.aaa04Mins}}</td>
                        <td></td>
                        <td>{{bhvrIdx.aaa05Mins}}</td>
                        <td>{{bhvrIdx.aaa06Mins}}</td>
                        <td>{{bhvrIdx.aaa07Mins}}</td>
                        <td>{{bhvrIdx.aaa08Mins}}</td>
                        <td></td>
                        <td>주의력-(안전행동), 주의력-(불안전행동) 계산의 결과합이 (-)는 불안전행동경향성, (+)는 안전행동경향성임</td>
                    </tr>
                </tbody>
            </table>
            <!--안전소양-->
            <table v-if="roleCd=='SYS' || roleCd=='OPER'" class="table_b">
                <colgroup>
                        <col width="17%">
                        <col width="12%">
                        <col width="12%">
                        <col width="12%">
                        <col width="12%">
                        <col width="12%">
                        <col width="23%">
                    </colgroup>
                <tbody>
                    <tr class="table_tit">
                        <th rowspan="2">안전소양</th>
                        <td>항목</td>
                        <td>9</td>
                        <td>14</td>
                        <td>21</td>
                        <td>계</td>
                        <td>산출기준</td>
                    </tr>
                    <tr>
                        <td>지수</td>
                        <td>{{knlgIdx.knlg9}}</td>
                        <td>{{knlgIdx.knlg14}}</td>
                        <td>{{knlgIdx.knlg21}}</td>
                        <td>{{knlgIdx.knlgTot}}</td>
                        <td>
                            A(좋음) : 12 ~ 15점<br>
                            B(보통) : 7 ~ 11점<br>
                            C(나쁨) : 6점 이하<br>
                        </td>
                    </tr>
                </tbody>
            </table>
            <table v-if="roleCd=='SYS' || roleCd=='OPER'" class="table_b">
                <thead>
                    <tr>
                        <th>최근 3년간 사고 경험의 정도</th>
                        <th>점수</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>{{acdtDgr.qustCntn1}}</td>
                        <td>{{acdtDgr.indc1}}</td>
                    </tr>
                    <tr>
                        <td>{{acdtDgr.qustCntn2}}</td>
                        <td>{{acdtDgr.indc2}}</td>
                    </tr>
                    <tr>
                        <td>{{acdtDgr.qustCntn3}}</td>
                        <td>{{acdtDgr.indc3}}</td>
                    </tr>
                    <tr>
                        <td>{{acdtDgr.qustCntn4}}</td>
                        <td>{{acdtDgr.indc4}}</td>
                    </tr>
                    <tr>
                        <td>{{acdtDgr.qustCntn5}}</td>
                        <td>{{acdtDgr.indc5}}</td>
                    </tr>
                </tbody>
            </table>
            </div>
            <!--일반 사용자 결과표 화면-->
            <!--안전행동/불안전행동-->
            <div style="page-break-after: always">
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
                                <td>{{bhvrIdx.aa001Idx}}점</td>
                                <td><strong>수준</strong></td>
                                <td>{{afterData.aa001GrdStr}}</td>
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
                                <td>{{bhvrIdx.aa002Idx}}점</td>
                                <td><strong>수준</strong></td>
                                <td>{{afterData.aa002GrdStr}}</td>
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
                            <th>평균</th>
                            <td :class="[bhvrIdx.aaa01Grad == 'A' ? 'posi' : [ bhvrIdx.aaa01Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa01Idx}}점</td>
                            <td :class="[bhvrIdx.aaa02Grad == 'A' ? 'posi' : [ bhvrIdx.aaa02Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa02Idx}}점</td>
                            <td :class="[bhvrIdx.aaa03Grad == 'A' ? 'posi' : [ bhvrIdx.aaa03Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa03Idx}}점</td>
                            <td :class="[bhvrIdx.aaa04Grad == 'A' ? 'posi' : [ bhvrIdx.aaa04Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa04Idx}}점</td>
                            <td :class="[bhvrIdx.aaa05Grad == 'A' ? 'posi' : [ bhvrIdx.aaa05Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa05Idx}}점</td>
                            <td :class="[bhvrIdx.aaa06Grad == 'A' ? 'posi' : [ bhvrIdx.aaa06Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa06Idx}}점</td>
                            <td :class="[bhvrIdx.aaa07Grad == 'A' ? 'posi' : [ bhvrIdx.aaa07Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa07Idx}}점</td>
                            <td :class="[bhvrIdx.aaa08Grad == 'A' ? 'posi' : [ bhvrIdx.aaa08Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa08Idx}}점</td>
                        </tr>
                        <tr>
                            <th>수준</th>
                            <td :class="[bhvrIdx.aaa01Grad == 'A' ? 'posi' : [ bhvrIdx.aaa01Grad == 'C' ? 'neg' : '']]">{{afterData.aaa01GrdStr}}</td>
                            <td :class="[bhvrIdx.aaa02Grad == 'A' ? 'posi' : [ bhvrIdx.aaa02Grad == 'C' ? 'neg' : '']]">{{afterData.aaa02GrdStr}}</td>
                            <td :class="[bhvrIdx.aaa03Grad == 'A' ? 'posi' : [ bhvrIdx.aaa03Grad == 'C' ? 'neg' : '']]">{{afterData.aaa03GrdStr}}</td>                            
                            <td :class="[bhvrIdx.aaa04Grad == 'A' ? 'posi' : [ bhvrIdx.aaa04Grad == 'C' ? 'neg' : '']]">{{afterData.aaa04GrdStr}}</td>
                            <td :class="[bhvrIdx.aaa05Grad == 'A' ? 'posi' : [ bhvrIdx.aaa05Grad == 'C' ? 'neg' : '']]">{{afterData.aaa05GrdStr}}</td>
                            <td :class="[bhvrIdx.aaa06Grad == 'A' ? 'posi' : [ bhvrIdx.aaa06Grad == 'C' ? 'neg' : '']]">{{afterData.aaa06GrdStr}}</td>
                            <td :class="[bhvrIdx.aaa07Grad == 'A' ? 'posi' : [ bhvrIdx.aaa07Grad == 'C' ? 'neg' : '']]">{{afterData.aaa07GrdStr}}</td>
                            <td :class="[bhvrIdx.aaa08Grad == 'A' ? 'posi' : [ bhvrIdx.aaa08Grad == 'C' ? 'neg' : '']]">{{afterData.aaa08GrdStr}}</td>
                        </tr>
                        <tr>
                            <th>이탈행동</th>
                            <td>{{brkIdx.aaa01BrkVal}}개</td>
                            <td>{{brkIdx.aaa02BrkVal}}개</td>
                            <td>{{brkIdx.aaa03BrkVal}}개</td>
                            <td>{{brkIdx.aaa04BrkVal}}개</td>
                            <td>{{brkIdx.aaa05BrkVal}}개</td>
                            <td>{{brkIdx.aaa06BrkVal}}개</td>
                            <td>{{brkIdx.aaa07BrkVal}}개</td>
                            <td>{{brkIdx.aaa08BrkVal}}개</td>
                        </tr>
                        <tr>
                            <th>주의력과의<br>관계</th>
                            <td :class="[bhvrIdx.aaa01Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa01AtnStr}}<br>경향성</td>
                            <td :class="[bhvrIdx.aaa02Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa02AtnStr}}<br>경향성</td>
                            <td>-</td>
                            <td :class="[bhvrIdx.aaa04Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa04AtnStr}}<br>경향성</td>
                            <td :class="[bhvrIdx.aaa05Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa05AtnStr}}<br>경향성</td>
                            <td :class="[bhvrIdx.aaa06Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa06AtnStr}}<br>경향성</td>
                            <td :class="[bhvrIdx.aaa07Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa07AtnStr}}<br>경향성</td>
                            <td :class="[bhvrIdx.aaa08Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa08AtnStr}}<br>경향성</td>
                        </tr>
                    </tbody>
                </table>
                <!--해설내용-->
                <table class="table_a">
                    <thead>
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
                                        {{dscr.str1}}
                                    </div>
                                </div>
                                <div class="description">
                                    <div class="dot_text">2.</div>
                                    <div>
                                        {{dscr.str2}}
                                    </div>
                                </div>
                                <div class="description">
                                    <div class="dot_text">3.</div>
                                    <div>
                                        {{dscr.str3}}
                                    </div>
                                </div>
                                <div class="description">
                                    <div class="dot_text">4.</div>
                                    <div>
                                        {{dscr.str4}}
                                    </div>
                                </div>
                                <div class="description">
                                    <div class="dot_text">5.</div>
                                    <div>
                                        {{dscr.str5}}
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
                            <th rowspan="5" width="190px">최근 3년간<br>사고 경험의 정도</th>
                            <template v-if="acdtDgr.indc1 == 1">
                                <td>{{acdtDgr.qustCntn1}}</td>
                            </template>
                            <template v-else>
                                <td>&nbsp;</td>
                            </template>
                        </tr>
                            <tr>
                            <template v-if="acdtDgr.indc2 == 1">
                                <td>{{acdtDgr.qustCntn2}}</td>
                            </template>
                            <template v-else>
                                <td>&nbsp;</td>
                            </template>
                        </tr>
                            <tr>
                            <template v-if="acdtDgr.indc3 == 1">
                                <td>{{acdtDgr.qustCntn3}}</td>
                            </template>
                            <template v-else>
                                <td>&nbsp;</td>
                            </template>
                        </tr>
                            <tr>
                            <template v-if="acdtDgr.indc4 == 1">
                                <td>{{acdtDgr.qustCntn4}}</td>
                            </template>
                            <template v-else>
                                <td>&nbsp;</td>
                            </template>
                        </tr>
                            <tr>
                            <template v-if="acdtDgr.indc5 == 1">
                                <td>{{acdtDgr.qustCntn5}}</td>
                            </template>
                            <template v-else>
                                <td>&nbsp;</td>
                            </template>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
        <a class="btn_next_lg" @click="downloadPdf">인쇄하기</a>
        <Vue3Html2pdf
            :show-layout="options.showLayout"
            :float-layout="options.floatLayout"
            :enable-download="options.enableDownload"
            :preview-modal="options.previewModal"
            :paginate-elements-by-height="options.paginateElementsByHeight"
            :pdf-quality="options.pdfQuality"
            :manual-pagination="options.manualPagination"
            margin=0
            :filename="options.filename"
            pdf-format="a4"
            pdf-orientation="portrait"
            pdf-content-width="800px"

            @progress="onProgress($event)"
            @hasStartedGeneration="hasStartedGeneration()"
            @hasGenerated="hasGenerated($event)"
            @hasDownloaded="hasDownloaded($event)"
            ref="html2Pdf"
        >
            <template v-slot:pdf-content>
                <div class="tit_c">근로자 안전특성 평가 결과</div>
                <div class="chart_wrap work_chart center">
                    <!--관리자 결과표 화면-->
                    <!--인적사항-->
                    <div :style="[roleCd=='SYS' || roleCd=='OPER' ? 'page-break-after: always' : null]">
                    <table class="table_b">
                        <colgroup>
                            <col width="6%">
                            <col width="31%">
                            <col width="6%">
                            <col width="11%">
                            <col width="6%">
                            <col width="8%">
                            <col width="10%">
                            <col width="8%">
                            <col width="6%">
                            <col width="8%">
                        </colgroup>
                        <tbody>
                            <tr>
                                <th>소속</th>
                                <td>{{trgtUserInfo.blngOrg}}</td>
                                <th>성명</th>
                                <td>{{trgtUserInfo.empNm}}</td>
                                <th>직급</th>
                                <td>{{trgtUserInfo.titleNm}}</td>
                                <th>근속연수</th>
                                <td>{{trgtUserInfo.cnsvPer}}년</td>
                                <th>나이</th>
                                <td>{{trgtUserInfo.age}}</td>
                            </tr>
                        </tbody>
                    </table>
                     <!--산출표-->
                    <template v-if="roleCd=='SYS' || roleCd=='OPER'">
                    <table v-if="roleCd=='SYS' || roleCd=='OPER'" class="table_b work_total">
                        <thead>
                            <tr>
                                <th rowspan="2" colspan="2">구분</th>
                                <th colspan="5">안전행동</th>
                                <th colspan="5">불안전 행동</th>
                                <th rowspan="2">산출근거</th>
                            </tr>
                            <tr>
                                <th style="border:1px solid #CDD2DD">준수</th>
                                <th>습관</th>
                                <th>주의력</th>
                                <th>안전지식</th>
                                <th>평균</th>
                                <th>실수</th>
                                <th>위반</th>
                                <th>심적갈등</th>
                                <th>건강문제</th>
                                <th>평균</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <th rowspan="2">안전행동<br>불안전행동</th>
                                <th>지수</th>
                                <td>{{bhvrIdx.aaa01Idx}}</td>
                                <td>{{bhvrIdx.aaa02Idx}}</td>
                                <td>{{bhvrIdx.aaa03Idx}}</td>
                                <td>{{bhvrIdx.aaa04Idx}}</td>
                                <td>{{bhvrIdx.aa001Idx}}</td>
                                <td>{{bhvrIdx.aaa05Idx}}</td>
                                <td>{{bhvrIdx.aaa06Idx}}</td>
                                <td>{{bhvrIdx.aaa07Idx}}</td>
                                <td>{{bhvrIdx.aaa08Idx}}</td>
                                <td>{{bhvrIdx.aa002Idx}}</td>
                                <td>요소별 점수는 5개 문항 5점 척도의 평균 점수</td>
                            </tr>
                            <tr>
                                <th style="border:1px solid #CDD2DD">등급</th>
                                <td>{{bhvrIdx.aaa01Grad}}</td>
                                <td>{{bhvrIdx.aaa02Grad}}</td>
                                <td>{{bhvrIdx.aaa03Grad}}</td>
                                <td>{{bhvrIdx.aaa04Grad}}</td>
                                <td>{{bhvrIdx.aa001Grad}}</td>
                                <td>{{bhvrIdx.aaa05Grad}}</td>
                                <td>{{bhvrIdx.aaa06Grad}}</td>
                                <td>{{bhvrIdx.aaa07Grad}}</td>
                                <td>{{bhvrIdx.aaa08Grad}}</td>
                                <td>{{bhvrIdx.aa002Grad}}</td>
                                <td>안전행동 A수준 4점 이상, B수준 2점 초과 4점 미만,
                                    C수준 2점 이하 불안전행동 A수준 2점 이하,
                                    B수준 2점 초과 4점 미만, C수준 4점 이상
                                </td>
                            </tr>
                            <tr>
                                <th rowspan="2">이탈<br>행동</th>
                                <th>문항수</th>
                                <td>{{brkIdx.aaa01BrkVal}}</td>
                                <td>{{brkIdx.aaa02BrkVal}}</td>
                                <td>{{brkIdx.aaa03BrkVal}}</td>
                                <td>{{brkIdx.aaa04BrkVal}}</td>
                                <td></td>
                                <td>{{brkIdx.aaa05BrkVal}}</td>
                                <td>{{brkIdx.aaa06BrkVal}}</td>
                                <td>{{brkIdx.aaa07BrkVal}}</td>
                                <td>{{brkIdx.aaa08BrkVal}}</td>
                                <td></td>
                                <td>이탈행동 (안전행동 1,2점 해당, 불안전행동 4,5점 해당) 문항 개수</td>
                            </tr>
                            <tr>
                                <th style="border:1px solid #CDD2DD">등급</th>
                                <td>{{brkIdx.aaa01BrkGrd}}</td>
                                <td>{{brkIdx.aaa02BrkGrd}}</td>
                                <td>{{brkIdx.aaa03BrkGrd}}</td>
                                <td>{{brkIdx.aaa04BrkGrd}}</td>
                                <td></td>
                                <td>{{brkIdx.aaa05BrkGrd}}</td>
                                <td>{{brkIdx.aaa06BrkGrd}}</td>
                                <td>{{brkIdx.aaa07BrkGrd}}</td>
                                <td>{{brkIdx.aaa08BrkGrd}}</td>
                                <td></td>
                                <td>이탈행동 A수준 0개, B수준 1~2개, C수준 3~5개</td>
                            </tr>
                            <tr>
                                <th colspan="2">주의력과의 관계</th>
                                <td>{{bhvrIdx.aaa01Mins}}</td>
                                <td>{{bhvrIdx.aaa02Mins}}</td>
                                <td>0</td>
                                <td>{{bhvrIdx.aaa04Mins}}</td>
                                <td></td>
                                <td>{{bhvrIdx.aaa05Mins}}</td>
                                <td>{{bhvrIdx.aaa06Mins}}</td>
                                <td>{{bhvrIdx.aaa07Mins}}</td>
                                <td>{{bhvrIdx.aaa08Mins}}</td>
                                <td></td>
                                <td>주의력-(안전행동), 주의력-(불안전행동) 계산의 결과합이 (-)는 불안전행동경향성, (+)는 안전행동경향성임</td>
                            </tr>
                        </tbody>
                    </table>
                    <!--안전소양-->
                    <table v-if="roleCd=='SYS' || roleCd=='OPER'" class="table_b">
                        <tbody>
                            <tr class="table_tit">
                                <th rowspan="2">안전소양</th>
                                <td>항목</td>
                                <td>9</td>
                                <td>14</td>
                                <td>21</td>
                                <td>계</td>
                                <td>산출기준</td>
                            </tr>
                            <tr>
                                <td>지수</td>
                                <td>{{knlgIdx.knlg9}}</td>
                                <td>{{knlgIdx.knlg14}}</td>
                                <td>{{knlgIdx.knlg21}}</td>
                                <td>{{knlgIdx.knlgTot}}</td>
                                <td>
                                    A(좋음) : 12 ~ 15점<br>
                                    B(보통) : 7 ~ 11점<br>
                                    C(나쁨) : 6점 이하<br>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <table v-if="roleCd=='SYS' || roleCd=='OPER'" class="table_b">
                        <thead>
                            <tr>
                                <th>최근 3년간 사고 경험의 정도</th>
                                <th>점수</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>{{acdtDgr.qustCntn1}}</td>
                                <td>{{acdtDgr.indc1}}</td>
                            </tr>
                            <tr>
                                <td>{{acdtDgr.qustCntn2}}</td>
                                <td>{{acdtDgr.indc2}}</td>
                            </tr>
                            <tr>
                                <td>{{acdtDgr.qustCntn3}}</td>
                                <td>{{acdtDgr.indc3}}</td>
                            </tr>
                            <tr>
                                <td>{{acdtDgr.qustCntn4}}</td>
                                <td>{{acdtDgr.indc4}}</td>
                            </tr>
                            <tr>
                                <td>{{acdtDgr.qustCntn5}}</td>
                                <td>{{acdtDgr.indc5}}</td>
                            </tr>
                        </tbody>
                    </table>
                    
                    </template>
                    </div>
                    <!--일반 사용자 결과표 화면-->
                    <!--안전행동/불안전행동-->
                    <div>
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
                                        <td>{{bhvrIdx.aa001Idx}}점</td>
                                        <td><strong>수준</strong></td>
                                        <td>{{afterData.aa001GrdStr}}</td>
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
                                        <td>{{bhvrIdx.aa002Idx}}점</td>
                                        <td><strong>수준</strong></td>
                                        <td>{{afterData.aa002GrdStr}}</td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                        <!--차트-->
                        <div class="chart_a">
                            <BarLineChart
                                :chartdata="barChart.data"
                                :options="barChart.options"
                                ref="refBarChart1">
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
                                    <th>평균</th>
                                    <td :class="[bhvrIdx.aaa01Grad == 'A' ? 'posi' : [ bhvrIdx.aaa01Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa01Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa02Grad == 'A' ? 'posi' : [ bhvrIdx.aaa02Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa02Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa03Grad == 'A' ? 'posi' : [ bhvrIdx.aaa03Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa03Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa04Grad == 'A' ? 'posi' : [ bhvrIdx.aaa04Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa04Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa05Grad == 'A' ? 'posi' : [ bhvrIdx.aaa05Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa05Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa06Grad == 'A' ? 'posi' : [ bhvrIdx.aaa06Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa06Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa07Grad == 'A' ? 'posi' : [ bhvrIdx.aaa07Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa07Idx}}점</td>
                                    <td :class="[bhvrIdx.aaa08Grad == 'A' ? 'posi' : [ bhvrIdx.aaa08Grad == 'C' ? 'neg' : '']]">{{bhvrIdx.aaa08Idx}}점</td>
                                </tr>
                                <tr>
                                    <th>수준</th>
                                    <td :class="[bhvrIdx.aaa01Grad == 'A' ? 'posi' : [ bhvrIdx.aaa01Grad == 'C' ? 'neg' : '']]">{{afterData.aaa01GrdStr}}</td>
                                    <td :class="[bhvrIdx.aaa02Grad == 'A' ? 'posi' : [ bhvrIdx.aaa02Grad == 'C' ? 'neg' : '']]">{{afterData.aaa02GrdStr}}</td>
                                    <td :class="[bhvrIdx.aaa03Grad == 'A' ? 'posi' : [ bhvrIdx.aaa03Grad == 'C' ? 'neg' : '']]">{{afterData.aaa03GrdStr}}</td>                            
                                    <td :class="[bhvrIdx.aaa04Grad == 'A' ? 'posi' : [ bhvrIdx.aaa04Grad == 'C' ? 'neg' : '']]">{{afterData.aaa04GrdStr}}</td>
                                    <td :class="[bhvrIdx.aaa05Grad == 'A' ? 'posi' : [ bhvrIdx.aaa05Grad == 'C' ? 'neg' : '']]">{{afterData.aaa05GrdStr}}</td>
                                    <td :class="[bhvrIdx.aaa06Grad == 'A' ? 'posi' : [ bhvrIdx.aaa06Grad == 'C' ? 'neg' : '']]">{{afterData.aaa06GrdStr}}</td>
                                    <td :class="[bhvrIdx.aaa07Grad == 'A' ? 'posi' : [ bhvrIdx.aaa07Grad == 'C' ? 'neg' : '']]">{{afterData.aaa07GrdStr}}</td>
                                    <td :class="[bhvrIdx.aaa08Grad == 'A' ? 'posi' : [ bhvrIdx.aaa08Grad == 'C' ? 'neg' : '']]">{{afterData.aaa08GrdStr}}</td>
                                </tr>
                                <tr>
                                    <th>이탈행동</th>
                                    <td>{{brkIdx.aaa01BrkVal}}개</td>
                                    <td>{{brkIdx.aaa02BrkVal}}개</td>
                                    <td>{{brkIdx.aaa03BrkVal}}개</td>
                                    <td>{{brkIdx.aaa04BrkVal}}개</td>
                                    <td>{{brkIdx.aaa05BrkVal}}개</td>
                                    <td>{{brkIdx.aaa06BrkVal}}개</td>
                                    <td>{{brkIdx.aaa07BrkVal}}개</td>
                                    <td>{{brkIdx.aaa08BrkVal}}개</td>
                                </tr>
                                <tr>
                                    <th>주의력과의<br>관계</th>
                                    <td :class="[bhvrIdx.aaa01Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa01AtnStr}}<br>경향성</td>
                                    <td :class="[bhvrIdx.aaa02Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa02AtnStr}}<br>경향성</td>
                                    <td>-</td>
                                    <td :class="[bhvrIdx.aaa04Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa04AtnStr}}<br>경향성</td>
                                    <td :class="[bhvrIdx.aaa05Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa05AtnStr}}<br>경향성</td>
                                    <td :class="[bhvrIdx.aaa06Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa06AtnStr}}<br>경향성</td>
                                    <td :class="[bhvrIdx.aaa07Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa07AtnStr}}<br>경향성</td>
                                    <td :class="[bhvrIdx.aaa08Mins < 0 ? 'neg' : 'posi']">{{afterData.aaa08AtnStr}}<br>경향성</td>
                                </tr>
                            </tbody>
                        </table>
                        <!--해설내용-->
                        <table class="table_a">
                            <thead>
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
                                                {{dscr.str1}}
                                            </div>
                                        </div>
                                        <div class="description">
                                            <div class="dot_text">2.</div>
                                            <div>
                                                {{dscr.str2}}
                                            </div>
                                        </div>
                                        <div class="description">
                                            <div class="dot_text">3.</div>
                                            <div>
                                                {{dscr.str3}}
                                            </div>
                                        </div>
                                        <div class="description">
                                            <div class="dot_text">4.</div>
                                            <div>
                                                {{dscr.str4}}
                                            </div>
                                        </div>
                                        <div class="description">
                                            <div class="dot_text">5.</div>
                                            <div>
                                                {{dscr.str5}}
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
                                    <th rowspan="5" width="190px">최근 3년간<br>사고 경험의 정도</th>
                                    <template v-if="acdtDgr.indc1 == 1">
                                        <td>{{acdtDgr.qustCntn1}}</td>
                                    </template>
                                    <template v-else>
                                        <td>&nbsp;</td>
                                    </template>
                                </tr>
                                    <tr>
                                    <template v-if="acdtDgr.indc2 == 1">
                                        <td>{{acdtDgr.qustCntn2}}</td>
                                    </template>
                                    <template v-else>
                                        <td>&nbsp;</td>
                                    </template>
                                </tr>
                                    <tr>
                                    <template v-if="acdtDgr.indc3 == 1">
                                        <td>{{acdtDgr.qustCntn3}}</td>
                                    </template>
                                    <template v-else>
                                        <td>&nbsp;</td>
                                    </template>
                                </tr>
                                    <tr>
                                    <template v-if="acdtDgr.indc4 == 1">
                                        <td>{{acdtDgr.qustCntn4}}</td>
                                    </template>
                                    <template v-else>
                                        <td>&nbsp;</td>
                                    </template>
                                </tr>
                                    <tr>
                                    <template v-if="acdtDgr.indc5 == 1">
                                        <td>{{acdtDgr.qustCntn5}}</td>
                                    </template>
                                    <template v-else>
                                        <td>&nbsp;</td>
                                    </template>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </template>
        </Vue3Html2pdf>
    </CustomModal>
</template>



<script>
import baseMixins   from '@/views/mixins/baseMixins.vue';
import { WebUtil }  from '@/utils/webUtil';
import { SessionUtil } from '@/utils/sessionUtil';

import CustomModal  from '@/components/dialog/customModal.vue'
import RadioButton  from 'primevue/radiobutton';
import BarLineChart from '@/components/chart/barLineChart.vue'

import Vue3Html2pdf from 'vue3-html2pdf'

export default {
    mixins: [baseMixins],
    components: {
        CustomModal, RadioButton: RadioButton, BarLineChart, Vue3Html2pdf
    },
    props: {
        srvyNo: '',
        srvyRd: '',
        trgtUserId: ''
    },
    data: function() {
        return {
            list: 'none',
            isOpen: false,
            barChart: {
                title: '바차트 타이틀',
                data: null,
                options: null
            },
            params: {
                srvyNo: '',
                srvyRd: '',
                trgtUserId: null
            },
            roleCd: '',
            trgtUserInfo: {
                srvyNo:     0,
                srvyRd:     0,
                trgtUserId: '',
                empNm:      '',
                blngOrg:    '',
                titleNm:    '',
                cnsvPer:    '',
                age:        '',
                sex:        ''
            },
            acdtDgr:{
                qustCntn1: '',
                indc1:      0,
                qustCntn2: '',
                indc2:      0,
                qustCntn3: '',
                indc3:      0,
                qustCntn4: '',
                indc4:      0,
                qustCntn5: '',
                indc5:      0
            },
            bhvrIdx: {
                aa001Idx:   0,
                aa001Grad: '',
                aa002Idx:   0,
                aa002Grad: '',
                aaa01Idx:   0,
                aaa01Grad: '',
                aaa01Mins:  0,
                aaa02Idx:   0,
                aaa02Grad: '',
                aaa02Mins:  0,
                aaa03Idx:   0,
                aaa03Grad: '',
                aaa03Mins:  0,
                aaa04Idx:   0,
                aaa04Grad: '',
                aaa04Mins:  0,
                aaa05Idx:   0,
                aaa05Grad: '',
                aaa05Mins:  0,
                aaa06Idx:   0,
                aaa06Grad: '',
                aaa06Mins:  0,
                aaa07Idx:   0,
                aaa07Grad: '',
                aaa07Mins:  0,
                aaa08Idx:   0,
                aaa08Grad: '',
                aaa08Mins:  0
            },
            brkIdx: {
                aaa01BrkVal: 0,
                aaa01BrkGrd:'',
                aaa02BrkVal: 0,
                aaa02BrkGrd:'',
                aaa03BrkVal: 0,
                aaa03BrkGrd:'',
                aaa04BrkVal: 0,
                aaa04BrkGrd:'',
                aaa05BrkVal: 0,
                aaa05BrkGrd:'',
                aaa06BrkVal: 0,
                aaa06BrkGrd:'',
                aaa07BrkVal: 0,
                aaa07BrkGrd:'',
                aaa08BrkVal: 0,
                aaa08BrkGrd:''
            },
            knlgIdx: {
                knlg9:      0,
                knlg14:     0,
                knlg21:     0,
                knlgTot:    0,
                knlgTotGrad:''
            },
            afterData: {
                aa001GrdStr: '',
                aa002GrdStr: '',
                aaa01GrdStr: '',
                aaa02GrdStr: '',
                aaa03GrdStr: '',
                aaa04GrdStr: '',
                aaa05GrdStr: '',
                aaa06GrdStr: '',
                aaa07GrdStr: '',
                aaa08GrdStr: '',
                aaa01AtnStr: '',
                aaa02AtnStr: '',
                aaa03AtnStr: '',
                aaa04AtnStr: '',
                aaa05AtnStr: '',
                aaa06AtnStr: '',
                aaa07AtnStr: '',
                aaa08AtnStr: ''
            },
            dscr: {
                str1: '',
                str2: '',
                str3: '',
                str4: '',
                str5: ''
            },
            options: {
                showLayout: false,
                floatLayout: true,
                enableDownload: true,
                previewModal: false,
                paginateElementsByHeight: 1200,
                filename: '안전특성분석표1.pdf',
                pdfQuality: 2,
                manualPagination: false,
                pdfFormat: "a4",
                pdfOrientation: "portrait",
                pdfContentWidth :"800px"
            }
        }
    },
    methods: {
        init: function() {
            let $this = this;

            $this.initData();
            $this.searchWorkCharEvlChrt();
        },
        initData: function() {
            let $this = this;

            let userInfo = SessionUtil.getUserInfo();

            if(WebUtil.isNotNull(userInfo)) {
                $this.roleCd = userInfo.roleCd;
            }
            $this.clearData();
        },
        searchWorkCharEvlChrt: function() {
            let $this = this;
            
            if(!$this.chkValid()) {                
                return false;
            };
            
            const params = $this.params;

            $this.doPost('/ses/srvy/workCharEvlAnal/searchWorkCharEvlChrt.ss', params).then(function(response) {

                if(response.data["rtnCd"] == '00') {
                    
                    if(!!response.data["rtnData"]) {                       
                        $this.trgtUserInfo  = response.data["rtnData"]["trgtUserInfo"];
                        $this.acdtDgr       = response.data["rtnData"]["acdtDgr"];
                        $this.bhvrIdx       = response.data["rtnData"]["bhvrIdx"];
                        $this.brkIdx        = response.data["rtnData"]["brkIdx"];
                        $this.knlgIdx       = response.data["rtnData"]["knlgIdx"];
                    }
                    $this.options.filename = $this.trgtUserInfo.srvyNm + "_" + $this.trgtUserInfo.empNm + "_" + $this.trgtUserInfo.srvyRd;

                    $this.setChartData();
                    $this.setAfterData();
                    $this.setDscrStr();

                } else {
                    $this.alert(response.data['rtnMsg']);
                }
            },
            function(error) {
                $this.alert(error.response.data["rtnMsg"]);
            });            
        },
        setChartData: function() {
            let $this = this;
            const idx = $this.bhvrIdx;
            
            $this.barChart = {
                data: {
                    labels : ['준수', '습관', '주의력', '안전지식', '실수', '위반', '심적갈등', '건강문제'],
                    datasets: [{
                        data: [idx.aaa01Idx, idx.aaa02Idx, idx.aaa03Idx, idx.aaa04Idx, idx.aaa05Idx, idx.aaa06Idx, idx.aaa07Idx, idx.aaa08Idx],
                        backgroundColor: ['#E7E7E7'],
                        barThickness: 52,
                        datalabels: {
                            color: '#373737',
                            anchor: 'end',
                            align: 'top',
                            offset: 2
                        },
                        order: 2
                    }, {
                        data: [idx.aaa03Idx, idx.aaa03Idx, idx.aaa03Idx, idx.aaa03Idx, idx.aaa03Idx, idx.aaa03Idx, idx.aaa03Idx, idx.aaa03Idx],
                        type: 'line',
                        borderColor: '#c61a54',
                        backgroundColor: '#c61a54',
                        datalabels: {
                            display: false,
                            color: '#373737',
                            anchor: 'end',
                            align: 'top',
                            offset: 2
                        },
                        order: 1
                    }]
                },
            }
            $this.$refs.refBarChart.updateData($this.barChart.data);
            $this.$refs.refBarChart1.updateData($this.barChart.data);
        },
        chkValid: function() {
            let $this = this;

            if(WebUtil.isNull($this.params.srvyNo)) {
                alert("설문번호 값이 존재하지 않습니다.");
                return false;
            }

            if(WebUtil.isNull($this.params.srvyRd)) {
                alert("설문회차 값이 존재하지 않습니다.");
                return false;
            }

            if(WebUtil.isNull($this.params.trgtUserId)) {
                alert("사용자 값이 존재하지 않습니다.");
                return false;
            }

            return true;
        },
        clearData: function() {
            let $this = this;

            $this.trgtUserInfo = {
                srvyNo:     0,
                srvyRd:     0,
                trgtUserId: '',
                srvyNm:     '',
                empNm:      '',
                blngOrg:    '',
                titleNm:    '',
                cnsvPer:    '',
                age:        '',
                sex:        ''
            },
            $this.acdtDgr = {
                qustCntn1: '',
                indc1:      0,
                qustCntn2: '',
                indc2:      0,
                qustCntn3: '',
                indc3:      0,
                qustCntn4: '',
                indc4:      0,
                qustCntn5: '',
                indc5:      0
            },
            $this.bhvrIdx = {
                aa001Idx:   0,
                aa001Grad: '',
                aa002Idx:   0,
                aa002Grad: '',
                aaa01Idx:   0,
                aaa01Grad: '',
                aaa01Mins:  0,
                aaa02Idx:   0,
                aaa02Grad: '',
                aaa02Mins:  0,
                aaa03Idx:   0,
                aaa03Grad: '',
                aaa03Mins:  0,
                aaa04Idx:   0,
                aaa04Grad: '',
                aaa04Mins:  0,
                aaa05Idx:   0,
                aaa05Grad: '',
                aaa05Mins:  0,
                aaa06Idx:   0,
                aaa06Grad: '',
                aaa06Mins:  0,
                aaa07Idx:   0,
                aaa07Grad: '',
                aaa07Mins:  0,
                aaa08Idx:   0,
                aaa08Grad: '',
                aaa08Mins:  0
            },
            $this.brkIdx = {
                aaa01BrkVal: 0,
                aaa01BrkGrd:'',
                aaa02BrkVal: 0,
                aaa02BrkGrd:'',
                aaa03BrkVal: 0,
                aaa03BrkGrd:'',
                aaa04BrkVal: 0,
                aaa04BrkGrd:'',
                aaa05BrkVal: 0,
                aaa05BrkGrd:'',
                aaa06BrkVal: 0,
                aaa06BrkGrd:'',
                aaa07BrkVal: 0,
                aaa07BrkGrd:'',
                aaa08BrkVal: 0,
                aaa08BrkGrd:''
            },
            $this.knlgIdx = {
                knlg9:      0,
                knlg14:     0,
                knlg21:     0,
                knlgTot:    0,
                knlgTotGrad:''
            },
            $this.afterData = {
                aa001GrdStr: '',
                aa002GrdStr: '',
                aaa01GrdStr: '',
                aaa02GrdStr: '',
                aaa03GrdStr: '',
                aaa04GrdStr: '',
                aaa05GrdStr: '',
                aaa06Grdstr: '',
                aaa07GrdStr: '',
                aaa08GrdStr: '',
                aaa01AtnStr: '',
                aaa02AtnStr: '',
                aaa03AtnStr: '',
                aaa04AtnStr: '',
                aaa05AtnStr: '',
                aaa06AtnStr: '',
                aaa07AtnStr: '',
                aaa08AtnStr: ''
            },
            $this.dscr = {
                str1: '',
                str2: '',
                str3: '',
                str4: '',
                str5: ''
            }
        },
        setAfterData: function() {
            let $this = this;

            // 좋음,보통,나쁨 문자열 생성
            $this.afterData.aa001GrdStr = setGoodStr($this.bhvrIdx.aa001Grad);
            $this.afterData.aa002GrdStr = setGoodStr($this.bhvrIdx.aa002Grad);
            $this.afterData.aaa01GrdStr = setGoodStr($this.bhvrIdx.aaa01Grad);
            $this.afterData.aaa02GrdStr = setGoodStr($this.bhvrIdx.aaa02Grad);
            $this.afterData.aaa03GrdStr = setGoodStr($this.bhvrIdx.aaa03Grad);
            $this.afterData.aaa04GrdStr = setGoodStr($this.bhvrIdx.aaa04Grad);            
            function setGoodStr(grade) {
                let str = '';

                switch(grade) {
                    case 'A':
                        str = '좋음(A)';
                    break;
                    case 'B':
                        str = '보통(B)';
                    break;
                    case 'C':
                        str = '나쁨(C)';
                    break;
                }

                return str;
            };
            
            // 적음,보통,많음 문자열 생성
            $this.afterData.aaa05GrdStr = setFewStr($this.bhvrIdx.aaa05Grad);
            $this.afterData.aaa06GrdStr = setFewStr($this.bhvrIdx.aaa06Grad);
            $this.afterData.aaa07GrdStr = setFewStr($this.bhvrIdx.aaa07Grad);
            $this.afterData.aaa08GrdStr = setFewStr($this.bhvrIdx.aaa08Grad);
            function setFewStr(grade) {
                let str = '';

                switch(grade) {
                    case 'A':
                        str = '적음(A)';
                    break;
                    case 'B':
                        str = '보통(B)';
                    break;
                    case 'C':
                        str = '많음(C)';
                    break;
                }

                return str;
            };

            // 경향성 문자열 생성 (주의력과의 관계)
            $this.afterData.aaa01AtnStr = setTndcStr($this.bhvrIdx.aaa01Mins);
            $this.afterData.aaa02AtnStr = setTndcStr($this.bhvrIdx.aaa02Mins);
            $this.afterData.aaa04AtnStr = setTndcStr($this.bhvrIdx.aaa04Mins);
            $this.afterData.aaa05AtnStr = setTndcStr($this.bhvrIdx.aaa05Mins);
            $this.afterData.aaa06AtnStr = setTndcStr($this.bhvrIdx.aaa06Mins);
            $this.afterData.aaa07AtnStr = setTndcStr($this.bhvrIdx.aaa07Mins);
            $this.afterData.aaa08AtnStr = setTndcStr($this.bhvrIdx.aaa08Mins);
            function setTndcStr(mins) {
                let str = '';
                if(mins < 0) {           
                    str = '불안전행동'
                } else {
                    str = '안전행동';
                }                        
                return str;
            };

        },
        setDscrStr3: function() {
            let $this = this;

            let strObj = [];
            let str1 = '';
            let str2 = '';
            let str = '';

            strObj.push({ 'key' : '준수',     'val' : $this.bhvrIdx.aaa01Mins});
            strObj.push({ 'key' : '습관',     'val' : $this.bhvrIdx.aaa02Mins});
            strObj.push({ 'key' : '안전지식', 'val' : $this.bhvrIdx.aaa04Mins});
            strObj.push({ 'key' : '실수',     'val' : $this.bhvrIdx.aaa05Mins});
            strObj.push({ 'key' : '위반',     'val' : $this.bhvrIdx.aaa06Mins});
            strObj.push({ 'key' : '심적갈등', 'val' : $this.bhvrIdx.aaa07Mins});
            strObj.push({ 'key' : '건강문제', 'val' : $this.bhvrIdx.aaa08Mins});
            
            $.each(strObj, function(index, item) {
                if (item.val < 0) {
                    str1 += item.key + ', ';
                } else {
                    str2 += item.key + ', ';
                }
            });

            str = '주의력과의 관계는 ' 
                + str1.substr(0, str1.length-2)
                + ' >주의력이므로 불안전행동경향성이 있고, '
                + str2.substr(0, str2.length-2)
                + ' <주의력이므로 안전행동경향성이 있음.';

            return str;
        },
        setDscrStr4: function() {
            let $this = this;

            let strObj = [];
            let str1 = '';
            let str = '';

            strObj.push({ 'key' : $this.acdtDgr.qustCntn1,  'val' : $this.acdtDgr.indc1});
            strObj.push({ 'key' : $this.acdtDgr.qustCntn2,  'val' : $this.acdtDgr.indc2});
            strObj.push({ 'key' : $this.acdtDgr.qustCntn3,  'val' : $this.acdtDgr.indc3});
            strObj.push({ 'key' : $this.acdtDgr.qustCntn4,  'val' : $this.acdtDgr.indc4});
            strObj.push({ 'key' : $this.acdtDgr.qustCntn5,  'val' : $this.acdtDgr.indc5});
            
            $.each(strObj, function(index, item) {
                if (item.val > 0) {
                    str1 += item.key + ', ';
                }                
            });

            str = '최근 3년간 사고 경험의 정도는 '
            if ( WebUtil.isNull(str1) ) {
                str = str + '없음.';
            } else {
                str = str + str1.substr(0, str1.length-2) + '임.';
            }

            return str;
        },
        setDscrStr: function() {
            let $this = this;

            $this.dscr.str1 = '안전행동은 평균 ' + $this.bhvrIdx.aa001Idx 
                + '점으로 ' + $this.afterData.aa001GrdStr
                + ' 수준임. 하위 요소별로는'
                + ' 준수 ' + $this.afterData.aaa01GrdStr 
                + ', 습관 ' + $this.afterData.aaa02GrdStr 
                + ', 주의력 ' + $this.afterData.aaa03GrdStr 
                + ', 안전지식 ' + $this.afterData.aaa04GrdStr
                + '이며, 이탈행동 문항 개수는'
                + ' 준수 ' + $this.brkIdx.aaa01BrkVal + '개'
                + ', 습관 ' + $this.brkIdx.aaa02BrkVal + '개'
                + ', 주의력 ' + $this.brkIdx.aaa03BrkVal + '개'
                + ', 안전지식 ' + $this.brkIdx.aaa04BrkVal + '개임.';

            $this.dscr.str2 = '불안전행동은 평균 ' + $this.bhvrIdx.aa002Idx 
                + '점으로 ' + $this.afterData.aa002GrdStr
                + ' 수준임. 하위 요소별로는'
                + ' 실수 ' + $this.afterData.aaa05GrdStr 
                + ', 위반 ' + $this.afterData.aaa06GrdStr 
                + ', 심적갈등 ' + $this.afterData.aaa07GrdStr 
                + ', 건강문제 ' + $this.afterData.aaa08GrdStr
                + '이며, 이탈행동 문항 개수는'
                + ' 실수 ' + $this.brkIdx.aaa05BrkVal + '개'
                + ', 위반 ' + $this.brkIdx.aaa06BrkVal + '개'
                + ', 심적갈등 ' + $this.brkIdx.aaa07BrkVal + '개'
                + ', 건강문제 ' + $this.brkIdx.aaa08BrkVal + '개임.';

            $this.dscr.str3 = $this.setDscrStr3();

            $this.dscr.str4 = $this.setDscrStr4();

            $this.dscr.str5 = '안전소양은 '
                + $this.knlgIdx.knlgTotGrad
                + ' 수준임.';
        },
        openPopup: function(srvyNo, srvyRd, trgtUserId) {
            let $this = this;
            $this.isOpen = true;

            $this.params.srvyNo = srvyNo;
            $this.params.srvyRd = srvyRd;
            $this.params.trgtUserId = trgtUserId;

            $this.init();
        },
        closePopup: function() {
            this.isOpen = false;
        },
        downloadPdf: function() {
            this.$refs.html2Pdf.generatePdf();
        },
        onProgress: function($event) {
            // console.log('onProgress');
            // console.log($event);
        },
        hasStartedGeneration: function() {
            // console.log('hasStartedGeneration');
        },
        hasGenerated: function($event) {
            // console.log('hasGenerated');
            // console.log($event);
        },
        async beforeDownload ({ html2pdf, options, pdfContent }) {
            // console.log(html2pdf);
            // console.log(options);
            // console.log(pdfContent);
            await html2pdf().set(options).from(pdfContent).toPdf().get('pdf').then((pdf) => {
                const totalPages = pdf.internal.getNumberOfPages()
                for (let i = 1; i <= totalPages; i++) {
                    pdf.setPage(i)
                    pdf.setFontSize(10)
                    pdf.setTextColor(150)
                    pdf.text('Page ' + i + ' of ' + totalPages, (pdf.internal.pageSize.getWidth() * 0.88), (pdf.internal.pageSize.getHeight() - 0.3))
                } 
            }).save()
        },
        hasDownloaded: function($event) {
            // console.log($event);
        }
    },
    mounted: function() {
        let $this = this;
        // $this.init();
    }  
};
</script>