<template>
	<!-- 등록 완료 화면 -->
	<div class="cont_s" v-if="ui.isCompleted">
		<div class="w1200 survey_end center">
			<div class="tit_b">
				신고 등록이 완료되었습니다.
				<span class="sub_tit_b">안전한 작업장을 위한 소중한 신고 감사드립니다.</span>
			</div>
			<br />
			<router-link to="/sps/stat/prpsStat" class="btn_next_lg center">
				신고현황
			</router-link>
		</div>
	</div>

	<!-- 등록 화면 -->
	<div class="cont" v-else>
		<div class="w1200">
			<div class="tit_a center">신고하기</div>
			<br />
			<div class="border_box" style="padding: 35px 45px 45px">
				<div class="report_caution">
					<span class="dot_text"
						>안전신문고는 전 근로자를 대상으로 하는 동국제강의 안전보건에 관한
						제보 공간으로, 제보사항은 안전보건의 목적으로만 활용됩니다.</span
					><br />
					<span class="dot_text"
						>근로자의 소중한 안전신고를 통해 동국제강의 안전보건 수준 향상에
						활용하고자 하오니 적극적인 협조바랍니다.</span
					><br />
					<span class="dot_text"
						>자료가 부정하거나 사실에 근거하지 않은 내용은 처리되지 않으니
						구체적으로 작성하여 주시기 바랍니다.</span
					><br />
					<span class="dot_text" style="color: #c51f2a"
						>현업 담당자 배정 후에는 신고 철회가 불가하므로 다시 확인하시고
						신청해 주시기 바랍니다.</span
					>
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
							<!--              this.prpsInfo.prprDvsnOrgId = userInfo.orgId;-->
							<!--              this.prpsInfo.prprDvsnOrgNm = userInfo.orgNm;-->
							<!--              this.prpsInfo.prprMailAddr = userInfo.email;-->
							<!--              this.prpsInfo.prpsUserId = userInfo.userId;-->
							<!--              this.prpsInfo.prpsUserNm = userInfo.empNm;-->
							<!--              this.prpsInfo.blngOrgNm1 = userInfo.blngOrgNm1;-->
							<!--              this.prpsInfo.blngOrgNm2 = userInfo.blngOrgNm2;-->
							<!--              this.prpsInfo.blngOrgNm3 = userInfo.blngOrgNm3;-->

							<th>신고자 <b>*</b></th>
							<td>
								<PInputText
									v-model="prpsInfo.prpsUserNm"
									type="text"
									disabled
								/>
							</td>
							<th>소속 <b>*</b></th>
							<td>
								<PInputText v-model="prpsInfo.blngOrg" type="text" disabled />
							</td>
						</tr>
						<tr>
							<th>연락처 <b>*</b></th>
							<td class="phone_num">
								<!--								<PDropdown :disabled="disableYn" placeholder="010" />-->
								<PInputText v-model="prpsInfo.tel1" type="text" />
								<span style="line-height: 30px">-</span>
								<PInputText v-model="prpsInfo.tel2" type="text" />
								<span style="line-height: 30px">-</span>
								<PInputText v-model="prpsInfo.tel3" type="text" />
							</td>
							<th>신고유형 <b>*</b></th>
							<td>
								<ul class="report_type">
									<li v-for="item in PRPS_TYPES" :key="item.code">
										<PRadioButton
											v-model="prpsInfo.prpsTypeCd"
											name="prpsTypeCd"
											:value="item.code"
											:input-id="'prpsTypeCd_' + item.code"
										/>
										<label
											:for="'prpsTypeCd_' + item.code"
											style="margin-left: 5px; cursor: pointer"
										>
											{{ item.name }}
										</label>
									</li>
								</ul>
							</td>
						</tr>
						<tr>
							<th>장소 <b>*</b></th><!--계정정보따라 자동으로 맵핑..될 수 있..?-->
							<td>
								<PDropdown
									v-model="prpsInfo.place1"
									:options="PLACES_1"
									option-label="name"
									option-value="code"
									placeholder="사업장 선택"
								/>
							</td>
							<th>라인 <b>*</b></th>
							<td>
								<PDropdown
									v-model="prpsInfo.place2"
									:options="places2"
									option-label="name"
									option-value="code"
									placeholder="라인 선택"
								/>
							</td>
						</tr>
						<tr>
							<th>상세장소 <b>*</b></th>
							<td colspan="3">
								<PInputText
									v-model="prpsInfo.place3"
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
									v-model="prpsInfo.prpsTitl"
									type="text"
									placeholder="제목 작성 시, 개선이 필요한 내용을 파악할 수 있도록 작성하여 주세요."
								/>
								<div class="txt_example">ex) A4동 중앙통로 소화관 배관 충돌개선</div>
							</td>
						</tr>
						<tr>
							<th>신고사항<b>*</b></th>
							<td colspan="3">
								<PTextarea
									v-model="prpsInfo.prpsCntn"
									placeholder="신고내용 작성 시, 사실에 근거해 조치가 필요한 내용과 이유에 따라 가급적 구체적으로 작성하여 주세요."
								/>
								<div class="txt_example">
									ex) A4동 중앙통로 소화관 배관이 도로변으로 돌출되어 있어, 지나가는 차량이나 지게차 등에 의해 하단부가 긁힌 흔적으로 도색이 벗겨져있습니다.
									<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;이는 자칫하면 배관 손상으로 이어질 수 있습니다
								</div>
							</td>
						</tr>
						<tr>
							<th>신고사진 <b>*</b></th>
							<td colspan="3">
								<PFileUpload
									name="demo[]"
									url="https://www.primefaces.org/upload.php"
									:multiple="true"
									accept="image/*"
									:max-file-size="10000000"
									:choose-label="'파일선택'"
									:show-upload-button="false"
									:show-cancel-button="false"
									@upload="onAdvancedUpload($event)"
									@select="onSelectedFiles"
								>
									<template #content="{ files, uploadedFiles }">
										<span v-for="file in files" :key="file">
											<PImage :src="file.objectURL" :alt="file.name" preview />
											<PButton
												class="p-button-text p-button-secondary p-button-rounded"
												icon="pi pi-times"
												style="display: block"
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
							v-model="prpsInfo.agreeYn"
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
							v-model="prpsInfo.agreeYn"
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
				<PButton class="btn_next_lg center" label="등록" @click="save" />
			</div>
		</div>
	</div>
