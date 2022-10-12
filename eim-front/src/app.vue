<script>
/**
 * vue.js 앱 기본
 */

// primevue css
import 'primevue/resources/themes/saga-blue/theme.css'; //theme
import 'primevue/resources/primevue.min.css'; //core css
import 'primeicons/primeicons.css'; //icons

// admin css
import '@/static/css/admin/common.css';
import '@/static/css/admin/component.css';

// public css
import '@/static/css/common.css';
import '@/static/css/component.css';

import { SessionUtil } from '@/utils/sessionUtil.js';
import * as types from '@/store/mutation-types';

export default {
	components: {},
	data: function () {
		return {};
	},
	computed: {
		layout() {
			return this.$route?.['meta']?.layout?.name;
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
	<component v-if="layout" :is="layout" v-cloak>
		<router-view />
	</component>
</template>

<style>
[v-cloak] {
	display: none;
}
</style>
