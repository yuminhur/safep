<script>
export default {
	data() {
		return {
			params: {
				id: '',
			},
			ui: {
				isShowAdminBtn: false,
			},
		};
	},
	computed: {
		encUserId() {
			return this.$route.params.userId;
		},
	},
	mounted() {
		// console.log(this.$route);
		this.getIsAdmin();
	},
	methods: {
		// 관리자 여부 조회
		getIsAdmin() {
			if (this.encUserId) {
				this.doGet('/esg/api/public/getIsAdmin.eim', {
					encUserId: this.encUserId,
				}).then(
					(response) => {
						if (response.data.rtnCd === '00') {
							this.ui.isShowAdminBtn = response.data.rtnData.isAdmin;
						} else {
							this.alert(response.data.rtnMsg);
						}
					},
					(error) => {
						if (error.response?.data?.rtnMsg) {
							this.alert(error.response.data.rtnMsg);
						}
					},
				);
			} else {
				this.ui.isShowAdminBtn = true;
			}
		},
		//22.12.13.sujeong. 바로가기 운영,개발에 따라 링크 변경
		openPopup() {
			if (this.isDev) {
				return window.open('http://172.31.5.148/DirectESG');
			} else {
				return window.open('http://eis.dongkuk.com/DirectESG');
			}
		},
		goHome() {
			if (this.encUserId) {
				return this.$router.push('/home/' + this.encUserId);
			} else {
				return this.$router.push('/login');
			}
		},
	},
};
</script>

<template>
	<div class="manager_btn">
		<button v-if="ui.isShowAdminBtn" type="button" @click="goHome">
			ESG Data 관리자로 이동
		</button>
	</div>

	<div class="conts">
		<div class="h_center">
			<div class="main_title">
				<h3>동국제강 ESG Data</h3>
				<p>
					ESG Data는 ESG 평가기관 등에서 기업에 공개할 것을 권고하는 기업의 ESG
					경영에 대한 현황 정보이며,<br />기업 ESG 경영의 성과는 객관적인 Data로
					입증해야 합니다.<br />체계적이고 투명한 동국제강 ESG Data 관리를 위해
					ESG Data 시스템을 시작합니다.
				</p>
			</div>

			<div class="Shortcut_bx">
				<ul class="Shortcut_data">
					<li>
						<h5>ESG Data Sheet</h5>
						<button type="button" @click="$router.push('/public/esgDataSheet')">
							바로가기
						</button>
					</li>
					<li>
						<h5>ESG Data Dashboard</h5>
						<button type="button" @click="openPopup">바로가기</button>
					</li>
				</ul>
			</div>
		</div>
	</div>
</template>
