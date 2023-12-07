<script>
import { ComUtil } from '@/utils/commonUtil.js';
import { SessionUtil } from '@/utils/sessionUtil.js';
export default {
	data() {
		return {};
	},
	computed: {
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

		//안전기획팀 또는 팀장만 결과보기 가능 
		isCheck() {
			return (
				this.$store.getters.titleCd === 'DKS2100' ||
				this.$store.getters.orgId === 'DKS50143379'
			);
		},


		isSys() {
			return this.$store.getters.roleCd === 'SYS';
		},
		isPtn() {
			return this.$store.getters.roleCd === 'PTN';
		},

		userInfo() {
			return SessionUtil.getUserInfo();
		},

		isLogin() {
			return this.$store.getters.userId != '';
		},

		getComOrgId() {
			let comOrgId = this.$store.getters.comOrgId;

			if (comOrgId == null) {
				comOrgId = 'DKS'
			} 
			return this.$store.getters.comOrgId;
		}
	},
	mounted() {
		this.init();
	},
	methods: {
		init() {
			// 
			//alert(JSON.stringify(SessionUtil.getUserInfo()))
			 
		},
		onMouseEnter(e) {
			$($(e.target).children('.sub_menu')[0]).stop().slideDown();
		},
		onMouseLeave(e) {
			$($(e.target).children('.sub_menu')[0]).stop().slideUp(3);
		},
		logout() {
			ComUtil.logout();
		},
	},
};
</script>

<template>
	<slot name="header">
		<div class="top t1200">
			<router-link to="/home">
				<img src="@/static/img/custom/logo.png" class="logo" />
			</router-link>
			<div class="right">
				<div class="user_info">
					<img v-if="getUserId" :src="IMAGE_URL + getUserId" />
					<div>
						<span>{{ getUserNm }}</span>
						<router-link
							v-show="!getUserNm"
							to="/login"
							class="navi_home"
							style="color: #002452 !important"
							>로그인
						</router-link>
						<a><span v-show="getUserNm" @click="logout">로그아웃</span></a>
					</div>
				</div>
			</div>
		</div>
		<nav>
			<div class="t1200">
				<ul class="menu">
					<li v-if="isSys || isOper" @mouseenter="onMouseEnter" @mouseleave="onMouseLeave">
						<a href="#">안전신문고</a>
						<div class="sub_menu" v-if="isLogin">
							<router-link v-if="getComOrgId != 'DKH'" :to="{ name: 'ProposalRegister' }">
								신고하기
							</router-link>
							<router-link
								v-if="isDev || isOper"
								:to="{ name: 'ProposalStatistics' }"
							>
								사업장 신고현황 통계
							</router-link>
							<router-link  v-if="getComOrgId != 'DKH'" :to="{ name: 'ProposalList' }" >
								나의 신고현황
							</router-link>
							<router-link :to="{ name: 'ProposalWholeList' }">
								전체 신고현황
							</router-link>
						</div>
					</li>
					<li
						v-if="!isPtn"
						@mouseenter="onMouseEnter"
						@mouseleave="onMouseLeave"
					>
						<a href="#">근로자 안전특성 평가</a>
						<div class="sub_menu" v-if="isLogin">
							<router-link v-if="getComOrgId != 'DKH'" to="/ses/srvy/srvyGuide/WORK_CHAR"
								>평가하기</router-link
							>
							<router-link v-if="isCheck" to="/ses/srvy/workCharEvlRsltSrch"
								>결과보기
							</router-link>
							<router-link v-if="isOper" to="/ses/rprt/workCharEvlRprt"
								>리포트
							</router-link>
						</div>
					</li>
					<li
						v-if="!isPtn"
						@mouseenter="onMouseEnter"
						@mouseleave="onMouseLeave"
					>
						<a href="#">직무스트레스 평가</a>
						<div class="sub_menu" v-if="isLogin">
							<router-link v-if="getComOrgId != 'DKH'" to="/ses/srvy/srvyGuide/JOB_STRS"
								>평가하기
							</router-link>
							<router-link v-if="isCheck" to="/ses/srvy/jobStrsEvlRsltSrch"
								>결과보기
							</router-link>
							<router-link v-if="isOper" to="/ses/rprt/jobStrsEvlRprt"
								>리포트
							</router-link>
						</div>
					</li>
					<li
						v-if="isOper"
						@mouseenter="onMouseEnter"
						@mouseleave="onMouseLeave"
					>
						<a href="#">관리자</a>
						<div class="sub_menu">
							<router-link to="/ses/stnd/evlExecStat"
								>평가 실시 현황 및 이력
							</router-link>
							<router-link to="/ses/stnd/srvyMng">설문 관리</router-link>
							<router-link to="/ses/stnd/qustTypeMng"
								>질문 유형 관리
							</router-link>
							<router-link to="/ses/stnd/examTypeMng"
								>보기 유형 관리
							</router-link>
							<router-link to="/ses/stnd/qustMng">질문 관리</router-link>
							<router-link to="/ses/stnd/srvyTrgtMng"
								>설문 대상 관리
							</router-link>
							<router-link to="/ses/stnd/rsltSrchAuthMng"
								>결과 조회 권한 관리
							</router-link>
							<router-link to="/ses/stnd/jobStrsEvlRefMng"
								>직무스트레스 참고치 관리
							</router-link>
						</div>
					</li>
					<li
						v-if="isSys"
						@mouseenter="onMouseEnter"
						@mouseleave="onMouseLeave"
					>
						<a href="#">시스템</a>
						<div class="sub_menu">
							<router-link to="/sys/stnd/menuMng">메뉴 관리</router-link>
							<router-link to="/sys/stnd/roleMng">역할 관리</router-link>
							<router-link to="/sys/stnd/menuRoleMng"
								>메뉴 역할 관리
							</router-link>
							<router-link to="/sys/stnd/userRoleMng"
								>사용자 역할 관리
							</router-link>
							<router-link to="/sys/stnd/cmonCdMng">공통 코드 관리</router-link>
							<router-link to="/sys/stnd/userMng">사용자 관리</router-link>
						</div>
					</li>
				</ul>
			</div>
		</nav>
	</slot>
</template>
