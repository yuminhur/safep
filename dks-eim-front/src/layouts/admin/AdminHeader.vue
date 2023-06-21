<script>
/**
 * 관리자 레이아웃 > 헤더
 */
import Dropdown from 'primevue/dropdown';
import { ComUtil } from '@/utils/commonUtil.js';
import { SessionUtil } from '@/utils/sessionUtil';

export default {
	components: {
		Dropdown,
	},

	data() {
		return {

			params: {
				companySite: 'https://she.dongkuk.com:8450/public/eimGuide',
			},

			codes: {
				companySiteList: [
					{ 'cdVal': 'https://she.dongkuk.com:8450/public/eimGuide', 'cdNm': '동국홀딩스', 'sortOrd': "1" },
					{ 'cdVal': 'https://she.dongkuksteel.com:8450/public/eimGuide', 'cdNm': '동국제강', 'sortOrd': "2" },
					{ 'cdVal': 'https://she.dongkukcm.com:8450/public/eimGuide', 'cdNm': '동국씨엠', 'sortOrd': "3" }
				],
			}

		};
	},
	computed: {
		menuList() {
			return this.$store.getters.menuList ?? [];
		},
		gnbList() {
			return this.menuList.filter((o) => o.parentMenuCd === '0');
		},
		lnbList() {
			return this.menuList.filter(
				(o) => o.parentMenuCd && o.parentMenuCd !== '0',
			);
		},

		userInfo() {
			return SessionUtil.getUserInfo();
		},

		encUserId() {
			return this.$route.params.userId;
		},

	},
	mounted() {
		// console.log(SessionUtil.getMenuAuthList());
	},
	methods: {
		onMouseEnter(e) {
			$($(e.target).children('.sub_menu')[0]).stop().slideDown();
		},
		onMouseLeave(e) {
			$($(e.target).children('.sub_menu')[0]).stop().slideUp(3);
		},
		logout() {
			ComUtil.logout();
		},
		onMenuClick(lnb) {
			if (lnb.menuCd === 'I600') {
				window.open(lnb.menuUrl);
			} else {
				this.$router.push(lnb.menuUrl);
			}
		},


		moveToSite() {
			location.href = this.params.companySite;
		},


		moveToMain() {
			this.$router.push('/public/eimGuide');
		}

	},
};
</script>

<template>
	<header>
		<div class="top t1200">
			<!--<router-link to="/home">
				<img class="logo" src="@/static/img/admin/main_logo.png" alt="로고" />
			</router-link>-->
			<a href="#" @click="moveToMain()" >
				<img class="logo" src="@/static/img/admin/main_logo.png" alt="로고" />
			</a>
			<div class="right">
				<div class="user_info">
					<img v-if="userId" :src="IMAGE_URL + userId" alt="사진" />
					<div>
						<span>{{ userNm }}</span>
						<router-link v-show="!userNm" to="/login" class="navi_home" style="color: #002452 !important">
							로그인
						</router-link>
						<a><span v-show="userNm" @click="logout">로그아웃 </span></a>
					</div>
				</div>
				<br>

			</div>
			<div v-if="userId" class="right">
				<div >
					<div v-if="this.userInfo.roleCd == 'OPER' || this.userInfo.roleCd == 'SYS'" class="input_lg">
						<span class="dot_text">사이트이동</span>
						<Dropdown type="text" class="p-inputtext-sm mr-2" v-model="params.companySite"
							:options="codes.companySiteList" option-value="cdVal" option-label="cdNm" scroll-height="300px"
							style="width: 14em" />
						<a href="#none" class="btn_save" @click.prevent="moveToSite()"
							style="margin-left: -3%;margin-top: 0%;">이동</a>
					</div>
				</div>
			</div>
		</div>
		<!-- 레이아웃 설정: $layout -->
		<nav v-if="$layout.hasMenu">
			<div class="t1200">
				<ul class="menu">
					<li @mouseenter="onMouseEnter" @mouseleave="onMouseLeave" v-for="gnb in gnbList" :key="gnb.menuCd">
						<a href="#none" @click.prevent>{{ gnb.menuNm }}</a>
						<div class="sub_menu">
							<template v-for="lnb in lnbList" :key="lnb.menuCd">
								<a v-if="lnb.parentMenuCd === gnb.menuCd" href="#none" @click.prevent="onMenuClick(lnb)">
									{{ lnb.menuNm }}
								</a>
							</template>
						</div>
					</li>
				</ul>
			</div>
		</nav>
	</header>
</template>
