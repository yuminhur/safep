<template>
    <div>
        <!--<h1>첨부파일 atchFile</h1>-->
        <span class="dot_text">첨부파일</span>
        <FileUpload @select="getFiles"  v-model:tmpFiles="atchFileList" ></FileUpload >
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import FileUpload from  '@/components/upload/FileUpload.vue'

export default {
    mixins: [baseMixins],
    props : {
        disableYn: Boolean
    },
    components:{
        FileUpload
    },
    props : {
        atchFileList:Object
    },
    emits:[
        'atchFileList'
      , 'update:atchFileList'
    ],
    data: function() {
		return {
            params: {
                prpsNo: ''
            }
        }
    },
    methods: {
        init: function() {

        },
        getFiles(files){
                let $this = this;
                $this.$emit('update:atchFileList',files);           
        },
    },
    watch: {
    
    },
    mounted: function() {

    }   
}
</script>
