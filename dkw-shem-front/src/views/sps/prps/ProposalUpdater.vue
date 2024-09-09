<!-- 신고 등록 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';
import imageCompression from 'browser-image-compression';

export default {
 
 
	components: {},
	data() {
		return {
			ui: {
				tel1: '',
				tel2: '',
				tel3: '',
				agreeYn: 'N', // 동의여부
				places2Options: [],
			},
			images: [],
			actionImages: [],
			attechFiles : [],
			newAttechFiles : [],
			removeAttechFiles : [],
			proposal: null,
			commonCode: {
				prpsTypeCdList: [], // 신고유형
				place1CdList: [], // 장소
				place2CdList: [], // 라인
 

			},

			roleCd: '',
			comOrgId: '',
			proposalSeq: '',
			tempPrpsTypeArr: ['50','60','70'],
			tempPrpsType : false,
 		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		isEmp() {
			return this.userInfo?.memTypeCd === 'EMP';
		},
	},
	watch: {
		'proposal.place1Cd'(cd) {
			if (cd) {
				this.ui.places2Options = this.commonCode.place2CdList.filter((o) => {
					return o.filtVal1 === this.proposal.place1Cd;
				});
				this.proposal.place2Cd = this.ui.places2Options[0].cdVal;
			} else {
				this.ui.places2Options = [];
			}
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
 
 
 			await this.initCodeList();
			this.initData();

			this.getDetail();

 
		},
		isTempPrpsType(value){
			if(this.tempPrpsTypeArr.includes(value)) {
				this.tempPrpsType = true
			}
			else{ 
				this.tempPrpsType = false
			};
		},

		checkAuthPrpsType(prpsTypelist){
			// 업무혁신,품질개선,원가절감 - 관리직만 선택 가능
			const empType = SessionUtil.getUserInfo().empType;
			prpsTypelist.forEach(e => {		
				if(empType != '1' && this.tempPrpsTypeArr.includes(e.cdVal)){
					e.show = false;
				}else{
					e.show = true;
				}
			});
		},
		async getDetail() {
 
			const user = SessionUtil.getUserInfo();
			const p = {
				proposalSeq: this.$route.params.proposalSeq,
				userId: user.userId
			};


			await this.doPost('/sps/api/proposal/getDetail.sp', p).then(
				(response) => {
				 	if (response.data.rtnCd === '00') {
						const item = response.data.rtnData.detail;

						this.isTempPrpsType(item.prpsTypeCd);
						this.proposal.prpsTypeCd = item.prpsTypeCd;

						this.proposal = item;
						 this.proposal.images.forEach(e => {
							if(e.typeCd==='10') this.images.push(e);
							else if(e.typeCd==='30') this.attechFiles.push(e);
						 });
				 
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



		},


		async initCodeList() {
 
			//sujeong.지주사 
			this.roleCd = SessionUtil.getUserInfo().roleCd;
			this.comOrgId = SessionUtil.getUserInfo().comOrgId;
 			
			await Promise.all([
				this.getCmonCdList('PRPS_TYPE_CD', this.commonCode.prpsTypeCdList),
				this.getCheckCodeList('PLACE1_CD', this.commonCode.place1CdList, this.roleCd, this.comOrgId, "N"),
				this.getCmonCdList('PLACE2_CD', this.commonCode.place2CdList),
			]);
		},
		initData() { 

			const user = SessionUtil.getUserInfo();
 
			this.proposal = this.getProposalObject({
				userId: user.userId,
				userNm: user.empNm,
				empNo: user.empNo,
				comOrgId: user.comOrgId,
				orgId: user.orgId,
				orgNm: user.orgNm,
				teamNm: this.userInfo.comOrgNm +' > '+user.blngOrg ,
				contactNumber: user.mobileTel ?? '',
				email: user.email,
				place1Cd: user.prpsPlace1Cd,
				createId: user.userId,
				roleCd: user.roleCd, 

				//지주사전환.sujeong
				comOrgId: this.userInfo.comOrgId,
			});

			try {
				const telArr = this.proposal.contactNumber
					.replace(/[^0-9]/g, '')
					.replace(/^(\d{2,3})(\d{3,4})(\d{4})$/, `$1-$2-$3`)
					.split('-');
				this.ui.tel1 = telArr[0];
				this.ui.tel2 = telArr[1];
				this.ui.tel3 = telArr[2];
			} catch (e) {
				console.log(e);
			}


			//23.02.15.sujeong 지주사 장소리스트
			//	this.getPlaceCodeList(user.comOrgId, user.roleCd);

		},

		 
		getProposalObject(obj) {
			return {
				userId: '', // 신고자ID
				userNm: '', // 신고자명
				empNo: '', // 사번
				comOrgId: '', // 회사ID
				orgId: '', // 부서ID
				orgNm: '', // 부서명
				teamNm: '', // 소속
				contactNumber: '', // 연락처
				email: '', // 이메일
				prpsTypeCd: '10', // 신고유형
				place1Cd: '', // 장소코드
				place2Cd: '', // 라인코드
				placeDetail: '', // 상세장소
				title: '', // 제목
				content: '', // 신고사항
				regDt: null,
				selfActionYn: 'N',
				actionDt: new Date(),
				actionContent: '',
				delYn: 'N',
				createId: null,
				roleCd: '',
				//지주사전환.sujeong
				comOrgId: '',

				...obj,
			};
		},
		changeNull(){
			const p = this.proposal;
			
			if (!p.place1Cd) {
				p.place1Cd = ' ';
			}
			if (!p.place2Cd) {
				p.place2Cd = ' ';
			}
			if (!p.placeDetail.trim()) {
				p.placeDetail = ' ';
			} 
			if (!p.content.trim()) {
				p.content = ' ';
			} 
		},
		// 수정
		async update() {
			
			if (!this.validateForm()) return;

			const b = confirm('수정하시겠습니까?');
			if (!b) return;

			if(this.tempPrpsType) this.changeNull();

			this.proposal.contactNumber =
				'' + this.ui.tel1 + this.ui.tel2 + this.ui.tel3;

			const formData = new FormData();

			for (const key in this.proposal) {
				// eslint-disable-next-line no-prototype-builtins
				if (this.proposal.hasOwnProperty(key)) {
					formData.append(key, this.proposal[key]);
				}
			}
			formData.set('actionDt', this.getDateFormat(this.proposal.actionDt));

			// 이미지 사이즈/용량 줄임
			const options = {
				maxSizeMB: 1,
				maxWidthOrHeight: 1600,
				useWebWorker: true,
			};
 
			if ((!this.tempPrpsType) && this.images[0]["serverFileNm"] == undefined) {
					for (const file of this.images) {
					try {
						formData.append('images', await imageCompression(file, options));
					} catch (error) {
						console.log(error);
					}
				}
			}
			if (this.newAttechFiles != null) {	
				for (const file of this.newAttechFiles) {
					try {
						formData.append('newAttechFiles', file);
					} catch (error) {
						console.log(error);
					}
				}
			}
			if (this.removeAttechFiles != null ) {	
				formData.append('removeAttechFiles', this.removeAttechFiles);
			}
			if (this.proposal.selfActionYn === 'Y') {
				for (const file of this.actionImages) {
					try {
						formData.append(
							'actionImages',
							await imageCompression(file, options),
						);
					} catch (error) {
						console.log(error);
					}
				}
			} else {
			}

			formData.set('proposalSeq',  this.proposal.proposalSeq);

		  
			await this.doPostForm('/sps/api/proposal/updater.sp', formData).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.alert('등록되었습니다.');
						this.$router.push({ name: 'ProposalComplete' });
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
			);
			
		},
		validateForm() {
			const p = this.proposal;
			let b = true;

			if (!p.userId || !p.userNm.trim()) {
				this.alert('신고자를 입력해 주세요.');
				b = false;
			} else if (!p.orgId || !p.orgNm || !p.teamNm.trim()) {
				this.alert('소속을 입력해 주세요.');
				b = false;
			} else if (
				!this.ui.tel1.trim() ||
				!this.ui.tel2.trim() ||
				!this.ui.tel3.trim()
			) {
				this.alert('연락처를 입력해 주세요.');
				b = false;
			} else if (!p.prpsTypeCd) {
				this.alert('신고유형을 선택해 주세요.');
				b = false;
			} 
			if (!this.tempPrpsTypeArr.includes(p.prpsTypeCd)){
				if (!p.place1Cd) {
					this.alert('장소를 선택해 주세요.');
					b = false;
				} else if (!p.place2Cd) {
					this.alert('라인을 선택해 주세요.');
					b = false;
				} else if (!p.placeDetail.trim()) {
					this.alert('상세장소를 입력해 주세요.');
					b = false;
				} else if (!p.title.trim()) {
					this.alert('제목을 입력해 주세요.');
					b = false;
				} else if (!p.content.trim()) {
					this.alert('신고사항을 입력해 주세요.');
					b = false;
				} else if (!this.images.length) {
					this.alert('신고사진을 등록해 주세요.');
					b = false;
				} else if (this.images.length > 2) {
					this.alert('신고사진은 1~2장만 등록해 주세요.');
					b = false;
				} else if (this.ui.agreeYn !== 'Y') {
					this.alert('개인정보 수집·이용에 동의해 주세요.');
					document.getElementById('agreement').focus();
					b = false;
				}
			}else{
				if (!p.place1Cd) {
					this.alert('장소를 선택해 주세요.');
					b = false;
				}else if (!p.title.trim()) {
					this.alert('제목을 입력해 주세요.');
					b = false;
				}else if ((this.attechFiles == null && this.attechFiles.length < 1) 
				|| (this.newAttechFiles == null && this.newAttechFiles.length < 1)) {
					this.alert('첨부파일을 등록해주세요.');
					b = false;
				}
			}
			return b;
		},
		onSelectedFiles(event) {
			const files = event.files;
			if (files.length > 2) {
				this.alert('신고사진은 1~2장만 업로드가 가능합니다.');
			}
			this.images  = files;
		},
		onSelectedAttechFiles(event) {
			const files = event.files;
			if (files.length > 5) {
				this.alert('파일 첨부는 5개 이하까지만 가능합니다.');
			}
			this.newAttechFiles = files;
		},
		onRemoveTemplatingFile(files, removeFileCallback, i) {
 			//this.images = this.proposal.images;
			this.images = files;
 
			removeFileCallback(i);
		},
		onRemoveOriginAttechFile(file) {

			this.attechFiles.filter((element, index) => { 

				if(element.orderNo == file.orderNo){
					this.attechFiles.splice(index,1);
					this.removeAttechFiles.push(file.orderNo);
				}

			} );

		},
		onRemoveTemplatingAttechFile(files, removeFileCallback, i) {
			this.newAttechFiles = files;
			removeFileCallback(i);
		},
		onSelectedActionImages(event) {
			const files = event.files;
			if (files.length > 2) {
				this.alert('조치사진은 1~2장만 업로드가 가능합니다.');
			}
			this.actionImages = files;
		},
		onRemoveActionImage(files, removeFileCallback, i) {
			this.actionImages = files;
			removeFileCallback(i);
		},
		updateInput(event, i) {
			let val = event.target.value;
			if (!/^\d+$/.test(val)) {
				val = val.replace(/[^0-9]/g, '');
				event.target.value = val;
			}
			this.ui['tel' + i] = val;
		},
	},
};
</script>

<template>
	<div v-if="proposal" class="cont">
		<div class="w1200">
			<div class="tit_a center">신고하기</div>
			<br />
			<div class="border_box" style="padding: 35px 45px 45px">
				<div class="report_caution">
					<span class="dot_text"> 
						안전신문고는 전 근로자를 대상으로 하는 {{ this.userInfo.comOrgNm }}의 안전보건에 관한
						제보 공간으로, 제보사항은 안전보건의 목적으로만 활용됩니다. </span
					><br />
					<span class="dot_text">
						근로자의 소중한 안전신고를 통해 {{ this.userInfo.comOrgNm }}의 안전보건 수준 향상에
						활용하고자 하오니 적극적인 협조바랍니다. </span
					><br />
					<span class="dot_text" style="color: #c51f2a">
						자료가 부정하거나 안전환경과 무관한 내용은 처리되지 않으니
						구체적으로 작성하여 주시기 바랍니다. </span
					><br />
					<!--
					<span class="dot_text" style="color: #c51f2a">
						현업 담당자 배정 후에는 신고 철회가 불가하므로 다시 확인하시고
						신청해 주시기 바랍니다.
					</span>
						-->
				</div>

				<table class="reportw_table">
					<colgroup>
						<col width="10%" />
						<col width="40%" />
						<col width="10%" />
						<col width="40%" />
					</colgroup>
					<tbody>
						<tr>
							<th>지주사 <b>*</b></th>
							<td>
								{{ this.userInfo.comOrgNm }}
							</td>
						</tr>
						<tr>
							<th>신고자 <b>*</b></th>
							<td>
								<PInputText
									v-model.trim="proposal.userNm "
									type="text"
									:disabled="isEmp"
								/> 
 							</td>
							<th>소속 <b>*</b></th>
							<td>
								<PInputText
									v-model.trim="proposal.teamNm"
									type="text"
									:disabled="isEmp"
								/>
							</td>
						</tr>
						<tr>
							<th>연락처 <b>*</b></th>
							<td class="phone_num">
								<!--								<PInputText v-model="proposal.contactNumber" type="text" />-->
								<PInputText
									:model-value="ui.tel1"
									type="text"
									maxlength="3"
									@input="updateInput($event, 1)"
								/>
								<span style="line-height: 35px">-</span>
								<PInputText
									:model-value="ui.tel2"
									type="text"
									maxlength="4"
									@input="updateInput($event, 2)"
								/>
								<span style="line-height: 35px">-</span>
								<PInputText
									:model-value="ui.tel3"
									type="text"
									maxlength="4"
									@input="updateInput($event, 3)"
								/>
							</td>
							<th>신고유형 <b>*</b></th>
							<td>
								<ul class="report_type">
									<li
										v-for="item in commonCode.prpsTypeCdList"
										:key="item.cdVal"
									>
										<PRadioButton
											v-model="proposal.prpsTypeCd"
											name="prpsTypeCd"
											:value="item.cdVal"
											:input-id="'prpsTypeCd_' + item.cdVal"
											@click="isTempPrpsType(item.cdVal)"
											/>
										<label
											:for="'prpsTypeCd_' + item.cdVal"
											style="margin-left: 5px; cursor: pointer"
										>
											{{ item.cdNm }}
										</label>
									</li>
								</ul>
							</td>
						</tr>
						<tr>
							<th>장소 <b>*</b></th>
							<td>
								<!--sujeong 
								DKH 동국 홀딩스(전체)
								DKW 동국씨엠(부산/도성센터)
								DKS 동국제강(본사/신평/포항/인천/당진)
								-->
								<PDropdown
									v-model="proposal.place1Cd"
									:options="commonCode.place1CdList"
									option-label="cdNm"
									option-value="cdVal"
									placeholder="사업장 선택"
								/>
							</td>
							<th>라인 <b>*</b></th>
							<td>
								<PDropdown
									v-model="proposal.place2Cd"
									:options="ui.places2Options"
									option-label="cdNm"
									option-value="cdVal"
									placeholder="라인 선택"
								/>
							</td>
						</tr>
						<tr>
							<th>상세장소 <b v-show="!this.tempPrpsType">*</b></th>
							<td colspan="3">
								<PInputText
									v-model="proposal.placeDetail"
									type="text"
									placeholder="개선이 필요한 영역의 장소를 상세하게 기재하여 주세요."
								/>
								<div class="txt_example">ex) A4동 중앙통로 소화관</div>
							</td>
						</tr>
						<tr>
							<th>제목 <b>*</b></th>
							<td colspan="3">
								<PInputText
									v-model="proposal.title"
									type="text"
									placeholder="제목 작성 시, 개선이 필요한 내용을 파악할 수 있도록 작성하여 주세요."
								/>
								<div class="txt_example">
									ex) A4동 중앙통로 소화관 배관 충돌개선
								</div>
							</td>
						</tr>
						<tr>
							<th>신고사항 <b v-show="!this.tempPrpsType">*</b></th>
							<td colspan="3">
								<PTextarea
									v-model="proposal.content"
									placeholder="신고내용 작성 시, 사실에 근거해 조치가 필요한 내용과 이유에 따라 가급적 구체적으로 작성하여 주세요."
								/>
								<div class="txt_example">
									ex) A4동 중앙통로 소화관 배관이 도로변으로 돌출되어 있어,
									지나가는 차량이나 지게차 등에 의해 하단부가 긁힌 흔적으로
									도색이 벗겨져있습니다.
									<br />
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;이는 자칫하면 배관 손상으로
									이어질 수 있습니다
								</div>
							</td> 
						</tr>
						<tr>
							<th>
								신고사진 <b v-show="!this.tempPrpsType">*</b>
								<br />
								&nbsp;(1~2장)
							</th>
							<td colspan="3">
								<PFileUpload
									name="images[]"
									accept="image/jpeg, image/png"
									:multiple="true"
									:max-file-size="10000000"
									:file-limit="2"
									choose-label="파일선택"
									:show-upload-button="false"
									:show-cancel-button="false"
									:invalid-file-size-message="'{0}: 파일 크기가 너무 큽니다. {1} 이하 파일을 업로드해 주세요.'"
									:invalid-file-limit-message="'파일은 {0}개까지만 업로드 가능합니다.'"
									@select="onSelectedFiles"
								>
									<template  #content="{ files, removeFileCallback }" >
 										<span v-for="(file, i) in this.images" :key="i">
											<PImage :src="file.objectURL" :alt="file.name" preview />
											<PButton
												class="p-button-text p-button-secondary p-button-rounded"
												icon="pi pi-times"
												style="display: block"
												@click="
													onRemoveTemplatingFile(files,removeFileCallback, i)
												"
											/>
										</span>
									</template>
 


									 
								</PFileUpload>
							</td>
						</tr>
						<tr rowspan="2">
							<th rowspan="2">
								첨부 파일 <b v-show="this.tempPrpsType">*</b>
								<br />
								&nbsp;(문서)
							</th>
							<td colspan="3" class="attechFileU" style="padding-bottom: 0%;border:0;">
								<PFileUpload
									name="newAttechFiles[]"
									:multiple="true"
									:max-file-size="10000000"
									:file-limit="5"
									choose-label="파일선택"
									:show-upload-button="false"
									:show-cancel-button="true"
									:invalid-file-size-message="'{0}: 파일 크기가 너무 큽니다. {1} 이하 파일을 업로드해 주세요.'"
									:invalid-file-limit-message="'파일은 {0}개까지만 업로드 가능합니다.'"
									@select="onSelectedAttechFiles"
								>
								<template #content="{ files, removeFileCallback }">
									<span v-for="(file, i) in files" :key="i" style="width: 100%;display: flex;align-items: center;">
										<i class="pi pi-file">&nbsp; <span style="text-decoration: underline;">{{ file.name }}</span></i> &nbsp;
										<PButton
											class="p-button-text p-button-secondary p-button-rounded"
											icon="pi pi-times"
											style="display: inline-flex;"
											@click="
												onRemoveTemplatingAttechFile(files, removeFileCallback, i)
											"
										/>
									</span>
								</template>
								</PFileUpload>
							</td>
						</tr>
						<tr>
							<td colspan="3" style="padding-top: 0%;">
								<div class="attechFileList">
									<span v-for="(file, i) in this.attechFiles" :key="i" style="width: 100%;display: flex;align-items: center;">
										<i class="pi pi-file">&nbsp; <span style="text-decoration: underline;">{{ file.originFileNm }}</span></i> &nbsp;
										<PButton
											class="p-button-text p-button-secondary p-button-rounded"
											icon="pi pi-times"
											style="display: inline-flex;height:25px;"
											@click="
											onRemoveOriginAttechFile(file)
											"
										/>
									</span>
								</div>
							</td>
						</tr>
						<!-- 조치완료 시 -->
						<tr>
							<th>자가조치<br />여부<b v-show="!this.tempPrpsType">*</b></th>
							<td colspan="3">
								<ul class="report_type">
									<li>
										<PRadioButton
											v-model="proposal.selfActionYn"
											name="selfActionYn"
											value="N"
											input-id="proposal-action-n"
										/>
										<label
											for="proposal-action-n"
											style="margin-left: 5px; cursor: pointer"
										>
											미조치
										</label>
									</li>
									<li>
										<PRadioButton
											v-model="proposal.selfActionYn"
											name="selfActionYn"
											value="Y"
											input-id="proposal-action-y"
										/>
										<label
											for="proposal-action-y"
											style="margin-left: 5px; cursor: pointer"
										>
											조치
										</label>
									</li>
								</ul>
							</td>
						</tr>
						<tr v-if="proposal.selfActionYn === 'Y'">
							<th>조치일자 <b>*</b></th>
							<td colspan="3">
								<PCalendar
									v-model="proposal.actionDt"
									class="period"
									date-format="yy-mm-dd"
									selection-mode="single"
								/>
							</td>
						</tr>
						<tr v-if="proposal.selfActionYn === 'Y'">
							<th>조치사항 <b>*</b></th>
							<td colspan="3">
								<PTextarea
									v-model="proposal.actionContent"
									placeholder="조치내용 작성 시, 신고내용을 바탕으로 어떠한 조치가 이루어 졌는지 구체적으로 작성하여 주세요."
								/>
								<div class="txt_example">
									ex) A4동 소화관 배관 앞에 충돌방지용 표지판을 세워두고,
									반사테이프를 부착하였습니다. 차후에는 파이프 보호용 가드레일을
									설치해줄 것을 건의했습니다.
								</div>
							</td>
						</tr>
						<tr v-if="proposal.selfActionYn === 'Y'">
							<th>
								조치사진 <b>*</b>
								<br />
								&nbsp;(1~2장)
							</th>
							<td colspan="3">
								<PFileUpload
									name="actionImages[]"
									accept="image/jpeg, image/png"
									:multiple="true"
									:max-file-size="10000000"
									:file-limit="2"
									choose-label="파일선택"
									:show-upload-button="false"
									:show-cancel-button="false"
									:invalid-file-size-message="'{0}: 파일 크기가 너무 큽니다. {1} 이하 파일을 업로드해 주세요.'"
									:invalid-file-limit-message="'파일은 {0}개까지만 업로드 가능합니다.'"
									@select="onSelectedActionImages"
								>
									<template #content="{ files, removeFileCallback }">
										<span v-for="(file, i) in files" :key="i">
											<PImage :src="file.objectURL" :alt="file.name" preview />
											<PButton
												class="p-button-text p-button-secondary p-button-rounded"
												icon="pi pi-times"
												style="display: block"
												@click="
													onRemoveActionImage(files, removeFileCallback, i)
												"
											/>
										</span>
									</template>
								</PFileUpload>
							</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- 개인정보 동의 -->
			<div id="agreement" class="agreement">
				<span>
					신고 접수에 따른 처리 및 진행상황 안내를 위해 개인정보 수집·이용에
					동의 하시겠습니까?
					<br />
					필수 동의를 거부하실 경우 신문고 서비스 이용이 제한됩니다.
				</span>
				<ul>
					<li>
						<PRadioButton
							v-model="ui.agreeYn"
							name="agreeYn"
							value="Y"
							input-id="agreeYn-Y"
						/>
						<label for="agreeYn-Y" style="margin-left: 5px; cursor: pointer">
							동의 (필수)
						</label>
					</li>
					<li>
						<PRadioButton
							v-model="ui.agreeYn"
							name="agreeYn"
							value="N"
							input-id="agreeYn-N"
						/>
						<label for="agreeYn-N" style="margin-left: 5px; cursor: pointer">
							동의 안함
						</label>
					</li>
				</ul>
			</div>

			<!-- 등록 버튼 -->
			<div class="report_btns">
				<PButton class="btn_next_lg center" label="수정" @click="update" />
			</div>
		</div>
	</div>
</template>
