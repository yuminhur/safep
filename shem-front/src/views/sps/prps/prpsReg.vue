<template>
    <div>
        <div>
            <!-- 사용자정보 -->
            <UserInfo></UserInfo>
        </div>
        <div>
            <!-- 제안장소 및 안전등급 -->
            <PrpsClas></PrpsClas>
        </div>
        <div>
            <!-- 제목 및 내용 -->
            <PrpsCntn></PrpsCntn>
        </div>
        <div>
            <!-- 담당자 및 날짜정보 -->
            <ChrgInfo></ChrgInfo>
        </div>
        <div>
            <!-- 개선전 -->
            <ChngBefr></ChngBefr>
        </div>
        <div>
            <!-- 개선후 -->
            <ChngAftr></ChngAftr>
        </div>
        <div>
            <!-- 첨부파일 -->
            <AtchFile></AtchFile>
        </div>
        <div>
            <!-- 승인이력[팝업] -->
            <AprvHist></AprvHist>
        </div>
        <div>
            <!-- 진행상태이력[팝업] -->
            <PrcsHist></PrcsHist>
        </div>
        <div>
            <!-- 안전등급이력[팝업] -->
            <GrdeHist></GrdeHist>
        </div>
        <div>
            <!-- 담당자배정이력[팝업] -->
            <ChrgHist></ChrgHist>
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'

import UserInfo from '@/views/sps/prps/components/userInfo.vue'    // 사용자 정보
import PrpsClas from '@/views/sps/prps/components/prpsClas.vue'    // 제안장소 및 안전등급
import PrpsCntn from '@/views/sps/prps/components/prpsCntn.vue'    // 제목 및 내용
import ChrgInfo from '@/views/sps/prps/components/chrgInfo.vue'    // 담당자 및 날짜정보
import ChngBefr from '@/views/sps/prps/components/chngBefr.vue'    // 개선전
import ChngAftr from '@/views/sps/prps/components/chngAftr.vue'    // 개선후
import AtchFile from '@/views/sps/prps/components/atchFile.vue'    // 첨부파일
import AprvHist from '@/views/sps/prps/components/aprvHist.vue'    // 승인이력[팝업]
import PrcsHist from '@/views/sps/prps/components/prcsHist.vue'    // 진행상태이력[팝업]
import GrdeHist from '@/views/sps/prps/components/grdeHist.vue'    // 안전등급이력[팝업]
import ChrgHist from '@/views/sps/prps/components/altnHist.vue'    // 담당자배정이력[팝업]

export default {
    mixins: [baseMixins],
    components: [
        UserInfo, PrpsClas, PrpsCntn, ChrgInfo, ChngBefr, ChngAftr, AtchFile, AprvHist, PrcsHist, GrdeHist, ChrgHist
    ],
    data: function() {
		return {
            
        }
    },
    methods: {
        init: function() {

        }
    },
    updated: function () {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
