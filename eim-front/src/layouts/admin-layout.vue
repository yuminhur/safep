<script>
/**
 * 관리자 레이아웃
 */

import AdminHeader from './admin/admin-header.vue';
import AdminMain from './admin/admin-main';
import AdminFooter from './admin/admin-footer';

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
