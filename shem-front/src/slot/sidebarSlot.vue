<template>
    <slot name="sidebar">

        <div v-if="isSidebarShow" class="popupMenu">
            <div class="inside">
                <div class="topNav popupTopNav">
                    <div class="inside">
                        <div class="left">
                            <!-- <img :src="require('@/static/img/etc/close_button_white.svg')" @click="hideSideMenu" /> -->
                        </div>
                        <div class="middle">설정 메뉴</div>
                        <div class="right">
                        </div>
                    </div>
                </div>

                <template v-for="menu in menuList" :key="menu.menuNo">

                    <!-- 
                    <template v-if="menu.subMenu.length > 0">
                        <li class="nav-item" :class="{'active': menu.show}">
                            <a class="nav-link" @click="menuClick(menu.menuNo)">
                                <i class="fas fa-fw fa-tachometer-alt"></i>
                                <span>{{menu.menuNm}}</span>
                            </a>
                            <div class="collapse" :class="{show: menu.show}">
                                <div class="bg-white py-2 collapse-inner rounded">
                                    <div v-for="child in menu.subMenu" :key="child.menuNo">
                                        <a v-if="child.show" class="collapse-item" @click="gotoMenu(child.menuNo, child.url)">{{child.menuNm}}</a>
                                    </div>
                                </div>
                            </div>
                        </li>
                    </template>
                    <template v-else>
                        <li class="nav-item" :class="{'active': menu.show}">
                            <a class="nav-link" @click="gotoMenu(menu.url)">
                                <i class="fas fa-fw fa-tachometer-alt"></i>
                                <span>{{menu.menuNm}}</span>
                            </a>
                        </li>
                    </template> -->

                    <!-- 카테고리 -->
                    <div class="list paddingBottom0 marginTop35">
                        <ul>
                            <div class="head textColorWhite">
                                <h1>{{menu.menuNm}}</h1>
                            </div>
                        </ul>
                    </div>
                    <!-- 카테고리 -->

                    <!-- 메뉴 화면 -->
                    <div class="maskedContainerOuter marginTop15 paddingBottom35">
                        <div class="inside insidePopup">
                            <ul>
                                <li v-for="child in menu.subMenu" :key="child.menuNo">
                                    <div v-if="child.show" class="subContentType1 subContentTypeNoBorder" @click="gotoMenu(child.menuNo, child.url)">
                                        <div class="top">
                                            <ul>
                                                <li>
                                                    <div class="title">
                                                        <h2>{{child.menuNm}}</h2>
                                                    </div>
                                                </li>
                                                <li class="data">
                                                    <ul>
                                                        <li>
                                                            <!-- <img :src="require('@/static/img/right_arrow_ico.svg')" /> -->
                                                        </li>
                                                    </ul>
                                                </li>
                                            </ul>
                                        </div>
                                    </div>
                                </li>
                            </ul>
                        </div>
                    </div>
                    <!-- 메뉴 화면 -->
                </template>
            </div>
        </div>

    </slot>
</template>

<script>

import router from '@/router'
import * as types from '@/store/mutation-types'

import { ComUtil } from '@/utils/commonUtil.js'
import { WebUtil } from '@/utils/webUtil.js'
import { SessionUtil } from '@/utils/sessionUtil.js'

