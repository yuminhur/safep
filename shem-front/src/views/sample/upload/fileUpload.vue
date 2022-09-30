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

export default {
    mixins : [baseMixins],
    components: {
        FileUpload 
    },
    data(){
        return{
        }
    },
    methods: {
        init(){

        },
        myUploader(event){
            let $this = this;
            const formData = new FormData();

            for(let i = 0; i < event.files.length; i++){
            formData.append("files", event.files[i]);
            
            console.log(formData);
        }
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