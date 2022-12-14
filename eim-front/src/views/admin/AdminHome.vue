<script>
import { ComUtil } from '@/utils/commonUtil.js';

export default {
	components: {},
	data() {
		return {
			params: {
				userId: '',
				linkYn: 'N',
			},
		};
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			const userId = this.$route.params.userId;
			if (userId) {
				ComUtil.clearSession();
				this.$login({
					userId,
					userPw: '',
					linkYn: 'Y',
				});
			} else {
				this.$router.push('/login');
			}
		},
	},
};
</script>

<template>
	<div class="t1200 cont_s center"></div>
</template>
