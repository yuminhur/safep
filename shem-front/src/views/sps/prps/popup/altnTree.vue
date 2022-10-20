<template>
    <div class="popup_wrap">
        <div class="popup_box_lg center">
            <a class="popup_close" v-on:click="closePopup"><i class="pi pi-times" style="font-size:24px;"></i></a>            
            <Button class="authority_btn p-button-sm" @click="closeCfrm()"    label="확인"/>
            <div class="group_tree" >
                <OrgPersonTree
                    selection-mode="single"
                    @onNodeSelect="onNodeSelect"
                    :set-init-data="true"
                >
                </OrgPersonTree>
            </div>
        </div>        
    </div>
</template>

<script>
import baseMixins       from '@/views/mixins/baseMixins.vue'
import { WebUtil }      from '@/utils/webUtil.js'
import OrgPersonTree    from '@/components/orgPersonTree.vue'
import Button           from 'primevue/button'

export default {
    mixins: [baseMixins],
    components: {OrgPersonTree, Button},
    props: {
        prpsInfo: Object
    },
    data: function() {
		return {
            params : {
                div         : '',
                chrgOrgId   : '',
                chrgOrgNm   : '',
                chrgUserId  : '',
                chrgUserNm  : '',
            }
        }
    },
    methods: {
        init: function() {

        },        
        onNodeSelect: function(node) {
            let $this = this;

            $this.params.chrgOrgId  = '';
            $this.params.chrgOrgNm  = '';
            $this.params.chrgUserNm = '';
            $this.params.chrgUserId = '';

            if ( node.div === 'ORG' ) {
                $this.params.chrgOrgId  = node.key;
                $this.params.chrgOrgNm  = node.label;
            } else if ( node.div === 'EMP' ) {
                $this.params.chrgUserId = node.key;
                $this.params.chrgUserNm = node.label;
                $this.params.chrgOrgId  = node.orgId;
                $this.params.chrgOrgNm  = node.orgNm;
            }
        },
        closeCfrm() {
            let $this = this;

            $this.prpsInfo.chrgUserId   = $this.params.chrgUserId;
            $this.prpsInfo.chrgUserNm   = $this.params.chrgUserNm;
            $this.prpsInfo.chrgOrgId    = $this.params.chrgOrgId;
            $this.prpsInfo.chrgOrgNm    = $this.params.chrgOrgNm;

            $this.$parent.closePopup('altnTree');
        },
        closePopup() {
            this.$parent.closePopup('altnTree');
        }
    },
    mounted: function() {
        
    }   
}
</script>
