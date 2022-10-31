<template>
    <div class="cont">
        <div class="w1200">
            <div class="tit_a center">신고 및 제보하기</div>
            <br>
            <div class="border_box_n" style="padding:40px;line-height:30px;">
                <span class="dot_text">실명의 경우 처리결과 확인 및 회신을 위해서는 이름, 이메일, 연락처, 비밀번호가 필요합니다.</span><br>
                <span class="dot_text">제보하신 내용은 철저히 보호되며 공명하게 처리하겠습니다.</span><br>
                <span class="dot_text">자료가 부정하거나 사실에 근거하지 않은 비방글은 처리되지 않으니 구체적으로 작성하여 주시기 바랍니다.</span><br>
                <span class="dot_text">제보내용을 조사하는 과정에서 사실확인을 위한 구체적인 추가정보가 필요할 수 있습니다.</span>
            </div>
            <div class="border_box" style="padding:35px 45px;">
                <div>
                    <!-- 사용자정보 -->
                    <UserInfo 
                        v-model:prpsInfo="prpsInfo"
                        :disableYn="panel.disable.userInfo"
                        :visibleYn="panel.visible.userInfo">
                    </UserInfo>
                </div>
                <div>
                    <!-- 제안장소 및 안전등급 -->
                    <PrpsClas 
                        :prps-params="params"
                        v-model:prpsInfo="prpsInfo"
                        :disableYn="panel.disable.prpsClas"
                        :visibleYn="panel.visible.prpsClas">
                    </PrpsClas>
                </div>
                <div>
                    <!-- 제목 및 내용 -->
                    <PrpsCntn
                        v-model:prpsInfo="prpsInfo"
                        v-model:prpsCntnFileList="prpsCntnFileList"
                        v-model:delFileList="delFileList"
                        :disableYn="panel.disable.prpsCntn"
                        :visibleYn="panel.visible.prpsCntn">
                    </PrpsCntn>
                </div>
                <div>
                    <!-- 담당자 및 날짜정보 -->
                    <ChrgInfo
                        v-model:prpsInfo="prpsInfo"
                        :disableYn="panel.disable.chrgInfo"
                        :visibleYn="panel.visible.chrgInfo">
                    </ChrgInfo>
                </div>
                <div>
                    <!-- 개선전 -->
                    <ImprBefr
                        v-model:prpsInfo="prpsInfo"
                        v-model:imprBefrFileList="imprBefrFileList"
                        v-model:delFileList="delFileList"
                        :disableYn="panel.disable.imprBefr"
                        :visibleYn="panel.visible.imprBefr">
                    </ImprBefr>
                </div>
                <div>
                    <!-- 개선후 -->
                    <ImprAftr
                        v-model:prpsInfo="prpsInfo"
                        v-model:imprAftrFileList="imprAftrFileList"
                        v-model:delFileList="delFileList"
                        :disableYn="panel.disable.imprAftr"
                        :visibleYn="panel.visible.imprAftr">
                    </ImprAftr>
                </div>
                <div>
                    <!-- 첨부파일 -->
                    <AtchFile 
                        v-model:atchFileList="atchFileList"
                        v-model:delFileList="delFileList"
                        :disableYn="panel.disable.atchFile"
                        :visibleYn="panel.visible.atchFile">
                    </AtchFile>
                </div>
    
                <!-- <div>
                    <Button @click="tempBtn()"    label="임시 버튼"/>
                </div> -->
                <div class="report_btns" v-if="panel.disable.btnArea">
                <!--<Button class="authority_btn p-button-sm" @click="openPopup('aprvHist')"    label="승인이력"/>-->
                <!--<Button class="authority_btn p-button-sm" @click="openPopup('prcsHist')"    label="진행상태이력"/>-->
                <!--<Button class="authority_btn p-button-sm" @click="openPopup('grdeHist')"    label="안전등급이력"/>-->
                <!--<Button class="authority_btn p-button-sm" @click="openPopup('altnHist')"    label="담당자배정이력"/>-->
                <Button class="authority_btn p-button-sm" @click="savePrpsRegInfo('010')"   label="임시저장" v-show="panel.visible.tmpSave"/>
                <Button class="authority_btn p-button-sm" @click="savePrpsRegInfo('020')"   label="저장"/>
                <Button class="authority_btn p-button-sm" @click="deletePrpsInfo"           label="삭제"/>
            </div>
            </div>

        <!-- 팝업 -->
        <div>                        
            <div v-show="popup.altnTree">
                <AltnTree
                    ref="altnTree"
                    v-model:prpsInfo="prpsInfo"
                ></AltnTree>
            </div>
            <div v-show="popup.aprvHist">
                <!-- 승인이력[팝업] -->
                <AprvHist ref="aprvHist"></AprvHist>
            </div>
            <div v-show="popup.prcsHist">
                <!-- 진행상태이력[팝업] -->
                <PrcsHist ref="prcsHist"></PrcsHist>
            </div>
            <div v-show="popup.grdeHist">
                <!-- 안전등급이력[팝업] -->
                <GrdeHist ref="grdeHist"></GrdeHist>
            </div>
            <div v-show="popup.altnHist">
                <!-- 담당자배정이력[팝업] -->
                <AltnHist ref="altnHist"></AltnHist>
            </div>
        </div>
        <!-- jcw 임시 조회 버튼 -->
        <div class="num_search">
            <InputText type="number" v-model="params.prpsNo" placeholder="제안번호"></InputText>
            <Button class="authority_btn p-button-sm" @click="searchPrpsRegInfo()" label="임시 조회"/>
            <Button class="authority_btn p-button-sm" @click="searchFile()" label="shem 직접"/>
            <Button class="authority_btn p-button-sm" @click="searchFileTest()" label="shem 직접Test"/>            
            <Button class="authority_btn p-button-sm" @click="searchFileFeign()" label="shem feign"/>
        </div>
    </div>
