<template>
    <div class="tree_search_wrap">
        <span class="p-input-icon-right tree_search">
            <i class="pi pi-search" />
            <InputText type="text" v-model="searchKey" placeholder="검색어를 입력해주세요" @keyup="onKeyup"/>
        </span>
    </div>
        <Tree
        :selectionMode="selectionMode"
        :expandedKeys="expandedKeys"
        :value="orgList"
        @nodeSelect="onNodeSelect"
        @nodeUnselect="onNodeUnselect"
        v-model:selectionKeys="selectedKeys">
        </Tree>
</template>

<script>

import baseMixins from '@/views/mixins/baseMixins.vue'
import InputText from 'primevue/inputtext'

import Tree from 'primevue/tree'

export default {
    name: 'orgPersonTree',
    mixins: [baseMixins],
    emits: ['onNodeSelect', 'onNodeUnselect'],
    props: ['selectionMode'],
    components: {
         Tree, InputText
    },
    data: function() {
		return {
            rawDataList: [],
            searchKey: '',
            orgList: [],
            selectedKeys: null,
            expandedKeys: {}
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
            let $this = this;
            $this.selectedKeys = null ;
            $this.expandedKeys = {} ;
        },
        closePopup: function() {
            this.isOpen = false;
        },
        searchOrgTree: function() {
            const $this = this;
            const params = {
            }
            $this.doPost("/ses/cmon/searchOrgPersonTree.ss", params).then(function(response) {
                $this.rawDataList = response.data.rtnData;
                $this.setOrgList();
            },
            function(error){
                console.log(error);
            });

        },
        setOrgList: function() {
            let $this = this;

            let orgList = [];
            let idx_1 = -1;
            let idx_2 = -1;
            let idx_3 = -1;
            let idx_4 = -1;
            let idx_5 = -1;
            for ( let i = 0 ; i < $this.rawDataList.length ; i++ )
            {
                if ( $this.rawDataList[i].level === 1 ) {
                    orgList.push({
                        key      : $this.rawDataList[i].orgId,
                        label    : $this.rawDataList[i].orgNm,
                        div      : 'ORG',                        
                        icon     : 'pi pi-folder',
                        children : []
                    });

                    idx_1 = orgList.length - 1;
                }
                else 
                {
                    let orgInfo = {};
                    let orgChildInfo = {};

                    switch ( $this.rawDataList[i].level )
                    {
                        case 2: orgInfo = orgList[idx_1];   break;
                        case 3: orgInfo = orgList[idx_1].children[idx_2];   break;
                        case 4: orgInfo = orgList[idx_1].children[idx_2].children[idx_3];   break;
                        case 5: orgInfo = orgList[idx_1].children[idx_2].children[idx_3].children[idx_4];   break;
                    }

                    // 부서
                    if ( $this.rawDataList[i].orgId !== $this.rawDataList[i - 1].orgId )
                    {
                        orgInfo.children.push({
                            key      : $this.rawDataList[i].orgId,
                            label    : $this.rawDataList[i].orgNm,
                            div      : 'ORG',
                            icon     : 'pi pi-folder',
                            children : []
                        });
                    }

                    switch ( $this.rawDataList[i].level )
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
                    
                    // 사람
                    if ( !!$this.rawDataList[i].socialPerId ) {
                        orgChildInfo.children.push({
                            key      : $this.rawDataList[i].socialPerId,
                            label    : $this.rawDataList[i].displayName + ' ' + $this.rawDataList[i].pstnNm,
                            div      : 'EMP',
                            icon     : 'pi pi-user',
                        });
                    }
                }
            }

            $this.orgList = orgList;
        },
        onNodeSelect: function(node) {
            // console.log(node);
            // console.log(this.selectedKeys);
            this.$emit('onNodeSelect', node);
        },
        onNodeUnselect: function(node) {
            this.$emit('onNodeUnselect', node);
        },
        onKeyup: function() {

            let $this = this;
            $this.collapseAll();
            let findItemList = $this.setExpandKeys();
            _.forEach(findItemList, function(item) {
                $this.setSelectKeys($this.orgList, item.orgId);
            });
            console.log(this.selectedKeys);
            
        },
        setExpandKeys: function() {
            let $this = this;
            
            $this.onNodeSelect();
            let findItemList = [];
            if ( !!$this.searchKey.trim() && $this.searchKey.trim().length >= 2 ) {

                let levelOrg = [[],[],[],[],[]];
                findItemList = _.filter($this.rawDataList, function(org) { return org.orgNm.indexOf($this.searchKey) > -1; })
                _.forEach(findItemList, function(item) {
                    levelOrg[item.level -1].push(item);
                    $this.expandedKeys[item.orgId] = true;
                });

                _.forEach(levelOrg.reverse(), function(stepOrg) {
                    _.forEach(stepOrg, function(org) {
                        let upOrgInfo = _.find($this.rawDataList, function(data) { return data.orgId === org.upOrgId; });
                        if ( !!upOrgInfo ) {
                            levelOrg[5 - upOrgInfo.level].push(upOrgInfo);
                            $this.expandedKeys[upOrgInfo.orgId] = true;
                        }
                    });
                });
            }

            return findItemList;
        },
        setSelectKeys(orgList, orgId) {
            for ( let orgInfo of orgList )
            {
                if ( orgInfo.key === orgId ) {
                    this.selectedKeys = orgInfo;
                    return ;
                } else {
                    if ( !!orgInfo.children && orgInfo.children.length > 0 ) {
                        this.setSelectKeys(orgInfo.children, orgId);
                    }
                }
            }
        },
        expandAll() {
            for (let node of this.orgList) {
                this.expandNode(node);
            }
            this.expandedKeys = {...this.expandedKeys};
        },
        expandNode(node) {
            this.expandedKeys[node.key] = true;
            if (node.children && node.children.length) {
                for (let child of node.children) {
                    this.expandNode(child);
                }
            }
        },
        collapseAll() {
            this.expandedKeys = {};
        },
        extractKeys() {
            let $this = this;
            let extractKeys = [];
            _.forEach(this.selectedKeys, function(data, key) {
                if ( _.some($this.rawDataList, function(data) { return data.socialPerId === key; }) )
                {
                    extractKeys.push(key);
                }
            });
            console.log(extractKeys);
            return extractKeys;
        }
    },
    watch() {
        console.log(this.selectedKeys);
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
