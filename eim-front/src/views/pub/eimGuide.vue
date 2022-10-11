<template>
  <div v-cloak>

    <div class="manager_btn">
        <button>ESG Data 관리자로 이동</button>
    </div>
    
    <div class="conts">

      <div class="h_center">
      <div class="main_title">
        <h3>동국제강 ESG Data</h3>
        <p>ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG 경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로 입증해야 합니다.<br />체계적이고 투명한 동국제강 ESG Data 관리를 위해 ESG Data 시스템을 시작합니다.
        </p>
      </div>

      <div class="Shortcut_bx">
        <ul class="Shortcut_data">
          <li>
            <h5>ESG Data Sheet</h5>
            <button>바로가기</button>
          </li>
          <li>
            <h5>ESG Data Dashboard</h5>
            <button>바로가기</button>
             <p>*2023년내 개발예정</p>
          </li>
        </ul>
      </div>
      </div>

    </div>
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