<template>
    <div v-show="visibleYn" class="left_wrap">
        <!--<h1>개선 전 imprBefr</h1>-->
        <div class="left">
            <span class="dot_text">개선 전</span>
            <br>
            <Textarea   :disabled="disableYn" v-model="imprBefrCntn"></Textarea>
        </div>
        <div class="right2">
            <span class="dot_text">개선 전 사진</span>
            <br>
            <br>
            <br>
            <br>
            <br>
            <br>
            <br>
            <br>
            <br>
            <FileUpload 
                :disabled="disableYn" 
                @select="getFiles" 
                v-model:tmpFiles="imprBefrFileList"
                @remove="getRemoveFiles"
                :maxFileSize="1000000" 
                :fileLimit="10"
                accept="video/*,image/*">
            </FileUpload >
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
        imprBefrCntn: Object,
        imprBefrFileList : Object,
        delFileList: Object,
        disableYn: Boolean,
        visibleYn: Boolean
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
            $this.$emit('update:imprBefrFileList',files);
        },
        getRemoveFiles(files) {
            let $this = this;
            console.log('jcw remove imprBefr', files);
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
.left_wrap{width:50%;float: left;}
span{float: left;}
.left{width:98%;}
.right2{width:98%;}
Textarea{resize:none; height:150px;}
</style>