</div>
</template>

<script>
import BaseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'
import { SessionUtil }  from '@/utils/sessionUtil.js'
import { DateUtil }     from '@/utils/dateUtil.js'

import UserInfo         from '@/views/sps/prps/components/userInfo.vue'     // 사용자 정보
import PrpsClas         from '@/views/sps/prps/components/prpsClas.vue'     // 제안장소 및 안전등급
import PrpsCntn         from '@/views/sps/prps/components/prpsCntn.vue'     // 제목 및 내용
import ChrgInfo         from '@/views/sps/prps/components/chrgInfo.vue'     // 담당자 및 날짜정보
import ImprBefr         from '@/views/sps/prps/components/imprBefr.vue'     // 개선전
import ImprAftr         from '@/views/sps/prps/components/imprAftr.vue'     // 개선후
import AtchFile         from '@/views/sps/prps/components/atchFile.vue'     // 첨부파일
import AprvHist         from '@/views/sps/prps/popup/aprvHist.vue'          // 승인이력[팝업]
import PrcsHist         from '@/views/sps/prps/popup/prcsHist.vue'          // 진행상태이력[팝업]
import GrdeHist         from '@/views/sps/prps/popup/grdeHist.vue'          // 안전등급이력[팝업]
import AltnHist         from '@/views/sps/prps/popup/altnHist.vue'          // 담당자배정이력[팝업]
import AltnTree         from '@/views/sps/prps/popup/altnTree.vue'          // 배정트리[팝업]

import Button           from 'primevue/button'
import InputText        from 'primevue/inputtext' 


