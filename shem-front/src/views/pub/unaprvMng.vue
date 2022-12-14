<script>
import { SessionUtil } from '@/utils/sessionUtil.js';
import { DateUtil } from '@/utils/dateUtil.js';

import PrpsDetailPopup from '@/views/sps/prps/popup/prpsDetailPopup';
import PrpsActionEditPopup from '@/views/sps/prps/popup/prpsActionEditPopup';
import PrpsActionPopup from '@/views/sps/prps/popup/prpsActionPopup';

import Checkbox from 'primevue/checkbox';

export default {
	components: { PrpsDetailPopup, PrpsActionEditPopup, PrpsActionPopup, Checkbox },
	data() {
		return {
			ui: {
				isDetailPopupOpen: false,
				isActionEditPopupOpen: false,
				isActionPopupOpen: false,
			},
			params: {
				paging: 'Y',
				currentIndex: 0,
				totalCount: 0,
				first: 0,
				rowCount: 0,
				userId: '', //사용자_ID
				prpsNo: '', //제안_번호
				workAreaCd: '00', //장소_코드
				safeGradCd: '', //안전_등급_코드
				prpsTypeCd: '', //제안_유형_코드
				chrgOrgNm: '', //담당_부서_명
				prpsPrcsStatCd: '', //제안_진행_상태_코드
				prpsRegDtFr: null, //제안_등록_일자_FR
				prpsRegDtTo: null, //제안_등록_일자_TO
				myRegChkYn: 'Y', //나의_등록_체크_여부
				myChkYn: 'Y', //나의_담당_체크_여부
				todayDt: null,
			},
			codes: {
				prpsStatList: [], //제안_현황_리스트
				// workAreaList: [], //장소_리스트
				prpsPrcsStatList: [], //제안_진행_상태_리스트
			},
			prpsDetailInfo: null,
		};
	},
	watch: {
		'params.prpsRegDtFr'(newVal) {
			if (this.params.prpsRegDtTo < newVal) {
				this.params.prpsRegDtTo = newVal;
			}
		},
	},
	mounted() {
		this.init();
	},
	methods: {
		async init() {
			await this.initData();
			this.initCodeList();
			this.searchPrpsStat(true);
		},
		async initData() {
			//사용자_ID
			this.params.userId = SessionUtil.getUserInfo().userId;
			//Calender initDt
			this.params.todayDt = new Date();
			this.params.lastMonth = new Date();
			this.params.prpsRegDtTo = new Date();
			this.params.prpsRegDtFr = new Date(
				this.params.lastMonth.setMonth(this.params.lastMonth.getMonth() - 1),
			);
		},
		initCodeList() {
			// 장소_리스트
			// this.getCmonCdList('WORK_AREA_CD', this.codes.workAreaList);
			// 제안_진행_상태_리스트
			this.getCmonCdList(
				'PRPS_PRCS_STAT_CD',
				this.codes.prpsPrcsStatList,
				null,
				'Y',
			);
		},
		//제안현황 조회
		searchPrpsStat(isSearch) {
			this.codes.prpsStatList = [];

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
				this.codes.prpsStatList.push(obj);
			}

			return;

			this.codes.prpsStatList = [];

			if (isSearch) {
				this.params.currentIndex = 0;
				this.params.first = 0;
			}

			this.params.rowCount = this.paging.rowCount;
			let params = { ...this.paging, ...this.params };

			params.prpsRegDtFr = DateUtil.getDate(params.prpsRegDtFr).replaceAll(
				'-',
				'',
			);
			params.prpsRegDtTo = DateUtil.getDate(params.prpsRegDtTo).replaceAll(
				'-',
				'',
			);
			if (this.params.workAreaCd == '00') {
				params.workAreaCd = '';
			}

			this.doPost('/sps/stat/prpsStat/searchPrpsStat.sp', params).then(
				(response) => {
					if (response.data.rtnCd === '00') {
						this.codes.prpsStatList = response.data.rtnData.resultList;
						this.params.totalCount = response.data.totalCount;
					} else {
						this.params.totalCount = 0;
					}
				},
			);
		},
		//제안등록Btn
		regPrps() {
			this.$router.push({ name: 'ProposalRegister' });
		},
		//페이징
		onPage(event) {
			this.params.currentIndex = event.page;
			this.searchPrpsStat(false);
		},
		//일자포맷('YYYY-MM-DD')
		formatDt(data) {
			return DateUtil.getDate(data);
		},
		getSafeGradNm(cdVal) {
			return this.codes.safeGradList.filter((item) => {
				return item.cdVal === cdVal;
			})[0].cdNm;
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
		<div class="border_box_n">
			<div class="tit_d">미승인 리스트</div>
			<ul class="search_list prpsstat">
				<li style="width: 250px">
					<span class="dot_text">제목</span><br />
					<PInputText placeholder="제목" />
				</li>
				<li>
					<span class="dot_text">라인</span
					><br /><!--개인데이터 조회시엔 라인이..나을것 같은데..어떠세욥!?-->
					<PDropdown
						v-model="params.workAreaCd"
						placeholder="장소"
						:options="PLACES_1"
						option-label="name"
						option-value="code"
					/>
				</li>
				<li>
					<span class="dot_text">신고유형</span><br />
					<PDropdown
						v-model="params.prpsTypeCd"
						placeholder="신고유형"
						:options="PRPS_TYPES"
						option-label="name"
						option-value="code"
					/>
				</li>
				<li>
					<span class="dot_text">담당부서</span><br />
					<PInputText
						v-model="params.chrgOrgNm"
						placeholder="담당 부서"
						@keyup.enter="searchPrpsStat(true)"
					/>
				</li>
				<li>
					<span class="dot_text">등록일자</span><br />
					<PCalendar
						v-model="params.prpsRegDtFr"
						class="period"
						date-format="yy-mm-dd"
						:max-date="params.todayDt"
						selection-mode="single"
						placeholder="제안등록일자(From)"
					/>
				</li>
				<li>
					<PCalendar
						v-model="params.prpsRegDtTo"
						class="period"
						date-format="yy-mm-dd"
						:max-date="params.todayDt"
						:min-date="params.prpsRegDtFr"
						selection-mode="single"
						style="margin-top: 29px"
						placeholder="제안등록일자(To)"
					/>
				</li>
				<li>
					<PButton
						label="검색"
						class="p-button-sm search_btn"
						@click="searchPrpsStat(true)"
					/>
				</li>
			</ul>
		</div>
		<div
			class="border_box test"
			style="height: calc(100vh - 382px); overflow-y: auto"
		>
			<PDataTable
				ref="dt"
				v-model:rows="paging.rowCount"
				v-model:first="params.first"
				data-key="id"
				:paginator="true"
				:rows-per-page-options="paging.rowsPerPageOptions"
				responsive-layout="scroll"
				:scrollable="true"
				scroll-height="flex"
				:value="codes.prpsStatList"
				:lazy="true"
				:total-records="params.totalCount"
				:resizable-columns="true"
				:row-hover="true"
				@page="onPage($event)"
			>
				<template #header>
                    <div style="text-align:right">
                        <PButton label="삭제" class="p-button p-component p-button-sm search_btn" style="margin-top:0px;border:0px;"></PButton>
                    </div>
				</template>
				<PColumnGroup type="header">
					<PRow>
						<PColumn field="" style="width: 3.45%">
                            <template #header>
                                <Checkbox
                                    :binary="true"
									trueValue="Y"
									falseValue="N"
									v-model="chkAllDetl"
									@change="chkAllHdDetl()"
                                />
                            </template>
                        </PColumn>
						<PColumn header="등록일자" style="width: 7%" />
						<PColumn header="신고유형" style="width: 5.3%" />
						<PColumn header="신고자" style="width: 6%" />
						<PColumn header="장소" style="width: 6.03%" />
						<PColumn header="라인/상세장소" style="width: 17%" />
						<PColumn header="제목" style="width: 28.6%" />
						<PColumn header="미승인 사유" style="width: 26.6%" />
					</PRow>
				</PColumnGroup>

				<PColumn field="" style="width: 3.4%">
                    <template #body>
						<Checkbox/>
					</template>
                </PColumn>
				<PColumn style="width: 6.9%">
					<template #body="{ data }">
						<div>
							<span>{{ formatDt(data.prpsRegDt) }}</span>
						</div>
					</template>
				</PColumn>
				<PColumn field="prpsTypeCdNm" style="width: 5.24%" />
				<PColumn field="prpsUserNm" style="width: 5.9%" />
				<PColumn field="workAreaCdNm" style="width: 5.95%" />
				<PColumn field="detlPlac" style="width: 16.95%; align-items: baseline" />
				<PColumn
					style="
						width: 28.49%;
						font-weight: bold;
						text-decoration: underline;
						align-items: baseline;
					"
				>
					<template #body="{ data }">
						<div>
							<a href="#none" @click.prevent="openDetailPopup(data)">
								{{ data.prpsTitl }}
							</a>
						</div>
					</template>
				</PColumn>
				<PColumn field="chrgOrgNm" style="width: 26.5%" />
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
</template>