</template>

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';
import { DateUtil } from '@/utils/dateUtil.js';

export default {
	components: {},
	data: function () {
		return {
			ui: {
				isCompleted: false, // 등록 완료 여부
			},
			params: {
				prpsNo: '',
				prpsPrcsStatCd: '00',
			},
			prpsInfo: {
				prpsNo: '',
				prpsPrcsStatCd: '00',
				prprDvsnOrgId: '',
				prprDvsnOrgNm: '',
				prprMailAddr: '',
				prpsUserId: '',
				prpsUserNm: '',

				prpsTypeCd: '10', // 연락처
				safeGradCd: '',
				workAreaCd: '',
				detlPlac: '',
				myImprYn: 'N',

				prpsTitl: '', // 제목
				prpsCntn: '', // 신고내용

				imprPlan: '',
				imprBefrCntn: '',
				imprAftrCntn: '',
				prpsRegDt: '',
				epctCplDt: '',
				realCplDt: '',

				// 소속
				blngOrg: '',
				blngOrgNm1: '',
				blngOrgNm2: '',
				blngOrgNm3: '',

				// 연락처
				tel1: '',
				tel2: '',
				tel3: '',

				place1: '', // 장소
				place2: '', // 라인
				place3: '', // 상세장소

				chrgOrgId: '',
				chrgOrgNm: '',
				chrgUserId: '',
				chrgUserNm: '',
				altnDt: '',
				aprvYn: 'N',

				prcsStatSeq: '',
				gradChngSeq: '',
				aprvSeq: '',
				altnSeq: '',
				delFileList: [],

				agreeYn: '', // 동의여부
			},
			curDate: '',
			prpsCntnFileList: [],
			imprBefrFileList: [],
			imprAftrFileList: [],
			atchFileList: [],
			delFileList: [],
			panel: {
				visible: {
					userInfo: true,
					prpsClas: true,
					prpsCntn: true,
					chrgInfo: false,
					imprBefr: false,
					imprAftr: false,
					atchFile: true,
					btnArea: true,
					btnDrop: false,
					tmpSave: false,
					btnSave: false,
					btnAprv: false,
				},
				disable: {
					userInfo: true,
					prpsClas: true,
					prpsCntn: true,
					chrgInfo: true,
					imprBefr: true,
					imprAftr: true,
					atchFile: true,
					btnArea: true,
				},
			},
			popup: {
				aprvHist: false,
				prcsHist: false,
				grdeHist: false,
				altnHist: false,
				AltnTree: false,
			},
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		places2() {
			const list =
				this.PLACES_2.find((o) => o.parentCode === this.prpsInfo.place1)
					?.list ?? [];
			console.log(list);
			return list;
		},
	},
	watch: {},
	mounted: function () {
		this.init();
	},
	methods: {
		init() {
			this.initData();
		},
		initData() {
			const userInfo = SessionUtil.getUserInfo();

			console.log(userInfo);

			this.prpsInfo.prprDvsnOrgId = userInfo.orgId;
			this.prpsInfo.prprDvsnOrgNm = userInfo.orgNm;
			this.prpsInfo.prprMailAddr = userInfo.email;
			this.prpsInfo.prpsUserId = userInfo.userId;
			this.prpsInfo.prpsUserNm = userInfo.empNm;
			this.prpsInfo.blngOrg = userInfo.blngOrg;
			this.prpsInfo.blngOrgNm1 = userInfo.blngOrgNm1;
			this.prpsInfo.blngOrgNm2 = userInfo.blngOrgNm2;
			this.prpsInfo.blngOrgNm3 = userInfo.blngOrgNm3;
		},

		save() {
			if (!this.validateForm()) return;

			this.alert('등록되었습니다.');
			this.ui.isCompleted = true;
		},
		validateForm() {
			const data = this.prpsInfo;
			let b = true;

			if (data.agreeYn !== 'Y') {
				this.alert('개인정보 수집·이용에 동의해 주세요.');
				document.getElementById('agreement').focus();
				b = false;
			}
			return b;
		},

		dropPrpsRegInfo() {
			this.prpsInfo.prpsPrcsStatCd = '900';
			this.savePrpsRegInfo(this.prpsInfo.prpsPrcsStatCd);
		},
		tempPrpsRegInfo() {
			this.prpsInfo.prpsPrcsStatCd = '010';
			this.savePrpsRegInfo(this.prpsInfo.prpsPrcsStatCd);
		},
		aprvPrpsRegInfo() {
			this.prpsInfo.aprvYn = 'Y';
			this.savePrpsRegInfo(this.prpsInfo.prpsPrcsStatCd);
		},
		regiPrpsRegInfo() {
			if (
				this.prpsInfo.prpsPrcsStatCd == '010' ||
				this.prpsInfo.prpsPrcsStatCd == '020'
			) {
				this.prpsInfo.prpsPrcsStatCd = '020';
			}

			this.savePrpsRegInfo(this.prpsInfo.prpsPrcsStatCd);
		},
		async savePrpsRegInfo(prpsPrcsStatCd) {
			// validation
			if (!this.validateForm(prpsPrcsStatCd)) {
				return false;
			}

			if (!this.prpsInfo.prpsNo) {
				this.setPrevSeq();
			}

			const formData = new FormData();

			this.prpsCntnFileList.forEach((item) =>
				formData.append('cntnFiles', item),
			);
			this.imprBefrFileList.forEach((item) =>
				formData.append('befrFiles', item),
			);
			this.imprAftrFileList.forEach((item) =>
				formData.append('aftrFiles', item),
			);
			this.atchFileList.forEach((item) => formData.append('atchFiles', item));

			// this.prpsInfo.prpsPrcsStatCd = prpsPrcsStatCd;
			this.prpsInfo.prpsRegDt = DateUtil.getFormatDate(
				this.prpsInfo.prpsRegDt,
				'YYYYMMDD',
			);
			this.prpsInfo.epctCplDt = DateUtil.getFormatDate(
				this.prpsInfo.epctCplDt,
				'YYYYMMDD',
			);
			this.prpsInfo.realCplDt = DateUtil.getFormatDate(
				this.prpsInfo.realCplDt,
				'YYYYMMDD',
			);

			formData.append(
				'params',
				new Blob([JSON.stringify(this.prpsInfo)], {
					type: 'application/json',
				}),
			);

			console.log('jcw 저장 전 this.prpsInfo :: ', this.prpsInfo);

			await this.doPostForm('/sps/prps/prpsReg/savePrpsRegInfo.sp', formData, {
				headers: { 'Content-Type': 'multipart/form-data' },
			}).then(function (response) {
				if (response.data.rtnCd === '00') {
					console.log(response);
					this.alert('저장되었습니다.');
				} else {
					console.log(response);
					this.alert(response.data.rtnMsg);
				}
			});
			this.searchPrpsRegInfo();
		},
		deletePrpsInfo() {
			if (
				this.params.prpsPrcsStatCd !== '010' &&
				this.params.prpsPrcsStatCd !== '020'
			) {
				this.alert('해당 제안은 삭제할 수 없습니다.');
				return false;
			}

			const params = _.cloneDeep(this.params);

			this.doPost('/sps/prps/prpsReg/deletePrpsRegInfo.sp', params).then(
				function (response) {
					if (response.data.rtnCd === '00') {
						this.alert('삭제되었습니다.');
					} else {
						this.alert(response.data.rtnMsg);
					}
				},
			);
		},

		clearImprData() {
			this.prpsInfo.chrgOrgId = '';
			this.prpsInfo.chrgOrgNm = '';
			this.prpsInfo.chrgUserId = '';
			this.prpsInfo.chrgUserNm = '';
			this.prpsInfo.epctCplDt = '';
			this.prpsInfo.realCplDt = '';
			this.prpsInfo.imprPlan = '';
			this.prpsInfo.imprBefrCntn = '';
			this.prpsInfo.imprAftrCntn = '';

			// this.prpsCntnFileList      = [];
			this.imprBefrFileList = [];
			this.imprAftrFileList = [];
			// this.atchFileList          = [];
		},
		setPrevSeq() {
			this.prpsInfo.aprvSeq = 0;
			this.prpsInfo.altnSeq = 0;
			this.prpsInfo.prcsStatSeq = 0;
			this.prpsInfo.gradChngSeq = 0;
		},
		resultSetFile(resultFile) {
			$.each(resultFile.filesList, function (index, item) {
				_.filter(resultFile.filesNo, function (fileNo) {
					if (fileNo.fileNo == item.fileNo && fileNo.imgTypeCd == 'CNTN') {
						this.prpsCntnFileList.push({
							fileNo: fileNo.fileNo,
							name: item.logiFileNm,
							objectURL: item.fileRout + item.phgiFileNm,
							type: item.extNm,
						});
					} else if (
						fileNo.fileNo == item.fileNo &&
						fileNo.imgTypeCd == 'BEFR'
					) {
						this.imprBefrFileList.push({
							fileNo: fileNo.fileNo,
							name: item.logiFileNm,
							objectURL: item.fileRout + item.phgiFileNm,
							type: item.extNm,
						});
					} else if (
						fileNo.fileNo == item.fileNo &&
						fileNo.imgTypeCd == 'AFTR'
					) {
						this.imprAftrFileList.push({
							fileNo: fileNo.fileNo,
							name: item.logiFileNm,
							objectURL: item.fileRout + item.phgiFileNm,
							type: item.extNm,
						});
					} else if (
						fileNo.fileNo == item.fileNo &&
						fileNo.imgTypeCd == 'ATCH'
					) {
						this.atchFileList.push({
							fileNo: fileNo.fileNo,
							name: item.logiFileNm,
							objectURL: item.fileRout + item.phgiFileNm,
							type: item.extNm,
						});
					}
				});
			});
		},
		deleteFile() {
			this.prpsInfo.delFileList = this.delFileList;
		},
		openPopup(div) {
			if (div === 'aprvHist') {
				this.$refs.aprvHist.setParam(this.params.prpsNo);
			} else if (div === 'prcsHist') {
				this.$refs.prcsHist.setParam(this.params.prpsNo);
			} else if (div === 'grdeHist') {
				this.$refs.grdeHist.setParam(this.params.prpsNo);
			} else if (div === 'altnHist') {
				this.$refs.altnHist.setParam(this.params.prpsNo);
			} else if (div === 'altnTree') {
			}

			this.popup[div] = true;
		},
		closePopup(div) {
			this.popup[div] = false;
		},

		onSelectedFiles(event) {
			this.files = event.files;
			// this.files.forEach((file) => {
			// 	this.totalSize += parseInt(this.formatSize(file.size));
			// });
			console.log(this.files);
		},
		onAdvancedUpload() {
			this.$toast.add({
				severity: 'info',
				summary: 'Success',
				detail: 'File Uploaded',
				life: 3000,
			});
		},
	},
};
</script>
