<template>
    <div>
        <span class="dot_text">제목</span>
        <InputText  :disabled="disableYn" placeholder="제목" v-model="prpsInfo.prpsTitl"/>
    </div>
    <div class="left">
        <span class="dot_text">제안 내용</span>
        <Textarea   :disabled="disableYn" placeholder="제안 내용" v-model="prpsInfo.prpsCntn"></Textarea>
    </div>
    <div class="right">
        <span class="dot_text">사진</span>
        <br>
        <FileUpload 
            :multiple="true"
            :disabled="disableYn"  
            v-model:tmpFiles="prpsCntnFileList"
            @select="getFiles" 
            @remove="getRemoveFiles"
            :maxFileSize="1000000" 
            :fileLimit="10"
            accept="video/*,image/*">
        </FileUpload >
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import InputText        from 'primevue/inputtext' 
import Textarea         from 'primevue/textarea'
import FileUpload       from '@/components/upload/FileUpload.vue'

export default {
    mixins: [baseMixins]
  , components: {
        InputText
      , Textarea 
      , FileUpload }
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
            console.log('jcw remove prpsCntn', files);
            if(!!files.fileNo) {
                $this.delFileList.push(files.fileNo);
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