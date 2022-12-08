<!-- 안전신문고 > 신고현황 -->

<script>
import { SessionUtil } from '@/utils/sessionUtil.js';
import { DateUtil } from '@/utils/dateUtil.js';

import PrpsDetailPopup from '@/views/sps/prps/popup/prpsDetailPopup';
import PrpsActionEditPopup from '@/views/sps/prps/popup/prpsActionEditPopup';
import PrpsActionPopup from '@/views/sps/prps/popup/prpsActionPopup';

export default {
	components: {
		PrpsDetailPopup,
		PrpsActionEditPopup,
		PrpsActionPopup,
	},
	data() {
		return {
			ui: {
				isDetailPopupOpen: false,
				isActionEditPopupOpen: false,
				isActionPopupOpen: false,
				totalCount: 0,
			},
			list: [],
			searchParam: {
				page: 1,
				size: 10,
				prpsTypeCd: '10',
				place1Cd: null,
				place2Cd: null,
				title: 'test',
				startDt: null,
				endDt: null,
				actionOrgId: null,
				myProposalYn: 'Y',
				myChargeYn: 'Y',
			},
			commonCode: {
				prpsStatList: [], //신고_현황_리스트

				prpsTypeCdList: [], // 신고유형
				place1CdList: [], // 장소
				place2CdList: [], // 라인
				prpsPrcsStatList: [], //신고_진행_상태_리스트
			},
			prpsDetailInfo: null,
		};
	},

	mounted() {
		this.init();
	},
	watch: {
		// 'searchParam.startDt'(newVal) {
		// 	if (this.searchParam.endDt < newVal) {
		// 		this.searchParam.endDt = newVal;
		// 	}
		// },
	},
	computed: {
		userInfo() {
			return SessionUtil.getUserInfo();
		},
		place2CdList() {
			const list =
				this.commonCode.place2CdList.find(
					(o) => o.filtVal1 === this.searchParam.place1Cd,
				)?.list ?? [];
			console.log(list);
			return list;
		},
		isEmp() {
			return this.userInfo?.memTypeCd === 'EMP';
		},
	},
	methods: {
		async init() {
			await this.initData();
			this.initCodeList();
			this.searchPrpsStat(true);
		},
		async initData() {
			//사용자_ID
			this.searchParam.userId = SessionUtil.getUserInfo().userId;
			//Calender initDt
			this.searchParam.todayDt = new Date();
			this.searchParam.lastMonth = new Date();
			this.searchParam.endDt = new Date();
			this.searchParam.startDt = new Date(
				this.searchParam.lastMonth.setMonth(
					this.searchParam.lastMonth.getMonth() - 1,
				),
			);
		},
		initCodeList() {
			// 장소_리스트
			// this.getCmonCdList('WORK_AREA_CD', this.commonCode.workAreaList);
			// 신고_진행_상태_리스트
			this.getCmonCdList(
				'PRPS_PRCS_STAT_CD',
				this.commonCode.prpsPrcsStatList,
				null,
				'Y',
			);
			this.getCmonCdList(
				'PRPS_TYPE_CD',
				this.commonCode.prpsTypeCdList,
				null,
				'Y',
			);
			this.getCmonCdList('PLACE1_CD', this.commonCode.place1CdList, null, 'Y');
			this.getCmonCdList('PLACE2_CD', this.commonCode.place2CdList, null, 'Y');
		},
		// 인덱스 목록 조회
		async getList() {
			const p = {
				...this.searchParam,
				startDt: DateUtil.getDate(this.searchParam.startDt),
				endDt: DateUtil.getDate(this.searchParam.endDt),
			};
			await this.doPost('/sps/api/proposal/getList.sp', p).then(
				(response) => {
					this.noDataBase = '';

					if (response.data.rtnCd === '00') {
						if (response.data.rtnData.resultList.length) {
							let list = response.data.rtnData.resultList;

							list.forEach((o) => {
								// o.prpsPrcsStatCdNm: this.PRPS_STEPS.find(
								// 		(o) => o.code === '' + ((i % 4) * 10 + 10),
								// ).name,
								o.prpsTypeCdNm = this.commonCode.prpsTypeCdList.find(
									(c) => c.cdVal === o.prpsTypeCd,
								);
							});

							this.list = list;

							console.log(this.list);
							this.ui.totalCount = response.data.totalCount;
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
		//신고현황 조회
		searchPrpsStat(isSearch) {
			this.commonCode.prpsStatList = [];

			for (let i = 0; i < 10; i++) {
				let prpsPrcsStatCd = '020';
				if (i === 1) {
					prpsPrcsStatCd = '030';
				} else if (i === 2) {
					prpsPrcsStatCd = '040';
				} else if (i === 3) {
					prpsPrcsStatCd = '050';
				} else if (i === 4) {
					prpsPrcsStatCd = '060';
				}
				const j = i + 1;
				const obj = {
					prpsNo: j,
					prpsRegDt: '2022-11-25',
					prpsPrcsStatCd: i,
					prpsPrcsStatCdNm: this.PRPS_STEPS.find(
						(o) => o.code === '' + ((i % 4) * 10 + 10),
					).name,
					prpsTypeCdNm: this.PRPS_TYPES.find(
						(o) => o.code === '' + ((i % 4) * 10 + 10),
					).name,
					prpsUserNm: '한세미' + j,
					workAreaCdNm: '부산공장',
					detlPlac: '용융도금기계 / 상세장소_' + j,
					prpsTitl: '라인 안전 조치가 필요하여 신고합니다_' + j,
					chrgOrgNm: '조치부서',
					chrgUserNm: '홍길동',
					realCplDt: '20221128',
				};
				this.commonCode.prpsStatList.push(obj);
			}

			return;

			this.commonCode.prpsStatList = [];

			if (isSearch) {
				this.searchParam.currentIndex = 0;
				this.searchParam.first = 0;
			}

			this.searchParam.rowCount = this.paging.rowCount;
			let searchParam = { ...this.paging, ...this.searchParam };

			searchParam.startDt = DateUtil.getDate(searchParam.startDt).replaceAll(
				'-',
				'',
			);
			searchParam.endDt = DateUtil.getDate(searchParam.endDt).replaceAll(
				'-',
				'',
			);
			if (this.searchParam.workAreaCd == '00') {
				searchParam.workAreaCd = '';
			}

			this.doPost('/sps/stat/prpsStat/searchPrpsStat.sp', searchParam).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.commonCode.prpsStatList = response.data.rtnData.resultList;
						this.searchParam.totalCount = response.data.totalCount;
					} else {
						this.searchParam.totalCount = 0;
					}
				},
			);
		},
		// 페이징
		onPage(event) {
			this.searchParam.page = event.page;
			this.getList(false);
		},
		//일자포맷('YYYY-MM-DD')
		formatDt(data) {
			return DateUtil.getDate(data);
		},
		// 상세팝업 열기
		openDetailPopup(row) {
			console.log(row);
			this.prpsDetailInfo = row;
			const cd = row.prpsPrcsStatCd;
			if (cd >= 6) {
				this.ui.isActionPopupOpen = true;
			} else if (cd === 5) {
				this.ui.isActionEditPopupOpen = true;
			} else {
				this.ui.isDetailPopupOpen = true;
			}
		},
	},
};
</script>

<template>
	<div class="w1800 center">
		<ul class="progress_status">
			<!--각 상태값에 mouseover/click 시 이미지 변경-->
			<li>
				<div class="prgrs_report"></div>
				<div>
					<span>신고</span>
					<a><b>1</b>&nbsp;건</a>
				</div>
			</li>
			<li>
				<div class="prgrs_accept"></div>
				<div>
					<span>접수</span>
					<a><b>2</b>&nbsp;건</a>
				</div>
			</li>
			<li>
				<div class="prgrs_action"></div>
				<div>
					<span>조치</span>
					<a><b>3</b>&nbsp;건</a>
				</div>
			</li>
			<li>
				<div class="prgrs_completion"></div>
				<div>
					<span>완료</span>
					<a><b>5</b>&nbsp;건</a>
				</div>
			</li>
		</ul>
		<div class="border_box_n">
			<div class="tit_d">신고현황</div>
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
						:options="commonCode.place2CdList"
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
							<label for="myProposalYn">작성</label>
						</div>
						<div class="p-field-checkbox">
							<PCheckbox
								v-model="searchParam.myChargeYn"
								input-id="myChargeYn"
								:binary="true"
								true-value="Y"
								false-value="N"
							/>
							<label for="myChargeYn">담당</label>
						</div>
					</div>
				</li>
				<li>
					<PButton
						label="검색"
						class="p-button-sm search_btn"
						@click="getList"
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
				:value="list"
				v-model:rows="paging.rowCount"
				data-key="proposalSeq"
				:first="1"
				:paginator="true"
				:rows-per-page-options="paging.rowsPerPageOptions"
				responsive-layout="scroll"
				:scrollable="true"
				scroll-height="flex"
				:lazy="true"
				:total-records="ui.totalCount"
				:resizable-columns="true"
				:row-hover="true"
				@page="onPage($event)"
			>
				<template #header>
					<!--
                    <div style="text-align:right">
                        <PButton label="신고등록" class="registration_btn p-button-sm" @click="regPrps" ></Button>
                    </div>
                    -->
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
						<PColumn header="완료일자" style="width: 7%" />
					</PRow>
				</PColumnGroup>

				<PColumn field="proposalSeq" style="width: 3.45%" />
				<PColumn style="width: 6.95%">
					<template #body="{ data }">
						<div>
							<span>{{ data.regDt }}</span>
						</div>
					</template>
				</PColumn>
				<PColumn field="stepNm" style="width: 5.25%" />
				<PColumn field="prpsTypeNm" style="width: 5.21%" />
				<PColumn field="userNm" style="width: 5.9%" />
				<PColumn field="place1Nm" style="width: 5.95%" />
				<PColumn style="width: 16.9%; align-items: baseline">
					<template #body="{ data }">
						<div>
							<span>{{ data.place2Nm }}</span>
							/
							<span>{{ data.placeDetail }}</span>
						</div>
					</template>
				</PColumn>
				<PColumn
					style="
						width: 28.48%;
						font-weight: bold;
						text-decoration: underline;
						align-items: baseline;
					"
				>
					<template #body="{ data }">
						<div>
							<a href="#none" @click.prevent="openDetailPopup(data)">
								{{ data.title }}
							</a>
						</div>
					</template>
				</PColumn>
				<PColumn field="actionOrgNm" style="width: 8.25%" />
				<PColumn field="actionUserNm" style="width: 5.91%" />
				<PColumn style="width: 6.93%">
					<template #body="{ data }">
						<div>
							<span>{{ data.completeDt }}</span>
						</div>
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

	<!-- 상세 팝업 -->
	<PrpsDetailPopup
		v-if="ui.isDetailPopupOpen"
		:item="prpsDetailInfo"
		@close="ui.isDetailPopupOpen = false"
	/>
	<!-- 조치 팝업 -->
	<PrpsActionEditPopup
		v-if="ui.isActionEditPopupOpen"
		:item="prpsDetailInfo"
		@close="ui.isActionEditPopupOpen = false"
	/>
	<!-- 조치 팝업 -->
	<PrpsActionPopup
		v-if="ui.isActionPopupOpen"
		:item="prpsDetailInfo"
		@close="ui.isActionPopupOpen = false"
	/>
</template>
