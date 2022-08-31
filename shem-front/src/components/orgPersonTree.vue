<template>
<div class="tree_wrap left">
    <div class="tree_h">
        <Tree 
            selectionMode="single"
            :value="orgList" 
            @nodeSelect="onNodeSelect"
            @nodeUnselect="onNodeUnselect"
            v-model:selectionKeys="selectedKeys"
            >
        </Tree>
        <a class="btn_next_sm">선택</a>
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
            $this.doPost("/ses/cmon/searchOrgPersonTree.ss", params).then(function(response) {
                $this.setOrgList(response.data.rtnData);
            },
            function(error){
                console.log(error);
            });

        },
        setOrgList: function(rawDataList) {
            let $this = this;

            let orgList = [];
            let idx_1 = -1;
            let idx_2 = -1;
            let idx_3 = -1;
            let idx_4 = -1;
            let idx_5 = -1;
            for ( let i = 0 ; i < rawDataList.length ; i++ )
            {
                if ( rawDataList[i].level === 1 ) {
                    orgList.push({
                        key      : rawDataList[i].orgId,
                        label    : rawDataList[i].orgNm,
                        children : []
                    });

                    idx_1 = orgList.length - 1;
                }
                else 
                {
                    let orgInfo = {};
                    let orgChildInfo = {};

                    switch ( rawDataList[i].level )
                    {
                        case 2: orgInfo = orgList[idx_1];   break;
                        case 3: orgInfo = orgList[idx_1].children[idx_2];   break;
                        case 4: orgInfo = orgList[idx_1].children[idx_2].children[idx_3];   break;
                        case 5: orgInfo = orgList[idx_1].children[idx_2].children[idx_3].children[idx_4];   break;
                    }

                    // 부서
                    if ( rawDataList[i].orgId !== rawDataList[i - 1].orgId )
                    {
                        orgInfo.children.push({
                            key      : rawDataList[i].orgId,
                            label    : rawDataList[i].orgNm,
                            children : []
                        });

                        switch ( rawDataList[i].level )
                        {
                            case 2: 
                                idx_2 = orgInfo.children.length - 1;
                                orgChildInfo = orgInfo.children[idx_2];
                                break;
                            case 3: 
                                idx_3 = orgInfo.children.length - 1;
                                orgChildInfo = orgInfo.children[idx_3];
                                break;
                            case 4: 
                                idx_4 = orgInfo.children.length - 1;
                                orgChildInfo = orgInfo.children[idx_4];
                                break;
                            case 5: 
                                idx_5 = orgInfo.children.length - 1;
                                orgChildInfo = orgInfo.children[idx_5];
                                break;
                        }
                    }

                    // 사람
                    orgChildInfo.children.push({
                        key      : rawDataList[i].socialPerId,
                        label    : rawDataList[i].displayName
                    });
                }

                // else if ( rawDataList[i].level === 2 ) {

                //     // 부서
                //     if ( rawDataList[i].orgId !== rawDataList[i - 1].orgId )
                //     {
                //         orgList[idx_1].children.push({
                //             key      : rawDataList[i].orgId,
                //             label    : rawDataList[i].orgNm,
                //             children : []
                //         });

                //         idx_2 = orgList[idx_1].children.length - 1;
                //     }

                //     // 사람
                //     orgList[idx_1].children[idx_2].children.push({
                //         key      : rawDataList[i].socialPerId,
                //         label    : rawDataList[i].displayName
                //     });
                    
                // }
                // else if ( rawDataList[i].level === 3 )
                // {
                //     // 부서
                //     if ( rawDataList[i].orgId !== rawDataList[i - 1].orgId )
                //     {
                //         orgList[idx_1].children[idx_2].children.push({
                //             key      : rawDataList[i].orgId,
                //             label    : rawDataList[i].orgNm,
                //             children : []
                //         });

                //         idx_3 = orgList[idx_1].children[idx_2].children.length - 1;
                //     }

                //     // 사람
                //     orgList[idx_1].children[idx_2].children[idx_3].children.push({
                //         key      : rawDataList[i].socialPerId,
                //         label    : rawDataList[i].displayName
                //     });
                // }
                // else if ( rawDataList[i].level === 4 )
                // {
                //     // 부서
                //     if ( rawDataList[i].orgId !== rawDataList[i - 1].orgId )
                //     {
                //         orgList[idx_1].children[idx_2].children[idx_3].children.push({
                //             key      : rawDataList[i].orgId,
                //             label    : rawDataList[i].orgNm,
                //             children : []
                //         });

                //         idx_4 = orgList[idx_1].children[idx_2].children[idx_3].children.length - 1;
                //     }

                //     // 사람
                //     orgList[idx_1].children[idx_2].children[idx_3].children[idx_4].children.push({
                //         key      : rawDataList[i].socialPerId,
                //         label    : rawDataList[i].displayName
                //     });
                // }
                // else if ( rawDataList[i].level === 5 )
                // {
                //     // 부서
                //     if ( rawDataList[i].orgId !== rawDataList[i - 1].orgId )
                //     {
                //         orgList[idx_1].children[idx_2].children[idx_3].children[idx_4].children.push({
                //             key      : rawDataList[i].orgId,
                //             label    : rawDataList[i].orgNm,
                //             children : []
                //         });

                //         idx_5 = orgList[idx_1].children[idx_2].children[idx_3].children[idx_4].children.length - 1;
                //     }

                //     // 사람
                //     orgList[idx_1].children[idx_2].children[idx_3].children[idx_4].children[idx_5].children.push({
                //         key      : rawDataList[i].socialPerId,
                //         label    : rawDataList[i].displayName
                //     });
                // }
            }

            $this.orgList = orgList;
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
