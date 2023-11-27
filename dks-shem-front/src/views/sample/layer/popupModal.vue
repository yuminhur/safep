<template>
    <CustomModal ref="baseModal" :is-open="isOpen">
        <div class="modal-header">
            <!--팝업 타이틀-->
        </div>

        <div class="modal-body">
            <!-- <slot name="dialog-body"> default body </slot> -->
             평가 결과는 올바른 안전보건 정책수립에 참고 용도로만 활용되며,<br>평가 결과에 대한 어떠한 불이익도 없습니다. <br><br>실질적인 평가가 될 수 있도록 부탁드립니다
        </div>
        <br>

           <div class="modal-footer">
            <button class="btn_next_lg center" @click="close">확인</button>
        </div>
    </CustomModal>
</template>

<script> 

import CustomModal from '@/components/dialog/customModal.vue'

export default {
    components: {
        CustomModal
    },
    props: [
        'isOpen', 'sourceParams'
    ],
    data: function() {
        return {
            sourceParams: '',
        }
    },
    methods: {
        close: function() {
            // 부모 페이지의 @close에 매핑된 함수를 호출
            this.$emit('close');
        }
    }
}
</script>
