<template>
    <div class="report_form">
        <div class="report_tit">
            <div class="dot_text">제목</div>
            <InputText  :disableYn="disableYn" placeholder="제목" v-model="prpsInfo.prpsTitl"/>
        </div>
        <div class="line"></div>
        <div class="left">
                <span class="dot_text tit_bottom">제안 내용</span>
            <div  style="clear:both;">
                <Textarea :disabled="disableYn" placeholder="신고 내용을 자세히 기재해 주세요." v-model="prpsInfo.prpsCntn" style="height:337px"></Textarea>
                <!--
                <Quill :disableYn="disableYn"
                   v-model:cntn="prpsInfo.prpsCntn"
                ></Quill>
                -->
            </div>
        </div>
        <div class="right">
            <div class="dot_text tit_bottom">사진</div>
            <FileUpload
                :multiple="true"
                v-model:disabled="disableYn"
                 v-model:tmpFiles="prpsCntnFileList"
                @select="getFiles"
                @remove="getRemoveFiles"
                :maxFileSize="100000000"
                :fileLimit="10"
                accept="image/*"></FileUpload >
        </div>
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import InputText        from 'primevue/inputtext' 
import Textarea         from 'primevue/textarea'
import FileUpload       from '@/components/upload/FileUpload.vue'
import Quill            from '@/components/editor/quill.vue'

export default {
    mixins: [baseMixins]
  , components: {
        InputText
      , Textarea 
      , FileUpload
      , Quill }
  , props : {
        prpsInfo: Object,
        prpsCntnFileList: Object,
        delFileList: Object,
        disableYn: Boolean,
        visibleYn: Boolean
        } 
  , emits: ['update:prpsCntnFileList', 'prpsCntnFileList']
  , data() {
		return {
            params: {
                prpsNo: ''
            }
        }
    },
    methods: {
        init() {
            
        },
        getFiles(files){
            let $this = this;

            $this.$emit('update:prpsCntnFileList',files);           
        },
        getRemoveFiles(files) {
            let $this = this;
            if(!!files.fileNo) {
                $this.delFileList.push(files.fileNo.toString());
            }            
        }
    },
    mounted() {
        this.init();
    }
}
</script>
<style scoped>
span{float: left;}
.left{width:49%;}
.right{width:49%;}
Textarea{resize:none; height:150px;}

</style>