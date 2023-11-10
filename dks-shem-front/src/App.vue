<script>
// primevue 프레임웍
import 'primevue/resources/themes/saga-blue/theme.css'; //theme
import 'primevue/resources/primevue.min.css'; //core css
import 'primeicons/primeicons.css'; //icons

// custom
import '@/static/css/common.css';
import '@/static/css/component.css';

// @ is an alias to /src
import HeaderSlot from '@/slot/headerSlot.vue';
import MainSlot from '@/slot/mainSlot.vue';
// import FooterSlot from '@/slot/footerSlot.vue'

import { SessionUtil } from '@/utils/sessionUtil.js';
import * as types from '@/store/mutation-types';

export default {
	components: {
		HeaderSlot,
		MainSlot,
		// FooterSlot
	},
	data() {
		return {};
	},
	computed: {},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			if (SessionUtil.getUserInfo()) {
				this.$store.commit(types.USER_ID, SessionUtil.getUserInfo().userId);
				this.$store.commit(types.USER_NM, SessionUtil.getUserInfo().empNm);
				this.$store.commit(types.ROLE_CD, SessionUtil.getUserInfo().roleCd);
				this.$store.commit(types.COMORG_ID, SessionUtil.getUserInfo().comOrgId);

				this.$store.commit(types.TITLE_CD, SessionUtil.getUserInfo().titleCd);
				this.$store.commit(types.ORG_ID, SessionUtil.getUserInfo().orgId);
			}
		},
	},
};
</script>

<template>
	<header>
		<HeaderSlot>
			<template #header> </template>
		</HeaderSlot>
	</header>

	<MainSlot>
		<template #main> </template>
	</MainSlot>
	<!--
      <footer>
          <FooterSlot>
              <template v-slot:footer>
                  
              </template>
          </FooterSlot>
      </footer>
  -->
</template>
