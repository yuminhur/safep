<template>
  <div class="overlay">
    <CircleProgress
      :progress="progress"
      :size="265"     
      label="저장 중..."
      fill-color="#42b883"
      @completed="$emit('completed')"
    />
  </div>
</template>

<script>
import CircleProgress from './CircleProgress.vue'

export default {
  name: 'CircleProgressOverlay',
  components: { CircleProgress },
  props: {
    progress: { type: Number, required: true }
  },
  emits: ['completed']
}
</script>

<style scoped>
.overlay {
  position: fixed;
  inset: 0;
  background-color: rgba(0, 0, 0, 0.4); /* 반투명 어두운 배경 */
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 9999;
}
</style>
