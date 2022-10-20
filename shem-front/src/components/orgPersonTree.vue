<template>
    <div class="tree_search_wrap">
        <span class="p-input-icon-right tree_search">
            <i style="cursor:pointer" class="pi pi-search" v-on:click="onKeyup"/>
            <InputText type="text" v-model="searchKey" placeholder="검색어를 입력해주세요" @keyup.enter="onKeyup"/>
        </span>
    </div>
        <Tree
            :selectionMode="selectionMode"
            :expandedKeys="expandedKeys"
            :value="orgList"
            @nodeSelect="onNodeSelect"
            @nodeUnselect="onNodeUnselect"
            v-model:selectionKeys="selectedKeys"
            >
        </Tree>
</template>

<script>

import { SessionUtil } from '@/utils/sessionUtil.js'

import baseMixins from '@/views/mixins/baseMixins.vue'
import InputText from 'primevue/inputtext'


import Tree from 'primevue/tree'

export default {
    name: 'orgPersonTree',
    mixins: [baseMixins],
    emits: ['onNodeSelect', 'onNodeUnselect'],
    props: {
        'selectionMode': {
            type: String,
            default: 'single',
            required: true
        },
        'setInitData': {
            type: Boolean,
            default: false
        }
    },
    components: {
         Tree, InputText
    },
    data: function() {
		return {
            rawDataList: [],
            searchKey: '',
            orgList: [],
            selectedKeys: {},
            expandedKeys: {},
            loading: false,
        }
    },
    methods: {
        init: function() {
            const $this = this;
            $this.initData();
            $this.searchOrgTree();
        },
        initData: function() {
            let $this = this;
            $this.isOpen  = true;
            $this.loading = true;

            $this.selectedKeys = {};
            $this.expandedKeys = {};
        },
        closePopup: function() {
            this.isOpen = false;
        },
        async searchOrgTree() {
            const $this = this;
            const params = {

            }
            await $this.doPost("/ses/cmon/searchOrgPersonTree.sm", params).then(function(response) {
                $this.rawDataList = response.data.rtnData;
                $this.setOrgList();
            },
            function(error){
                console.log(error);
            });

            $this.selectedIntEmp();
        },
        selectedIntEmp: function() {
            let $this = this;

            if ( $this.setInitData ) {
                if ( SessionUtil.getUserInfo().cheifYn === 'Y' ) {
                    $this.setExpandKeys(SessionUtil.getUserInfo().orgId, 'ORG');
                    $this.setSelectKeys($this.orgList, SessionUtil.getUserInfo().orgId);
                } else {
                    $this.setExpandKeys(SessionUtil.getUserInfo().orgId, 'ORG');
                    $this.setSelectKeys($this.orgList, SessionUtil.getUserInfo().userId);
                }
            }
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
                            orgId    : $this.rawDataList[i].orgId,
                            orgNm    : $this.rawDataList[i].orgNm,
                        });
                    }
                }
            }

            $this.orgList = orgList;
            $this.loading = false;
        },
        onNodeSelect: function(node) {
            this.$emit('onNodeSelect', node);
        },
        onNodeUnselect: function(node) {
            this.$emit('onNodeUnselect', node);
        },
        onKeyup: function() {

            let $this = this;
            $this.collapseAll();

            if ( !!$this.searchKey.trim() && $this.searchKey.trim().length >= 2 ) {
                let findItemList = $this.setExpandKeys($this.searchKey.trim());
                _.forEach(findItemList, function(item) {
                    $this.setSelectKeys($this.orgList, item.orgId);
                });
            }
        },
        setExpandKeys: function(searchKey, searchDiv) {
            let $this = this;
            
            let findItemList = [];
            let levelOrg = [[],[],[],[],[]];
            if ( searchDiv === 'ORG' ) {
                findItemList = _.filter($this.rawDataList, function(org) { 
                    return org.orgId.indexOf(searchKey) > -1;
                });
            } else {
                findItemList = _.filter($this.rawDataList, function(org) { 
                    return org.orgNm.indexOf(searchKey) > -1 || (!!org.displayName && org.displayName.indexOf(searchKey) > -1);
                });
            }
            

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

            return findItemList;
        },
        setSelectKeys(orgList, key) {
            for ( let orgInfo of orgList )
            {
                if ( orgInfo.key === key ) {
                    this.selectedKeys[orgInfo.key] = true;
                    return ;
                } else {
                    if ( !!orgInfo.children && orgInfo.children.length > 0 ) {
                        this.setSelectKeys(orgInfo.children, key);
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
            // console.log(extractKeys);
            return extractKeys;
        },
        keysLog() {
            console.log(this.selectedKeys);
            console.log(this.expandedKeys);
        }
    },
    watch() {
        // console.log(this.selectedKeys);
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>
