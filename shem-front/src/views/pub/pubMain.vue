<style>
    /*공통*/
    body {margin:0px;color:#383737;background:#fafafa;font-size:16px;}
    a {cursor:pointer;color:#383737;text-decoration:none;}
    ul, li {list-style:none;}
    ul {padding:0px;}
    .wrap1200 {width:1200px;margin:auto;}
    .cont {padding:100px 0px;}
    .left {float:right;}
    .right {float:right;}
    .center {text-align:center;margin:auto;}
    .tit_box {margin-bottom:100px;}
    .tit_a {font-size:36px;font-weight:600;color:#002452;}
    .sub_tit_a {font-size:18px;color:#737373;margin-top:10px;}
    .btn_next_lg {width:160px;height:60px;line-height:60px;background:#002452;border-radius:50px;color:#fff;font-weight:600;margin-top:50px;display:block;}
    .btn_next_lg:hover {filter: brightness(65%);transition:0.15s;}
    .dot_text {position: relative; padding-left:12px;}
    .dot_text::before {position: absolute; left:0; top:6px; width:4px; height:4px; background:#c61e2b; content: ''; overflow:hidden;}
    /*설문조사*/
    .progress_bar {margin-top:30px;overflow:hidden;width:966px;}
    .progress_bar_on {background-color:#002452 !important;color:#fff !important;font-weight:900 !important;}
    .progress_bar li {background-color:#E1E5E9;float:left;font-size:16px;text-align:center;width:102px;height:42px;line-height:46px;color:#70849E;margin-right:6px;font-weight:600;}
    .progress_bar li:first-child {border-radius:10px 0px 0px 10px;}
    .progress_bar li:last-child {border-radius:0px 10px 10px 0px;margin-right:0px;}

    .user_data_list {border:1px solid #e3e3e3;border-radius:10px;padding:28px 0px;text-align:center;background:#fff;overflow:hidden;}
    .user_data_list span {padding-right:20px;}
    .user_data_list span:last-child {padding-right:0px;}

    .survey_list_a {border:1px solid #e3e3e3;border-radius:10px;padding:60px 0px;text-align:center;background:#fff;margin:12px 0px;}
    .survey_list_a .survey_tit {font-size:18px;}
    .survey_list_a .survey_wrap {position:relative;}
    .survey_list_a .survey_wrap .radio_line {border:1px solid #cecece;width:405px;position:absolute;top:30%;left:33%;z-index:10;}
    .survey_list_a .survey_wrap .survey_radio {margin-top:20px;overflow:hidden;width:470px;position:relative;z-index:20;}
    .survey_list_a .survey_wrap .survey_radio li {float:left;padding-top:10px;padding-right:50px;}
    .survey_list_a .survey_wrap .survey_radio li:last-child {padding-right:0px;}
    .survey_list_a .survey_wrap .survey_radio .radio_caption {color:#8E8E8E;font-size:15px;margin-top:15px;}
    
    /*header*/
    header {width:100%;background:#fff;}
    header .top {padding:30px 0px;}
    header .top .right {text-align:right;color:#666666;}
    header .top .right .user_info {font-weight:800;margin-bottom:3px;}
    header .top .right .user_info img {width:17px;margin-right:5px;margin-bottom:-3px;}
    header .top .logo {width:210px;}
    header nav {border-top:1px solid #e3e3e3;border-bottom:1px solid #e3e3e3;}
    header nav ul {width:690px;text-align:center;overflow:hidden;padding-top:4px;margin:auto;}
    header nav ul li {float:left;font-size:20px;padding:22px 0px;width:230px;border-bottom:2px solid #ffffff;}
    header nav ul li a {color:#002452;}
    header nav ul li:hover {font-weight:700;border-bottom:2px solid #002452;}
    /*footer*/
    footer {color:#BEBEBE;text-align:center;background: transparent;font-size:14px;}
    footer .wrap1200 {border-top:1px solid #e3e3e3;padding:30px 0px;}
</style>

<template>
    <body>
        <header>
            <div class="top wrap1200">
                <img :src="require('@/static/img/custom/logo.png')" class="logo">
                <div class="right">
                    <div class="user_info">
                        <img :src="require('@/static/img/custom/profile.png')">
                        <span>김동국님</span>
                    </div>
                    <span>DK SHE에 오신걸 환영합니다!</span>
                </div>
            </div>
            <nav>
                <div class="wrap1200">
                    <ul>
                        <li><a href="#">안전신문고</a></li>
                        <li><a href="#">직무스트레스 평가</a></li>
                        <li><a href="#">안전특성평가</a></li>
                    </ul>
                </div>
            </nav>
        </header>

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
                <!---->
                <a hef="#" class="btn_next_lg center">다음</a>
            </div>
        </div>

        <footer>
            <div class="wrap1200">
                COPYRIGHT© 2021 DONGKUKSTEEL MILL CO., LTD. ALL RIGHTS RESERVED.
            </div>
        </footer>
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