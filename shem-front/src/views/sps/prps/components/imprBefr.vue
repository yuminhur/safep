<template>
    <div class="left_wrap">
        <div class="left">
            <span class="dot_text">개선 전</span>
            <Textarea v-model="prpsInfo.imprBefrCntn"></Textarea>
        </div>
        <div class="right2">
            <span class="dot_text">개선 전 사진</span>
            <FileUpload @select="getFiles" v-model="imprBefrFileList"></FileUpload>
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
        prpsInfo: Object
      , imprBefrFileList : Object  
  }
  , emits: [
        'update:prpsInfo'
      , 'update:imprBefrFileList']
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