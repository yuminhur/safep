<script>
/**
 * 관리자 레이아웃 > 헤더
 */

import { ComUtil } from '@/utils/commonUtil.js';
import { SessionUtil } from '@/utils/sessionUtil.js';

export default {
	data() {
		return {};
	},
	computed: {
		menuList() {
			console.log(SessionUtil.getMenuAuthList());
			return SessionUtil.getMenuAuthList();
		},
		gnbList() {
			return this.menuList.filter((o) => o.parentMenuCd === '0');
		},
		lnbList() {
			return this.menuList.filter(
				(o) => o.parentMenuCd && o.parentMenuCd !== '0',
			);
		},
		getUserId() {
			return this.$store.getters.userId;
		},
		getUserNm() {
			return this.$store.getters.userNm;
		},
		isOper() {
			return (
				this.$store.getters.roleCd === 'SYS' ||
				this.$store.getters.roleCd === 'OPER'
			);
		},
		isSys() {
			return this.$store.getters.roleCd === 'SYS';
		},
		isDevlop() {
			return (
				this.$store.getters.userId === 'jaehyun.kim.ptn' ||
				this.$store.getters.userId === 'chiwon.jang.ptn' ||
				this.$store.getters.userId === 'hyesu.jung.ptn'
			);
		},
	},
	mounted() {
		console.log(SessionUtil.getMenuAuthList());
	},
	methods: {
		onMouseEnter: function (e) {
			$($(e.target).children('.sub_menu')[0]).stop().slideDown();
		},
		onMouseLeave: function (e) {
			$($(e.target).children('.sub_menu')[0]).stop().slideUp(3);
		},
		logout: function () {
			ComUtil.logout();
		},
	},
};
</script>

<template>
	<header>
		<div class="top t1200">
			<router-link to="/home">
				<img class="logo" src="@/static/img/admin/main_logo.png" alt="로고" />
			</router-link>
			<div class="right">
				<div class="user_info">
					<img v-if="getUserId" :src="IMAGE_URL + getUserId" alt="사진" />
					<div>
						<span>{{ getUserNm }}</span>
						<router-link
							v-show="!getUserNm"
							to="/login"
							class="navi_home"
							style="color: #002452 !important"
						>
							로그인
						</router-link>
						<a><span v-show="getUserNm" @click="logout">로그아웃</span></a>
					</div>
				</div>
			</div>
		</div>
		<!-- 레이아웃 설정: $layout -->
		<nav v-if="$layout.hasMenu">
			<div class="t1200">
				<ul class="menu">
					<li
						@mouseenter="onMouseEnter"
						@mouseleave="onMouseLeave"
						v-for="gnb in gnbList"
						:key="gnb.menuCd"
					>
						<a href="#">{{ gnb.menuNm }}</a>
						<div class="sub_menu">
							<template v-for="lnb in lnbList" :key="lnb.menuCd">
								<router-link
									:to="lnb.menuUrl"
									v-if="lnb.parentMenuCd === gnb.menuCd"
								>
									{{ lnb.menuNm }}
								</router-link>
							</template>
						</div>
					</li>
				</ul>
			</div>
		</nav>
	</header>
</template>
