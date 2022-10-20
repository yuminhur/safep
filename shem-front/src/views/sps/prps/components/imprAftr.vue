<template>
    <div class="right_wrap">
        <h1>개선 후 imprAftr</h1>
        <div class="left">
            <span class="dot_text">개선 후</span>
            <Textarea   :disabled="disableYn" v-model="prpsInfo.imprAftrCntn"></Textarea>
        </div>
        <div class="right2">
            <span class="dot_text">개선 후 사진</span>
            <FileUpload :disabled="disableYn" @select="getFiles" v-model:tmpFiles="imprAftrFileList" accept="video/*,image/*"></FileUpload >
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import Textarea    from 'primevue/textarea'
import FileUpload  from '@/components/upload/FileUpload.vue'

export default {
    mixins: [baseMixins]
  , components: 
        {  Textarea
         , FileUpload
         }
  , props : {
        prpsInfo: Object
      , imprAftrFileList : Object
      , disableYn: Boolean
  }
  , emits: [
        'update:prpsInfo'
      , 'update:imprAftrFileList', 'imprAftrFileList']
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
            files.forEach(item => item['imgTypeCd'] = "aftr");
            $this.$emit('update:imprAftrFileList', files);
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
.right_wrap{width:50%; float: right;}
span{float: left;}
.left{width:98%;}
.right2{width:98%;}
Textarea{resize:none; height:150px;}
</style>