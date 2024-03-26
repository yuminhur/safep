<template>
	<header>
		<div class="top t1200 eim_header">
			<h1>	
				<img v-if="comOrgId == 'DKS'" src="@/static/img/custom/dks_ko_nobackground.png" alt="로고" />
				<img v-else-if="comOrgId == 'DKW'" src="@/static/img/custom/dkw_ko_nobackground.png" alt="로고" />
				<img v-else-if="comOrgId == 'DKH'" src="@/static/img/custom/dkh_ko_nobackground.png" alt="로고" />
				<img v-else src="@/static/img/custom/dks_ko_nobackground.png" alt="로고" />
			</h1>
		</div>
	</header>
</template> 
<script>
import { ComUtil } from '@/utils/commonUtil.js';
import { SessionUtil } from '@/utils/sessionUtil';
export default {
	data: function () {
		return {
			comOrgId:''
		};
	}, 

	methods: {
		init: function () {
			// let $this = this;
		 
			if (SessionUtil.getUserInfo() == null) {
					this.comOrgId = 'DKS';
			} else {
					this.comOrgId = SessionUtil.getUserInfo().comOrgId;
			}
		 

  		},
	},
	computed: {
	},
	mounted: function () {
		let $this = this;
		$this.init();
	},

};

</script>