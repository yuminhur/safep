<template>
    <div class="splash">
        이미지 영역
    </div>
    <div>
        <router-link to="/prntTelCert" class="goSignUp">가입하기</router-link>
    </div>
</template>
<script>

import baseMixins from '@/views/common/mixins/baseMixins'

export default {
    mixins: [baseMixins],
    data: function() {
		return {
            params: {
                
            }
        }
    },
    methods: {
        init: function() {
            
        },
    },
    updated: function () {
    
    },
    computed: {
        isApp: function() {
            return false;
        }
    },
    watch: {
        
    },
    mounted: function() {
        let $this = this;
        $this.setMainMenu();
        $this.hideChildren();
        $this.init();
    }   
}
</script>

<style>
.splash {
    display: inline-block;
    height: 400px;
}

.goSignUp {
    display: inline-block;
    font-size: 20px;
    text-align: center;
}
</style>