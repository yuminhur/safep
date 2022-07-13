<template>
    <div v-if="isVisible" class="popup">
        <div class="overlay"></div>

        <div class="container">
            <div class="inside">
                <slot>
                </slot>
            </div>
        </div>

    </div>
    
</template>

<script>

import { ref } from 'vue'

export default {
    name: 'CustomModal',
    props: {
        isOpen: {
            type: Boolean,
            default: false,
            require: false
        }
    },
    setup() {
        const isVisible = ref(false);

        // 부모 컴포넌트에서 접근하기 위한 함수를 선언합니다.
        const open = () => {
            isVisible.value = true;
        };

        const close = () => {
            isVisible.value = false;
        }

        // setup 함수에서 리턴해 주어야, 부모 컴포넌트에서 접근이 가능합니다.
        return {
            isVisible,
            open,
            close
        }
    },
    watch: {
        isOpen: function(val) {
            this.isVisible = val;
        }
    }
}
</script>

<style scoped>

.popup > .container > .inside {
  width: 100%;
  height: 100%;
  background: #fff;
  border-radius: 10px;
  padding: 35px 15px;
  -webkit-box-sizing: border-box;
          box-sizing: border-box;
}

</style>