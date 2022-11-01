<script>
/**
 * 관리자 > 로그인
 */

import * as types from '@/store/mutation-types';
import { SessionUtil } from '@/utils/sessionUtil';
import { ComUtil } from '@/utils/commonUtil.js';

export default {
	data() {
		return {
			param: {
				userId: '',
				userPw: '',
				linkYn: 'N',
			},
		};
	},
	mounted() {
		console.log(this.$route);
		this.init();
	},
	methods: {
		init() {
			this.initData();
		},
		initData() {
			ComUtil.clearSession();

			this.param.userId = '';
			this.param.userPw = '';
		},
		login() {
			this.$login(this.param);
		},
	},
};
</script>

<template>
	<div class="w1200 center cont_s">
		<div class="survey_end login_wrap">
			<div class="login_tit">
				<img src="@/static/img/admin/main_logo.png" alt="로고" />
			</div>
			<div class="id">
				<input
					v-model.trim="param.userId"
					type="text"
					class="textBox"
					placeholder="아이디"
					@keyup.enter="login"
				/>
			</div>
			<div class="pw">
				<input
					v-model="param.userPw"
					type="password"
					class="textBox"
					placeholder="비밀번호"
					@keyup.enter="login"
				/>
			</div>
			<div class="login_btn" @click="login">로그인</div>
		</div>
	</div>
</template>
