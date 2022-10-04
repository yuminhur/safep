<template>
    <FileUpload
     name="demo[]" 
     url="./upload" 
     accept="image/*"
     :multiple="true"  
     :fileLimit="10"  
     :customUpload="true" 
     @uploader="myUploader">
        <template #content>
            <p>Additional content.</p>
        </template>
        <template #empty>
            <p>Drag and drop files to here to upload.</p>
        </template>
    </FileUpload>
</template>
<script>
import FileUpload from 'primevue/fileupload';
import baseMixins from '@/views/mixins/baseMixins.vue'
import {SessionUtil}  from '@/utils/sessionUtil.js'
import {WebUtil}  from '@/utils/webUtil.js'


export default {
    mixins : [baseMixins],
    components: {
        FileUpload 
    },
    data(){
        return{
            params:{
                orgId : ''
              , userId: ''

            }
        }
    },
    methods: {
        init(){
            let $this = this;
            $this.initData();
        },
        initData(){
            let $this = this;
            let userInfo = SessionUtil.getUserInfo();
            if (WebUtil.isNotNull(userInfo))
            {    
                $this.params.orgId  = userInfo.orgId;
                $this.params.userId = userInfo.userId;
            }
        }
      , myUploader(event){
            let $this = this;
            const formData = new FormData();

            for(let i = 0; i < event.files.length; i++){
            formData.append("files", event.files[i]);
        }
            formData.append("params", new Blob([JSON.stringify($this.params)] , {type: "application/json"}));
            this.doPostForm("/sys/cmon/sample/saveData.sm", formData).then(function(response){
                if(response.data.rtnCd == "00"){
                    $this.alert("저장 완료");
                }else{
                    this.alert(response.data.rtnMsg);
                }
            });
        }
    },
    mounted(){
        let $this = this;
        $this.init();
    }
}
</script>