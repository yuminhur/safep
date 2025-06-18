<!-- 안전신문고 > 나의 신고 현황 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import ProposalDetailPopup from '@/views/sps/prps/popup/ProposalDetailPopup';
import ProposalActionEditPopup from '@/views/sps/prps/popup/ProposalActionEditPopup';
import ProposalActionDetailPopup from '@/views/sps/prps/popup/ProposalActionDetailPopup';
import ExcelJS from 'exceljs';

export default {
	components: {
		ProposalDetailPopup,
		ProposalActionEditPopup,
		ProposalActionDetailPopup,
	},
	data() {
		const now = new Date();
		return {
			ui: {
				places2Options: [],
				isDetailPopupOpen: false, // 신고 내용 상세팝업
				isActionEditPopupOpen: false, // 조치 내용 입력 팝업
				isActionEditPopupOpenWithUpdateMode: false, // 조치 내용 입력 팝업(수정 모드)
				isActionDetailPopupOpen: false, // 조치 내용 상세 팝업
				totalCount: 0,
				status: {},
			},
			list: [],
			searchParam: {
				page: 1,
				size: 20,
				prpsTypeCd: 'ALL',
				place1Cd: null,
				place2Cd: 'ALL',
				title: '',
				startDt: new Date(now.setMonth(now.getMonth() - 1)),
				endDt: new Date(),
				actionOrgNm: null,
				myProposalYn: 'Y',
				myChargeYn: 'Y',
				stepCd: '10',
				comOrgId: '',
			},
			commonCode: {
				prpsTypeCdList: [], // 신고유형
				place1CdList: [], // 장소
				place2CdList: [], // 라인
				prpsStepCdList: [], // 라인
			},
			popup: {
				proposalSeq: null,
				currentPage: null,
			},

			allAddYn: ''
		};
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		// 유저가 안전환경팀인지 여부
		isSafetyEnvTeam() {
			return this.userInfo.isSafetyEnvTeam;
		},
		// 유저가 본사 안전환경기획팀인지 여부
		isSafetyEnvHeadTeam() {
			return this.userInfo.isSafetyEnvHeadTeam;
		},
	},
	watch: {
		'searchParam.place1Cd'(cd) {
			if (cd !== 'ALL') {
				this.ui.places2Options = this.commonCode.place2CdList.filter((o) => {
					return o.cdVal === 'ALL' || o.filtVal1 === cd;
				});
			} else {
				this.ui.places2Options = [...this.commonCode.place2CdList];
			}
			this.searchParam.place2Cd = this.ui.places2Options[0].cdVal;
		},
	},
	mounted() {
		this.checkRoleCd();
		this.init();
	},
	methods: {

		//23.02.15.sujeong.지주사 
		checkRoleCd() {
			if (this.userInfo.roleCd == "OPER" || this.userInfo.roleCd == "SYS") {
				this.allAddYn = "ALL"
			} else {
				this.allAddYn = "N"
			}
		},
		 
 

		async init() {
			await this.initCodeList();
			await this.initData();

			await this.getList();
		},
		async initCodeList() {
			await Promise.all([
				this.getCmonCdList(
					'PRPS_TYPE_CD',
					this.commonCode.prpsTypeCdList,
					null,
					'ALL',
				),
				/*this.getCmonCdList(
					'PLACE1_CD',
					this.commonCode.place1CdList,
					null,
					'ALL',
				),*/
				 
				//23.02.15.sujeong.지주사 
				, this.getCheckCodeList(
					'PLACE1_CD',
					this.commonCode.place1CdList,
					this.userInfo.roleCd,
					this.userInfo.comOrgId,
					'Y'
				),


				this.getCmonCdList(
					'PLACE2_CD',
					this.commonCode.place2CdList,
					null,
					'ALL',
				),
				this.getCmonCdList(
					'PRPS_STEP_CD',
					this.commonCode.prpsStepCdList,
					null,
					'ALL',
				),

 			 

			]);
		},
		async initData() {

			if (this.userInfo.workArea != '') {
				this.userInfo.prpsPlace1Cd = this.userInfo.workArea
			}

			this.searchParam.place1Cd = this.userInfo.prpsPlace1Cd;
			this.searchParam.size = this.paging.rowCount;
 

		},
		// 목록 조회
		async getList(page = page) {
			console.log('this.page',page);
			if (
				this.searchParam.myProposalYn === 'N' &&
				this.searchParam.myChargeYn === 'N'
			) {
				this.searchParam.myProposalYn = 'Y';
				this.searchParam.myChargeYn = 'Y';
			}

 
			this.searchParam.page = page;
			const p = {
				...this.searchParam,
				prpsTypeCd:
					this.searchParam.prpsTypeCd === 'ALL'
						? null
						: this.searchParam.prpsTypeCd,
				place1Cd:
					this.searchParam.place1Cd === 'ALL'
						? this.searchParam.place1Cd = "ALL"
						: this.searchParam.place1Cd,
				place2Cd:
					this.searchParam.place2Cd === 'ALL'
						? null
						: this.searchParam.place2Cd,
				stepCd:
					this.searchParam.stepCd === 'ALL' ? null : this.searchParam.stepCd,
				startDt: this.getDateFormat(this.searchParam.startDt),
				endDt: this.getDateFormat(this.searchParam.endDt),
				myProposalYn: this.searchParam.myProposalYn,
				myChargeYn: this.searchParam.myChargeYn,
				comOrgId: this.userInfo.comOrgId,
			};

			 //console.log("p=" + JSON.stringify(p));
			this.doPost('/sps/api/proposal/getList.sp', p).then(
				(response) => {

 					if (response.data.rtnCd === '00') {
						this.list = response.data.rtnData.resultList;
						this.ui.totalCount = response.data.totalCount;
						if (response.data.rtnData.resultList.length) {
							this.noDataBase = '';
						} else {
							this.noDataBase = '조회된 데이터가 없습니다.';
						}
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
			this.doPost('/sps/api/proposal/getStepStatus.sp', p).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.ui.status = response.data.rtnData;

						 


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
		// 엑셀 다운로드 목록 조회
		async getExcelList() {
			if (
				this.searchParam.myProposalYn === 'N' &&
				this.searchParam.myChargeYn === 'N'
			) {
				this.searchParam.myProposalYn = 'Y';
				this.searchParam.myChargeYn = 'Y';
			}

			const p = {
				...this.searchParam,
				page: 1,
				size: 999999999,
				prpsTypeCd:
					this.searchParam.prpsTypeCd === 'ALL'
						? null
						: this.searchParam.prpsTypeCd,
				place1Cd:
					this.searchParam.place1Cd === 'ALL'
						? null
						: this.searchParam.place1Cd,
				place2Cd:
					this.searchParam.place2Cd === 'ALL'
						? null
						: this.searchParam.place2Cd,
				stepCd:
					this.searchParam.stepCd === 'ALL' ? null : this.searchParam.stepCd,
				startDt: this.getDateFormat(this.searchParam.startDt),
				endDt: this.getDateFormat(this.searchParam.endDt),
				myProposalYn: this.searchParam.myProposalYn,
				myChargeYn: this.searchParam.myChargeYn,
			};

			let list = null;
			try {
				const response = await this.doPost('/sps/api/proposal/getList.sp', p);
				if (response.data.rtnCd === '00') {
					const resultList = response.data.rtnData.resultList;
					if (resultList.length) {
						list = resultList;
					} else {
						this.alert('조회된 데이터가 없습니다.');
					}
				} else {
					this.alert(response.data.rtnMsg);
				}
			} catch (e) {
				if (e.response?.data?.rtnMsg) {
					this.alert(e.response.data.rtnMsg);
				}
			}
			return list;
		},
		// 진행스텝별 조회
		changeStepCd(stepCd) {
			this.searchParam.stepCd = stepCd;
			this.getList();
		},
		// 페이징
		onPage(event) {
			console.log('this.currentPage',this.currentPage);
			console.log('this.event.page',event.page);
			
			this.searchParam.size = event.rows;
			this.getList(event.page + 1);
		},
		// 상세팝업 열기
		openDetailPopup(data) {
			console.log('openDetailPopup', data);
			this.popup.proposalSeq = data.proposalSeq;
			this.popup.currentPage = page; 
			if (data.statusCd >= '0200' && data.statusCd < '0400') {
				// 상세 팝업
				if (data.selfActionYn === 'Y') {
					this.ui.isActionDetailPopupOpen = true;
				} else {
					this.ui.isDetailPopupOpen = true;
				}
			} else if (data.statusCd >= '0400' && data.statusCd < '0500') {
				if (
					data.actionUserId === this.userInfo.userId ||
					this.isSafetyEnvHeadTeam
				) {
					// 조치내용 입력 팝업
					this.ui.isActionEditPopupOpen = true;
				} else {
					this.ui.isDetailPopupOpen = true;
				}
			} else if (data.statusCd >= '0500' && data.statusCd <= '0700') {
				this.ui.isActionDetailPopupOpen = true;
			}
		},

		// 엑셀 다운로드
		async exportFile() {
			try {
				const list = await this.getExcelList();

				if (!list || !list.length) return;

				/*
				 * ExcelJS
				 * https://github.com/exceljs/exceljs
				 */

				const workbook = new ExcelJS.Workbook();
				workbook.creator = '안전신문고';
				workbook.lastModifiedBy = '안전신문고';
				const d = new Date();
				workbook.created = d;
				workbook.modified = d;

				workbook.addWorksheet('나의 신고현황', {
					views: [
						{
							state: 'frozen',
							xSplit: 0,
							ySplit: 1,
						},
					],
					properties: {
						// outlineLevelCol: 2,
						// outlineLevelRow: 2,
					},
				});

				const sheetOne = workbook.getWorksheet('나의 신고현황');

				// 컬럼 설정
				// header: 엑셀에 표기되는 이름
				sheetOne.columns = [
					{
						header: '신고번호',
						key: 'proposalSeq',
						width: 10,
					},
					{
						header: '등록일자',
						key: 'regDt',
						width: 12,
					},
					{
						header: '진행상태',
						key: 'stepNm',
						width: 12,
					},
					{
						header: '진행상태 코드',
						key: 'stepCd',
						width: 14,
					},
					{
						header: '상세진행상태',
						key: 'statusNm',
						width: 20,
					},
					{
						header: '상세진행상태 코드',
						key: 'statusCd',
						width: 16,
					},
					{
						header: '신고유형',
						key: 'prpsTypeNm',
						width: 10,
					},
					{
						header: '신고유형 코드',
						key: 'prpsTypeCd',
						width: 14,
					},
					{
						header: '신고자명',
						key: 'userNm',
						width: 12,
					},
					{
						header: '신고자ID',
						key: 'userId',
						width: 20,
					},
					{
						header: '사번',
						key: 'empNo',
						width: 14,
					},
					{
						header: '소속',
						key: 'orgNm',
						width: 24,
					},
					{
						header: '소속 조직코드',
						key: 'orgId',
						width: 16,
					},
					{
						header: '연락처',
						key: 'contactNumber',
						width: 16,
					},
					{
						header: '장소',
						key: 'place1Nm',
						width: 10,
					},
					{
						header: '장소 코드',
						key: 'place1Cd',
						width: 10,
					},
					{
						header: '라인',
						key: 'place2Nm',
						width: 24,
					},
					{
						header: '라인 코드',
						key: 'place2Cd',
						width: 10,
					},
					{
						header: '상세장소',
						key: 'placeDetail',
						width: 30,
					},
					{
						header: '제목',
						key: 'title',
						width: 40,
					},
					{
						header: '담당 안전환경팀',
						key: 'safetyTeamOrgNm',
						width: 24,
					},
					{
						header: '담당 안전환경팀 조직코드',
						key: 'safetyTeamOrgId',
						width: 20,
					},
					{
						header: '조치부서',
						key: 'actionOrgNm',
						width: 24,
					},
					{
						header: '조치부서 코드',
						key: 'actionOrgId',
						width: 16,
					},
					{
						header: '조치자명',
						key: 'actionUserNm',
						width: 12,
					},
					{
						header: '조치자ID',
						key: 'actionUserId',
						width: 16,
					},
					{
						header: '조치일자',
						key: 'actionDt',
						width: 12,
					},
					{
						header: '완료일자',
						key: 'completeDt',
						width: 12,
					},
				];

				list.forEach((item) => {
					sheetOne.addRow(item);
				});

				workbook.xlsx.writeBuffer().then((data) => {
					const blob = new Blob([data], {
						type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
					});
					const url = window.URL.createObjectURL(blob);
					const anchor = document.createElement('a');
					anchor.href = url;
					anchor.download = `안전신문고_나의_신고현황.xlsx`;
					anchor.click();
					window.URL.revokeObjectURL(url);
				});
			} catch (error) {
				console.error(error);
				this.alert('엑셀 파일 생성 중 오류가 발생하였습니다.');
			}
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<ul class="progress_status">
			<li>
				<div
					class="prgrs_report"
					:class="{ active: searchParam.stepCd == '10' }"
					@click="changeStepCd('10')"
				></div>
				<div>
					<span>신고</span>
					<a href="#" @click.prevent="changeStepCd('10')">
						<b>{{ ui.status.statusCd10 }}</b> 건
					</a>
				</div>
			</li>
			<li>
				<div
					class="prgrs_accept"
					:class="{ active: searchParam.stepCd == '20' }"
					@click="changeStepCd('20')"
				></div>
				<div>
					<span>접수</span>
					<a href="#" @click.prevent="changeStepCd('20')">
						<b>{{ ui.status.statusCd20 }}</b> 건
					</a>
				</div>
			</li>
			<li>
				<div
					class="prgrs_action"
					:class="{ active: searchParam.stepCd == '30' }"
					@click="changeStepCd('30')"
				></div>
				<div>
					<span>조치</span>
					<a href="#" @click.prevent="changeStepCd('30')">
						<b>{{ ui.status.statusCd30 }}</b> 건
					</a>
				</div>
			</li>
			<li>
				<div
					class="prgrs_completion" 
					:class="{ active: searchParam.stepCd == '40' }"
					@click="changeStepCd('40')"
				></div>
				<div>
					<span>완료</span>
					<a href="#" @click.prevent="changeStepCd('40')">
						<b>{{ ui.status.statusCd40 }}</b> 건
					</a>
				</div>
			</li>
		</ul>
		<div class="border_box_n">
			<div class="tit_d">나의 신고현황</div>
			<ul class="search_list prpsstat">
				<li style="width: 200px">
					<span class="dot_text">제목</span><br />
					<PInputText
						v-model="searchParam.title"
						type="text"
						placeholder="제목"
					/>
				</li>
				<li style="width: 120px">
					<span class="dot_text">장소</span><br />
					<PDropdown
						v-model="searchParam.place1Cd"
						placeholder="장소"
						:options="commonCode.place1CdList"
						option-label="cdNm"
						option-value="cdVal"
					/>
				</li>
				<li style="width: 120px">
					<span class="dot_text">라인</span><br />
					<PDropdown
						v-model="searchParam.place2Cd"
						placeholder="장소"
						:options="ui.places2Options"
						option-label="cdNm"
						option-value="cdVal"
					/>
				</li>
				<li>
					<span class="dot_text">신고유형</span><br />
					<PDropdown
						v-model="searchParam.prpsTypeCd"
						placeholder="신고유형"
						:options="commonCode.prpsTypeCdList"
						option-label="cdNm"
						option-value="cdVal"
					/>
				</li>
				<!--				<li>-->
				<!--					<span class="dot_text">진행상태</span><br />-->
				<!--					<PDropdown-->
				<!--						v-model="searchParam.stepCd"-->
				<!--						placeholder="신고유형"-->
				<!--						:options="commonCode.prpsStepCdList"-->
				<!--						option-label="cdNm"-->
				<!--						option-value="cdVal"-->
				<!--					/>-->
				<!--				</li>-->
				<li>
					<span class="dot_text">조치부서</span><br />
					<PInputText
						v-model="searchParam.actionOrgNm"
						type="text"
						placeholder="조치부서"
					/>
				</li>
				<li>
					<span class="dot_text">등록일자</span><br />
					<PCalendar
						v-model="searchParam.startDt"
						class="period"
						date-format="yy-mm-dd"
						:max-date="searchParam.endDt"
						selection-mode="single"
						placeholder="신고등록일자(From)"
					/>
				</li>
				<li>
					<PCalendar
						v-model="searchParam.endDt"
						class="period"
						date-format="yy-mm-dd"
						:min-date="searchParam.startDt"
						selection-mode="single"
						style="margin-top: 29px"
						placeholder="신고등록일자(To)"
					/>
				</li>
				<li class="checkbox_list">
					<div class="checkbox_wrap">
						<div class="p-field-checkbox">
							<PCheckbox
								v-model="searchParam.myProposalYn"
								input-id="myProposalYn"
								:binary="true"
								true-value="Y"
								false-value="N"
							/>
							<label for="myProposalYn">나의 신고</label>
						</div>
						<div class="p-field-checkbox">
							<PCheckbox
								v-model="searchParam.myChargeYn"
								input-id="myChargeYn"
								:binary="true"
								true-value="Y"
								false-value="N"
							/>
							<label for="myChargeYn">담당 신고</label>
						</div>
					</div>
				</li>
				<li>
					<PButton
						label="검색"
						class="p-button-sm search_btn"
						@click="getList()"
					/>
				</li>
			</ul>
		</div>
		<div
			class="border_box test"
			style="height: calc(100vh - 470px); overflow-y: auto"
		>
			<PDataTable
				ref="table"
				v-model:rows="searchParam.size"
				:value="list"
				data-key="proposalSeq"
				:paginator="true"
				:rows-per-page-options="paging.rowsPerPageOptions"
				responsive-layout="scroll"
				:scrollable="true"
				scroll-height="flex"
				:lazy="true"
				:total-records="ui.totalCount"
				:resizable-columns="true"
				:row-hover="true"
				@page="onPage"
			>
				<template #header>
					<div class="excel_btn" style="float: right">
						<PButton
							v-if="isSafetyEnvTeam"
							type="button"
							label="Excel download"
							icon="pi pi-file-excel"
							@click="exportFile"
						/>
					</div>
				</template>
				<PColumnGroup type="header">
					<PRow>
						<PColumn header="번호" style="width: 3.5%" />
						<PColumn header="등록일자" style="width: 7%" />
						<PColumn header="진행상태" style="width: 5.3%" />
						<PColumn header="신고유형" style="width: 5.3%" />
						<PColumn header="신고자" style="width: 6%" />
						<PColumn header="장소" style="width: 6%" />
						<PColumn header="라인/상세장소" style="width: 17%" />
						<PColumn header="제목" style="width: 28.6%" />
						<PColumn header="조치부서" style="width: 8.3%" />
						<PColumn header="조치자" style="width: 6%" />
						<PColumn header="조치일자" style="width: 7%" />
					</PRow>
				</PColumnGroup>
 
				<PColumn field="proposalSeq" style="width: 3.5%" />
				<PColumn field="regDt" style="width: 7%" />
				<PColumn field="stepNm" style="width: 5.3%" />
				<PColumn field="prpsTypeNm" style="width: 5.3%" />
				<PColumn field="userNm" style="
						width: 6%;
						align-items: baseline;
						text-overflow: ellipsis;
						display: block;
						text-align: center;
				" />
				<PColumn field="place1Nm" style="width: 6%" />
				<PColumn
					style="
						width: 17%;
						align-items: baseline;
						display: block;
						text-overflow: ellipsis;
						text-align: left;
					"
				>
					<template #body="{ data }">
						{{ data.place2Nm }} / {{ data.placeDetail }}
					</template>
				</PColumn>
				<PColumn
					style="
						width: 28.6%;
						font-weight: bold;
						text-decoration: underline;
						align-items: baseline;
						text-overflow: ellipsis;
						display: block;
						text-align: left;
					"
				>
					<template #body="{ data }">
						<a href="#none" @click.prevent="openDetailPopup(data)">
							{{ data.title }}
						</a>
					</template>
				</PColumn>
				<PColumn field="actionOrgNm" style="width: 8.3%" />
				<PColumn field="actionUserNm" style="
						width: 6%;
						align-items: baseline;
						text-overflow: ellipsis;
						display: block;
						text-align: center;
				" />
				<PColumn field="actionDt" style="width: 7%" />
				<template #empty>
					<div
						class="nodata_alret"
						style="background-color: #fff; margin-top: 20px"
					>
						{{ paging.noData }}
					</div>
				</template>
			</PDataTable>
		</div>
	</div>

	<!-- 상세 팝업 -->
	<ProposalDetailPopup
		v-if="ui.isDetailPopupOpen"
		:proposal-seq="popup.proposalSeq"
		:current-page="popup.currentPage"
		@close="
			getList;
			ui.isDetailPopupOpen = false;
		"
	/>
	<!-- 조치 팝업 -->
	<ProposalActionEditPopup
		v-if="ui.isActionEditPopupOpen"
		:proposal-seq="popup.proposalSeq"
		:current-page="popup.currentPage"
		:is-update="ui.isActionEditPopupOpenWithUpdateMode"
		@close="
			getList;
			ui.isActionEditPopupOpen = false;
			ui.isActionEditPopupOpenWithUpdateMode = false;
		"
	/>
	<!-- 조치 팝업 -->
	<ProposalActionDetailPopup
		v-if="ui.isActionDetailPopupOpen"
		:proposal-seq="popup.proposalSeq"
		:current-page="popup.currentPage"
		@edit="
			ui.isActionDetailPopupOpen = false;
			ui.isActionEditPopupOpen = true;
			ui.isActionEditPopupOpenWithUpdateMode = true;
		"
		@close="
			getList;
			ui.isActionDetailPopupOpen = false;
		"
	/>
</template>
