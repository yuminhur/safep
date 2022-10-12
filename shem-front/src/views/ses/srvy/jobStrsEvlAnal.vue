<template>
    <CustomModal ref="baseModal" :is-open="isOpen" @close="closePopup">
        <div class="chart_wrap stress_chart center">
            <div class="tit_c">직무스트레스 평가 결과</div>
            <!--인적사항-->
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
                        <td>{{anal.blngOrg}}</td>
                        <th>성명</th>
                        <td>{{anal.empNm}}</td>
                        <th>직급</th>
                        <td>{{anal.titleNm}}</td>
                        <th>근속연수</th>
                        <td>{{anal.cnsvPer}}년</td>
                        <th>나이</th>
                        <td>{{anal.age}}</td>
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
                        <td>{{anal.baa01Val}}</td>
                        <td>{{anal.baa01Ref}}</td>
                    </tr>
                    <tr>
                        <td>직무요구</td>
                        <td>시간적 압박, 업무량 증가, 업무 중 중단, 책임감, 과도한 직무 부담 등</td>
                        <td>{{anal.baa02Val}}</td>
                        <td>{{anal.baa02Ref}}</td>
                    </tr>
                    <tr>
                        <td>직무자율</td>
                        <td>기술적 재량 및 자율성, 업무 예측 가능성, 직무수행 권한 등</td>
                        <td>{{anal.baa03Val}}</td>
                        <td>{{anal.baa03Ref}}</td>
                    </tr>
                    <tr>
                        <td>관계갈등</td>
                        <td>동료의 지지, 상사의 지지, 전반적 지지 등</td>
                        <td>{{anal.baa04Val}}</td>
                        <td>{{anal.baa04Ref}}</td>
                    </tr>
                    <tr>
                        <td>직무 불안정</td>
                        <td>구직 기회, 고용 불안정성 등</td>
                        <td>{{anal.baa05Val}}</td>
                        <td>{{anal.baa05Ref}}</td>
                    </tr>
                    <tr>
                        <td>조직체계</td>
                        <td>조직의 정략 및 운영 체계, 조직의 자원, 조직 내 갈등, 합리적 의사소통 등</td>
                        <td>{{anal.baa06Val}}</td>
                        <td>{{anal.baa06Ref}}</td>
                    </tr>
                    <tr>
                        <td>보상 부적절</td>
                        <td>존중, 내적 동기, 기대 부적합 등</td>
                        <td>{{anal.baa07Val}}</td>
                        <td>{{anal.baa07Ref}}</td>
                    </tr>
                    <tr>
                        <td>직장문화</td>
                        <td>한국적인 집단주의적 문화, 비합리적인 의사소통체계, 비공식적 직장문화 등</td>
                        <td>{{anal.baa08Val}}</td>
                        <td>{{anal.baa08Ref}}</td>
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
                                    {{anal.sex}}
                                </span><br>
                                <span class="dot_text">
                                    <strong>점수</strong> : 
                                    {{anal.totalVal}}
                                </span><br>
                                <span class="dot_text">
                                    <strong>참고치</strong> : 
                                    {{anal.totalRef}}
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
                            <td class="strs_result">
                                귀하의 항목별 점수와 참고치는 <strong>{{anal.totalRef}}</strong>입니다.<br>
                                점수가 <strong>{{anal.str1}}</strong> 직무스트레스가 상대적으로 <strong>{{anal.str2}}</strong> 것을 의미합니다.<br>
                                각 항목별 참고치의 점수가 낮은 방향으로 <strong>유지</strong>가 필요합니다.
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
        <a class="btn_next_lg" style="margin-top:0px !important;" @click="downloadPdf">인쇄하기</a>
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
                <div class="chart_wrap stress_chart center">
                    <div class="tit_c">직무스트레스 평가 결과</div>
                    <!--인적사항-->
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
                                <td>{{anal.blngOrg}}</td>
                                <th>성명</th>
                                <td>{{anal.empNm}}</td>
                                <th>직급</th>
                                <td>{{anal.titleNm}}</td>
                                <th>근속연수</th>
                                <td>{{anal.cnsvPer}}년</td>
                                <th>나이</th>
                                <td>{{anal.age}}</td>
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
                                <td>{{anal.baa01Val}}</td>
                                <td>{{anal.baa01Ref}}</td>
                            </tr>
                            <tr>
                                <td>직무요구</td>
                                <td>시간적 압박, 업무량 증가, 업무 중 중단, 책임감, 과도한 직무 부담 등</td>
                                <td>{{anal.baa02Val}}</td>
                                <td>{{anal.baa02Ref}}</td>
                            </tr>
                            <tr>
                                <td>직무자율</td>
                                <td>기술적 재량 및 자율성, 업무 예측 가능성, 직무수행 권한 등</td>
                                <td>{{anal.baa03Val}}</td>
                                <td>{{anal.baa03Ref}}</td>
                            </tr>
                            <tr>
                                <td>관계갈등</td>
                                <td>동료의 지지, 상사의 지지, 전반적 지지 등</td>
                                <td>{{anal.baa04Val}}</td>
                                <td>{{anal.baa04Ref}}</td>
                            </tr>
                            <tr>
                                <td>직무 불안정</td>
                                <td>구직 기회, 고용 불안정성 등</td>
                                <td>{{anal.baa05Val}}</td>
                                <td>{{anal.baa05Ref}}</td>
                            </tr>
                            <tr>
                                <td>조직체계</td>
                                <td>조직의 정략 및 운영 체계, 조직의 자원, 조직 내 갈등, 합리적 의사소통 등</td>
                                <td>{{anal.baa06Val}}</td>
                                <td>{{anal.baa06Ref}}</td>
                            </tr>
                            <tr>
                                <td>보상 부적절</td>
                                <td>존중, 내적 동기, 기대 부적합 등</td>
                                <td>{{anal.baa07Val}}</td>
                                <td>{{anal.baa07Ref}}</td>
                            </tr>
                            <tr>
                                <td>직장문화</td>
                                <td>한국적인 집단주의적 문화, 비합리적인 의사소통체계, 비공식적 직장문화 등</td>
                                <td>{{anal.baa08Val}}</td>
                                <td>{{anal.baa08Ref}}</td>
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
                                            {{anal.sex}}
                                        </span><br>
                                        <span class="dot_text">
                                            <strong>점수</strong> : 
                                            {{anal.totalVal}}
                                        </span><br>
                                        <span class="dot_text">
                                            <strong>참고치</strong> : 
                                            {{anal.totalRef}}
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
                                        귀하의 항목별 점수와 참고치는 <strong>{{anal.totalRef}}</strong>입니다.<br>
                                        점수가 <strong>{{anal.str1}}</strong> 직무스트레스가 상대적으로 <strong>{{anal.str2}}</strong> 것을 의미합니다.<br>
                                        각 항목별 참고치의 점수가 낮은 방향으로 <strong>유지</strong>가 필요합니다.
                                    </td>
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
import Vue3Html2pdf from 'vue3-html2pdf';

