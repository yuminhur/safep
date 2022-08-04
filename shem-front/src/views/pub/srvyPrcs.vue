<template>
    <body>
        <div class="cont">
            <div class="w1200">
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
                <div class="survey_list_a border_box">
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
                <div class="survey_list_a border_box">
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
                <div class="survey_list_a border_box">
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
                <div class="survey_list_a border_box">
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
                <div class="survey_list_a border_box">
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
                <div class="survey_list_a border_box">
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
                <!---->
                <ul class="btn_wrap center">
                    <li><a hef="#" class="btn_pre_lg center">이전</a></li>
                    <li><a hef="#" class="btn_next_lg center">다음</a></li>
                </ul>
            </div>
            <div class="count">
                <div class="time">
                    30:00.<span>00</span><!--뒷 부분 소수점은 불가하면 빼셔도 상관없을것 같습니다!-->
                </div>
                <a class="pause_btn">
                    <i class="pi pi-pause" style="font-size:12px;"></i>
                </a>
            </div>
        </div>
    </body>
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