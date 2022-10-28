<template>
	<div class="t1200 cont_s center"></div>
</template>

<script>
import { ComUtil } from '@/utils/commonUtil.js';
import router from '@/router';

export default {
	props: ['userId'],
	components: {},
	data: function () {
		return {
			params: {
				userId: '',
				linkYn: 'N',
			},
		};
	},
	methods: {
		init: function () {
			let $this = this;

			$this.params.userId = $this.$route.params.userId;
			if ($this.WebUtil.isNotNull($this.params.userId)) {
				$this.params.linkYn = 'Y';

				const params = _.cloneDeep($this.params);
				ComUtil.login(params);
				router.replace({ name: 'home' });
			}
		},
	},
	mounted: function () {
		let $this = this;
		$this.init();
	},
};
</script>
