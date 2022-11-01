<template>
    <div v-show="visibleYn"  class="left_wrap report_form">
        <!--<h1>개선 후 imprAftr</h1>-->
        <div class="left">
            <span class="dot_text">개선 후</span>
            <br>
            <Quill :disableYn="false"
                   v-model:cntn="prpsInfo.imprAftrCntn"
            ></Quill>
            <!-- <Textarea   :disabled="disableYn" v-model="prpsInfo.imprAftrCntn"></Textarea> -->
        </div>
        <div class="right">
            <div class="dot_text">개선 전 사진</div>
            <FileUpload 
                :multiple="true"
                v-model:disabled="disableYn"
                v-model:tmpFiles="imprAftrFileList"
                @select="getFiles" 
                @remove="getRemoveFiles"
                :maxFileSize="1000000" 
                :fileLimit="10"
                accept="image/*">
            </FileUpload >
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import Textarea    from 'primevue/textarea'
import FileUpload  from '@/components/upload/FileUpload.vue'
import Quill       from '@/components/editor/quill.vue'

export default {
    mixins: [baseMixins]
  , components: 
        {  Textarea
         , FileUpload
         , Quill
         }
  , props : {
        prpsInfo: Object,
        imprAftrFileList : Object,
        delFileList: Object,
        disableYn: Boolean,
        visibleYn: Boolean
  }
  , emits: [
        'update:prpsInfo'
      , 'update:imprAftrFileList', 'imprAftrFileList', 'imprAftrCntn']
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
            $this.$emit('update:imprAftrFileList', files);
        },
        getRemoveFiles(files) {
            let $this = this;
            console.log('jcw remove imprAftr', files);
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