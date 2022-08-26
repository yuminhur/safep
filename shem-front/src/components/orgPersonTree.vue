<template>
<div class="tree_wrap left" style="height:900px; width:450px; ">
    <div class="tree_h" style="height:900px; width:450px;  text-align: center ">
        <Tree 
            selectionMode="single"
            :value="orgList" 
            @nodeSelect="onNodeSelect"
            @nodeUnselect="onNodeUnselect"
            v-model:selectionKeys="selectedKeys"
            >
        </Tree>
        <a class="btn_next_sm" style="position:fixed; bottom:50px;;" >선택</a>
    </div>
</div>
</template>

<script>

import baseMixins from '@/views/mixins/baseMixins.vue'
import Tree from 'primevue/tree'
import Trees from '@/utils/TreeNode.js'

export default {
    name: 'orgPersonTree',
    mixins: [baseMixins],
    components: {
         Tree
    },
    data: function() {
		return {
            orgList: [],
            selectedKeys: null        
        }
    },
    methods: {
        init: function() {
            const $this = this;
            this.isOpen = true;
            $this.initData();
            $this.searchOrgTree();
        },
        initData: function() {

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

            _.forEach(rawDataList, function(data) 
            {
                tree.insert(data.upOrgId, data.orgId, data.orgNm);
                
             });
            $this.orgList = [tree.get()]; 
        },
        onNodeSelect: function(node) {
            console.log('onNodeSelect');
            this.selectOrg(node);
        },
        onNodeUnselect: function(node) {
            console.log('onNodeUnselect');
            console.log(node);
        },
        selectOrg: function(node) {
            //console.log(node.key);
            this.$emit("selectOrg", node);
        },
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
