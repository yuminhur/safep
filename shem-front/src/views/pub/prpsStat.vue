<script>
import { WebUtil } from '@/utils/webUtil.js';
import { SessionUtil } from '@/utils/sessionUtil.js';

import PrpsDetailPopup from '@/views/sps/prps/popup/ProposalDetailPopup';

export default {
	components: {
		PrpsDetailPopup,
	},
	data() {
		return {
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
				workAreaList: [], //장소_리스트
				safeGradList: [], //안전_등급_리스트
				prpsPrcsStatList: [], //제안_진행_상태_리스트
				prpsTypeList: [], //신고_유형_리스트
			},
		};
	},
	watch: {
		'params.prpsRegDtFr': function (newVal) {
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
			this.getCmonCdList('WORK_AREA_CD', this.codes.workAreaList); //장소_리스트
			this.getCmonCdList('SAFE_GRAD_CD', this.codes.safeGradList, null, 'Y'); //안전_등급_리스트
			this.getCmonCdList(
				'PRPS_PRCS_STAT_CD',
				this.codes.prpsPrcsStatList,
				null,
				'Y',
			); //제안_진행_상태_리스트
			this.getCmonCdList('PRPS_TYPE_CD', this.codes.prpsTypeList, null, 'Y'); //신고_유형_리스트
		},
		//제안현황 조회
		searchPrpsStat(isSearch) {
			this.codes.prpsStatList = [];

			if (isSearch) {
				this.params.currentIndex = 0;
				this.params.first = 0;
			}

			this.params.rowCount = this.paging.rowCount;
			let params = _.extend({}, this.paging, this.params);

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
					if (response.data.rtnCd == '00') {
						this.codes.prpsStatList = response.data.rtnData.resultList;
						this.params.totalCount = response.data.totalCount;
					} else {
						this.params.totalCount = 0;
					}
				},
			);
		}, //페이지 이동(제목 클릭 시 )
		pageReDirection(data) {
			WebUtil.setStorageData('PRPS_REG', data);
			this.$router.push({ name: 'ProposalRegister' });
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
			return _.filter(this.codes.safeGradList, (item) => {
				return item.cdVal === cdVal;
			})[0].cdNm;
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
			<div class="tit_d">나의 신고현황</div>
			<ul class="search_list prpsstat">
				<li>
					<span class="dot_text">제목</span><br />
					<PInputText placeholder="제목" />
				</li>
				<li>
					<span class="dot_text">장소</span><br />
					<PDropdown
						v-model="params.workAreaCd"
						placeholder="장소"
						:options="codes.workAreaList"
						option-label="cdNm"
						option-value="cdVal"
					/>
				</li>
				<li>
					<span class="dot_text">진행상태</span><br />
					<PDropdown
						v-model="params.prpsPrcsStatCd"
						placeholder="진행상태"
						:options="codes.prpsPrcsStatList"
						option-label="cdNm"
						option-value="cdVal"
					/>
				</li>
				<li>
					<span class="dot_text">신고유형</span><br />
					<PDropdown
						v-model="params.prpsTypeCd"
						placeholder="신고유형"
						:options="codes.prpsTypeList"
						option-label="cdNm"
						option-value="cdVal"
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
				<li class="checkbox_list">
					<div class="checkbox_wrap">
						<div class="p-field-checkbox">
							<PCheckbox
								id="chkMyPrps"
								v-model="params.myRegChkYn"
								:binary="true"
								value="Y"
								true-value="Y"
								false-value="N"
								@change="searchPrpsStat(true)"
							/>
							<label for="chkMyPrps">나의 신고</label>
						</div>
						<div class="p-field-checkbox">
							<PCheckbox
								id="chkMyChrg"
								v-model="params.myChkYn"
								:binary="true"
								value="Y"
								true-value="Y"
								false-value="N"
								@change="searchPrpsStat(true)"
							/>
							<label for="chkMyChrg">담당 신고</label>
						</div>
					</div>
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
			style="height: calc(100vh - 470px); overflow-y: auto"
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
					<!--
                     <div style="text-align:right">
                         <PButton label="제안등록" class="registration_btn p-button-sm" @click="regPrps" ></PButton>
                     </div>
                     -->
				</template>
				<PColumnGroup type="header">
					<PRow>
						<PColumn header="" style="width: 3.5%" />
						<PColumn header="등록일자" style="width: 7%" />
						<PColumn header="진행상태" style="width: 5.3%" />
						<PColumn header="신고유형" style="width: 5.3%" />
						<PColumn header="접수자" style="width: 6%" />
						<PColumn header="장소" style="width: 6%" />
						<PColumn header="상세장소" style="width: 17%" />
						<PColumn header="제목" style="width: 28.6%" />
						<PColumn header="조치부서" style="width: 8.3%" />
						<PColumn header="처리" style="width: 6%" />
						<PColumn header="완료일자" style="width: 7%" />
					</PRow>
				</PColumnGroup>

				<PColumn field="prpsNo" style="width: 3.45%" />
				<PColumn style="width: 6.95%">
					<template #body="{ data }">
						<div>
							<span>{{ formatDt(data.prpsRegDt) }}</span>
						</div>
					</template>
				</PColumn>
				<PColumn field="prpsPrcsStatCdNm" style="width: 5.25%"></PColumn>
				<PColumn field="prpsTypeCdNm" style="width: 5.21%"></PColumn>
				<!--
                 <PColumn style="width:7.53%">
                     <template #body="{data}">
                         <div>
                             <div style="width:12px; height:12px; display:inline-block; margin-right:5px; border-radius:20px;"
                                  :style="{backgroundColor:(data.safeGradCd=='BLUE'?'#19AC0C':(data.safeGradCd=='RED'?'#E80000':'#F6B100'))}" 
                             ></div>
                             <span>{{data.safeGradCdNm}}</span>
                         </div>
                     </template>
                  </PColumn>
                  -->
				<PColumn field="prpsUserNm" style="width: 5.9%" />
				<PColumn field="workAreaCdNm" style="width: 5.95%" />
				<PColumn field="detlPlac" style="width: 16.9%; align-items: baseline" />
				<PColumn
					style="
						width: 28.48%;
						font-weight: bold;
						text-decoration: underline;
						align-items: baseline;
					"
				>
					<template #body="{ data }">
						<div @click="pageReDirection(data)">
							<a>{{ data.prpsTitl }}</a>
						</div>
					</template>
				</PColumn>
				<PColumn field="chrgOrgNm" style="width: 8.25%" />
				<PColumn field="chrgUserNm" style="width: 5.91%" />
				<PColumn style="width: 6.93%">
					<template #body="{ data }">
						<div>
							<span>{{ formatDt(data.realCplDt) }}</span>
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

	<PrpsDetailPopup />
</template>
