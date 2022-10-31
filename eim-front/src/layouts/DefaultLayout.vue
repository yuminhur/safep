<script>
/**
 * 기본 관리자 레이아웃
 */

import AdminHeader from './admin/AdminHeader.vue';
import AdminMain from './admin/AdminMain.vue';
// import AdminFooter from './admin/AdminFooter.vue';

export default {
	components: {
		AdminHeader,
		AdminMain,
		// AdminFooter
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
