<template>
    <div class="w1200 cont_s center">
        <div>ESG 관리지표</div>
    </div>
</template>

<script>
import { ComUtil } from '@/utils/commonUtil.js'
import { SessionUtil } from '@/utils/sessionUtil.js'
import baseMixins from '@/views/mixins/baseMixins.vue'
import router from '@/router'
import Button from 'primevue/button'

export default {
    mixins: [baseMixins],
    props: ['userId'],
    components: {
        Button
    },
    data: function() {
		return {
            params: {
                userId: '',
                linkYn: 'N'
            }
        }
    },
    methods: {
        init: function() {
            let $this = this;

            $this.params.userId = $this.$route.params.userId;
            if ( $this.WebUtil.isNotNull($this.params.userId) )
            {
                $this.params.linkYn = "Y";

                const params = _.cloneDeep($this.params);
                console.log(params);
                ComUtil.login(params);
                router.replace({name: 'esg/home'});
            }
        },
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
