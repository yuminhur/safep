<template>
    <slot name="header">
        <!-- topNav -->
        <!--잠시 가려놓음-->
        <div class="topNav" style="display:none;">
            <div class="inside">
                <div class="left">
                    <!-- <img v-show="isMainMenu"  :src="require('@/static/img/topNav/menu_ico.svg')" @click="toggleSidebar" /> -->
                    <!-- <img v-show="!isMainMenu" :src="require('@/static/img/ico_back.png')" @click="$router.back" /> -->
                    <img v-show="!isMainMenu" :src="require('@/static/img/topNav/back_button.svg')" @click="$router.back" />
                </div>
                <div class="middle">
                    <div v-show="isShowChild && hasChildren ">
                        <select class="selectBox textBoxType2" v-model="selectedChild">
                            <option v-for="child in children" :key="child.stdtNo" :value="child" :text="child.stdtNm"></option>
                        </select>
                    </div>
                    <div v-show="!isShowChild">
                        {{getPageTitle}}
                    </div>
                </div>
                <div class="right">
                    <ul>
                        <li>
                            <img :src="require('@/static/img/bottomNav/bottom_menu_ico1_selected.svg')" @click="$router.push('/home')" />
                        </li>

                        <li>
                            <img :src="require('@/static/img/topNav/menu_ico.svg')" @click="toggleSidebar" />
                            <!-- <img :src="require('@/static/img/topNav/people_ico.svg')" /> -->
                        </li>
                        <!--
                        <li>
                            <img :src="require('@/static/img/topNav/setting_ico.svg')" @click="$router.push('/alrmSet')"/>
                        </li>
                        -->
                        
                    </ul>
                </div>
            </div>
        </div>
    </slot>
</template>

<script>

import baseMixins from '@/views/common/mixins/baseMixins.vue'
import * as types from '@/store/mutation-types'
import { SessionUtil } from '@/utils/sessionUtil.js'
import store from '@/store'

export default {
    mixins: [baseMixins],
    data: function() {
        return {
            isMainMenu: true,
            isShowChild: false,
            hasChildren: false,
            selectedChild: null,
            children: []
        }
    },
    methods: {
        init: function() {
            let $this = this;
            $this.initData();
        },
        initData: function() {
            let $this = this;
            $this.getChildren();
        },
        // onChangeChild: function() {
        //     let $this = this;
        //     // const emitter = $this.$store.getters.emitter;
        //     $this.emitter.emit('onChangeChild', $this.selectedChild);
        // },
        getChildren: function() {
            let $this = this;
            // console.log($this.children);
            // console.log(SessionUtil.getChildren());
            
            $this.children = SessionUtil.getChildren();
            if ( !!$this.children && $this.children.length > 0 ) {
                $this.hasChildren = true;
                if ( !$this.selectedChild ) {

                    
                    if ( !!$this.$store.getters.selectedChild ) {
                        $this.selectedChild = $this.$store.getters.selectedChild;
                    } else {
                        $this.selectedChild = $this.children[0];
                    }

                    const emitter = $this.$store.getters.emitter;
                    emitter.emit('onChangeChild', $this.selectedChild);
                }
            } else {
                $this.hasChildren = false;
            }            
        },
        toggleSidebar: function() {
            let isShow = this.$store.getters.sidebar;
            this.$store.commit(types.SIDE_BAR, !isShow);
        },
        onChangeChildren: function() {
            this.getChildren();
        },
        onChangeVisibleChild: function(isShow) {
            this.isShowChild = isShow;
        },
        onChangeMainMenu: function(isMainMenu) {
            this.isMainMenu = isMainMenu;
        },
        onClearChildInfo: function() {
            this.resetData();
        },
        onSelectedChild: function(stdtNo) {
            let $this = this;
            const _child = _.find($this.children, function(child) {
                return child.stdtNo === stdtNo.toString();
            });
            $this.selectedChild = _child;
        },
        resetData: function() {
            this.isMainMenu    = true;
            this.isShowChild   = false;
            this.hasChildren   = false;
            this.selectedChild = null;
            this.children      = [];
        }
    },
    watch: {
        'selectedChild': function(newVal, oldVal) {
            // console.log(newVal);
            if ( newVal != oldVal ) {
                this.$store.commit(types.SELECTED_CHILD, this.selectedChild);
                const emitter = this.$store.getters.emitter;
                emitter.emit('onChangeChild', this.selectedChild);
            }
        },
        // 'children': function(newVal, oldVal) {
        //     console.log(newVal, oldVal);
        // }
    },
    computed: {
        getPageTitle() {
            return this.$store.getters.pageTitle;
        }
        // hasChildren() {
        //     console.log('hasChildren : ' + SessionUtil.getChildren());
        //     if ( !!$this.children && $this.children.length > 0 ) {
        //         return true;
        //     } else {
        //         return false;
        //     }
            // if ( !!this.$store.getters.children || this.$store.getters.children.length > 0 ) {
            
            // store.commit(types.CHILDREN  , JSON.stringify(children));
            // if ( !!this.children && this.children.length > 0 ) {
            //     return true;
            // } else {
            //     return false;
            // }
        // },
        // isMainMenu() {
        //     console.log('isMainMenu : ' + this.$store.getters.mainMenu);
        //     this.getChildren();
        //     return this.$store.getters.mainMenu;
        // },
        // visibleChild: function() {
        //     console.log('visibleChild : ' + this.$store.getters.enableChild);
        //     this.getChildren();
        //     return this.$store.getters.enableChild;
        // }
    },
    mounted: function() {
        let $this = this;
        $this.init();
        $this.emitter.on('onChangeChildren'    , $this.onChangeChildren);       // 헤더의 아이들 정보가 변경이 되었을 경우
        $this.emitter.on('onChangeVisibleChild', $this.onChangeVisibleChild);   // 헤더의 아이들 콤보박스 표시 여부
        $this.emitter.on('onSelectedChild'     , $this.onSelectedChild);        // 아이메인 페이지에서 아이를 선택할 때 아이들 콤보박스 선택 변경
        const emitter = store.getters.emitter;
        emitter.on('onClearChildInfo'    , $this.onClearChildInfo);
        emitter.on('onChangeMainMenu'    , $this.onChangeMainMenu);       // 헤더의 햄버거 메뉴 표시 여부
    },
}

</script>