export default {
    mixins: [BaseMixins],
    components: {
        UserInfo, PrpsClas, PrpsCntn, ChrgInfo, ImprBefr, ImprAftr, AtchFile, AprvHist, PrcsHist, GrdeHist, AltnHist, AltnTree,
        Button, InputText
    },
    data: function() {
		return {
            params: {
                prpsNo          : '',
                prpsPrcsStatCd  : '00',
            },
            prpsInfo: {
                prpsNo          : '',   
                prpsPrcsStatCd  : '00',
                prprDvsnOrgId   : '',   
                prprDvsnOrgNm   : '',
                prprMailAddr    : '',
                prpsUserId      : '',
                prpsUserNm      : '',
                prpsTypeCd      : '',
                safeGradCd      : '',
                workAreaCd      : '',
                detlPlac        : '',
                myImprYn        : 'N',
                prpsTitl        : '',
                prpsCntn        : '',
                imprPlan        : '',
                imprBefrCntn    : '',
                imprAftrCntn    : '',
                prpsRegDt       : '',
                epctCplDt       : '',
                realCplDt       : '',
                blngOrgNm1      : '',
                blngOrgNm2      : '',
                blngOrgNm3      : '',

                chrgOrgId       : '',
                chrgOrgNm       : '',
                chrgUserId      : '',
                chrgUserNm      : '',
                altnDt          : '',

                prcsStatSeq     : '',
                gradChngSeq     : '',
                aprvSeq         : '',
                altnSeq         : '',
                delFileList     : [],
            },
            curDate             : '',
            prpsCntnFileList    : [],
            imprBefrFileList    : [],
            imprAftrFileList    : [],
            atchFileList        : [],
            delFileList         : [],
            panel: {
                visible: {
                    userInfo : true,
                    prpsClas : true,
                    prpsCntn : true,
                    chrgInfo : false,
                    imprBefr : false,
                    imprAftr : false,
                    atchFile : true,
                    btnArea  : true,
                    tmpSave  : false,
                },
                disable: {
                    userInfo : true,
                    prpsClas : true,
                    prpsCntn : true,
                    chrgInfo : true,
                    imprBefr : true,
                    imprAftr : true,
                    atchFile : true,
                    btnArea  : true,
                }                
            },
            popup: {
                aprvHist : false,
                prcsHist : false,
                grdeHist : false,
                altnHist : false,
                AltnTree : false,
            },
        }
    },
    methods: {
        init() {
            this.initData();
        },
        initData() {
            let $this = this;
            
            $this.curDate = DateUtil.getCurrDate('YYYY-MM-DD');  

            const params = WebUtil.getStorageData("PRPS_REG");
            if ( !!params ) {
                $this.params.prpsNo         = params.prpsNo;
                $this.params.prpsPrcsStatCd = params.prpsPrcsStatCd;
                WebUtil.removeStorageData("PRPS_REG");
                $this.searchPrpsRegInfo();
            } else {
                const userInfo = SessionUtil.getUserInfo();
                console.log('jcw userInfo :: ', userInfo);
                $this.prpsInfo.prprDvsnOrgId    = userInfo.orgId;
                $this.prpsInfo.prprDvsnOrgNm    = userInfo.orgNm;
                $this.prpsInfo.prprMailAddr     = userInfo.email;
                $this.prpsInfo.prpsUserId       = userInfo.userId;
                $this.prpsInfo.prpsUserNm       = userInfo.empNm;
                $this.prpsInfo.blngOrgNm1       = userInfo.blngOrgNm1;
                $this.prpsInfo.blngOrgNm2       = userInfo.blngOrgNm2;
                $this.prpsInfo.blngOrgNm3       = userInfo.blngOrgNm3;
                
                $this.prpsInfo.prpsRegDt        = $this.curDate;
                $this.controlVisiblePanel();
            }
        },
        // jcw 임시
        tempBtn() {
            this.panel.disable.prpsClas = !this.panel.disable.prpsClas;
        },
        searchFileTest() {
            let $this = this;

            const params = _.cloneDeep($this.params);
            
            // jcw 임시
            if(!$this.params.prpsNo) {
                $this.params.prpsNo = 1;
            }
            params.prpsNo = $this.params.prpsNo;

            
            console.log("jcw feign 직접호출 params :: ", params);

            $this.doPost('/V1/searchFileTest.sm', params).then(function(response) {
                console.log('jcw searchFileTest response :: ', response);
                alert(response);
            });

        },
        searchFile() {
            let $this = this;

            let filesNo = [];

            filesNo.push("25");
            filesNo.push("26");
            
            console.log("jcw feign 직접호출 filesNo :: ", filesNo);

            $this.doPost('/V1/searchFile.sm', filesNo).then(function(response) {
                console.log('jcw searchFile response :: ', response);
                alert(response);
            });

        },
        searchFileFeign() {
            let $this = this;
            const params = _.cloneDeep($this.params);
            
            // jcw 임시
            if(!$this.params.prpsNo) {
                $this.params.prpsNo = 1;
            }
            params.prpsNo = $this.params.prpsNo;
            
            $this.prpsCntnFileList      = [];
            $this.imprBefrFileList      = [];
            $this.imprAftrFileList      = [];
            $this.atchFileList          = [];
            $this.delFileList           = [];

            $this.doPost('/sps/prps/prpsReg/searchFileFeign.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' )
                {
                    $this.prpsInfo          = response.data.rtnData.prpsRegInfo.prpsInfo;
                    $this.prpsInfo.prpsRegDt= DateUtil.getFormatDate($this.prpsInfo['prpsRegDt'], 'YYYY-MM-DD');
                    $this.resultSetFile(response.data.rtnData.prpsRegInfo);
                }
                else {
                    $this.alert(response.data.rtnMsg);
                }
                $this.controlVisiblePanel();
            });

        },
        searchPrpsRegInfo() {

            let $this = this;
            const params = _.cloneDeep($this.params);
            
            // jcw 임시
            if(!$this.params.prpsNo) {
                $this.params.prpsNo = 1;
            }
            params.prpsNo = $this.params.prpsNo;
            
            $this.prpsCntnFileList      = [];
            $this.imprBefrFileList      = [];
            $this.imprAftrFileList      = [];
            $this.atchFileList          = [];
            $this.delFileList           = [];

            $this.doPost('/sps/prps/prpsReg/searchPrpsRegInfo.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' )
                {
                    $this.prpsInfo          = response.data.rtnData.prpsRegInfo.prpsInfo;
                    $this.prpsInfo.prpsRegDt= DateUtil.getFormatDate($this.prpsInfo['prpsRegDt'], 'YYYY-MM-DD');
                    $this.resultSetFile(response.data.rtnData.prpsRegInfo);
                }
                else {
                    $this.alert(response.data.rtnMsg);
                }
                $this.controlVisiblePanel();
            });
        },
        savePrpsRegInfo(prpsPrcsStatCd) {

            let $this = this;

            // validation
            if(!$this.chkVald()) {
                return false;
            }
            
            if(!$this.prpsInfo.prpsNo) {
                $this.setPrevSeq(); 
            }

            if((prpsPrcsStatCd == '010' || prpsPrcsStatCd == '020') && $this.prpsInfo.myImprYn == 'N') {
                $this.clearImprData();
            }

            $this.deleteFile();
            
            // return false;

            const formData = new FormData();
            $this.prpsCntnFileList.forEach(item => formData.append("cntnFiles", item)); 
            $this.imprBefrFileList.forEach(item => formData.append("befrFiles", item));
            $this.imprAftrFileList.forEach(item => formData.append("aftrFiles", item));
            $this.atchFileList.forEach(item => formData.append("atchFiles", item));

            $this.prpsInfo.prpsPrcsStatCd = prpsPrcsStatCd;
            $this.prpsInfo.prpsRegDt = DateUtil.getFormatDate($this.prpsInfo.prpsRegDt, 'YYYYMMDD');
            
            formData.append("params", new Blob([JSON.stringify($this.prpsInfo)] , {type: "application/json"}));
                
            $this.doPost('/sps/prps/prpsReg/savePrpsRegInfo.sp', formData).then(function(response) {
                if ( response.data.rtnCd === '00' ) {
                    $this.alert("저장되었습니다.");
                } else {
                    console.log(response);
                    $this.alert(response.data.rtnMsg);
                }
            });
        },
        deletePrpsInfo() {

            let $this = this;

            if ( $this.params.prpsPrcsStatCd !== '010' && $this.params.prpsPrcsStatCd !== '020' ) {
                $this.alert('해당 제안은 삭제할 수 없습니다.');
                return false;
            }

            const params = _.cloneDeep($this.params);

            $this.doPost('/sps/prps/prpsReg/deletePrpsRegInfo.sp', params).then(function(response) {
                if ( response.data.rtnCd === '00' ) {
                    $this.alert("삭제되었습니다.");
                } else {
                    $this.alert(response.data.rtnMsg);
                }
            });
        },
        chkVald() {
            let $this = this;

            let chkPrpsInfo = $this.prpsInfo;
            let rtn = true;
            
            if(WebUtil.isNull(chkPrpsInfo.prpsUserId)) {
                alert("제안자 ID 정보가 없습니다.");
                rtn = false;
            }
            else if(WebUtil.isNull(chkPrpsInfo.prprDvsnOrgId)) {
                alert("제안자 소속 부서 정보가 없습니다.");
                rtn = false;
            }
            else if(WebUtil.isNull(chkPrpsInfo.prpsTypeCd)) {
                alert("제안 유형 정보가 없습니다.");
                rtn = false;
            }
            else if(WebUtil.isNull(chkPrpsInfo.workAreaCd)) {
                alert("장소 정보가 없습니다.");
                rtn = false;
            }
            // else if(WebUtil.isNull(chkPrpsInfo.detlPlac)) {
            //     alert("세부장소 정보가 없습니다.");
            //     rtn = false;
            // }
            else if(WebUtil.isNull(chkPrpsInfo.myImprYn)) {
                alert("본인개선 여부 정보가 없습니다.");
                rtn = false;
            }
            else if(WebUtil.isNull(chkPrpsInfo.safeGradCd)) {
                alert("안정등급 정보가 없습니다.");
                rtn = false;
            }

            return rtn;
        },
        clearImprData() {
            let $this = this;

            $this.prpsInfo.chrgOrgId    = '';
            $this.prpsInfo.chrgOrgNm    = '';
            $this.prpsInfo.chrgUserId   = '';
            $this.prpsInfo.chrgUserNm   = '';
            $this.prpsInfo.epctCplDt    = '';
            $this.prpsInfo.realCplDt    = '';
            $this.prpsInfo.imprPlan     = '';
            $this.prpsInfo.imprBefrCntn = '';
            $this.prpsInfo.imprAftrCntn = '';

            // $this.prpsCntnFileList      = [];
            $this.imprBefrFileList      = [];
            $this.imprAftrFileList      = [];
            // $this.atchFileList          = [];

        },
        setPrevSeq() {
            let $this = this;

            $this.prpsInfo.aprvSeq      = 0;
            $this.prpsInfo.altnSeq      = 0;
            $this.prpsInfo.prcsStatSeq  = 0;
            $this.prpsInfo.gradChngSeq  = 0;
        },
        resultSetFile(resultFile) {
            let $this = this;

            $.each(resultFile.filesList, function(index, item) {
                _.filter(resultFile.filesNo, function (fileNo) {
                    if(fileNo.fileNo == item.fileNo && fileNo.imgTypeCd == 'CNTN') {
                        $this.prpsCntnFileList.push({
                            fileNo      : fileNo.fileNo,
                            name        : item.logiFileNm,
                            objectURL   : item.fileRout + item.phgiFileNm,
                            type        : item.extNm
                        });
                    } else if(fileNo.fileNo == item.fileNo && fileNo.imgTypeCd == 'BEFR') {                        
                        $this.imprBefrFileList.push({
                            fileNo      : fileNo.fileNo,
                            name        : item.logiFileNm,
                            objectURL   : item.fileRout + item.phgiFileNm,
                            type        : item.extNm
                        });
                    } else if(fileNo.fileNo == item.fileNo && fileNo.imgTypeCd == 'AFTR') {
                        $this.imprAftrFileList.push({
                            fileNo      : fileNo.fileNo,
                            name        : item.logiFileNm,
                            objectURL   : item.fileRout + item.phgiFileNm,
                            type        : item.extNm
                        });
                    } else if(fileNo.fileNo == item.fileNo && fileNo.imgTypeCd == 'ATCH') {
                        $this.atchFileList.push({
                            fileNo      : fileNo.fileNo,
                            name        : item.logiFileNm,
                            objectURL   : item.fileRout + item.phgiFileNm,
                            type        : item.extNm
                        });
                    }
                });
            });
        },
        deleteFile() {
            let $this = this;

            $this.prpsInfo.delFileList = $this.delFileList;
            console.log('jcw deleteFile $this.delFileList :: ', $this.delFileList);
            console.log('jcw deleteFile $this.prpsInfo :: ', $this.prpsInfo);
            console.log('jcw deleteFile $this.prpsInfo.delFileList :: ', $this.prpsInfo.delFileList);
        },
        controlVisiblePanel() {
            let $this = this;
            switch( $this.prpsInfo.prpsPrcsStatCd )
            {
                case '010' : $this.prcsStat010();   break;  // 임시저장
                case '020' : $this.prcsStat020();   break;  // 접수등록
                case '030' : $this.prcsStat030();   break;  // 배정진행
                case '040' : $this.prcsStat040();   break;  // 배정완료
                case '050' : $this.prcsStat050();   break;  // 개선계획작성중
                case '060' : $this.prcsStat060();   break;  // 개선계획등록완료
                case '070' : $this.prcsStat070();   break;  // 개선완료등록
                case '080' : $this.prcsStat080();   break;  // 개선완료확인중
                case '090' : $this.prcsStat090();   break;  // 개선완료
                case '900' : $this.prcsStat900();   break;  // DROP
                default    : $this.prcsStatDef();   break;  // default
            }
        },
        prcsStatDef() {
            let $this = this;

            console.log('jcw default');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = false;
            this.panel.disable.prpsCntn = false;
            this.panel.disable.chrgInfo = true;
            if($this.prpsInfo.myImprYn == 'Y') {                
                this.panel.disable.imprBefr = false;
                this.panel.disable.imprAftr = false;

                this.panel.visible.chrgInfo = true;
                this.panel.visible.imprBefr = true;
                this.panel.visible.imprAftr = true;
            } else {
                this.panel.disable.imprBefr = true;
                this.panel.disable.imprAftr = true;

                this.panel.visible.chrgInfo = false;
                this.panel.visible.imprBefr = false;
                this.panel.visible.imprAftr = false;
            }
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = true;
            this.panel.visible.atchFile = true;
        },
        prcsStat010() {
            let $this = this;

            console.log('jcw 010');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = false;
            this.panel.disable.prpsCntn = false;
            this.panel.disable.chrgInfo = true;
            if($this.prpsInfo.myImprYn == 'Y') {                
                this.panel.disable.imprBefr = false;
                this.panel.disable.imprAftr = false;

                this.panel.visible.chrgInfo = true;
                this.panel.visible.imprBefr = true;
                this.panel.visible.imprAftr = true;
            } else {
                this.panel.disable.imprBefr = true;
                this.panel.disable.imprAftr = true;

                this.panel.visible.chrgInfo = false;
                this.panel.visible.imprBefr = false;
                this.panel.visible.imprAftr = false;
            }
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = true;
        },
        prcsStat020() {
            let $this = this;
            
            console.log('jcw 020');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = false;
            this.panel.disable.prpsCntn = false;
            this.panel.disable.chrgInfo = false;
            if($this.prpsInfo.myImprYn == 'Y') {                
                this.panel.disable.imprBefr = false;
                this.panel.disable.imprAftr = false;
                
                this.panel.visible.imprBefr = true;
                this.panel.visible.imprAftr = true;
            } else {
                this.panel.disable.imprBefr = true;
                this.panel.disable.imprAftr = true;

                this.panel.visible.imprBefr = false;
                this.panel.visible.imprAftr = false;
            }
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
        },
        prcsStat030() {
            console.log('jcw 030');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = false;
            this.panel.disable.imprBefr = true;
            this.panel.disable.imprAftr = true;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat040() {
            console.log('jcw 040');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = false;
            this.panel.disable.imprBefr = false;
            this.panel.disable.imprAftr = true;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat050() {
            console.log('jcw 050');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = true;
            this.panel.disable.imprBefr = false;
            this.panel.disable.imprAftr = true;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat060() {
            console.log('jcw 060');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = true;
            this.panel.disable.imprBefr = true;
            this.panel.disable.imprAftr = false;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat070() {
            console.log('jcw 070');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = true;
            this.panel.disable.imprBefr = true;
            this.panel.disable.imprAftr = false;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat080() {
            console.log('jcw 080');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = true;
            this.panel.disable.imprBefr = true;
            this.panel.disable.imprAftr = true;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat090() {
            console.log('jcw 090');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = true;
            this.panel.disable.imprBefr = true;
            this.panel.disable.imprAftr = true;
            this.panel.disable.atchFile = false;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        prcsStat900() {
            console.log('jcw 900');
            this.panel.disable.userInfo = true;
            this.panel.disable.prpsClas = true;
            this.panel.disable.prpsCntn = true;
            this.panel.disable.chrgInfo = true;
            this.panel.disable.imprBefr = true;
            this.panel.disable.imprAftr = true;
            this.panel.disable.atchFile = true;

            this.panel.visible.tmpSave  = false;
            this.panel.visible.chrgInfo = true;
            this.panel.visible.imprBefr = true;
            this.panel.visible.imprAftr = true;
        },
        clickMyImprYn() {
            let $this = this;
             
            if($this.prpsInfo.myImprYn == 'Y') {
                $this.prpsInfo.epctCplDt = $this.curDate;
                $this.prpsInfo.realCplDt = $this.curDate;
            } else {
                $this.prpsInfo.epctCplDt = '';
                $this.prpsInfo.realCplDt = '';
            }
            $this.controlVisiblePanel();
        },
        openPopup(div) {
            let $this = this;
            if ( div === 'aprvHist' ) {
                $this.$refs.aprvHist.setParam($this.params.prpsNo);
            } else if ( div === 'prcsHist' ) {
                $this.$refs.prcsHist.setParam($this.params.prpsNo);
            } else if ( div === 'grdeHist' ) {
                $this.$refs.grdeHist.setParam($this.params.prpsNo);
            } else if ( div === 'altnHist' ) {
                $this.$refs.altnHist.setParam($this.params.prpsNo);
            } else if ( div === 'altnTree' ) {                
            }

            $this.popup[div] = true;
        },
        closePopup(div) {
            this.popup[div] = false;
        }
    },
    watch: {
        // 'params.prpsNo'(nv, ov) {
        //     console.log(nv, ov);
        // },
        // 'prpsInfo.prprMailAddr'(nv, ov) {
        //     console.log(nv, ov);
        // },
        // 'prpsInfo.prpsClas.myImprYn'(nv, ov) {
        //     console.log(nv, ov);
        // }
        'prpsCntnFileList'(nv, ov) {
            console.log('jcw :: nv = ', nv, ' ov = ', ov);
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
