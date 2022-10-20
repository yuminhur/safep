<template>
    <h1>제안 내용 prpsCntn</h1>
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
        <FileUpload :disabled="disableYn" @select="getFiles" v-model:tmpFiles="prpsCntnFileList" accept="video/*,image/*"></FileUpload >
    </div>
</template>

<script>
import baseMixins  from '@/views/mixins/baseMixins.vue'
import InputText   from 'primevue/inputtext' 
import Textarea    from 'primevue/textarea'
import FileUpload from  '@/components/upload/FileUpload.vue'

export default {
    mixins: [baseMixins]
  , components: {
        InputText
      , Textarea 
      , FileUpload }
  , props : {
        prpsInfo: Object
      , prpsCntnFileList: Object 
      , disableYn: Boolean } 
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
            files.forEach(item => item['imgTypeCd'] = "prps");
            $this.$emit('update:prpsCntnFileList',files);           
        }
    },
    watch: {
    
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