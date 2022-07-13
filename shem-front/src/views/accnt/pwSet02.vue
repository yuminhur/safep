<template>
    <div class="subPageContainer paddingTop35">
        <div class="list paddingBottom0">
            <ul>
                <div class="headType4">
                    <h1>비밀번호 설정</h1>
                    <p>새로운 비밀번호를 설정하세요</p>
                </div>
            </ul>
        </div>

        <SetPswd ref="setPswd"></SetPswd>

        <div class="list">
            <ul>
                <div class="buttonContainer marginTop35">
                    <div class="buttonType1" @click="chngPswd">확인</div>
                </div>
            </ul>
        </div>
    </div>
</template>

<script>

import router from '@/router'
import baseMixins from '@/views/common/mixins/baseMixins.vue'

import SetPswd from '@/views/accnt/component/setPswd.vue'

export default {
    mixins: [baseMixins],
    components: {
        SetPswd
    },
    data: function() {
		return {
            params: {
                guarPw: '',
            }
        }
    },
    methods: {
        init: function() {
            console.log('init');
        },
        chngPswd: function() {
            console.log('chngPswd');
            let $this = this;

            const params = _.cloneDeep($this.params);

            let valid = $this.$refs.setPswd.validation();
            if ( valid ) {

                const data = $this.$refs.setPswd.getPassword();
                $this.params.guarPw = data.guarPw;

                $this.doPost({
                    url: '/accnt/chngPswd.ab',
                    param: params,
                    success: function(response) {
                        $this.alert('비밀번호가 변경되었습니다.');
                        router.replace({name: 'home'});
                    },
                    error: function(msg) {
                        $this.alert(msg);
                    }
                });
            }            
        },
    },
    updated: function () {
    
    },
    computed: {
        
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

