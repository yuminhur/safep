<template>
    <div class="tree_popup">
        <div class="popup_box center">
            <a class="popup_close">
                <i class="pi pi-times" style="font-size:24px;"></i>
            </a>
            <div class="tit_c">담당팀 배정<!--단계에 따라 담당팀 배정/처리자 지정--></div>
            <div class="group_tree">
                <OrgPersonTree
                    selection-mode="single"
                    @onNodeSelect="onNodeSelect">
                </OrgPersonTree>
            </div>
            <Button label="확인" class="p-button-sm search_btn stat_btn"></Button>
        </div>
    </div>
</template>

<script>
    import Button from 'primevue/button'
    import OrgPersonTree              from '@/components/orgPersonTree.vue'

    export default {
        components: {
            Button, OrgPersonTree
        },
    }
</script>