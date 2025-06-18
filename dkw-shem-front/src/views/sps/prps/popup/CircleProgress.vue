<template>
  <div v-if="visible" class="circle-wrapper">
    <svg :width="size" :height="size" class="circle-progress">
      <circle
        class="circle-background"
        :cx="center"
        :cy="center"
        :r="radius"
        :stroke-width="thickness"
        fill="none"
      />
      <circle
        class="circle-foreground"
        :cx="center"
        :cy="center"
        :r="radius"
        :stroke-width="thickness"
        fill="none"
        :stroke-dasharray="circumference"
        :stroke-dashoffset="offset"
        :style="{ stroke: fillColor }"
      />
    </svg>

    <!-- 텍스트를 원 안 중앙에 위치 -->
    <div class="center-text">{{ label }}</div>
  </div>
</template>

<script>
import { ref, watch, computed } from 'vue'

export default {
  name: 'CircleProgress',
  props: {
    progress: { type: Number, required: true },
    size: { type: Number, default: 100 },
    thickness: { type: Number, default: 10 },
    fillColor: { type: String, default: '#ff0000' },
    label: { type: String, default: '저장 중...' }
  },
  emits: ['completed'],
  setup(props, { emit }) {
    const visible = ref(true)

    const center = computed(() => props.size / 2)
    const radius = computed(() => (props.size - props.thickness) / 2)
    const circumference = computed(() => 2 * Math.PI * radius.value)
    const offset = computed(() => circumference.value * (1 - props.progress))

    watch(() => props.progress, (val) => {
      if (val >= 1) {
        setTimeout(() => {
          visible.value = false
          emit('completed')
        }, 500)
      }
    })

    return { center, radius, circumference, offset, visible }
  }
}
</script>

<style scoped>
.circle-wrapper {
  position: relative;    /* 텍스트 위치 기준 */
  display: flex;
  justify-content: center;
  align-items: center;
}

.circle-progress {
  transform: rotate(-90deg);
}

.circle-background {
  stroke: #ccc;
}

.circle-foreground {
  transition: stroke-dashoffset 0.6s ease;
  stroke-linecap: round;
}

/* 도넛 중앙 텍스트 */
.center-text {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  color: white;
  font-weight: 700;
  font-size: 1.4rem; /* 크게 */
  user-select: none;
  pointer-events: none;
  text-align: center;
  white-space: nowrap;
}
</style>
