<!-- 신고 등록 완료 화면 -->

<script>
export default {
	components: {},
	data() {
		return {};
	},
	computed: {},
	watch: {},
	mounted() {},
	methods: {},
};
</script>

<template>
	<!-- 등록 완료 화면 -->
	<div class="cont_s">
		<div class="w1200 survey_end center">
			<div class="tit_b">
				신고 등록이 완료되었습니다.
				<span class="sub_tit_b">
					안전한 작업장을 위한 소중한 신고 감사드립니다.
				</span>
			</div>
			<br />
			<router-link :to="{ name: 'ProposalList' }" class="btn_next_lg center">
				신고현황
			</router-link>
		</div>
	</div>
</template>
