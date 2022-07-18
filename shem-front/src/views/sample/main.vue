<template>
    <div v-cloak>
        <div>
            <h3>샘플메인</h3>
        </div>
        <div>
            <ul class="navi_list">
                <li><router-link to="/sample/datepicker" class="navi_home">달력</router-link></li>
                <li><router-link to="/sample/popLayer" class="navi_home">레이어팝업</router-link></li>
                <li><router-link to="/sample/progress" class="navi_home">Progress</router-link></li>
                <li><router-link to="/sample/chart" class="navi_home">차트</router-link></li>
                <li><router-link to="/sample/paging" class="navi_home">페이징</router-link></li>
                <li><router-link to="/sample/setZone" class="navi_home">안전지역설정</router-link></li>
                <li><router-link to="/sample/swiper" class="navi_home">스와이퍼</router-link></li>
                <li><router-link to="/pubMain" class="navi_home">퍼블메인</router-link></li>
            </ul>
            
        </div>
    </div>
</template>
<script>
export default {
    data: function() {
		return {
            
        }
    },
    methods: {
        init: function() {

        }
    },
    updated: function () {
    
    },
    computed: {
    
    },
    watch: {
    
    },
    mounted: function() {
        let $this = this;
        $this.init();
    }   
}
</script>

<style scoped>
li {
   margin-left: 20px;
   margin-bottom: 10px; 
}
</style>