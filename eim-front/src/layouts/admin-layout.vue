<script>
/**
 * 관리자 레이아웃
 */

import AdminHeader from './admin/admin-header.vue';
import MainSlot from '@/slot/mainSlot.vue';
// import FooterSlot from '@/slot/footerSlot.vue';

export default {
	components: {
		AdminHeader,
		MainSlot,
		// FooterSlot
	},
};
</script>

<template>
	<AdminHeader></AdminHeader>
	<MainSlot>
		<template v-slot:main />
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
