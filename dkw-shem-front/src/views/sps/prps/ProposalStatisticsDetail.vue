<!-- 안전신문고 > 사업장 신고현황 통계 > 공장별 상세 화면 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';

import ProposalDetailPopup from '@/views/sps/prps/popup/ProposalDetailPopup';
import ProposalActionEditPopup from '@/views/sps/prps/popup/ProposalActionEditPopup';
import ProposalActionDetailPopup from '@/views/sps/prps/popup/ProposalActionDetailPopup';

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
			},
			orgStatusList: [],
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
				stepCd: 'ALL',
			},
			commonCode: {
				prpsTypeCdList: [], // 신고유형
				place1CdList: [], // 장소
				place2CdList: [], // 라인
				prpsStepCdList: [], // 라인
			},
			popup: {
				proposalSeq: null,
			},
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
		place1Nm() {
			return this.commonCode.place1CdList.find(
				(p) => p.cdVal === this.$route.params.place1Cd,
			)?.cdNm;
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
		this.init();
	},
	methods: {
		async init() {
			await this.initCodeList();
			await this.initData();

			this.getOrgStatus();
			this.getList();
		},
		async initCodeList() {
			await Promise.all([
				this.getCmonCdList(
					'PRPS_TYPE_CD',
					this.commonCode.prpsTypeCdList,
					null,
					'ALL',
				),
				this.getCmonCdList(
					'PLACE1_CD',
					this.commonCode.place1CdList,
					null,
					'ALL',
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
			this.searchParam.place1Cd = this.$route.params.place1Cd;
			this.searchParam.size = this.paging.rowCount;
		},
		// 현황 데이터 조회
		async getOrgStatus() {
			await this.doPost('/sps/api/proposal/getOrgStepStatusByPlace1Cd.sp', {
				place1Cd: this.searchParam.place1Cd,
			}).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.orgStatusList = response.data.rtnData.statusList;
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
		// 목록 조회
		async getList(page = 1) {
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
		},
		// 페이징
		onPage(event) {
			this.searchParam.size = event.rows;
			this.getList(event.page + 1);
		},
		// 상세팝업 열기
		openDetailPopup(data) {
			// console.log('openDetailPopup', data);
			this.popup.proposalSeq = data.proposalSeq;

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
	},
};
</script>

<template>
	<div class="w1800 center">
		<div class="statsdetail_wrap">
			<div class="left">
				<div class="border_box">
					<div class="tit_d">조치 부서별 진행현황 ({{ place1Nm }})</div>

					<PDataTable
						ref="table"
						v-model:rows="searchParam.size"
						:value="orgStatusList"
						:paginator="false"
						:rows-per-page-options="paging.rowsPerPageOptions"
						responsive-layout="scroll"
						:scrollable="true"
						scroll-height="flex"
						:lazy="true"
						:total-records="ui.totalCount"
						:resizable-columns="true"
						:row-hover="true"
						style="height: calc(100vh - 310px)"
						@page="onPage"
					>
						<PColumnGroup type="header">
							<PRow>
								<PColumn header="부서" style="width: 30%" />
								<PColumn header="접수" style="width: 17.5%" />
								<PColumn header="조치" style="width: 17.5%" />
								<PColumn header="완료" style="width: 17.5%" />
								<PColumn header="개선율" style="width: 17.5%" />
							</PRow>
						</PColumnGroup>
						<PColumn field="actionOrgNm" style="width: 30%" />
						<PColumn field="statusCd20" style="width: 17.5%" />
						<PColumn field="statusCd30" style="width: 17.5%" />
						<PColumn field="statusCd40" style="width: 17.5%" />
						<PColumn field="improvementRate" style="width: 17.5%">
							<template #body="{ data }">
								{{ data.improvementRate }}%
							</template>
						</PColumn>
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

			<div class="right">
				<div class="border_box" style="margin-bottom: 13px">
					<ul class="search_list prpsstat">
						<li>
							<span class="dot_text">진행상태</span><br />
							<PDropdown
								v-model="searchParam.stepCd"
								:options="commonCode.prpsStepCdList"
								option-label="cdNm"
								option-value="cdVal"
								placeholder="진행상태"
							/>
						</li>
						<li style="width: 200px">
							<span class="dot_text">제목</span><br />
							<PInputText
								v-model="searchParam.title"
								type="text"
								placeholder="제목"
							/>
						</li>
						<li>
							<span class="dot_text">라인</span><br />
							<PDropdown
								v-model="searchParam.place2Cd"
								:options="ui.places2Options"
								option-label="cdNm"
								option-value="cdVal"
								placeholder="라인"
							/>
						</li>
						<li>
							<span class="dot_text">신고유형</span><br />
							<PDropdown
								v-model="searchParam.prpsTypeCd"
								:options="commonCode.prpsTypeCdList"
								option-label="cdNm"
								option-value="cdVal"
								placeholder="신고유형"
							/>
						</li>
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
								selection-mode="single"
								:max-date="searchParam.endDt"
								placeholder="신고등록일자(From)"
							/>
						</li>
						<li>
							<PCalendar
								v-model="searchParam.endDt"
								class="period"
								date-format="yy-mm-dd"
								selection-mode="single"
								:min-date="searchParam.startDt"
								placeholder="신고등록일자(To)"
								style="margin-top: 29px"
							/>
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

				<div class="border_box">
					<!--해당 사업장 데이터만 노출-->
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
						<PColumnGroup type="header">
							<PRow>
								<PColumn header="번호" style="width: 3.5%" />
								<PColumn header="등록일자" style="width: 7%" />
								<PColumn header="진행상태" style="width: 5.3%" />
								<PColumn header="신고유형" style="width: 5.3%" />
								<PColumn header="신고자" style="width: 8%" />
								<PColumn header="장소" style="width: 6%" />
								<PColumn header="라인/상세장소" style="width: 16%" />
								<PColumn header="제목" style="width: 25.6%" />
								<PColumn header="조치부서" style="width: 8.3%" />
								<PColumn header="조치자" style="width: 8%" />
								<PColumn header="조치일자" style="width: 7%" />
							</PRow>
						</PColumnGroup>

						<PColumn field="proposalSeq" style="width: 3.55%" />
						<PColumn field="regDt" style="width: 6.98%" />
						<PColumn field="stepNm" style="width: 5.29%" />
						<PColumn field="prpsTypeNm" style="width: 5.3%" />
						<PColumn field="userNm"
								style="
									width: 8%;
									align-items: baseline;
									text-overflow: ellipsis;
									display: block;
									text-align: center;
								"
						/>
						<PColumn field="place1Nm" style="width: 6.01%" />
						<PColumn
							style="
								width: 16.01%;
								align-items: baseline;
								text-overflow: ellipsis;
								display: block;
								text-align: left;
							"
						>
							<template #body="{ data }">
								{{ data.place2Nm }} / {{ data.placeDetail }}
							</template>
						</PColumn>
						<PColumn
							style="
								width: 25.59%;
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
						<PColumn field="actionOrgNm" style="
									width: 8.3%;
									align-items: baseline;
									text-overflow: ellipsis;
									display: block;
									text-align: center;
								"
						 />
						<PColumn field="actionUserNm" style="
									width: 8%;
									align-items: baseline;
									text-overflow: ellipsis;
									display: block;
									text-align: center;
									"
						/>
						<PColumn field="actionDt" style="width: 6.93%" />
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
		</div>
	</div>

	<!-- 상세 팝업 -->
	<ProposalDetailPopup
		v-if="ui.isDetailPopupOpen"
		:proposal-seq="popup.proposalSeq"
		@close="
			getList(searchParam.page);
			ui.isDetailPopupOpen = false;
		"
	/>
	<!-- 조치 팝업 -->
	<ProposalActionEditPopup
		v-if="ui.isActionEditPopupOpen"
		:proposal-seq="popup.proposalSeq"
		:is-update="ui.isActionEditPopupOpenWithUpdateMode"
		@close="
			getList(searchParam.page);
			ui.isActionEditPopupOpen = false;
			ui.isActionEditPopupOpenWithUpdateMode = false;
		"
	/>
	<!-- 조치 팝업 -->
	<ProposalActionDetailPopup
		v-if="ui.isActionDetailPopupOpen"
		:proposal-seq="popup.proposalSeq"
		@edit="
			ui.isActionDetailPopupOpen = false;
			ui.isActionEditPopupOpen = true;
			ui.isActionEditPopupOpenWithUpdateMode = true;
		"
		@close="
			getList(searchParam.page);
			ui.isActionDetailPopupOpen = false;
		"
	/>
</template>
