<template>
	<section>
		<router-view></router-view>
		<Loading />
		<AlertDialog />
		<ConfirmDialog />
	</section>
</template>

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
