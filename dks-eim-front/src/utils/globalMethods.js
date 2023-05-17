import { SessionUtil } from '@/utils/sessionUtil';
import * as types from '@/store/mutation-types';

export default {
	install(app, options) {
		// 로그인
		app.config.globalProperties.$login = function (param) {
 			if (param.userId === '') {
				this.alert('아이디를 입력해 주세요.');
				return false;
			}
			if (param.linkYn === 'N' && param.userPw === '') {
				this.alert('비밀번호를 입력해 주세요.');
				return false;
			}

			this.doPostJson('/login.eim', param).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						const userInfo = response.data.rtnData.userInfo;
						const menuList = response.data.rtnData.menuAuthList;
						this.userInfo = userInfo;
						this.menuList = menuList;
						SessionUtil.setUserInfo(userInfo);
						 
					 
						//지주사관리.sujeong
						menuList.forEach((item) => {

							if (item.menuCd == "I600") {
								
								if (userInfo.comOrgId == "DKS") {
									item.menuUrl = "/public/dksEsgDataSheet"
								}else if(userInfo.comOrgId == "DKW"){
									item.menuUrl = "/public/dkwEsgDataSheet"
								} else {
									item.menuUrl = "/public/esgDataSheet"
								}
							}

	
						});


							//console.log("menuList=" + JSON.stringify(menuList))
						

						SessionUtil.setMenuAuthList(menuList);
						this.$store.commit(types.ROLE_CD, userInfo.roleCd);
						this.$store.commit(types.USER_ID, userInfo.userId);
						this.$store.commit(types.USER_NM, userInfo.empNm);
						this.$store.commit(types.MENU_LIST, menuList);

						this.$router.replace('/esg/dataMng');
						//sujeong.지주사전환
						/*if (this.userInfo.comOrgId == 'DKS') {
							this.$router.replace('/esg/dksdataMng');
						} else if(this.userInfo.comOrgId == 'DKW') {
							this.$router.replace('/esg/dkwdataMng');
						} else {
							this.$router.replace('/esg/dataMng');
						}*/
		 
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
		};
	},
};

// 등록
// import globalMethods from "./globalMethods"//생성한 파일
// app.use(globalMethods)//생성한 파일

// 사용법
// this.$log('로그인 버튼 클릭')
// this.$log($this.$cookies.keys());
