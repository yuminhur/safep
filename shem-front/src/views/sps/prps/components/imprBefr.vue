<template>
    <div class="left_wrap">
        <div class="left">
            <span class="dot_text">개선 전</span>
            <Textarea v-model="prpsInfo.imprBefrCntn"></Textarea>
        </div>
        <div class="right2">
            <span class="dot_text">개선 전 사진</span>
            <Textarea  placeholder="담당 부서" v-model="imprBefrFileList"  rows="5" cols="30" />
        </div>
    </div>
</template>

<script>
import baseMixins from '@/views/mixins/baseMixins.vue'
import { WebUtil } from '@/utils/webUtil.js'
import Textarea    from 'primevue/textarea'

export default {
    mixins: [baseMixins]
  , components: {Textarea}
  , props : {
        prpsInfo: Object
      , imprBefrFileList : Object  
  }
  , emits: [
        'update:prpsInfo'
      , 'update:imprBefrFileList']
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
.left_wrap{width:50%;float: left;}
span{float: left;}
.left{width:98%;}
.right2{width:98%;}
Textarea{resize:none; height:150px;}
</style>