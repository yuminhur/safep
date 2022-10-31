<script>
/**
 * 관리자 레이아웃
 */

import AdminHeader from './admin/AdminHeader.vue';
import AdminMain from './admin/AdminMain.vue';
import AdminFooter from './admin/AdminFooter.vue';

export default {
	components: {
		AdminHeader,
		AdminMain,
		AdminFooter,
	},
	computed: {},
};
</script>

<template>
	<AdminHeader v-if="this.$layout.hasHeader"></AdminHeader>
	<AdminMain></AdminMain>
	<AdminFooter></AdminFooter>
</template>
