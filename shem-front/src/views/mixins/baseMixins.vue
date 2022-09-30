<script>

// import * as types from '@/store/mutation-types'
import { SessionUtil } from '@/utils/sessionUtil.js'
import { WebUtil } from '@/utils/webUtil.js'
import { DateUtil, YEAR_FORMAT } from '@/utils/dateUtil.js'
// import { AjaxUtil } from '@/utils/ajaxUtil.js'
import axios from '@/utils/axiosUtil.js'
import moment       from  "moment"

// mixin 객체 생성
const baseMixins = {
    data () {
        return {
            IMAGE_URL : 'https://band.dongkuk.com/service/getProfileImage.action?socialPerId=',
            paging: {
                paging        : 'Y',
                rowCount      : 20,
                currentPageNo : 0,
                rowsPerPageOptions: [20, 50, 100],
                noData        : '조회된 데이터가 없습니다'
            },
        }
    },
    methods: {

        /* 년수 리스트 구하기
        *  curYr : 구하는 년도 수
        */ 
        getCurYrList: function(curYr, arrayObject){

            if (curYr>0 && curYr != '' && arrayObject !=null && Array.isArray(arrayObject)) 
            {
                arrayObject.push({cdVal:'', cdNm:'최근 5년'})
                curYr = curYr*-1;
                for(let i = 0; i>curYr; i--){
                    arrayObject.push({  cdVal:(moment().add(i, "years").format(YEAR_FORMAT))
                                      , cdNm :(moment().add(i, "years").format(YEAR_FORMAT))+'년'})
                }    
            }else return arrayObject;
        },
        /* 설문명 리스트 구하기
        *  srvyDivCd   : 설문구분코드
        *  arrayObject : 코드 리스트 넣을 리스트
        */ 
        getSrvyNmList: function(srvyEnfcYy, srvyDivCd, callback)
        {
            let params = {
                'srvyEnfcYy': srvyEnfcYy,
                'srvyDivCd' : srvyDivCd
            }

            this.doPost("/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss", params).then(function(response) {
                if ( response.data.rtnCd === '00' )
                {   
                    callback(response.data.rtnData.srvyNmList);
                }
            });
        },
       /* 공통 코드 리스트 구하기
        *  cdGrp       : 코드 그룹
        *  arrayObject : 코드 리스트 넣을 리스트
        */ 
        async getCmonCdList(cdGrp, arrayObject, callback, allAddYn )
        {
            let params = {
                'cdGrp' : cdGrp
            }
            await this.doPost("/cmon/code/searchCmonCdList.ss", params).then(function(response)
            {
                if ( response.data.rtnCd === '00' )
                {   
                    var dataList = response.data.rtnData.result;
                    if (Array.isArray(arrayObject)) 
                    {
                        const dataCnt = dataList.length;
                        let m = 0;

                        for (m = 0; m < dataCnt; m++) {
                            arrayObject.push({
                                cdVal   : dataList[m].cdVal, 
                                cdNm    : dataList[m].cdNm,
                                sortOrd : dataList[m].sortOrd
                            });
                        }
                    }
                    if (typeof callback === "function") {
                        callback(dataList);
                    }
                    if (allAddYn === 'Y'){
                        arrayObject.unshift({cdVal:'', cdNm:'전체'});
                    }
                }else{
                    return arrayObject;
                }
            });
        },
        /*
        doPost: function(opt) {
            AjaxUtil.post(opt);
        },
        doGet: function(opt) {
            AjaxUtil.get(opt);
        },
        */

        doPost: function(url, data) {
            return axios.post(url, data);
        },
        doGet: function(url, data) {
            return axios.get(url, data);
        },

        doPostForm: function(url, data) {
            return axios.postForm(url, data, {
                headers: {
                    'Content-Type': 'multipart/form-data'
                }});
        },
        doDownExcel: function(url, data, fileNm) {
            
            if ( WebUtil.isNull(fileNm) ) {
                alert("파일명이 없습니다.");
                return;
            } else {
                if ( fileNm.endsWith("xlsx") ) {
                    const temp = fileNm.split(".");
                    fileNm = temp[0] + "." + "xls";
                }
            }

            axios.post(url, data, {
                responseType: 'blob'
            }).then(response => {
                let blob;
                window.BlobBuilder = window.BlobBuilder || window.WebKitBlobBuilder || window.MozBlobBuilder || window.MSBlobBuilder;
                if ( window.BlobBuilder )
                {
                    let bb = new BlobBuilder();
                    bb.append(response.data);
                    blob = bb.getBlob("application/octet-stream");
                    window.navigator.msSaveBlob(blob, fileNm);
                }
                else
                {
                    blob = new Blob([response.data], {type: "application/octet-stream"});
                    let link = document.createElement('a');
                    link.href = window.URL.createObjectURL(blob);
                    link.download = fileNm;
                    link.click();
                }
            });
        },
        alert: function(opt) {

            let title   = '알림';
            let content = '';

            if ( WebUtil.isNotNull(opt) ) {

                if ( typeof opt === 'object' ) {
                    if ( WebUtil.isNotNull(opt.title) ) {
                        title = opt.title;
                    }

                    if ( WebUtil.isNotNull(opt.content) ) {
                        content = opt.content;
                    }
                }
                else
                {
                    content = opt;
                }
            }

            
            if ( WebUtil.isNotNull(content) ) {
                WebUtil.alert(content, title);
            } else {
                console.log('내용을 넣어주세요.');
            }
        },
        confirm: function(opt) {

            let $this = this;
            
            let title       = '확인창';
            let content     = '';
            let yesText     = '확인';
            let noText      = '취소';
            let yesVisible  = true;
            let noVisible   = true;
            let yesCallback = null;
            let noCallback  = null;

            if ( WebUtil.isNotNull(opt) ) {

                if ( typeof opt === 'object' ) {
                    if ( WebUtil.isNotNull(opt.title) ) {
                        title = opt.title;
                    }

                    if ( WebUtil.isNotNull(opt.content) ) {
                        content = opt.content;
                    }
                }
                else
                {
                    content = opt;
                }

                if ( opt.btn )
                {
                    if ( WebUtil.isNotNull(opt.btn.yes) ) {
                        yesText = WebUtil.nvl(opt.btn.yes, yesText);
                    }
                    if ( WebUtil.isNotNull(opt.btn.no) ) {
                        noText = WebUtil.nvl(opt.btn.no, noText);
                    }
                }

                if ( opt.visible )
                {
                    if ( WebUtil.isNotNull(opt.visible.yes) ) {
                        yesVisible = WebUtil.nvl(opt.visible.yes, yesVisible);
                    }
                    if ( WebUtil.isNotNull(opt.visible.no) ) {
                        noVisible = WebUtil.nvl(opt.visible.no, noVisible);
                    }
                }

                if ( opt.callback )
                {
                    if ( WebUtil.isNotNull(opt.callback.yes) ) {
                        yesCallback = opt.callback.yes;
                    }

                    if ( WebUtil.isNotNull(opt.callback.no) ) {
                        noCallback = opt.callback.no;
                    }
                }
            }

            if ( confirm(content) ) {
                if ( !!yesCallback ) {
                    yesCallback();
                }
                return true;
            } else {
                if ( !!noCallback ) {
                    noCallback();
                }
                return false;
            }

            // let res;
            // if ( WebUtil.isNotNull(content) ) {
            //     $this.$store.commit(types.CONFIRM_TITLE        , title);
            //     $this.$store.commit(types.CONFIRM_CONTENT      , content);
            //     $this.$store.commit(types.CONFIRM_YES_TEXT     , yesText);
            //     $this.$store.commit(types.CONFIRM_NO_TEXT      , noText);
            //     $this.$store.commit(types.CONFIRM_YES_VISIBLE  , yesVisible);
            //     $this.$store.commit(types.CONFIRM_NO_VISIBLE   , noVisible);
            //     $this.$store.commit(types.CONFIRM_YES_CALLBACK , yesCallback);
            //     $this.$store.commit(types.CONFIRM_NO_CALLBACK  , noCallback);
            //     $this.$store.commit(types.CONFIRM_DIALOG       , true);
                
            // } else {
            //     console.log('내용을 넣어주세요.');
            // }
        },
        openWindowPopup: function(url) {
            if ( WebUtil.isNull(url) ) {
                this.alert('경로가 없습니다.');
            } else {
                window.open(url);
            }
        },
        formatDate: function(val) {
            return DateUtil.getFormatDate(val);
        },
        formatTime: function(val) {
            return DateUtil.getFormatTime(val);
        },
        formatDateTime: function(val) {
            return DateUtil.getFormatDateTime(val);
        },
        getSessionOrgId: function() {
            return SessionUtil.getUserInfo().orgId;
        }
    },
    computed: {
        // isOpen() {
        //     if ( this.$store.getters.alertDialog ) {
        //         this.$refs.baseModal.open();
        //     }       
        // },
        
    },
    beforeCreate: function() {
        // console.log(":::::::: mixin beforeCreate ::::::::");
        // 로그인 사용자 정보 쿠키로부터 얻기
    },
    created: function(){
        //console.log(":::::::: mixin created ::::::::");
    },
    beforeMount: function(){
        // console.log(":::::::: mixin beforeMount ::::::::");
        // this.setMainMenu();
        // this.hideChildren();
    },
    mounted: function(){
        //console.log(":::::::: mixin mounted ::::::::");
    },
    beforeUpdate: function(){
        //console.log(":::::::: mixin beforeUpdate ::::::::");
    },
    updated: function(){
        //console.log(":::::::: mixin updated ::::::::");
    },
    beforeDestroy: function(){
        // console.log(":::::::: mixin beforeDestroy ::::::::");
        // this.setMainMenu();
        // this.hideChildren();
    },
    destroyed: function(){
        //console.log(":::::::: mixin destroyed ::::::::");
    }
}

export default baseMixins
</script>