export default {
    mixins: [baseMixins],
    components: {
        CustomModal,
        RadioButton: RadioButton, 
        Vue3Html2pdf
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
            params: {
                srvyNo: '',
                srvyRd: '',
                trgtUserId: null
            },
            roleCd: '',
            anal: {
                srvyNo:     0,
                srvyRd:     0,
                trgtUserId: '',
                empNm:      '',
                blngOrg:    '',
                titleNm:    '',
                cnsvPer:    '',
                age:        '',
                sex:        '',
                srvyNm:     '',
                srvyEnfcYy: '',
                baa01Ref:   '',
                baa02Ref:   '',
                baa03Ref:   '',
                baa04Ref:   '',
                baa05Ref:   '',
                baa06Ref:   '',
                baa07Ref:   '',
                baa08Ref:   '',
                totalRef:   '',
                baa01Val:   '',
                baa02Val:   '',
                baa03Val:   '',
                baa04Val:   '',
                baa05Val:   '',
                baa06Val:   '',
                baa07Val:   '',
                baa08Val:   '',
                totalVal:   '',
                str1:       '',
                str2:       ''
            },
            options: {
                showLayout: false,
                floatLayout: true,
                enableDownload: true,
                previewModal: false,
                paginateElementsByHeight: 1200,
                filename: '직무스트레스분석표1.pdf',
                pdfQuality: 3,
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
            $this.searchJobStrsEvlChrt();
        },
        initData: function() {
            let $this = this;

            let userInfo = SessionUtil.getUserInfo();

            if(WebUtil.isNotNull(userInfo)) {
                $this.roleCd = userInfo.roleCd;
            }
            $this.clearData();
        },
        searchJobStrsEvlChrt: function() {
            let $this = this;
            
            if(!$this.chkValid()) {                
                return false;
            };
            
            const params = $this.params;

            $this.doPost('/ses/srvy/jobStrsEvlAnal/searchJobStrsEvlChrt.ss', params).then(function(response) {

                if(response.data["rtnCd"] == '00') {
                    
                    if(!!response.data["rtnData"]["anal"]) {                       
                        $this.anal  = response.data["rtnData"]["anal"];
                    }
                    $this.options.filename = $this.anal.srvyNm + "_" + $this.anal.empNm + "_" + $this.anal.srvyRd;

                } else {
                    $this.alert("분석표 조회 실패 :: ", response.data["rtnCd"]);
                }
            },
            function(error) {
                $this.alert(error.response.data["rtnMsg"]);
            });            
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
                empNm:      '',
                blngOrg:    '',
                titleNm:    '',
                cnsvPer:    '',
                age:        '',
                sex:        ''
            }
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