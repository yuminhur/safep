<script>
import { ComUtil } from '@/utils/commonUtil.js';
import { SessionUtil } from '@/utils/sessionUtil.js';
export default {
	components: {},
	props: ['userId'],
	data() {
		return {
			params: {
				userId: '',
				linkYn: 'N',
			},
			srvyTerm: {
				workChar: '',
				jobStrs: '',
			},
			btnText: {
				workChar: '',
				jobStrs: '',
			},
			cmInfo: {
				hostNm : 'dongkukcm',
				dkareUrl : 'https://dkare.dongkukcm.com/workplace/197',
			},
		};
	},
	computed: {
		isPtn() {
			return this.$store.getters.roleCd === 'PTN';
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
		
		userInfo() {
			return SessionUtil.getUserInfo();
		},

		getComOrgId() {
			return this.$store.getters.comOrgId;
		},

		getUserId() {
			return this.$store.getters.userId;
		},

		allowOfCm(){
			return (
				this.userInfo.orgId == 'DKW50106510' ||
				this.userInfo.empNo == '12060024' ||
				this.userInfo.empNo == '12060033'
			);
		},

	},
	mounted() {
		this.init();
		this.notAllowCm();
	},
	methods: { 
		async init() {
			this.params.userId = this.$route.params.userId;
			if (this.WebUtil.isNotNull(this.params.userId)) {
				this.params.linkYn = 'Y';

				const params = _.cloneDeep(this.params);
				await ComUtil.login(params);

				await this.getSrvyTerm('WORK_CHAR');
				await this.getSrvyTerm('JOB_STRS');

				await this.getLinkText('WORK_CHAR');
				await this.getLinkText('JOB_STRS');
			} else {
				await this.getSrvyTerm('WORK_CHAR');
				await this.getSrvyTerm('JOB_STRS');

				await this.getLinkText('WORK_CHAR');
				await this.getLinkText('JOB_STRS');
			}
		},
		gotoLink(srvyDivCd) {

			const srvyInfo = ComUtil.getSrvyInfo(srvyDivCd);
			if (srvyInfo) {
				this.$router.push({
					name: 'ses/srvy/srvyGuide',
					params: {
						srvyDivCds: srvyDivCd,
					},
				});
			} else {
				if (srvyDivCd === 'WORK_CHAR') {
					this.$router.push({ name: 'ses/srvy/workCharEvlRsltSrch' });
				} else {
					this.$router.push({ name: 'ses/srvy/jobStrsEvlRsltSrch' });
				}
			}
		},
		async getSrvyTerm(srvyDivCd) {
			const srvyInfo = ComUtil.getSrvyInfo(srvyDivCd);
			let termText = '';
			if (srvyInfo) {
				termText =
					'평가기간 : ' +
					this.formatDate(srvyInfo.srvyPerFr) +
					' ~ ' +
					this.formatDate(srvyInfo.srvyPerTo);
			} else {
				termText = '평가 기간이 아닙니다';
			}

			if (srvyDivCd === 'WORK_CHAR') {
				this.srvyTerm.workChar = termText;
			} else {
				this.srvyTerm.jobStrs = termText;
			}
		},
		async getLinkText(srvyDivCd) {
			const srvyInfo = ComUtil.getSrvyInfo(srvyDivCd);
			let text = '';
			if (srvyInfo) {
				text = '평가시작';
			} else if (ComUtil.getSrvyInfo(srvyDivCd, 'CPL')) {
				text = '결과보기';
			} else {
				text = '결과보기';
			}

			if (srvyDivCd === 'WORK_CHAR') {
				this.btnText.workChar = text;
			} else {
				this.btnText.jobStrs = text;
			}
		},
		notAllowCm(){
			var hn = window.location.hostname;
			if((hn).includes(this.cmInfo.hostNm) && !this.allowOfCm){
				this.alert('D\'Kare 시스템 내 안전신문고 이용 바랍니다.');
				window.location.href = this.cmInfo.dkareUrl;
			}
		},
	},
};
</script>

<template>
	<div class="t1200 cont_s center">
		<ul class="main_menu">
			<li>
				<div>안전신문고</div>
				<div>작업환경 속 위험요인을 신고해주세요</div>
				<img src="@/static/img/custom/menu3.png" class="logo" />
				<br />
				<router-link :to="{ name: 'ProposalRegister' }">
					<PButton v-if="getComOrgId != 'DKH' || (getComOrgId =='DKW' && !this.allowOfCm)" 
						type="button"
						label="신고하기"
						class="p-button-primary prps_btns"
					/>
				</router-link>
				<router-link v-if="getComOrgId != 'DKH'"  :to="{ name: 'ProposalWholeList' }">
					<PButton  
						type="button"
						label="신고현황"
						class="p-button-primary prps_btns"
					/>
				</router-link>
				<router-link v-else :to="{ name: 'ProposalList' }">
					<PButton  
						type="button"
						label="신고현황"
						class="p-button-primary prps_btns"
					/>
				</router-link>
			</li>
			<li v-if="!isPtn">
				<div>근로자 안전특성 평가</div>
				<div>{{ srvyTerm.workChar }}</div>
				<img src="@/static/img/custom/menu1.png" class="logo" />
				<br />
				<PButton
					type="button"
					class="p-button-primary"
					:label="btnText.workChar"
					@click="gotoLink('WORK_CHAR')"
				/>
			</li>
			<li v-if="!isPtn">
				<div>직무스트레스 평가</div>
				<div>{{ srvyTerm.jobStrs }}</div>
				<img :src="require('@/static/img/custom/menu2.png')" class="logo" />
				<br />
				<PButton
					type="button"
					class="p-button-primary"
					:label="btnText.jobStrs"
					@click="gotoLink('JOB_STRS')"
				/>
			</li>
			<!--
            <li>
                <img :src="require('@/static/img/custom/menu3.png')" class="logo"><br>
                <this.$router-link to="/pub/srvyGuide">
                    <PButton type="button" label="바로가기" class="p-button-primary" v-on:click="alert('현재 개발 중인 페이지입니다')"></PButton>
                 </this.$router-link> 
            </li>
            -->
		</ul>
	</div>
</template>
