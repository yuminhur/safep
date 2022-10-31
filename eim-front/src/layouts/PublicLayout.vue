<script>
/**
 * 공개 페이지 레이아웃
 */

import PublicHeader from './public/PublicHeader.vue';
import PublicMain from './public/PublicMain';
import PublicFooter from './public/PublicFooter';

export default {
	components: {
		PublicHeader,
		PublicMain,
		PublicFooter,
	},
	mounted() {},
};
</script>

<template>
	<PublicHeader v-if="$layout.hasHeader"></PublicHeader>
	<PublicMain></PublicMain>
	<PublicFooter></PublicFooter>
</template>
