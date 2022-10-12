<template>
        <div>
            <div>
                <span class="dot_text">제목</span>
                <InputText placeholder="담당 부서" v-model="prpsInfo.prpsTitl"/>
            </div>
            <div class="left">
                <span class="dot_text">내용</span>
                <Textarea v-model="prpsInfo.prpsCntn"></Textarea>
            </div>
            <div class="right">
                <span class="dot_text">사진</span>
                <Textarea  placeholder="담당 부서" v-model="prpsInfo.prpsCntn"  rows="5" cols="30" />
            </div>
        </div>
</template>

<script>
import baseMixins  from '@/views/mixins/baseMixins.vue'
import InputText   from 'primevue/inputtext' 
import Textarea    from 'primevue/textarea'

export default {
    mixins: [baseMixins]
  , components: {InputText
                ,Textarea  }
  , props : {
    prpsInfo: Object
  } 
  , emits: ['update:prpsInfo']
  , data: function() {
		return {
            params: {
                prpsNo: ''
            }
        }
    },
    methods: {
        init: function() {

        }
    },
    watch: {
    
    },
    mounted: function() {
        
    }   
}
</script>
<style scoped>
span{float: left;}
.left{width:49%;}
.right{width:49%;}
Textarea{resize:none; height:150px;}
</style>