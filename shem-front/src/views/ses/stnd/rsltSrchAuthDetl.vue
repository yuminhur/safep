<template>
	<div class="popup_wrap">
		<div class="popup_box_lg center">
			<a class="popup_close" @click="closePopup"
				><i class="pi pi-times" style="font-size: 24px"></i
			></a>
			<!-- 설문 선택 영역(상단) -->
			<div class="authority_search">
				<ul class="input_lg">
					<!--지주사전환.sujeong-->
					<!--<li>
						<span class="dot_text">지주사 구분</span>
						<Dropdown v-model="params.comOrgId" :options="codes.companysCdList" optionLabel="cdNm" optionValue="cdVal"
								v-on:change="selectComOrgId" style="width: 130px; margin-right: 10px" />  
 					</li>-->
					<li><span class="dot_text">{{ this.params.comOrgNm }}</span></li>
					<li>
						<span class="dot_text">설문 구분</span>
						<Dropdown
							:model-value="srvyDivCd"
							:options="codes.srvyDivCdList"
							option-label="cdNm"
							option-value="cdVal"
							@change="selectSrvyDivCd"
						/>
					</li>
					<li>
						<span class="dot_text">설문 명</span>
						<Dropdown
							:model-value="srvyNo"
							:options="codes.filterSrvyNmList"
							option-label="srvyNm"
							option-value="srvyNo"
							@change="selectSrvyNo"
						/>
					</li>
					<li></li>
				</ul>
			</div>
			<br />
			<div class="authority_popup_tit">
				<div class="dot_text left">조회자</div>
				<div class="dot_text left">대상자</div>
			</div>
			<div class="authority_popup">
				<!-- 조회자(좌)  -->
				<div class="border_box left">
					<RsltSrchAuth
						ref="srch"
						:srvy-no="srvyNo"
						:srvy-div-cd="srvyDivCd"
						trgt-type="srch"
					/>
				</div>
				<!-- 대상자(우)  -->
				<div class="border_box right">
					<RsltSrchAuth
						ref="trgt"
						:srvy-no="srvyNo"
						:srvy-div-cd="srvyDivCd"
						trgt-type="trgt"
					></RsltSrchAuth>
				</div>
			</div>
			<a class="btn_save" @click="saveBtn">저장</a>
		</div>
	</div>
</template>

<script>
import { SessionUtil } from '@/utils/sessionUtil';
import Dropdown from 'primevue/dropdown';
import RsltSrchAuth from '@/components/rsltSrchAuth.vue';

