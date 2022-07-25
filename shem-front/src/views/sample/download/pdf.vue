<template>

    <div class="cont">
        <div class="wrap1200">
            <div class="tit_box center">
                <div class="tit_a">근로자 안전특성 평가</div>
                <div class="sub_tit_a">근로자 특성 평가 : 43문항 · 사고경험 : 5문항 | 총 48문항</div>
                <ul class="progress_bar center">
                    <li class="progress_bar_on">1</li>
                    <li>2</li>
                    <li>3</li>
                    <li>4</li>
                    <li>5</li>
                    <li>6</li>
                    <li>7</li>
                    <li>8</li>
                    <li>9</li>
                </ul>
            </div>
            <div class="user_data_list">
                <span class="dot_text"><strong>소속</strong> : 부산공장 > Appsteel생산팀 > S1CCL</span>
                <span class="dot_text"><strong>직군</strong> : 기능직</span>
                <span class="dot_text"><strong>직책</strong> : 계장</span>
                <span class="dot_text"><strong>성명</strong> : 김동국</span>
                <span class="dot_text"><strong>사번</strong> : 11060014</span>
                <span class="dot_text"><strong>근속연수</strong> : 16</span>
                <span class="dot_text"><strong>성별</strong> : 남</span>
            </div>
            <!--설문조사-->
            <div class="survey_list_a">
                <div class="survey_tit">수시로 업무에 필요한 장비 및 공구의 이상유무 확인을 노력한다.</div>
                <div class="survey_wrap">
                    <ul class="survey_radio center">
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">전혀 아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">보통이다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">그렇다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">매우 그렇다</div>
                        </li>
                    </ul>
                    <div class="radio_line"></div>
                </div>
            </div>
            <div class="survey_list_a">
                <div class="survey_tit">작업 시 해당 보호구를 사용하려고 노력한다.</div>
                <div class="survey_wrap">
                    <ul class="survey_radio center">
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">전혀 아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">보통이다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">그렇다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">매우 그렇다</div>
                        </li>
                    </ul>
                    <div class="radio_line"></div>
                </div>
            </div>
            <div class="survey_list_a">
                <div class="survey_tit">작업 전에 위험을 인지하고 안전을 확보해서 작업 하려고 한다.</div>
                <div class="survey_wrap">
                    <ul class="survey_radio center">
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">전혀 아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">보통이다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">그렇다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">매우 그렇다</div>
                        </li>
                    </ul>
                    <div class="radio_line"></div>
                </div>
            </div>
            <div class="survey_list_a">
                <div class="survey_tit">현장작업 안전 표준을 잘 지키려고 노력한다. </div>
                <div class="survey_wrap">
                    <ul class="survey_radio center">
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">전혀 아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">보통이다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">그렇다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">매우 그렇다</div>
                        </li>
                    </ul>
                    <div class="radio_line"></div>
                </div>
            </div>
            <div class="survey_list_a">
                <div class="survey_tit">현장작업 안전 표준을 잘 지키려고 노력한다. </div>
                <div class="survey_wrap">
                    <ul class="survey_radio center">
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">전혀 아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">보통이다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">그렇다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">매우 그렇다</div>
                        </li>
                    </ul>
                    <div class="radio_line"></div>
                </div>
            </div>
            <div class="survey_list_a">
                <div class="survey_tit">보행 중 휴대전화기를 사용하지 않으려고 노력한다.</div>
                <div class="survey_wrap">
                    <ul class="survey_radio center">
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">전혀 아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">아니다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">보통이다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">그렇다</div>
                        </li>
                        <li>
                            <RadioButton name="list" value="none" v-model="none"></RadioButton>
                            <div class="radio_caption">매우 그렇다</div>
                        </li>
                    </ul>
                    <div class="radio_line"></div>
                </div>
            </div>
            <a hef="#" class="btn_next_lg center">다음</a>
        </div>
    </div>
    
    <div>

        <!--// 가로 793 높이1122 픽셀 입니다. -->
        <Vue3Html2pdf
            :show-layout="options.showLayout"
            :float-layout="options.floatLayout"
            :enable-download="options.enableDownload"
            :preview-modal="options.previewModal"
            :paginate-elements-by-height="options.paginateElementsByHeight"
            filename="test.pdf"
            :pdf-quality="options.pdfQuality"
            :manual-pagination="options.manualPagination"
            pdf-format="a4"
            pdf-orientation="portrait"
            pdf-content-width="100vw"

            @progress="onProgress($event)"
            @hasStartedGeneration="hasStartedGeneration()"
            @hasGenerated="hasGenerated($event)"
            @beforeDownload="beforeDownload($event)"
            @hasDownloaded="hasDownloaded($event)"
            ref="html2Pdf"
        >

            <template v-slot:pdf-content>
                <div style="width: 800px" class="cont">
                    <div class="wrap1200" style="width: 800px">
                        <div class="tit_box center">
                            <div class="tit_a">근로자 안전특성 평가</div>
                            <div class="sub_tit_a">근로자 특성 평가 : 43문항 · 사고경험 : 5문항 | 총 48문항</div>
                            <ul class="progress_bar center">
                                <li class="progress_bar_on">1</li>
                                <li>2</li>
                                <li>3</li>
                                <li>4</li>
                                <li>5</li>
                                <li>6</li>
                                <li>7</li>
                                <li>8</li>
                                <li>9</li>
                            </ul>
                        </div>
                        <div class="user_data_list">
                            <span class="dot_text"><strong>소속</strong> : 부산공장 > Appsteel생산팀 > S1CCL</span>
                            <span class="dot_text"><strong>직군</strong> : 기능직</span>
                            <span class="dot_text"><strong>직책</strong> : 계장</span>
                            <span class="dot_text"><strong>성명</strong> : 김동국</span>
                            <span class="dot_text"><strong>사번</strong> : 11060014</span>
                            <span class="dot_text"><strong>근속연수</strong> : 16</span>
                            <span class="dot_text"><strong>성별</strong> : 남</span>
                        </div>
                        <!--설문조사-->
                        <div class="survey_list_a">
                            <div class="survey_tit">수시로 업무에 필요한 장비 및 공구의 이상유무 확인을 노력한다.</div>
                            <div class="survey_wrap">
                                <ul class="survey_radio center">
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">전혀 아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">보통이다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">그렇다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">매우 그렇다</div>
                                    </li>
                                </ul>
                                <div class="radio_line"></div>
                            </div>
                        </div>
                        <div class="survey_list_a">
                            <div class="survey_tit">작업 시 해당 보호구를 사용하려고 노력한다.</div>
                            <div class="survey_wrap">
                                <ul class="survey_radio center">
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">전혀 아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">보통이다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">그렇다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">매우 그렇다</div>
                                    </li>
                                </ul>
                                <div class="radio_line"></div>
                            </div>
                        </div>
                        <div class="survey_list_a">
                            <div class="survey_tit">작업 전에 위험을 인지하고 안전을 확보해서 작업 하려고 한다.</div>
                            <div class="survey_wrap">
                                <ul class="survey_radio center">
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">전혀 아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">보통이다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">그렇다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">매우 그렇다</div>
                                    </li>
                                </ul>
                                <div class="radio_line"></div>
                            </div>
                        </div>
                        <div class="survey_list_a">
                            <div class="survey_tit">현장작업 안전 표준을 잘 지키려고 노력한다. </div>
                            <div class="survey_wrap">
                                <ul class="survey_radio center">
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">전혀 아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">보통이다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">그렇다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">매우 그렇다</div>
                                    </li>
                                </ul>
                                <div class="radio_line"></div>
                            </div>
                        </div>
                        <div class="survey_list_a">
                            <div class="survey_tit">현장작업 안전 표준을 잘 지키려고 노력한다. </div>
                            <div class="survey_wrap">
                                <ul class="survey_radio center">
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">전혀 아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">보통이다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">그렇다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">매우 그렇다</div>
                                    </li>
                                </ul>
                                <div class="radio_line"></div>
                            </div>
                        </div>
                        <div class="survey_list_a">
                            <div class="survey_tit">보행 중 휴대전화기를 사용하지 않으려고 노력한다.</div>
                            <div class="survey_wrap">
                                <ul class="survey_radio center">
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">전혀 아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">아니다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">보통이다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">그렇다</div>
                                    </li>
                                    <li>
                                        <RadioButton name="list" value="none" v-model="none"></RadioButton>
                                        <div class="radio_caption">매우 그렇다</div>
                                    </li>
                                </ul>
                                <div class="radio_line"></div>
                            </div>
                        </div>
                        <a hef="#" class="btn_next_lg center">다음</a>
                    </div>
                </div>
            </template>
        </Vue3Html2pdf>
    </div>
    <div>
        <button @click="generateReport">PDF다운로드</button>
    </div>
