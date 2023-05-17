<script>
/**
 * 관리자 레이아웃 > 메인
 */

import Loading from '@/components/loading.vue';
import AlertDialog from '@/components/dialog/alert.vue';
import ConfirmDialog from '@/components/dialog/confirm.vue';

export default {
	components: {
		Loading,
		AlertDialog,
		ConfirmDialog,
	},
	data: function () {
		return {};
	},
	computed: {},
	mounted() {
		this.init();
	},
	methods: {
		init: function () {},
	},
};
</script>

<template>
	<section class="admin-main">
		<router-view></router-view>
		<Loading />
		<AlertDialog />
		<ConfirmDialog />
	</section>
</template>