export default {
	components: {
		Dropdown,
		RsltSrchAuth,
	},

	props: {
		srvyNo: {
			type: Number,
		},
		srvyDivCd: {
			type: String,
		},
 

	},
	emits: [
		'update:srvyNo',
		'update:srvyDivCd',
		'closePopup',
		'srvyNo',
		'srvyDivCd',
 
	],
	data() {
		return {
			params: {
				crud: 'C',
				srchInsertList: [], //조회자_저장_리스트
				trgtInsertlist: [], //대상자_저장_리스트
				saveYn: 'N', //저장_여부

				//지주사전환.sujeong
				comOrgId: '', //지주사
				comOrgNm: '',

				//설명구분코드
				srvyDivCd:'',

			},
			codes: {
				srvyEnfcYyList: [], //설문_시행_년_리스트
				srvyDivCdList: [], //설문_구분_코드_리스트
				srvyNmList: [], //설문_명_리스트
				filterSrvyNmList: [], //설문_명_필터_리스트

				//지주사전환.sujeong
				companysCdList: [], //지주사

			},
 
		};
	},
	mounted() {
		this.init();
	},

	//sujeong 지주사 전환
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
	},



	methods: {
		async init() {
			this.initCodeList();
 
		},
		async initCodeList() {
			await this.getCmonCdList('SRVY_DIV_CD', this.codes.srvyDivCdList);
			await this.searchSrvyNm();

			//지주사전환.sujeong
			let $this = this;
			$this.getCompanysCdList($this.codes.companysCdList);


		},
		async openPopup(srvyNo, srvyDivCd, comOrgId, comOrgNm) {
			
			this.$emit('update:srvyNo', srvyNo);
			this.$emit('update:srvyDivCd', srvyDivCd);

			this.params.comOrgId = comOrgId;
			this.params.comOrgNm = comOrgNm;

 
 		},
		//설문구분코드 선택
		selectSrvyDivCd(data) {
			
			let $this = this;
			$this.params.srvyNo = '';

			///지주사전환.sujeong
			$this.params.srvyDivCd = data.value;

			
			this.searchSrvyNm();
			this.$emit('update:srvyDivCd', data.value);
			this.$emit('update:srvyNo', null);
		},
		//설문명 선택
		selectSrvyNo(data) {
			//설문_구분_역선택
			 
			let _srvyDivCd = this.codes.srvyNmList.filter(
				(item) => item.srvyNo == this.srvyNo,
			);
			//console.log(_srvyDivCd)
			this.$emit('update:srvyDivCd', _srvyDivCd[0].srvyDivCd);
			this.$emit('update:srvyNo', data.value);
		},
		//저장버튼 선택
		saveBtn() {
			this.params.srchInsertList = this.$refs.srch.insrtListExtr();
			this.params.trgtInsertlist = this.$refs.trgt.insrtListExtr();

			this.saveRsltSrchAuth();
		},
		//저장
		saveRsltSrchAuth() {

			 
			if (!this.validate()) {
				return false;
			}
			let params = {
				crud: this.params.crud,
				saveYn: this.params.saveYn,
				srchInsertList: this.params.srchInsertList,
				trgtInsertlist: this.params.trgtInsertlist,
				srvyNo: this.srvyNo,
				srvyDivCd: this.srvyDivCd,
			};
			this.doPost(
				'/ses/stnd/rsltSrchAuthMng/saveRsltSrchAuthData.ss',
				params,
			).then((response) => {
				if (response.data.rtnCd === '00') {
					this.params.saveYn = 'Y';
					this.alert('저장이 완료되었습니다');
					SessionUtil.setStorageData('srvyMngSrchAuth', {
						srvyNo: this.srvyNo,
						srvyDivCd: this.srvyDivCd,
					});
					//this.closePopup();
				} else {
					//this.alert(response.data.rtnMsg);
				}
			});
		},
		//설문명 검색
		async searchSrvyNm() {
			let $this = this;
		  
			var params = {}

 			if ($this.params.srvyDivCd != '') {
				 params = {
					srvyDivCd: $this.params.srvyDivCd, //설문_구분_코드
					//, divCd      : 'rsltSrchAuth'         //설문_기간_구분_코드(설문 종료 일 이하)
					//지주사전환.sujeong
					comOrgId: this.params.comOrgId,
				};
			} else {
				 params = {
					srvyDivCd: this.srvyDivCd, //설문_구분_코드
					//, divCd      : 'rsltSrchAuth'         //설문_기간_구분_코드(설문 종료 일 이하)
					//지주사전환.sujeong
					comOrgId: this.params.comOrgId,
				};
				
			}
			 
			this.doPost('/ses/stnd/rsltSrchAuthMng/searchSrvyNm.ss', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {

						if (response.data.rtnData.srvyNmList.length <= 0) {
							alert("해당 설문에 관한 설문명이 존재하지 않습니다.");
							return false;
							
						} else {
							this.codes.srvyNmList = response.data.rtnData.srvyNmList;
							this.codes.filterSrvyNmList = response.data.rtnData.srvyNmList;
						}
						 
					} else {
						//this.alert(response.data.rtnMsg);
					}
				},
			);
		},
		validate() {
			if (!this.srvyDivCd) {
				this.alert('설문 구분을 선택해주세요');
				return false;
			}
			if (!this.srvyNo) {
				this.alert('설문 명을 선택해주세요');
				return false;
			}
			if (!this.params.srchInsertList || !this.params.srchInsertList.length) {
				this.alert('조회자 저장목록이 없습니다');
				return false;
			}
			if (!this.params.trgtInsertlist || !this.params.trgtInsertlist.length) {
				this.alert('대상자 저장목록이 없습니다');
				return false;
			}
			return true;
		},
		//닫기
		closePopup() {
			this.$emit('closePopup', this.params.saveYn);
		},


		
		//지주사전환.sujeong
		selectComOrgId() {
			let $this = this;
		},
	},
};
</script>