</template>

<script>
import baseMixins from '@/views/common/mixins/baseMixins.vue'

import Vue3Html2pdf from 'vue3-html2pdf'
import RadioButton from 'primevue/radiobutton'

import pdfContent from '@/views/sample/download/pdfTemplate.vue'

export default {
    mixins: [baseMixins],
    components: {
        Vue3Html2pdf, RadioButton
    },
    data: function() {
		return {
            options: {
                showLayout: false,
                floatLayout: true,
                enableDownload: true,
                previewModal: true,
                paginateElementsByHeight: 1400,
                filename: 'test.pdf',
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

        },
        generateReport: function() {
            this.$refs.html2Pdf.generatePdf();
        },
        onProgress: function($event) {
            console.log('onProgress');
            console.log($event);
        },
        hasStartedGeneration: function() {
            console.log('hasStartedGeneration');
        },
        hasGenerated: function($event) {
            console.log('hasGenerated');
            console.log($event);
        },
        async beforeDownload ({ html2pdf, options, pdfContent }) {
            console.log(html2pdf);
            console.log(options);
            console.log(pdfContent);
            await html2pdf().set(options).from(pdfContent).toPdf().get('pdf').then((pdf) => {
                // const totalPages = pdf.internal.getNumberOfPages()
                const totalPages = 1;
                for (let i = 1; i <= totalPages; i++) {
                    pdf.setPage(i)
                    pdf.setFontSize(10)
                    pdf.setTextColor(150)
                    pdf.text('Page ' + i + ' of ' + totalPages, (pdf.internal.pageSize.getWidth() * 0.88), (pdf.internal.pageSize.getHeight() - 0.3))
                } 
            }).save()
        },
        hasDownloaded: function($event) {
            console.log($event);
        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
