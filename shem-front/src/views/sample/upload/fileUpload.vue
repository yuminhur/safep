<template>
    <FileUpload
     accept="video/*,image/*"
     :multiple="true"  
     :fileLimit="5"  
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
        ,imageSizeChange( image ) {
            let $this = this;
            let canvas = document.createElement("canvas"),
                max_size = 1280,
                // 최대 기준을 1280으로 잡음.
                width = image.width,
                height = image.height;
            if (width > height) {
            // 가로가 길 경우
            if (width > max_size) {
                height *= max_size / width;
                width = max_size;
            }
            } else {
            // 세로가 길 경우
            if (height > max_size) {
                width *= max_size / height;
                height = max_size;
            }
            }
            canvas.width = width;
            canvas.height = height;
            canvas.getContext("2d").drawImage(image, 0, 0, width, height);
            this.imgUrl = canvas.toDataURL("image/jpeg", 0.5);
        }
        , async resizing (_file){
            let $this = this;
            let file = _file;
            let reader  = new FileReader();
            reader.addEventListener("load", function ( e ) {

            const image = new Image();
            image.src = e.target.result;
            image.onload = imageEvent => {
            // 이미지가 로드가 되면! 리사이즈 함수가 실행되도록 합니다.
                    $this.imageSizeChange(image);
                };
            }, false);
            if (file) {
                reader.readAsDataURL(file);
            }
            return file;
        }
      , async myUploader(event){
            let $this = this;
            const formData = new FormData();
            for(let i = 0; i < event.files.length; i++){
            console.log(event.files[i]);
                formData.append("files", $this.resizing(event.files[i]));
                console.log(formData.get("files").size);
            }
            return false;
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