export default {
    data: function() {
        return {
            menuList: [{
                menuNo: 'mem', menuNm: '회원', show: true, subMenu: [
                    {menuNo: 'login'    , menuNm: '로그인'       , url: '/login'    ,show: true},
                    {menuNo: 'logout'   , menuNm: '로그아웃'     , url: '/logout'   ,show: false},
                    {menuNo: 'pwSet01'  , menuNm: '비밀번호'     , url: '/pwSet01'  ,show: true},
                    {menuNo: 'prntInfo' , menuNm: '부모정보'     , url: '/prntInfo' ,show: true},
                    {menuNo: 'childList', menuNm: '학생/밴드정보', url: '/childList',show: true},
                    {menuNo: 'memRetr'  , menuNm: '가입해지'     , url: '/memRetr'  ,show: true},
                ]
            },
            {
                menuNo: 'chld', menuNm: '내아이', show: true, subMenu: [
                    {menuNo: 'safeMain', menuNm: '안전'    , url: '/safeMain',show: true},
                    {menuNo: 'gidxMain', menuNm: '성장'    , url: '/gidxMain',show: true},
                    {menuNo: 'fidxMain', menuNm: '비만'    , url: '/fidxMain',show: true},
                    {menuNo: 'bifoMain', menuNm: '신체'    , url: '/bifoMain',show: true},
                    {menuNo: 'strsMain', menuNm: '스트레스', url: '/strsMain',show: true},
                    {menuNo: 'cbeeMain', menuNm: '캐시비'  , url: '/cbeeMain',show: true},
                ]
            },
            {
                menuNo: 'etc', menuNm: '기타', show: true, subMenu: [
                    {menuNo: 'notiList'  , menuNm: '공지사항'        , url: '/notiList'  ,show: true},
                    {menuNo: 'qnaList'   , menuNm: 'Q&A'            , url: '/qnaList'   ,show: true},
                    {menuNo: 'alamHist'  , menuNm: '알림내역'        , url: '/alamHist'  ,show: true},
                    {menuNo: 'alamSet'   , menuNm: '알림설정'        , url: '/alamSet'   ,show: true},
                    {menuNo: 'csSupport' , menuNm: '지원문의'        , url: '/csSupport' ,show: true},
                    {menuNo: 'psnlInfo'  , menuNm: '개인정보 취급방침', url: '/psnlInfo'  ,show: true},
                    {menuNo: 'userManual', menuNm: '사용설명서'      , url: '/userManual',show: true},
                ]
            },
            {
                menuNo: 'sample', menuNm: '샘플', show: true, subMenu: [
                    {menuNo: 'sample/datepicker', menuNm: '달력'       , url: '/sample/datepicker',show: true},
                    {menuNo: 'sample/popLayer'  , menuNm: '레이어팝업'  , url: '/sample/popLayer'  ,show: true},
                    {menuNo: 'sample/progress'  , menuNm: '프로그래스바', url: '/sample/progress'  ,show: true},
                    {menuNo: 'sample/chartMain' , menuNm: '차트'       , url: '/sample/chartMain' ,show: true},
                    {menuNo: 'sample/paging'    , menuNm: '페이징'     , url: '/sample/paging'    ,show: true},
                    {menuNo: 'sample/setZone'   , menuNm: '지도'       , url: '/sample/setZone'   ,show: true},
                    {menuNo: 'sample/swiper'    , menuNm: '스와이퍼'   , url: '/sample/swiper'    ,show: true},
                    {menuNo: 'sample/setParam'  , menuNm: '파라미터'   , url: '/sample/setParam'  ,show: true},
                ]
            },
            ]
        }
    },
    methods: {
        init: function() {
            let $this = this;
            if ( !!SessionUtil.getToken() ) {
                $this.procLogin();
            } else {
                $this.procLogout();
            }
        },
        menuClick: function(div) {
            let $this = this;
            _.forEach($this.menuList, function(menu) {
                if ( menu.menuNo !== div ) {
                    menu.show = false;
                } else {
                    menu.show = true;
                }
            });
        },
        gotoMenu: function(menuNo, url) {
            let $this = this;
            $this.$store.commit(types.SIDE_BAR, false);
            $this.resetMenu();

            if ( menuNo === 'logout' ) {
                $this.procLogout();
                ComUtil.logout();
                router.replace({name: 'login'});
                setTimeout(function() {
                    WebUtil.alert('로그아웃이 되었습니다.');
                }, 500);
                
            } else {
                WebUtil.removeStorageData("CHILD_SCRN_TAB");
                const emitter = $this.$store.getters.emitter;
                emitter.emit('onClickedMenu', menuNo.substring(0, 4));
                router.push({
                    path: url,
                    name: menuNo
                });
            }
        },
        resetMenu: function() {
            let $this = this;
            _.forEach($this.menuList, function(menu) {
                menu.show = false;
            });
        },
        procLogin: function() {
            let $this = this;
            $this.menuList[0].subMenu[0].show = false;  // login
            $this.menuList[0].subMenu[1].show = true;   // logout
        },
        procLogout: function() {
            let $this = this;
            $this.menuList[0].subMenu[0].show = true;
            $this.menuList[0].subMenu[1].show = false;
        },
        onChangeChildren: function() {
            this.procLogin();
        },
        hideSideMenu: function() {
            let $this = this;
            $this.$store.commit(types.SIDE_BAR, false);
        }
    },
    computed: {
        isSidebarShow: function() {
            return this.$store.getters.sidebar;
        },
        isMemMenuShow: function() {
            return this.flag.mem;
        },
        isSafeMenuShow: function() {
            return this.flag.safe;
        },
        isHlthMenuShow: function() {
            return this.flag.hlth;
        },
        isCbeeMenuShow: function() {
            return this.flag.cbee;
        },
        isNotiMenuShow: function() {
            return this.flag.noti;
        },
        isSetMenuShow: function() {
            return this.flag.set;
        },
    },
    mounted() {
        this.emitter.on('onChangeChildren', this.onChangeChildren);
        this.init();
    }
}
</script>

<style scoped>
.popupMenu {
    z-index: 1000;
    overflow: auto;
}

.maskedContainerOuter > .inside {
    max-height: 550px;
}
</style>