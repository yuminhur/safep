<template>
  <div v-cloak>
    <div>
      <h3>퍼블</h3>
    </div>
    <div style="width: 600px; height: 500px; margin:0 auto">그룹웨어에서 랜딩하는 화면</div>
  </div>
</template>

<style scoped>
li {
  font-size: 20px;
  margin-bottom: 15px;
}
</style>

<script>
import RadioButton from 'primevue/radiobutton';

export default {
  components: {
    RadioButton: RadioButton
  },
  data() {
    return {
      list: 'none'
    }
  }
};
</script>