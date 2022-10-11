<script>
/**
 * 기본 관리자 레이아웃
 */

import AdminHeader from './admin/admin-header.vue';
import AdminMain from './admin/admin-main';
// import FooterSlot from '@/slot/footerSlot.vue';

export default {
	components: {
		AdminHeader,
		AdminMain,
		// FooterSlot
	},
};
</script>

<template>
	<AdminHeader></AdminHeader>
	<AdminMain></AdminMain>
	<!--
      <footer>
          <FooterSlot>
              <template v-slot:footer>

              </template>
          </FooterSlot>
      </footer>
  -->
</template>
