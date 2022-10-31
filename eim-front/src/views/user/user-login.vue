<script>
/**
 * 관리자 > 로그인
 */

import { ComUtil } from '@/utils/commonUtil.js';
import { WebUtil } from '@/utils/webUtil.js';
import axios from '@/utils/axiosUtil';
import { SessionUtil } from '@/utils/sessionUtil';
import store from '@/store';
import * as types from '@/store/mutation-types';
import router from '@/router';

export default {
	data() {
		return {
			params: {
				userId: '',
				userPw: '',
				linkYn: 'N',
			},
		};
	},
	mounted: function () {
		this.init();
	},
	methods: {
		init() {
			this.initData();
		},
		initData: function () {
			ComUtil.clearSession();

			this.params.userId = '';
			this.params.userPw = '';
		},
		login() {
			if (this.params.userId === '') {
				this.alert('아이디를 입력해 주세요.');
				return false;
			}
			if (this.params.linkYn === 'N') {
				if (this.params.userPw === '') {
					this.alert('비밀번호를 입력해 주세요.');
					return false;
				}
			}

			this.doPost('/login.eim', this.params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const userInfo = response.data.rtnData.userInfo;
						const menuList = response.data.rtnData.menuAuthList;
						this.userInfo = userInfo;
						this.userId = userInfo.userId;
						this.menuList = menuList;

						SessionUtil.setUserInfo(userInfo);
						SessionUtil.setMenuAuthList(menuList);
						store.commit(types.ROLE_CD, userInfo.roleCd);
						store.commit(types.USER_ID, userInfo.userId);
						store.commit(types.USER_NM, userInfo.empNm);
						store.commit(types.MENU_LIST, menuList);

						router.replace('/esg/dataMng');
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
				(error) => {
					if (error.response.data.rtnMsg) {
						this.alert(error.response.data.rtnMsg);
					}
				},
			);
		},
	},
};
</script>

<template>
	<div class="w1200 center cont_s">
		<div class="survey_end login_wrap">
			<div class="login_tit">
				<img src="@/static/img/admin/main_logo.png" />
			</div>
			<div class="id">
				<input
					type="text"
					class="textBox"
					v-model.trim="params.userId"
					placeholder="아이디"
					@keyup.enter="login"
				/>
			</div>
			<div class="pw">
				<input
					type="password"
					class="textBox"
					v-model="params.userPw"
					placeholder="비밀번호"
					@keyup.enter="login"
				/>
			</div>
			<div class="login_btn" @click="login">로그인</div>
		</div>
	</div>
</template>
