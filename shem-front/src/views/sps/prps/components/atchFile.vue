<template>
    <div v-show="true">
        <!--<h1>첨부파일 atchFile</h1>-->
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <br>
        <span class="dot_text">첨부파일</span>
        <FileUpload 
            @select="getFiles" 
            v-model:tmpFiles="atchFileList" 
            @remove="getRemoveFiles"
            :maxFileSize="1000000" 
            :fileLimit="10">
        </FileUpload >
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import FileUpload from  '@/components/upload/FileUpload.vue'

export default {
    mixins: [baseMixins],
    props : {
        disableYn: Boolean,
        visibleYn: Boolean
    },
    components:{
        FileUpload
    },
    props : {
        atchFileList:Object,
        delFileList:Object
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
        getRemoveFiles(files) {
            let $this = this;
            console.log('jcw remove atchFile', files);
            if(!!files.fileNo) {
                $this.delFileList.push(files.fileNo);
            }            
        }
    },
    watch: {
    
    },
    mounted: function() {

    }   
}
</script>
