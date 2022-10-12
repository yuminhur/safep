<script>
/**
 * 공개 페이지 레이아웃
 */

import PublicHeader from './public/public-header.vue';
import PublicMain from './public/public-main';
import PublicFooter from './public/public-footer';

export default {
	components: {
		PublicHeader,
		PublicMain,
		PublicFooter,
	},
	mounted() {
		console.log('test', this.$layout.hasHeader);
	},
};
</script>

<template>
	<PublicHeader v-if="$layout.hasHeader"></PublicHeader>
	<PublicMain></PublicMain>
	<PublicFooter></PublicFooter>
</template>
