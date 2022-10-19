<template>
        <div>
            <div>
                <span class="dot_text">제목</span>
                <InputText placeholder="제목"    v-model="prpsInfo.prpsTitl"/>
            </div>
            <div class="left">
                <span class="dot_text">제안 내용</span>
                <Textarea placeholder="제안 내용" v-model="prpsInfo.prpsCntn"></Textarea>
            </div>
            <div class="right">
                <span class="dot_text">사진</span>
                <FileUpload @select="getFiles"  v-model:tmpFiles="prpsCntnFileList"  accept="video/*,image/*"></FileUpload >
            </div>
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
      , prpsCntnFileList: Object } 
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