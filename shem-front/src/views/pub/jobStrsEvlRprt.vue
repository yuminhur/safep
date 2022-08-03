<template>
    <div>
        <h1>직무 스트레스 평가 리포트</h1>
    </div>
</template>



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