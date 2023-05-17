<script>
import Loading from '@/components/loading.vue';
import AlertDialog from '@/components/dialog/alert.vue';
import ConfirmDialog from '@/components/dialog/confirm.vue';

export default {
	components: {
		Loading,
		AlertDialog,
		ConfirmDialog,
	},
	data() {
		return {};
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {},
	},
};
</script>

<template>
	<slot name="main">
		<!-- Begin Page Content -->
		<router-view></router-view>
		<!-- End of Main Content -->

		<Loading />
		<AlertDialog />
		<ConfirmDialog />
	</slot>
</template>
