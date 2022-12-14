<script>
import { ComUtil } from '@/utils/commonUtil.js';

export default {
	components: {},
	props: ['userId'],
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
			this.params.userId = this.$route.params.userId;
			if (this.WebUtil.isNotNull(this.params.userId)) {
				this.params.linkYn = 'Y';

				const params = _.cloneDeep(this.params);
				ComUtil.login(params);
				this.$router.replace({ name: 'home' });
			}
		},
	},
};
</script>

<template>
	<div class="t1200 cont_s center"></div>
</template>
