<script>
/**
 * 퍼블리싱 레이아웃
 */

import HeaderSlot from '@/slot/headerSlot';
import MainSlot from '@/slot/mainSlot.vue';
// import FooterSlot from '@/slot/footerSlot.vue';

export default {
	components: {
		HeaderSlot,
		MainSlot,
		// FooterSlot
	},
};
</script>

<template>
	<header>
		<HeaderSlot>
			<template v-slot:header />
		</HeaderSlot>
	</header>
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
