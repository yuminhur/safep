<script>
/**
 * vue.js 앱 기본
 */

// primevue 프레임웍
import 'primevue/resources/themes/saga-blue/theme.css'; //theme
import 'primevue/resources/primevue.min.css'; //core css
import 'primeicons/primeicons.css'; //icons

// custom
import '@/static/css/admin/common.css';
import '@/static/css/admin/component.css';

// custom
import '@/static/css/common.css';
import '@/static/css/component.css';

// @ is an alias to /src
import HeaderSlot from '@/slot/headerSlot.vue';
import MainSlot from '@/slot/mainSlot.vue';
import FooterSlot from '@/slot/footerSlot.vue';

import { SessionUtil } from '@/utils/sessionUtil.js';
import * as types from '@/store/mutation-types';

// import router from '@/router';

export default {
	components: {
		HeaderSlot,
		MainSlot,
		FooterSlot,
	},
	data: function () {
		return {};
	},
	computed: {
		layout() {
			return this.$route['meta'].layout;
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		init: function () {
			let $this = this;
			if (SessionUtil.getUserInfo()) {
				$this.$store.commit(types.USER_ID, SessionUtil.getUserInfo().userId);
				$this.$store.commit(types.USER_NM, SessionUtil.getUserInfo().empNm);
				$this.$store.commit(types.ROLE_CD, SessionUtil.getUserInfo().roleCd);
			}
		},
	},
};
</script>

<template>
	<component :is="layout">
		<router-view />
	</component>
</template>
