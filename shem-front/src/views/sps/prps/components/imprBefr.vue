<template>
    <div class="left_wrap">
        <h1>개선 전 imprBefr</h1>
        <div class="left">
            <span class="dot_text">개선 전</span>
            <Textarea   :disabled="disableYn" v-model="imprBefrCntn"></Textarea>
        </div>
        <div class="right2">
            <span class="dot_text">개선 전 사진</span>
            <FileUpload :disabled="disableYn" @select="getFiles" v-model:tmpFiles="imprBefrFileList" accept="video/*,image/*"></FileUpload >
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import Textarea    from 'primevue/textarea'
import FileUpload  from '@/components/upload/FileUpload.vue'

export default {
    mixins    : [baseMixins]
  , components: 
        {  Textarea
         , FileUpload
        }
  , props     : {
        imprBefrCntn: Object
      , imprBefrFileList : Object  
      , disableYn: Boolean
  }
  , emits: [
        'imprBefrCntn'
      , 'imprBefrFileList'
      , 'update:imprBefrCntn'
      , 'update:imprBefrFileList', 'imprBefrFileList']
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
            files.forEach(item => item['imgTypeCd'] = "befr");
            $this.$emit('update:imprBefrFileList',files);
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
.left_wrap{width:50%;float: left;}
span{float: left;}
.left{width:98%;}
.right2{width:98%;}
Textarea{resize:none; height:150px;}
</style>