<template>
    <CustomModal ref="baseModal" :is-open="isOpen" @close="closePopup">
        <div class="tit_c">대상 등록</div>
        <div class="tree_wrap">
            <Tree 
                selectionMode="checkbox"
                :value="orgList" 
                v-model:selectionKeys="selectedKeys"
                @nodeSelect="onNodeSelect"
                @nodeUnselect="onNodeUnselect">
            </Tree>
        </div>
        <a class="btn_next_sm" @click="selectOrg">선택</a>
    </CustomModal>
    
</template>

<script>

import baseMixins from '@/views/mixins/baseMixins.vue'
import CustomModal from '@/components/dialog/customModal.vue'
import Tree from 'primevue/tree'

import Trees from '@/utils/TreeNode.js'

export default {
    name: 'orgTree',
    mixins: [baseMixins],
    components: {
        CustomModal, Tree
    },
    data: function() {
		return {
            isOpen: false,
            orgList: [],
            selectedKeys: null
        }
    },
    methods: {
        init: function() {
            const $this = this;
            $this.initData();
            $this.searchOrgTree();
        },
        initData: function() {

        },
        openPopup: function() {
            this.isOpen = true;
        },
        closePopup: function() {
            this.isOpen = false;
        },
        searchOrgTree: function() {
            const $this = this;
            const params = {

            }
            $this.doPost("/ses/cmon/searchOrgTree.ss", params).then(function(response) {
                $this.setOrgList(response.data.rtnData);
            },
            function(error){
                console.log(error);
            });

        },
        setOrgList: function(rawDataList) {
            let $this = this;
            // console.log(rawDataList);

            let tree = new Trees("DKS", '동국제강');
            _.forEach(rawDataList, function(data) {
                tree.insert(data.upOrgId, data.orgId, data.orgNm);
            });
            $this.orgList = [tree.get()];
        },
        onNodeSelect: function(node) {
            console.log('onNodeSelect');
            console.log(node);
            console.log(this.selectedKeys);
        },
        onNodeUnselect: function(node) {
            console.log('onNodeUnselect');
            console.log(node);
            console.log(this.selectedKeys);
        },
        selectOrg: function() {
            this.$emit('selectOrg', this.selectedKeys);
            this.closePopup();
        }
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
